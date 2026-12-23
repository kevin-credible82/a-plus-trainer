package com.kevin.aplustrainer;

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class MainActivity extends Activity {
    private LinearLayout root, tabBar;
    private ScrollView scroll;
    private SharedPreferences prefs;
    private final Handler handler = new Handler();

    private boolean splash = true;
    private int tab = 0;              // 0 Study 1 Terms 2 Exam 3 Stats
    private int mode = 0;             // 0 tabs 1 drill 2 drill result 3 exam 4 exam result

    // Drill state
    private List<QuestionBank.Q> drillQs;
    private List<int[]> drillPerms;
    private int drillIdx, drillCorrect, drillPicked;
    private boolean drillAnswered;
    private List<QuestionBank.Q> drillMissed;
    private String drillTitle = "";

    // Terms state
    private List<Integer> termOrder;
    private int termPos = 0;
    private boolean termFlipped = false;

    // Exam state
    private List<QuestionBank.Q> examQs;
    private List<int[]> examPerms;
    private int[] examPicked;
    private boolean[] examFlagged;
    private int examIdx;
    private long examEndMs;
    private TextView examTimerView;
    private int examScorePct = -1;
    private Runnable examTicker;

    static int BG, CARD, STROKE, ACCENT, ACCENT2, TEXT, MUTED, GREEN, RED, TAB_BG, TAB_SEL, BTN_TEXT;
    static boolean dark;

    private void applyTheme() {
        dark = (getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
        if (dark) {
            BG = Color.rgb(7, 17, 34); CARD = Color.rgb(13, 30, 54);
            STROKE = Color.rgb(31, 70, 110); ACCENT = Color.rgb(45, 212, 191);
            ACCENT2 = Color.rgb(56, 189, 248); TEXT = Color.rgb(240, 248, 255);
            MUTED = Color.rgb(148, 180, 205); GREEN = Color.rgb(52, 211, 153);
            RED = Color.rgb(248, 113, 113); TAB_BG = Color.rgb(9, 22, 42);
            TAB_SEL = Color.rgb(17, 52, 80); BTN_TEXT = Color.rgb(4, 24, 28);
        } else {
            BG = Color.rgb(244, 246, 251); CARD = Color.rgb(255, 255, 255);
            STROKE = Color.rgb(224, 228, 240); ACCENT = Color.rgb(59, 99, 235);
            ACCENT2 = Color.rgb(124, 93, 250); TEXT = Color.rgb(24, 28, 42);
            MUTED = Color.rgb(110, 118, 140); GREEN = Color.rgb(22, 163, 74);
            RED = Color.rgb(220, 38, 38); TAB_BG = Color.rgb(255, 255, 255);
            TAB_SEL = Color.rgb(232, 238, 255); BTN_TEXT = Color.rgb(255, 255, 255);
        }
    }

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        applyTheme();
        prefs = getSharedPreferences("aplus", MODE_PRIVATE);
        termOrder = new ArrayList<>();
        for (int i = 0; i < QuestionBank.TERMS.length; i++) termOrder.add(i);

        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        shell.setBackgroundColor(BG);
        scroll = new ScrollView(this);
        scroll.setBackgroundColor(BG);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(16);
        root.setPadding(pad, pad, pad, dp(24));
        scroll.addView(root);
        shell.addView(scroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));
        tabBar = new LinearLayout(this);
        tabBar.setOrientation(LinearLayout.HORIZONTAL);
        tabBar.setBackgroundColor(TAB_BG);
        tabBar.setPadding(dp(6), dp(6), dp(6), dp(10));
        shell.addView(tabBar, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        setContentView(shell);
        render();
        handler.postDelayed(new Runnable() {
            public void run() { if (splash) { splash = false; render(); } }
        }, 2000);
    }

    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    private int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    // ---------- small view helpers ----------
    private TextView tv(String s, int sp, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(sp);
        t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        t.setLineSpacing(dp(2), 1.05f);
        return t;
    }
    private TextView section(String s) {
        TextView t = tv(s.toUpperCase(Locale.US), 12, MUTED, true);
        t.setLetterSpacing(0.14f);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(18); lp.bottomMargin = dp(8);
        t.setLayoutParams(lp);
        return t;
    }
    private LinearLayout card() {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        GradientDrawable g = new GradientDrawable();
        g.setColor(CARD); g.setCornerRadius(dp(16));
        g.setStroke(dp(1), STROKE);
        c.setBackground(g);
        c.setPadding(dp(16), dp(14), dp(16), dp(14));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.bottomMargin = dp(10);
        c.setLayoutParams(lp);
        return c;
    }
    private Button btn(String s, boolean primary) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextSize(15);
        b.setAllCaps(false);
        b.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        GradientDrawable g = new GradientDrawable();
        g.setCornerRadius(dp(12));
        if (primary) { g.setColor(ACCENT); b.setTextColor(BTN_TEXT); }
        else { g.setColor(CARD); g.setStroke(dp(1), STROKE); b.setTextColor(TEXT); }
        b.setBackground(g);
        b.setPadding(dp(14), dp(12), dp(14), dp(12));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(8);
        b.setLayoutParams(lp);
        return b;
    }
    private View bar(int pct, int color) {
        LinearLayout wrap = new LinearLayout(this);
        wrap.setOrientation(LinearLayout.HORIZONTAL);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(STROKE); bg.setCornerRadius(dp(4));
        wrap.setBackground(bg);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(8));
        lp.topMargin = dp(6);
        wrap.setLayoutParams(lp);
        int p = Math.max(0, Math.min(100, pct));
        View fill = new View(this);
        GradientDrawable fg = new GradientDrawable();
        fg.setColor(color); fg.setCornerRadius(dp(4));
        fill.setBackground(fg);
        wrap.addView(fill, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.MATCH_PARENT, p));
        View rest = new View(this);
        wrap.addView(rest, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.MATCH_PARENT, 100 - p));
        return wrap;
    }
    private LinearLayout row() {
        LinearLayout r = new LinearLayout(this);
        r.setOrientation(LinearLayout.HORIZONTAL);
        r.setGravity(Gravity.CENTER_VERTICAL);
        return r;
    }
    private void addRowBtns(LinearLayout parent, Button a, Button b) {
        LinearLayout r = row();
        LinearLayout.LayoutParams la = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        la.rightMargin = dp(6); la.topMargin = dp(8);
        a.setLayoutParams(la);
        LinearLayout.LayoutParams lb = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        lb.leftMargin = dp(6); lb.topMargin = dp(8);
        b.setLayoutParams(lb);
        r.addView(a); r.addView(b);
        parent.addView(r);
    }

    // ---------- progress / stats persistence ----------
    private void markActivity() {
        String today = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
        String last = prefs.getString("lastDay", "");
        if (!today.equals(last)) {
            long now = System.currentTimeMillis();
            String yesterday = new SimpleDateFormat("yyyyMMdd", Locale.US)
                    .format(new Date(now - 86400000L));
            int streak = yesterday.equals(last) ? prefs.getInt("streak", 0) + 1 : 1;
            prefs.edit().putString("lastDay", today).putInt("streak", streak).apply();
        }
    }
    private void recordAnswer(int domain, boolean correct) {
        markActivity();
        SharedPreferences.Editor e = prefs.edit();
        e.putInt("totalAns", prefs.getInt("totalAns", 0) + 1);
        if (correct) e.putInt("totalCorrect", prefs.getInt("totalCorrect", 0) + 1);
        e.putInt("dAns" + domain, prefs.getInt("dAns" + domain, 0) + 1);
        if (correct) e.putInt("dCorrect" + domain, prefs.getInt("dCorrect" + domain, 0) + 1);
        e.apply();
    }
    private int domainPct(int d) {
        int a = prefs.getInt("dAns" + d, 0);
        if (a == 0) return 0;
        return Math.round(100f * prefs.getInt("dCorrect" + d, 0) / a);
    }
    private int corePct(int core) { // core 1 = domains 0-4, core 2 = domains 5-8
        int a = 0, c = 0;
        int from = core == 1 ? 0 : 5, to = core == 1 ? 4 : 8;
        for (int d = from; d <= to; d++) {
            a += prefs.getInt("dAns" + d, 0);
            c += prefs.getInt("dCorrect" + d, 0);
        }
        return a == 0 ? 0 : Math.round(100f * c / a);
    }
    private Set<String> knownTerms() {
        return new HashSet<>(prefs.getStringSet("knownTerms", new HashSet<String>()));
    }

    private int[] shuffledPerm(int n) {
        List<Integer> l = new ArrayList<>();
        for (int i = 0; i < n; i++) l.add(i);
        Collections.shuffle(l);
        int[] p = new int[n];
        for (int i = 0; i < n; i++) p[i] = l.get(i);
        return p;
    }

    // ---------- render dispatch ----------
    private void render() {
        root.removeAllViews();
        renderTabBar();
        if (splash) { renderSplash(); return; }
        if (mode == 1) renderDrill();
        else if (mode == 2) renderDrillResult();
        else if (mode == 3) renderExam();
        else if (mode == 4) renderExamResult();
        else if (tab == 0) renderStudy();
        else if (tab == 1) renderTerms();
        else if (tab == 2) renderExamHome();
        else renderStats();
    }

    private void renderTabBar() {
        tabBar.removeAllViews();
        if (splash) { tabBar.setVisibility(View.GONE); return; }
        tabBar.setVisibility(View.VISIBLE);
        String[] labels = {"📚 Study", "🃏 Terms", "⏱ Exam", "📊 Stats"};
        for (int i = 0; i < labels.length; i++) {
            final int idx = i;
            TextView t = tv(labels[i], 14, (mode == 0 && tab == i) ? ACCENT : MUTED,
                    mode == 0 && tab == i);
            t.setGravity(Gravity.CENTER);
            t.setPadding(dp(4), dp(10), dp(4), dp(10));
            if (mode == 0 && tab == i) {
                GradientDrawable g = new GradientDrawable();
                g.setColor(TAB_SEL); g.setCornerRadius(dp(12));
                t.setBackground(g);
            }
            t.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    if (mode == 3) stopExamTicker();
                    tab = idx; mode = 0; render(); scroll.scrollTo(0, 0);
                }
            });
            tabBar.addView(t, new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        }
    }

    private void header(String title, String sub) {
        LinearLayout r = row();
        TextView t = tv(title, 24, TEXT, true);
        r.addView(t, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        int streak = prefs.getInt("streak", 0);
        if (streak > 0) r.addView(tv("🔥 " + streak, 15, ACCENT2, true));
        root.addView(r);
        TextView s = tv(sub, 13, MUTED, false);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.bottomMargin = dp(6);
        s.setLayoutParams(lp);
        root.addView(s);
    }

    private void renderSplash() {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setGravity(Gravity.CENTER);
        c.setPadding(dp(24), dp(120), dp(24), dp(24));
        TextView logo = tv("A+", 72, ACCENT, true);
        logo.setGravity(Gravity.CENTER);
        c.addView(logo);
        TextView name = tv("A+ TRAINER", 26, TEXT, true);
        name.setGravity(Gravity.CENTER);
        name.setLetterSpacing(0.18f);
        c.addView(name);
        TextView tag = tv("CompTIA A+ practice for the train.\nCore 1 · Core 2 · Terminology", 15, MUTED, false);
        tag.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(14);
        tag.setLayoutParams(lp);
        c.addView(tag);
        TextView credit = tv("kevin_credible_ & muse", 12, MUTED, false);
        credit.setGravity(Gravity.CENTER);
        credit.setTypeface(Typeface.MONOSPACE);
        LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp2.topMargin = dp(48);
        credit.setLayoutParams(lp2);
        c.addView(credit);
        c.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { splash = false; render(); }
        });
        root.addView(c);
    }

    // ---------- Study home ----------
    private void renderStudy() {
        header("A+ Trainer", "CompTIA A+ · Core 1 (220-1101) + Core 2 (220-1102)");
        root.addView(section("Today's session"));
        LinearLayout c = card();
        c.addView(tv("10-question drill", 18, TEXT, true));
        c.addView(tv("Mixed domains, instant explanations. Built for a train ride.", 13, MUTED, false));
        Button start = btn("Start 10-Question Drill", true);
        start.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startDrill(-1); }
        });
        c.addView(start);
        root.addView(c);

        LinearLayout rings = row();
        rings.addView(coreCard(1), new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        View gap = new View(this);
        rings.addView(gap, new LinearLayout.LayoutParams(dp(10), 1));
        rings.addView(coreCard(2), new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        root.addView(rings);

        root.addView(section("Core 1 domains — tap to drill"));
        for (int d = 0; d <= 4; d++) root.addView(domainRow(d));
        root.addView(section("Core 2 domains — tap to drill"));
        for (int d = 5; d <= 8; d++) root.addView(domainRow(d));
    }

    private LinearLayout coreCard(int core) {
        LinearLayout c = card();
        c.setGravity(Gravity.CENTER);
        TextView pct = tv(corePct(core) + "%", 30, core == 1 ? ACCENT : ACCENT2, true);
        pct.setGravity(Gravity.CENTER);
        c.addView(pct);
        TextView lbl = tv("CORE " + core + " ACCURACY", 11, MUTED, true);
        lbl.setGravity(Gravity.CENTER);
        lbl.setLetterSpacing(0.12f);
        c.addView(lbl);
        c.addView(bar(corePct(core), core == 1 ? ACCENT : ACCENT2));
        return c;
    }

    private LinearLayout domainRow(final int d) {
        LinearLayout c = card();
        LinearLayout r = row();
        TextView name = tv(QuestionBank.DOMAINS[d], 15, TEXT, true);
        r.addView(name, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        int ans = prefs.getInt("dAns" + d, 0);
        r.addView(tv(ans == 0 ? "new" : domainPct(d) + "% · " + ans + " ans", 12, MUTED, false));
        c.addView(r);
        c.addView(bar(domainPct(d), d <= 4 ? ACCENT : ACCENT2));
        c.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startDrill(d); }
        });
        return c;
    }

    // ---------- Drill ----------
    private void startDrill(int domain) {
        List<QuestionBank.Q> pool = new ArrayList<>();
        for (QuestionBank.Q q : QuestionBank.QUESTIONS)
            if (domain < 0 || q.domain == domain) pool.add(q);
        Collections.shuffle(pool);
        drillQs = new ArrayList<>(pool.subList(0, Math.min(10, pool.size())));
        drillPerms = new ArrayList<>();
        for (int i = 0; i < drillQs.size(); i++) drillPerms.add(shuffledPerm(4));
        drillIdx = 0; drillCorrect = 0; drillAnswered = false; drillPicked = -1;
        drillMissed = new ArrayList<>();
        drillTitle = domain < 0 ? "Mixed drill" : QuestionBank.DOMAINS[domain];
        mode = 1;
        render(); scroll.scrollTo(0, 0);
    }

    private void renderDrill() {
        QuestionBank.Q q = drillQs.get(drillIdx);
        header(drillTitle, "Question " + (drillIdx + 1) + " of " + drillQs.size()
                + "  ·  " + QuestionBank.DOMAINS[q.domain]);
        root.addView(bar(Math.round(100f * drillIdx / drillQs.size()), ACCENT));
        LinearLayout c = card();
        c.addView(tv(q.question, 17, TEXT, true));
        root.addView(c);
        int[] perm = drillPerms.get(drillIdx);
        String[] letters = {"A", "B", "C", "D"};
        for (int i = 0; i < 4; i++) {
            final int optIdx = perm[i];
            Button b = btn(letters[i] + ".  " + q.options[optIdx], false);
            b.setGravity(Gravity.LEFT | Gravity.CENTER_VERTICAL);
            if (drillAnswered) {
                GradientDrawable g = new GradientDrawable();
                g.setCornerRadius(dp(12));
                if (optIdx == q.answer) { g.setColor(GREEN); b.setTextColor(Color.WHITE); }
                else if (optIdx == drillPicked) { g.setColor(RED); b.setTextColor(Color.WHITE); }
                else { g.setColor(CARD); g.setStroke(dp(1), STROKE); b.setTextColor(MUTED); }
                b.setBackground(g);
            }
            b.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    if (drillAnswered) return;
                    drillAnswered = true;
                    drillPicked = optIdx;
                    boolean ok = optIdx == q.answer;
                    if (ok) drillCorrect++; else drillMissed.add(q);
                    recordAnswer(q.domain, ok);
                    render();
                }
            });
            root.addView(b);
        }
        if (drillAnswered) {
            LinearLayout e = card();
            boolean ok = drillPicked == q.answer;
            e.addView(tv(ok ? "✅ Correct" : "❌ Not quite — answer: " + q.options[q.answer],
                    15, ok ? GREEN : RED, true));
            TextView ex = tv(q.explanation, 14, TEXT, false);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.topMargin = dp(6);
            ex.setLayoutParams(lp);
            e.addView(ex);
            root.addView(e);
            Button next = btn(drillIdx + 1 >= drillQs.size() ? "See results" : "Next question →", true);
            next.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    drillIdx++; drillAnswered = false; drillPicked = -1;
                    if (drillIdx >= drillQs.size()) mode = 2;
                    render(); scroll.scrollTo(0, 0);
                }
            });
            root.addView(next);
        }
        Button quit = btn("End drill", false);
        quit.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { mode = 0; tab = 0; render(); }
        });
        root.addView(quit);
    }

    private void renderDrillResult() {
        int total = drillQs.size();
        int pct = total == 0 ? 0 : Math.round(100f * drillCorrect / total);
        header("Drill complete", drillTitle);
        LinearLayout c = card();
        c.setGravity(Gravity.CENTER);
        TextView score = tv(drillCorrect + " / " + total, 40, pct >= 75 ? GREEN : ACCENT, true);
        score.setGravity(Gravity.CENTER);
        c.addView(score);
        TextView p = tv(pct + "%" + (pct >= 90 ? " — exam ready energy 🔥"
                : pct >= 75 ? " — passing range, keep going"
                : " — review the misses below, that's where the learning is"), 14, MUTED, false);
        p.setGravity(Gravity.CENTER);
        c.addView(p);
        c.addView(bar(pct, pct >= 75 ? GREEN : ACCENT));
        root.addView(c);
        if (!drillMissed.isEmpty()) {
            root.addView(section("Review your misses"));
            for (QuestionBank.Q q : drillMissed) root.addView(reviewCard(q));
        }
        Button again = btn("Another 10-question drill", true);
        again.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startDrill(-1); }
        });
        root.addView(again);
        Button home = btn("Back to Study", false);
        home.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { mode = 0; tab = 0; render(); }
        });
        root.addView(home);
    }

    private LinearLayout reviewCard(QuestionBank.Q q) {
        LinearLayout c = card();
        c.addView(tv(QuestionBank.DOMAINS[q.domain].toUpperCase(Locale.US), 11, ACCENT2, true));
        TextView qt = tv(q.question, 15, TEXT, true);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(4);
        qt.setLayoutParams(lp);
        c.addView(qt);
        TextView ans = tv("Answer: " + q.options[q.answer], 14, GREEN, true);
        ans.setLayoutParams(lp);
        c.addView(ans);
        TextView ex = tv(q.explanation, 13, MUTED, false);
        ex.setLayoutParams(lp);
        c.addView(ex);
        return c;
    }

    // ---------- Terms ----------
    private void renderTerms() {
        header("Terminology", "Tap the card to flip. Mark what you know — it sticks.");
        Set<String> known = knownTerms();
        root.addView(section("Flashcards · " + known.size() + " / "
                + QuestionBank.TERMS.length + " known"));
        root.addView(bar(Math.round(100f * known.size() / QuestionBank.TERMS.length), ACCENT2));
        final int termIdx = termOrder.get(termPos);
        String[] term = QuestionBank.TERMS[termIdx];
        LinearLayout c = card();
        c.setGravity(Gravity.CENTER);
        c.setMinimumHeight(dp(220));
        TextView kind = tv(termFlipped ? "DEFINITION" : "TERM", 11, ACCENT2, true);
        kind.setGravity(Gravity.CENTER);
        kind.setLetterSpacing(0.16f);
        c.addView(kind);
        TextView main = tv(termFlipped ? term[1] : term[0],
                termFlipped ? 17 : 26, TEXT, !termFlipped);
        main.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(18); lp.bottomMargin = dp(18);
        main.setLayoutParams(lp);
        c.addView(main);
        TextView hint = tv(termFlipped ? "tap to see the term" : "tap to flip", 12, MUTED, false);
        hint.setGravity(Gravity.CENTER);
        c.addView(hint);
        if (known.contains(String.valueOf(termIdx))) {
            TextView k = tv("✅ known", 12, GREEN, true);
            k.setGravity(Gravity.CENTER);
            c.addView(k);
        }
        c.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { termFlipped = !termFlipped; render(); }
        });
        root.addView(c);
        TextView pos = tv((termPos + 1) + " of " + termOrder.size(), 12, MUTED, false);
        pos.setGravity(Gravity.CENTER);
        root.addView(pos);

        Button know = btn("✅ Know it", true);
        know.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Set<String> k = knownTerms();
                k.add(String.valueOf(termIdx));
                prefs.edit().putStringSet("knownTerms", k).apply();
                markActivity();
                nextTerm(1);
            }
        });
        Button learning = btn("🔁 Still learning", false);
        learning.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Set<String> k = knownTerms();
                k.remove(String.valueOf(termIdx));
                prefs.edit().putStringSet("knownTerms", k).apply();
                markActivity();
                nextTerm(1);
            }
        });
        addRowBtns(root, learning, know);

        Button prev = btn("← Previous", false);
        prev.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { nextTerm(-1); }
        });
        Button next = btn("Next →", false);
        next.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { nextTerm(1); }
        });
        addRowBtns(root, prev, next);

        Button shuffle = btn("🔀 Shuffle deck", false);
        shuffle.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Collections.shuffle(termOrder);
                termPos = 0; termFlipped = false; render();
            }
        });
        root.addView(shuffle);
    }
    private void nextTerm(int dir) {
        termPos = (termPos + dir + termOrder.size()) % termOrder.size();
        termFlipped = false;
        render();
    }

    // ---------- Exam ----------
    private void renderExamHome() {
        header("Exam simulation", "Timed, no instant feedback — like the real thing.");
        LinearLayout c = card();
        c.addView(tv("90 questions · 90 minutes", 18, TEXT, true));
        TextView d = tv("Drawn from the " + QuestionBank.QUESTIONS.length
                + "-question bank across all 9 domains. Flag questions to revisit, "
                + "jump to unanswered ones, submit when ready.\n\n"
                + "Passing (approximate): Core 1 needs 675/900 ≈ 75%, "
                + "Core 2 needs 700/900 ≈ 78%.", 14, MUTED, false);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(6);
        d.setLayoutParams(lp);
        c.addView(d);
        int best = prefs.getInt("bestExam", -1);
        if (best >= 0) {
            TextView b = tv("Best exam score so far: " + best + "%", 14, ACCENT, true);
            b.setLayoutParams(lp);
            c.addView(b);
        }
        Button start = btn("Start timed exam", true);
        start.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startExam(); }
        });
        c.addView(start);
        root.addView(c);
    }

    private void startExam() {
        List<QuestionBank.Q> pool = new ArrayList<>();
        Collections.addAll(pool, QuestionBank.QUESTIONS);
        Collections.shuffle(pool);
        examQs = new ArrayList<>();
        while (examQs.size() < 90) {
            for (QuestionBank.Q q : pool) {
                if (examQs.size() >= 90) break;
                examQs.add(q);
            }
            Collections.shuffle(pool);
        }
        examPerms = new ArrayList<>();
        for (int i = 0; i < examQs.size(); i++) examPerms.add(shuffledPerm(4));
        examPicked = new int[examQs.size()];
        for (int i = 0; i < examPicked.length; i++) examPicked[i] = -1;
        examFlagged = new boolean[examQs.size()];
        examIdx = 0;
        examEndMs = System.currentTimeMillis() + 90L * 60L * 1000L;
        mode = 3;
        render(); scroll.scrollTo(0, 0);
        stopExamTicker();
        examTicker = new Runnable() {
            public void run() {
                if (mode != 3) return;
                long left = examEndMs - System.currentTimeMillis();
                if (left <= 0) { finishExam(); return; }
                if (examTimerView != null) examTimerView.setText(timerText(left));
                handler.postDelayed(this, 1000);
            }
        };
        handler.postDelayed(examTicker, 1000);
    }
    private void stopExamTicker() {
        if (examTicker != null) handler.removeCallbacks(examTicker);
        examTicker = null;
    }
    private String timerText(long ms) {
        long s = Math.max(0, ms / 1000);
        return String.format(Locale.US, "⏱ %d:%02d left", s / 60, s % 60);
    }

    private void renderExam() {
        QuestionBank.Q q = examQs.get(examIdx);
        int answered = 0, flagged = 0;
        for (int i = 0; i < examQs.size(); i++) {
            if (examPicked[i] >= 0) answered++;
            if (examFlagged[i]) flagged++;
        }
        LinearLayout r = row();
        TextView t = tv("Exam", 24, TEXT, true);
        r.addView(t, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        examTimerView = tv(timerText(examEndMs - System.currentTimeMillis()), 16, ACCENT, true);
        r.addView(examTimerView);
        root.addView(r);
        root.addView(tv("Question " + (examIdx + 1) + " of " + examQs.size()
                + "  ·  " + answered + " answered  ·  🚩 " + flagged + " flagged"
                + "  ·  " + QuestionBank.DOMAINS[q.domain], 13, MUTED, false));
        root.addView(bar(Math.round(100f * answered / examQs.size()), ACCENT2));
        LinearLayout c = card();
        c.addView(tv(q.question, 17, TEXT, true));
        root.addView(c);
        int[] perm = examPerms.get(examIdx);
        String[] letters = {"A", "B", "C", "D"};
        for (int i = 0; i < 4; i++) {
            final int optIdx = perm[i];
            boolean sel = examPicked[examIdx] == optIdx;
            Button b = btn((sel ? "● " : "○ ") + letters[i] + ".  " + q.options[optIdx], sel);
            b.setGravity(Gravity.LEFT | Gravity.CENTER_VERTICAL);
            b.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { examPicked[examIdx] = optIdx; render(); }
            });
            root.addView(b);
        }
        Button flag = btn(examFlagged[examIdx] ? "🚩 Flagged — tap to unflag"
                : "🚩 Flag for review", false);
        flag.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { examFlagged[examIdx] = !examFlagged[examIdx]; render(); }
        });
        root.addView(flag);
        Button prev = btn("← Previous", false);
        prev.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (examIdx > 0) { examIdx--; render(); scroll.scrollTo(0, 0); }
            }
        });
        Button next = btn("Next →", false);
        next.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (examIdx + 1 < examQs.size()) { examIdx++; render(); scroll.scrollTo(0, 0); }
            }
        });
        addRowBtns(root, prev, next);
        Button jump = btn("Jump to next unanswered / flagged", false);
        jump.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                for (int step = 1; step <= examQs.size(); step++) {
                    int i = (examIdx + step) % examQs.size();
                    if (examPicked[i] < 0 || examFlagged[i]) {
                        examIdx = i; render(); scroll.scrollTo(0, 0); return;
                    }
                }
            }
        });
        root.addView(jump);
        Button submit = btn("Submit exam (" + answered + "/" + examQs.size() + " answered)", true);
        submit.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { finishExam(); }
        });
        root.addView(submit);
    }

    private void finishExam() {
        stopExamTicker();
        int correct = 0;
        for (int i = 0; i < examQs.size(); i++) {
            boolean ok = examPicked[i] == examQs.get(i).answer;
            if (ok) correct++;
            recordAnswer(examQs.get(i).domain, ok);
        }
        examScorePct = Math.round(100f * correct / examQs.size());
        if (examScorePct > prefs.getInt("bestExam", -1))
            prefs.edit().putInt("bestExam", examScorePct).apply();
        mode = 4;
        render(); scroll.scrollTo(0, 0);
    }

    private void renderExamResult() {
        int correct = 0;
        int[] dAns = new int[9], dCor = new int[9];
        List<QuestionBank.Q> missed = new ArrayList<>();
        for (int i = 0; i < examQs.size(); i++) {
            QuestionBank.Q q = examQs.get(i);
            dAns[q.domain]++;
            if (examPicked[i] == q.answer) { correct++; dCor[q.domain]++; }
            else missed.add(q);
        }
        header("Exam results", "90 questions, timed simulation");
        LinearLayout c = card();
        c.setGravity(Gravity.CENTER);
        TextView score = tv(examScorePct + "%", 44,
                examScorePct >= 78 ? GREEN : examScorePct >= 75 ? ACCENT : RED, true);
        score.setGravity(Gravity.CENTER);
        c.addView(score);
        TextView d = tv(correct + " of " + examQs.size() + " correct\n"
                + (examScorePct >= 78 ? "Above both approximate pass marks (Core 1 ≈75%, Core 2 ≈78%). 🎉"
                : examScorePct >= 75 ? "Around the Core 1 pass mark (≈75%); Core 2 needs ≈78%."
                : "Below the approximate pass marks (Core 1 ≈75%, Core 2 ≈78%) — the domain breakdown shows where to drill."),
                14, MUTED, false);
        d.setGravity(Gravity.CENTER);
        c.addView(d);
        c.addView(bar(examScorePct, examScorePct >= 75 ? GREEN : RED));
        root.addView(c);
        root.addView(section("Per-domain breakdown"));
        for (int dom = 0; dom < 9; dom++) {
            if (dAns[dom] == 0) continue;
            int pct = Math.round(100f * dCor[dom] / dAns[dom]);
            LinearLayout dc = card();
            LinearLayout r = row();
            r.addView(tv(QuestionBank.DOMAINS[dom], 14, TEXT, true),
                    new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
            r.addView(tv(pct + "% · " + dCor[dom] + "/" + dAns[dom], 12, MUTED, false));
            dc.addView(r);
            dc.addView(bar(pct, pct >= 75 ? GREEN : pct >= 50 ? ACCENT : RED));
            root.addView(dc);
        }
        if (!missed.isEmpty()) {
            root.addView(section("Review missed (" + missed.size() + ")"));
            for (QuestionBank.Q q : missed) root.addView(reviewCard(q));
        }
        Button again = btn("Take another exam", true);
        again.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startExam(); }
        });
        root.addView(again);
        Button home = btn("Back to Study", false);
        home.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { mode = 0; tab = 0; render(); }
        });
        root.addView(home);
    }

    // ---------- Stats ----------
    private boolean resetArmed = false;
    private void renderStats() {
        header("Stats", "Your progress, saved on this phone.");
        int total = prefs.getInt("totalAns", 0);
        int correct = prefs.getInt("totalCorrect", 0);
        int acc = total == 0 ? 0 : Math.round(100f * correct / total);
        LinearLayout c = card();
        c.addView(statLine("Questions answered", String.valueOf(total)));
        c.addView(statLine("Overall accuracy", total == 0 ? "—" : acc + "%"));
        c.addView(statLine("Core 1 accuracy", corePct(1) + "%"));
        c.addView(statLine("Core 2 accuracy", corePct(2) + "%"));
        int best = prefs.getInt("bestExam", -1);
        c.addView(statLine("Best exam score", best < 0 ? "no exam yet" : best + "%"));
        c.addView(statLine("Study streak", prefs.getInt("streak", 0) + " day(s) 🔥"));
        c.addView(statLine("Terms known", knownTerms().size() + " / " + QuestionBank.TERMS.length));
        c.addView(statLine("Question bank", QuestionBank.QUESTIONS.length + " questions"));
        root.addView(c);
        root.addView(section("Accuracy by domain"));
        for (int d = 0; d < 9; d++) root.addView(domainRow(d));
        Button reset = btn(resetArmed ? "Tap again to erase all progress" : "Reset progress", false);
        reset.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (!resetArmed) { resetArmed = true; render(); return; }
                prefs.edit().clear().apply();
                resetArmed = false;
                render();
            }
        });
        root.addView(reset);
    }
    private LinearLayout statLine(String label, String value) {
        LinearLayout r = row();
        r.setPadding(0, dp(5), 0, dp(5));
        r.addView(tv(label, 14, MUTED, false),
                new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        r.addView(tv(value, 15, TEXT, true));
        return r;
    }
}
