# A+ Trainer — study app for CompTIA A+

Practice tests for the **CompTIA A+** exam (Core 1 220-1101 + Core 2 220-1102) that work on the train: fully offline, no account, no subscription.

Built because the study book is heavy and hard to read on a commute. If you know computers hands-on but trip on terminology, this is aimed at you — every explanation teaches the vocab.

## Features
- **Study** — 10-question drills (mixed or per-domain) with instant correct/incorrect highlighting and a terminology-teaching explanation after each answer; score screen with review of misses
- **Terms** — 88 terminology flashcards with acronym expansions; tap to flip, shuffle, "Know it" / "Still learning" persisted
- **Exam** — timed simulation: 90 questions, 90-minute countdown, no instant feedback, flag-for-review, per-domain breakdown, approximate pass marks (Core 1 675/900 ≈ 75%, Core 2 700/900 ≈ 78%)
- **Stats** — total answered, overall + per-domain accuracy, best exam score, study streak, terms known
- Dark/light themes auto-switching with system; zero permissions, no network

## Question bank
**126 original practice questions** written for this app — not copied from any book, course, or exam dump — aligned to the official A+ objective domains (14 per domain across all 9). Covers ports, RAM/storage/RAID, printers, cables/connectors, Wi-Fi standards, cloud models, malware, Windows tools, Linux/macOS basics, security, troubleshooting methodology, safety/ESD, and more.

Known limitation: the exam draws 90 unique questions from a 126-question bank, so repeat exams overlap. Growing the bank (250+) is the main next step, along with Network+ / Security+ versions on the same engine.

## Build
`./build.sh` — manual aapt2 + javac + d8 + zipalign + apksigner, no Gradle. Needs JDK 17 and Android platform/build-tools 34; point `TOOLS` in `build.sh` at your SDK. Pure Java, zero dependencies, minSdk 29 / targetSdk 34.

## Monetization (planned)
No subscription — study apps shouldn't rent you your own flashcards. Free with light ads, one-time Pro unlock, if/when it ships to the Play Store.

*Unofficial study aid. Not affiliated with or endorsed by CompTIA. CompTIA and A+ are trademarks of CompTIA, Inc.*
