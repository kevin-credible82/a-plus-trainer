package com.kevin.aplustrainer;

import java.util.ArrayList;
import java.util.List;

/**
 * Original practice questions written for this app, aligned to the
 * CompTIA A+ Core 1 (220-1101) and Core 2 (220-1102) objective domains.
 * Not copied from any book or website.
 *
 * In q(...) the FIRST option is always the correct answer; the app
 * shuffles option order at runtime so position gives nothing away.
 */
public class QuestionBank {

    public static class Q {
        public final int domain;
        public final String question;
        public final String[] options;
        public final int answer; // index into options (0 before shuffling)
        public final String explanation;
        Q(int domain, String question, String[] options, String explanation) {
            this.domain = domain;
            this.question = question;
            this.options = options;
            this.answer = 0;
            this.explanation = explanation;
        }
    }

    public static final String[] DOMAINS = {
        "Mobile Devices",                       // 0 Core 1
        "Networking",                           // 1 Core 1
        "Hardware",                             // 2 Core 1
        "Virtualization & Cloud",               // 3 Core 1
        "Hardware & Network Troubleshooting",   // 4 Core 1
        "Operating Systems",                    // 5 Core 2
        "Security",                             // 6 Core 2
        "Software Troubleshooting",             // 7 Core 2
        "Operational Procedures"                // 8 Core 2
    };

    private static final List<Q> LIST = new ArrayList<>();
    private static void q(int d, String question, String correct,
                          String w1, String w2, String w3, String explanation) {
        LIST.add(new Q(d, question, new String[]{correct, w1, w2, w3}, explanation));
    }

    static {
        // ================= 0: MOBILE DEVICES =================
        q(0, "A user wants their phone to pay at a store terminal by tapping it. Which technology makes tap-to-pay work?",
            "NFC (Near Field Communication)", "Bluetooth LE", "Infrared (IR)", "GPS",
            "NFC is a very short-range radio used for tap-to-pay and tap-to-pair. Bluetooth reaches much farther; IR needs line of sight.");
        q(0, "Which display technology lights each pixel individually, giving true blacks and no backlight?",
            "OLED", "TN LCD", "IPS LCD", "CCFL",
            "OLED pixels emit their own light and can switch fully off. LCD panels (TN, IPS) need a backlight shining through them.");
        q(0, "A laptop user complains the screen is dim even at max brightness and barely readable. The image is there if you shine a flashlight on it. What failed?",
            "The backlight (or its inverter)", "The digitizer", "The GPU", "The Wi-Fi antenna",
            "A flashlight revealing a faint image means the LCD is drawing but the backlight is dead. The digitizer handles touch, not brightness.");
        q(0, "What does the digitizer on a touchscreen do?",
            "Converts touch into input signals", "Produces the image on screen", "Boosts cellular signal", "Charges the battery",
            "The digitizer is the touch-sensing layer. The display panel under it produces the image — they are separate parts.");
        q(0, "Which connector is used for Thunderbolt 3 and USB4 on modern laptops?",
            "USB-C", "Micro-USB", "Mini DisplayPort", "Lightning",
            "Thunderbolt 3/4 and USB4 both use the USB-C connector shape. Lightning is Apple's older phone connector.");
        q(0, "A user needs to connect a laptop to a wired network but it has no Ethernet port. Best solution?",
            "USB-to-Ethernet adapter (dongle)", "HDMI cable", "VGA adapter", "Serial cable",
            "A dongle adds a missing port via USB. HDMI/VGA carry video, not network traffic.");
        q(0, "What is tethering?",
            "Sharing a phone's cellular data connection with another device", "Locking a laptop to a desk with a cable", "Backing up a phone to the cloud", "Pairing two Bluetooth headsets",
            "Tethering turns the phone into a modem/hotspot for a laptop or tablet, usually over Wi-Fi, USB, or Bluetooth.");
        q(0, "Which type of laptop memory module is smaller and used in most laptops?",
            "SO-DIMM", "DIMM", "SIMM", "RIMM",
            "SO-DIMM (Small Outline DIMM) is the laptop-sized version of desktop DIMM memory.");
        q(0, "A smartphone battery is swelling and pushing the screen up. What should you do first?",
            "Stop using/charging it and replace the battery safely", "Puncture it to release gas", "Put it in the freezer", "Keep using it until it dies",
            "A swollen lithium battery is a fire risk. Never puncture it — power down, stop charging, and dispose of it properly.");
        q(0, "Which wireless standard is used for short-range peripherals like keyboards and mice, pairing devices together?",
            "Bluetooth", "NFC", "Zigbee only for lights", "LTE",
            "Bluetooth pairs peripherals over short range. NFC is tap-distance; LTE is cellular data.");
        q(0, "What is the purpose of a docking station?",
            "Connect a laptop to monitors, network, and peripherals through one connection", "Charge only the battery faster", "Cool the laptop with fans", "Back up the hard drive automatically",
            "A dock/port replicator gives a laptop desktop-style connections — displays, Ethernet, USB — through a single cable.");
        q(0, "A user traveling abroad wants to use a local carrier's SIM in their phone. The phone must be:",
            "Unlocked", "Rooted", "Jailbroken", "In airplane mode",
            "An unlocked phone accepts any carrier's SIM. Rooting/jailbreaking remove software restrictions, not carrier locks.");
        q(0, "Which sensor lets a phone know its orientation so the screen rotates?",
            "Accelerometer / gyroscope", "Proximity sensor", "Ambient light sensor", "Barometer",
            "The accelerometer and gyroscope detect tilt and rotation. The proximity sensor blanks the screen during calls.");
        q(0, "MDM software on company phones is used to:",
            "Manage, secure, and enforce policies on mobile devices", "Speed up the processor", "Replace the operating system", "Boost cell signal",
            "MDM = Mobile Device Management. IT uses it to push apps, enforce passcodes, and wipe lost devices remotely.");

        // ================= 1: NETWORKING =================
        q(1, "Which port does HTTPS use by default?",
            "443", "80", "8080", "22",
            "HTTPS = 443, HTTP = 80. 8080 is a common alternate HTTP/proxy port; 22 is SSH.");
        q(1, "A user can browse by IP address but not by website name. Which service is failing?",
            "DNS", "DHCP", "FTP", "SMTP",
            "DNS (Domain Name System) translates names like example.com into IP addresses. DHCP hands out IP addresses to devices.");
        q(1, "Which port is used by SSH for secure remote terminal access?",
            "22", "23", "3389", "21",
            "SSH = 22. Telnet (insecure) = 23, RDP = 3389, FTP = 21.");
        q(1, "What does DHCP do on a network?",
            "Automatically assigns IP addresses and settings to devices", "Translates domain names to IPs", "Encrypts web traffic", "Filters spam email",
            "DHCP (Dynamic Host Configuration Protocol) leases IPs, gateway, and DNS settings so you do not configure them by hand. It uses ports 67/68.");
        q(1, "Which cable type is rated for 10 Gbps Ethernet up to 55 meters and is common in offices?",
            "Cat 6", "Cat 3", "Coaxial RG-6", "Cat 5 (original)",
            "Cat 6 supports 10GBASE-T to 55 m (Cat 6a to 100 m). Cat 5e/6 are the office standards; Cat 3 is old phone-grade.");
        q(1, "What is the maximum segment length for a single twisted-pair Ethernet run?",
            "100 meters", "50 meters", "185 meters", "500 meters",
            "Twisted-pair Ethernet (Cat 5e/6/6a) maxes at 100 m per run. Beyond that, use fiber or add a switch.");
        q(1, "Which Wi-Fi standard introduced the 6 GHz band?",
            "Wi-Fi 6E (802.11ax)", "Wi-Fi 5 (802.11ac)", "Wi-Fi 4 (802.11n)", "802.11g",
            "Wi-Fi 6E extended 802.11ax into 6 GHz. Wi-Fi 5 is 5 GHz only; Wi-Fi 4 added 5 GHz alongside 2.4 GHz.");
        q(1, "An IP address of 169.254.x.x on a Windows PC means:",
            "It could not reach a DHCP server and self-assigned an APIPA address", "It has a valid public IP", "It is using IPv6", "The gateway is down but DHCP worked",
            "169.254.x.x is APIPA — Windows made up an address because DHCP failed. Check cable, switch, and DHCP server.");
        q(1, "Which device connects different networks together and forwards traffic between them?",
            "Router", "Switch", "Hub", "Patch panel",
            "Routers move traffic between networks (like LAN to internet). Switches move traffic within one network by MAC address.");
        q(1, "Which port does RDP (Remote Desktop) use?",
            "3389", "5900", "22", "443",
            "RDP = 3389. VNC commonly uses 5900; SSH is 22.");
        q(1, "What does a subnet mask / CIDR notation like /24 tell you?",
            "How many bits of the IP address identify the network", "The internet speed", "The number of routers", "The Wi-Fi channel",
            "/24 means 24 network bits (255.255.255.0), leaving 8 bits = 254 usable host addresses.");
        q(1, "Which protocol sends email from a client to a mail server?",
            "SMTP (port 25/587)", "POP3 (port 110)", "IMAP (port 143)", "SNMP (port 161)",
            "SMTP sends mail. POP3 and IMAP retrieve it; SNMP monitors network devices.");
        q(1, "A small office wants a separate Wi-Fi network for guests that cannot reach office PCs. What feature provides this?",
            "Guest network / SSID isolation", "Port forwarding", "MAC filtering", "WPS",
            "A guest SSID with client isolation keeps visitors on the internet only, walled off from the internal LAN.");
        q(1, "Which connector terminates twisted-pair Ethernet cable?",
            "RJ45", "RJ11", "BNC", "LC",
            "RJ45 is the 8-pin Ethernet plug. RJ11 is the smaller phone plug; LC is fiber.");

        // ================= 2: HARDWARE =================
        q(2, "Which storage interface gives an NVMe SSD its speed advantage?",
            "PCIe lanes", "SATA III", "USB 2.0", "IDE/PATA",
            "NVMe drives talk over PCIe directly. SATA caps around 600 MB/s; NVMe over PCIe is several times faster.");
        q(2, "A user needs a RAID setup that mirrors data on two drives for redundancy with no speed gain in capacity. Which level?",
            "RAID 1", "RAID 0", "RAID 5", "JBOD",
            "RAID 1 = mirroring: two drives, usable space of one. RAID 0 stripes for speed with zero redundancy.");
        q(2, "Which RAID level uses striping with parity and needs at least 3 drives?",
            "RAID 5", "RAID 1", "RAID 0", "RAID 10 with 2 drives",
            "RAID 5 stripes data + parity across 3+ drives and survives one drive failure.");
        q(2, "What does ECC RAM do that regular RAM does not?",
            "Detects and corrects single-bit memory errors", "Runs at double speed", "Uses no power", "Stores data permanently",
            "ECC (Error-Correcting Code) memory fixes bit flips — common in servers and workstations.");
        q(2, "A PC beeps repeatedly at POST and shows nothing after a RAM upgrade. Most likely cause?",
            "RAM not seated properly or incompatible", "Dead CMOS battery", "Full hard drive", "Bad monitor cable",
            "POST beep codes after a memory change point at unseated or wrong RAM. Reseat it until the clips click.");
        q(2, "Which form factor motherboard is the smallest of these?",
            "Mini-ITX", "ATX", "Micro-ATX", "E-ATX",
            "Mini-ITX (6.7 x 6.7 in) is smallest; E-ATX is the largest. Micro-ATX sits between Mini-ITX and ATX.");
        q(2, "What is the main job of thermal paste between CPU and heatsink?",
            "Fill microscopic gaps to improve heat transfer", "Glue the heatsink permanently", "Insulate the CPU electrically", "Prevent dust buildup",
            "Paste fills tiny air gaps between the CPU heat spreader and cooler so heat moves efficiently.");
        q(2, "A laser printer produces faded prints with vertical white streaks. Most likely cause?",
            "Low toner or a dirty/damaged drum", "Clogged ink nozzles", "Wrong paper type", "Fuser too hot",
            "Fading + streaks on laser = toner low or drum issue. Clogged nozzles are an inkjet problem.");
        q(2, "Which printer type uses a heated printhead to melt wax/resin from a ribbon onto labels?",
            "Thermal transfer", "Inkjet", "Laser", "Dot matrix",
            "Thermal transfer printers are label workhorses. Direct thermal uses heat-sensitive paper with no ribbon.");
        q(2, "What does a PSU rating of 80 PLUS Gold indicate?",
            "High electrical efficiency at converting AC to DC", "It outputs 80 watts", "It has gold connectors", "It is rated for 80 devices",
            "80 PLUS tiers (Bronze, Silver, Gold, Platinum) rate power-supply efficiency — higher tier, less wasted heat.");
        q(2, "Which cable carries both digital video and audio and is common on TVs and monitors?",
            "HDMI", "VGA", "DVI-D (single link)", "Component",
            "HDMI carries video + audio digitally. VGA is analog video only.");
        q(2, "A user wants to add a second monitor but the PC only has one video output. What could help?",
            "USB-to-HDMI display adapter or a graphics card", "A network switch", "More RAM", "A larger power supply only",
            "A USB display adapter or GPU adds outputs. RAM and PSU alone do not create a video port.");
        q(2, "What is the difference between DDR4 and DDR5 desktop RAM?",
            "They are not interchangeable — different notch, voltage, and speeds", "DDR5 fits DDR4 slots at lower speed", "Only the color differs", "DDR4 is for laptops only",
            "Each DDR generation has a different notch position; DDR5 will not physically fit a DDR4 slot.");
        q(2, "Which component stores the BIOS/UEFI firmware?",
            "A flash ROM chip on the motherboard", "The hard drive", "RAM", "The CPU cache",
            "Firmware lives on a non-volatile flash chip on the motherboard so the PC can boot before any drive loads.");

        // ================= 3: VIRTUALIZATION & CLOUD =================
        q(3, "What is a hypervisor?",
            "Software that creates and runs virtual machines", "A faster CPU mode", "A cloud storage service", "An antivirus engine",
            "The hypervisor (VMware, Hyper-V, VirtualBox) carves one physical machine into multiple virtual ones.");
        q(3, "Which cloud model gives you a complete ready-to-use application over the internet, like webmail?",
            "SaaS (Software as a Service)", "IaaS", "PaaS", "DaaS only",
            "SaaS = finished software you just log into. IaaS rents raw servers/storage; PaaS rents a platform to build on.");
        q(3, "A company rents virtual servers and storage but manages the OS themselves. Which model is that?",
            "IaaS (Infrastructure as a Service)", "SaaS", "PaaS", "On-premises",
            "IaaS provides the infrastructure; you install and maintain the operating system and apps.");
        q(3, "What does elasticity mean in cloud computing?",
            "Resources scale up or down automatically with demand", "Servers are physically flexible", "Data is stored in multiple countries", "The bill is always fixed",
            "Elasticity = auto-scaling with load, so you pay for what you use during spikes and quiet times.");
        q(3, "A developer wants to test an app on Windows and Linux without buying two PCs. Best tool?",
            "Virtual machines on one host", "Dual monitors", "RAID array", "A KVM switch",
            "VMs let several operating systems run at once on one computer — perfect for testing.");
        q(3, "What is a snapshot in virtualization?",
            "A saved point-in-time state of a VM you can revert to", "A screenshot of the desktop", "A backup of the whole datacenter", "A photo of the server rack",
            "Snapshots capture VM state before risky changes so you can roll back. They are not a substitute for backups.");
        q(3, "Which CPU feature must be enabled in BIOS/UEFI for most hypervisors to run 64-bit guests well?",
            "Hardware virtualization (VT-x / AMD-V)", "Hyper-Threading", "Turbo Boost", "Secure Boot",
            "Intel VT-x or AMD-V gives the hypervisor hardware help. It is often disabled by default.");
        q(3, "Private cloud vs public cloud: a private cloud is",
            "Dedicated to one organization", "Free for everyone", "Only for home users", "Stored on a USB drive",
            "Private cloud infrastructure serves a single organization; public cloud is shared among many customers.");
        q(3, "What does VDI stand for and provide?",
            "Virtual Desktop Infrastructure — desktops hosted on servers, accessed remotely", "Video Display Interface", "Virtual Disk Imaging", "Very Dense Internet",
            "VDI hosts user desktops centrally; thin clients just display them. DaaS is the cloud version.");
        q(3, "Metered utilization in cloud billing means:",
            "You pay based on resources actually consumed", "A flat monthly fee always", "Payment by cash only", "Unlimited use for one price",
            "Metering = pay-as-you-go measurement of compute, storage, and bandwidth used.");
        q(3, "A VM needs more RAM. What is true about changing it?",
            "It is usually adjusted in the hypervisor settings, often requiring the VM to be off", "You must open the physical server", "RAM can never change", "It requires a new license per GB always",
            "Virtual hardware is a setting, not a screwdriver job — but many hypervisors want the VM powered down first.");
        q(3, "Which is a key security benefit of running a suspicious file inside a VM?",
            "Isolation — it cannot easily affect the host system", "It runs faster", "It uses less electricity", "It deletes itself automatically",
            "Sandboxing in a VM isolates malware from the host, and you can revert the snapshot afterward.");
        q(3, "Hybrid cloud means:",
            "A mix of private/on-premises and public cloud working together", "Two public clouds only", "Cloud plus fax machines", "A cloud with no internet",
            "Hybrid = some workloads local/private, some public, connected as one environment.");
        q(3, "What resource do VMs on the same host compete for most directly?",
            "The host's CPU, RAM, storage, and network", "Monitor brightness", "Keyboard layout", "Desk space",
            "Every VM shares the host's physical resources — overcommit too much and all of them crawl.");

        // ================= 4: HARDWARE & NETWORK TROUBLESHOOTING =================
        q(4, "A PC will not power on at all — no fans, no lights. What do you check first?",
            "Power: outlet, cable, PSU switch, and front-panel connector", "Reinstall Windows", "Replace the hard drive", "Update drivers",
            "No signs of life = power path first. Software fixes cannot help a machine that gets no electricity.");
        q(4, "A computer randomly shuts down under heavy load but idles fine. Most likely cause?",
            "Overheating or a failing PSU", "Too many desktop icons", "Expired antivirus", "Fragmented drive",
            "Shutdowns under load point to heat (dust, dead fan, dried paste) or a PSU that cannot deliver enough wattage.");
        q(4, "Users report the whole office lost internet, but the local file server still works. Where is the problem most likely?",
            "Router, modem, or ISP connection", "Each user's monitor", "The file server's RAM", "Printer toner",
            "LAN works but WAN does not = the edge device or ISP. Do not troubleshoot 30 PCs for one upstream failure.");
        q(4, "A laptop connects to Wi-Fi but shows 'No internet' while phones on the same Wi-Fi work. First steps?",
            "Forget/rejoin the network and check IP settings on the laptop", "Replace the router", "Reinstall the OS", "Buy a new laptop",
            "Others work, so the network is fine — the fault is this device: bad IP config, driver, or saved profile.");
        q(4, "Which command shows a Windows PC's IP address, gateway, and DNS servers?",
            "ipconfig /all", "ping /all", "netstat -a", "tracert /all",
            "ipconfig /all lists full adapter config. ping tests reachability; tracert shows the path hops.");
        q(4, "A hard drive makes clicking noises and files are disappearing. What should you do?",
            "Back up what you can immediately and replace the drive", "Defragment it", "Run disk cleanup", "Format it",
            "Clicking = mechanical failure (the 'click of death'). Rescue data first; defrag/format stress a dying drive.");
        q(4, "A monitor shows 'No Signal' but the PC fans spin. First check?",
            "Video cable seated and monitor on the correct input", "Replace the CPU", "Reinstall Windows", "Add more RAM",
            "No Signal with a running PC is usually cable, input selection, or the display output being used.");
        q(4, "Print jobs sit in the queue and never print, for one user only. Best first step?",
            "Restart the Print Spooler service / clear the queue on that PC", "Replace the printer", "Rewire the office", "Order toner",
            "One user affected = local spooler/queue jam. Restarting the spooler clears stuck jobs.");
        q(4, "A user reports a burning smell from the PC. Correct response?",
            "Power it off and unplug it immediately, then inspect", "Keep working and monitor it", "Spray compressed air while running", "Turn up the fans",
            "Burning smell = electrical fault risk. Kill power first, investigate second.");
        q(4, "Which tool tests whether a network cable's wires are connected correctly end to end?",
            "Cable tester", "Multimeter only", "Loopback plug for the monitor", "Tone generator alone",
            "A cable tester verifies pinout and continuity. A tone generator/probe traces which cable is which.");
        q(4, "A PC's clock resets to an old date every time it is unplugged. Cause?",
            "Dead CMOS battery", "Bad hard drive", "Wrong time zone", "Expired Windows license",
            "The CR2032 CMOS battery keeps BIOS settings and clock alive when unplugged. Replace it.");
        q(4, "Slow performance only when many browser tabs and apps are open, disk is SSD. Likely bottleneck?",
            "Not enough RAM — system is swapping", "Monitor refresh rate", "Keyboard polling", "Case airflow color",
            "Multitasking slowdowns with an SSD usually mean RAM pressure and paging to disk.");
        q(4, "A user can print but prints come out with garbled characters. Most likely?",
            "Wrong/corrupt printer driver", "Low toner", "Paper jam sensor", "Network cable too long",
            "Garbage output = the printer is interpreting data with the wrong driver/language. Reinstall the correct driver.");
        q(4, "After moving a PC, it powers on but there is no display and a long beep repeats. You reseat which part first?",
            "RAM (and check the GPU if separate)", "The hard drive", "The optical drive", "Case fans",
            "Moves loosen RAM and cards. POST beeps with no video classically mean memory or video not seated.");

        // ================= 5: OPERATING SYSTEMS =================
        q(5, "Which Windows tool lets you disable startup programs and boot into Safe Mode options?",
            "msconfig (System Configuration)", "regedit", "dxdiag", "charmap",
            "msconfig controls startup/boot options. regedit edits the registry; dxdiag reports DirectX info.");
        q(5, "Where do you look to see Windows error logs for crashes and failed services?",
            "Event Viewer", "Disk Management", "Device Manager", "Control Panel > Fonts",
            "Event Viewer logs System/Application/Security events — first stop for 'why did it crash' clues.");
        q(5, "Which tool partitions, formats, and assigns drive letters in Windows?",
            "Disk Management", "Task Manager", "Services", "Group Policy Editor",
            "Disk Management handles volumes and partitions. Task Manager shows processes and performance.");
        q(5, "A user needs to end a frozen application. Which tool?",
            "Task Manager", "Event Viewer", "Disk Cleanup", "System Restore",
            "Task Manager (Ctrl+Shift+Esc) ends tasks and shows CPU/RAM hogs.");
        q(5, "What is the difference between a 32-bit and 64-bit Windows installation?",
            "64-bit can address far more than 4 GB of RAM", "32-bit is always faster", "64-bit cannot run any older apps", "There is no difference",
            "32-bit Windows caps around 4 GB RAM. 64-bit removes that ceiling and is the modern standard.");
        q(5, "Which Linux command lists files in the current directory with details?",
            "ls -l", "dir /w", "list files", "show -a",
            "ls lists; -l adds long format. dir is the Windows equivalent.");
        q(5, "In Linux, which command changes file permissions?",
            "chmod", "chown", "passwd", "grep",
            "chmod changes permissions (rwx). chown changes owner; grep searches text.");
        q(5, "Which macOS feature backs up the whole system to an external drive automatically?",
            "Time Machine", "Finder", "Spotlight", "Keychain",
            "Time Machine is macOS built-in backup. Spotlight is search; Keychain stores passwords.");
        q(5, "A Windows update broke a driver. Where can you roll back to the previous driver?",
            "Device Manager > device > Driver tab > Roll Back Driver", "Recycle Bin", "Disk Management", "Windows Update > Pause",
            "Device Manager keeps the previous driver for rollback when an update makes things worse.");
        q(5, "What does Safe Mode do?",
            "Boots Windows with minimal drivers and services for troubleshooting", "Encrypts the drive", "Runs Windows faster", "Disables the internet permanently",
            "Safe Mode loads only essentials so you can remove bad drivers/software that break normal boot.");
        q(5, "Which file system is required for the Windows system drive and supports permissions and encryption?",
            "NTFS", "FAT32", "exFAT", "ext4",
            "NTFS supports ACL permissions, EFS encryption, and large files. FAT32 caps files at 4 GB; ext4 is Linux.");
        q(5, "What is the Windows registry?",
            "A central database of OS and application settings", "A list of installed printers only", "The boot menu", "A backup folder",
            "The registry stores configuration for Windows and apps. Edit it carefully with regedit — back up first.");
        q(5, "Which command repairs corrupted Windows system files?",
            "sfc /scannow", "chkdsk /f only", "format c:", "ipconfig /release",
            "System File Checker (sfc /scannow) scans and repairs protected OS files. chkdsk checks the disk itself.");
        q(5, "A user wants their files available offline and synced across PCs with a Microsoft account. Which built-in service?",
            "OneDrive", "Windows Defender", "BitLocker", "Remote Desktop",
            "OneDrive syncs files to Microsoft's cloud. BitLocker encrypts drives; Defender is antivirus.");

        // ================= 6: SECURITY =================
        q(6, "MFA (multi-factor authentication) means proving identity with:",
            "Two or more different factor types (know / have / are)", "Two passwords", "A longer password only", "A username and email",
            "Factors: something you know (password), have (phone/token), are (fingerprint). Two passwords are still one factor type.");
        q(6, "An email pretending to be the bank asks you to click and 'verify' your password. This is:",
            "Phishing", "Whaling only if it targets executives", "A legitimate security check", "Spam filtering",
            "Phishing tricks users into handing over credentials. Banks do not ask for passwords by email link.");
        q(6, "Malware that encrypts your files and demands payment to unlock them is:",
            "Ransomware", "Spyware", "A worm", "Adware",
            "Ransomware holds data hostage. Offline backups are the best defense — never rely on paying.");
        q(6, "What does BitLocker do?",
            "Encrypts the entire Windows drive", "Blocks pop-up ads", "Backs up files to the cloud", "Manages passwords",
            "BitLocker is full-disk encryption — a stolen laptop's drive stays unreadable without the key.");
        q(6, "A stranger follows an employee through a secure door without badging in. This is:",
            "Tailgating", "Shoulder surfing", "Dumpster diving", "Vishing",
            "Tailgating/piggybacking exploits politeness. Shoulder surfing is watching someone type a PIN/password.");
        q(6, "Which password practice is strongest?",
            "A long unique passphrase per account, stored in a password manager", "Same complex password everywhere", "Password123 with a symbol", "Your birthday backwards",
            "Length + uniqueness + a manager beats short 'complex' passwords reused everywhere.");
        q(6, "What is the principle of least privilege?",
            "Users get only the access they need for their job", "Admins get no access", "Everyone is an administrator", "Passwords expire daily",
            "Least privilege limits damage from mistakes and compromised accounts.");
        q(6, "A virus that spreads by itself across the network without user action is a:",
            "Worm", "Trojan", "Rootkit", "Keylogger",
            "Worms self-propagate. Trojans need the user to run them; rootkits hide deep in the system.");
        q(6, "Which Wi-Fi security is current best practice for a home/small office?",
            "WPA3 (or WPA2-AES if WPA3 unavailable)", "WEP", "Open network with MAC filtering", "WPA with TKIP",
            "WEP is broken in minutes. WPA3 is strongest; WPA2-AES is acceptable. MAC filtering is not real security.");
        q(6, "What should you do with a found USB drive in the parking lot?",
            "Do not plug it in — hand it to IT/security", "Plug it in to see whose it is", "Format it and keep it", "Plug it into a coworker's PC",
            "Dropped USB drives are a classic social-engineering attack. Curiosity is the payload delivery method.");
        q(6, "Social engineering is:",
            "Manipulating people into giving access or information", "Building social media apps", "A type of firewall", "Encrypting social posts",
            "Attackers target humans, not just systems — pretexting, phishing, and tailgating are all social engineering.");
        q(6, "Which account type should daily work be done from, and why?",
            "Standard user — malware then lacks admin rights", "Administrator — it is faster", "Guest — no password needed", "Root — full control",
            "Running as standard user limits what malware or mistakes can change system-wide.");
        q(6, "What does a VPN do?",
            "Creates an encrypted tunnel for traffic over untrusted networks", "Makes the internet faster always", "Blocks all viruses", "Hides your monitor from view",
            "A VPN encrypts traffic between you and the VPN endpoint — key on public Wi-Fi and for remote work.");
        q(6, "Before disposing of an old company hard drive, you should:",
            "Securely wipe or physically destroy it per policy", "Just delete the files", "Format it quickly once", "Throw it in the trash",
            "Deleted/formatted data is recoverable. Drives need certified wiping or destruction, documented.");

        // ================= 7: SOFTWARE TROUBLESHOOTING =================
        q(7, "A PC shows a Blue Screen (BSOD) repeatedly after installing new RAM. Best next step?",
            "Test memory (Windows Memory Diagnostic) and reseat/remove the new RAM", "Reinstall all apps", "Replace the monitor", "Disable the firewall",
            "New hardware + BSODs = suspect that hardware. Memory errors commonly cause blue screens.");
        q(7, "An application crashes on launch for one user but works for others on the same PC. Likely cause?",
            "Corrupt user profile or app settings for that user", "Bad motherboard", "Dead PSU", "Network outage",
            "Works for others = the app and PC are fine. The difference is that user's profile/settings.");
        q(7, "Windows is very slow to boot and many unknown programs launch at startup. What do you check?",
            "Startup apps in Task Manager / msconfig, and scan for malware", "Monitor brightness", "Keyboard layout", "Printer queue",
            "Startup bloat and malware are top boot-slowness causes. Disable junk, scan the system.");
        q(7, "A browser keeps redirecting searches and showing pop-ups. This suggests:",
            "Browser hijacker / adware — scan and remove extensions", "The ISP is broken", "DNS server needs replacing", "Monitor failure",
            "Redirects + pop-ups = adware/hijacker. Remove shady extensions and run anti-malware scans.");
        q(7, "What is the first step of the CompTIA troubleshooting methodology?",
            "Identify the problem", "Establish a theory", "Test the theory", "Document findings",
            "Order: identify problem, theory of probable cause, test theory, plan/implement, verify, document.");
        q(7, "After fixing an issue, the methodology says you should:",
            "Verify full system functionality and implement preventive measures", "Immediately leave", "Reinstall the OS", "Delete the ticket",
            "Verify the fix and check nothing else broke, then document — the last methodology steps.");
        q(7, "A user reports 'the internet is down' but only one website fails to load. What is true?",
            "The internet works; it is likely that site or DNS for that name", "The router is dead", "The ISP is down", "The PC has no IP",
            "Question assumptions: one site failing is not 'the internet down.' Test other sites and ping by IP vs name.");
        q(7, "Which tool shows which process is using the most CPU/RAM right now?",
            "Task Manager (Performance/Processes)", "Event Viewer", "Disk Management", "Device Manager",
            "Task Manager ranks live resource use. Event Viewer is historical logs.");
        q(7, "An update fails repeatedly and Windows keeps retrying. A common fix is to:",
            "Clear the Windows Update cache (SoftwareDistribution) and retry", "Replace the hard drive", "Turn off the monitor", "Change the wallpaper",
            "Corrupt update cache causes repeat failures. Stopping the service and clearing the folder forces a fresh download.");
        q(7, "A mobile app crashes after an OS update. First troubleshooting step?",
            "Update the app (and restart the device)", "Factory reset immediately", "Replace the battery", "Remove the SIM",
            "App/OS version mismatch is common after updates. Update the app before drastic resets.");
        q(7, "Files open with the wrong program after installing new software. Fix?",
            "Change the default app association for that file type", "Rename all files", "Reinstall Windows", "Format the drive",
            "File associations decide what opens what. Set the default app back in Settings.");
        q(7, "A PC reboots in a loop and never reaches the desktop after a driver install. Best recovery?",
            "Boot Safe Mode and roll back/uninstall the driver", "Replace the CPU", "Add RAM", "Change the monitor cable",
            "Safe Mode loads minimal drivers so you can undo the bad one. System Restore is another option.");
        q(7, "What does 'escalate' mean in support?",
            "Hand the issue to a higher tier/specialist when it exceeds your scope", "Raise your voice", "Close the ticket faster", "Reboot the server",
            "Escalation routes problems to people with more access or expertise — with notes on what you tried.");
        q(7, "A user cannot log in and the password was just changed yesterday. Caps Lock is off. Next likely checks?",
            "Account lockout, correct username/domain, and keyboard layout", "Replace the hard drive", "Reinstall Office", "Check printer toner",
            "Login failures: lockout policy, wrong domain, Num Lock/layout, expired password — before assuming corruption.");

        // ================= 8: OPERATIONAL PROCEDURES =================
        q(8, "Before opening a PC to replace parts, you should:",
            "Power off, unplug, and ground yourself with an ESD strap/mat", "Work on carpet in socks", "Keep it running to test live", "Touch the motherboard first to discharge",
            "ESD (electrostatic discharge) can kill components invisibly. Unplug and ground yourself before touching internals.");
        q(8, "What is the purpose of a change management process?",
            "Review, approve, and document changes to reduce risk and surprises", "Slow down all work", "Replace backups", "Avoid documentation",
            "Change management ensures changes are planned, approved, tested, and reversible — with a paper trail.");
        q(8, "A backup strategy with grandfather-father-son refers to:",
            "Rotating daily/weekly/monthly backup sets", "Three generations of staff", "Backing up only on holidays", "A type of RAID",
            "GFS rotation keeps daily (son), weekly (father), and monthly (grandfather) backups for longer history.");
        q(8, "The 3-2-1 backup rule means:",
            "3 copies, on 2 different media, 1 offsite/offline", "3 passwords, 2 users, 1 admin", "Back up 3 times a day", "Keep backups for 321 days",
            "3-2-1 protects against drive failure, theft, fire, and ransomware hitting the only copy.");
        q(8, "When lifting a heavy server, proper safety is to:",
            "Bend at the knees, keep back straight, get help or a lift for heavy gear", "Bend at the waist and twist", "Lift quickly alone", "Drag it by the cables",
            "Lift with legs, not back — and rack gear is a two-person or lift job. Injuries end careers.");
        q(8, "What should a support ticket/document include after resolving an issue?",
            "Problem, cause, fix applied, and verification — so others can learn from it", "Only 'fixed it'", "The user's password", "Nothing, memory is enough",
            "Documentation is the final troubleshooting step. Future you (and the next tech) will thank present you.");
        q(8, "A user is angry and shouting about a down system. Best professional approach?",
            "Stay calm, listen, empathize, and focus on the problem and next steps", "Shout back", "Hang up immediately", "Blame the user",
            "De-escalate: acknowledge impact, avoid jargon and blame, give a clear plan and timeframe.");
        q(8, "What is an SLA?",
            "Service Level Agreement — promised response/resolution times", "A type of network cable", "A software license key", "A backup format",
            "SLAs define how fast support must respond/resolve by priority. Tickets are triaged against them.");
        q(8, "Before making a risky change on a production system, you should have:",
            "A tested backup/rollback plan and approval", "A lucky feeling", "Extra coffee only", "The user's password",
            "No rollback plan = no change. Backups and approval come first, especially in production.");
        q(8, "How should you handle a user's personal files seen during a repair?",
            "Respect privacy — access only what the job requires, do not browse or copy personal data", "Open everything to check", "Copy interesting files", "Share with coworkers",
            "Professional ethics: minimum necessary access, confidentiality, and no snooping.");
        q(8, "What does PPE stand for in a work-safety context?",
            "Personal Protective Equipment", "Power Protection Equipment", "Public Proxy Endpoint", "Printer Paper Enclosure",
            "PPE = gloves, eye protection, ESD gear, etc. — matched to the hazard of the task.");
        q(8, "Old lithium batteries and electronics should be disposed of by:",
            "Recycling through proper e-waste channels", "Regular trash", "Burning", "Burying",
            "E-waste contains hazardous materials and recoverable metals. Use certified recycling, follow local rules.");
        q(8, "A coworker asks you to share your admin password 'just for a minute.' Correct action?",
            "Refuse — credentials are never shared; get them their own access", "Share it, it is faster", "Write it on a sticky note", "Share only the first half",
            "Shared credentials destroy accountability. Each person gets their own account with proper permissions.");
        q(8, "What is the best way to confirm a user's issue is truly resolved?",
            "Have the user test and confirm, then document and close", "Assume silence means fixed", "Close the ticket immediately", "Ask a different user",
            "User confirmation closes the loop. 'Verify full functionality' includes the person who reported it.");
    }

    public static final Q[] QUESTIONS = LIST.toArray(new Q[0]);

    // ================= TERMINOLOGY FLASHCARDS =================
    // { term, plain-English definition }
    public static final String[][] TERMS = {
        {"DHCP", "Dynamic Host Configuration Protocol — automatically hands out IP addresses and network settings to devices."},
        {"DNS", "Domain Name System — translates names like example.com into IP addresses."},
        {"RAID", "Redundant Array of Independent Disks — combining drives for speed, redundancy, or both."},
        {"MFA", "Multi-Factor Authentication — proving identity with 2+ factor types: know, have, are."},
        {"ESD", "Electrostatic Discharge — static spark that can silently damage components. Use a strap/mat."},
        {"BIOS / UEFI", "Firmware on the motherboard that starts the PC and loads the OS. UEFI is the modern replacement for BIOS."},
        {"POST", "Power-On Self-Test — hardware checks the firmware runs at boot; beep codes report failures."},
        {"NVMe", "Non-Volatile Memory Express — fast SSD protocol running over PCIe lanes."},
        {"SATA", "Serial ATA — older drive interface, caps around 600 MB/s (SATA III)."},
        {"SSD vs HDD", "SSD = flash memory, no moving parts, fast. HDD = spinning platters, slower, cheaper per GB."},
        {"RAM", "Random Access Memory — fast temporary workspace; contents vanish when power is off."},
        {"DIMM / SO-DIMM", "Memory module form factors: DIMM for desktops, smaller SO-DIMM for laptops."},
        {"ECC RAM", "Error-Correcting Code memory — detects and fixes single-bit errors; common in servers."},
        {"CPU", "Central Processing Unit — the processor; cores/threads, clock speed, and cache define performance."},
        {"GPU", "Graphics Processing Unit — renders images/video; integrated (in CPU) or discrete card."},
        {"PSU", "Power Supply Unit — converts AC wall power to DC for components. Wattage + 80 PLUS efficiency matter."},
        {"Motherboard", "Main circuit board connecting CPU, RAM, storage, and expansion slots."},
        {"PCIe", "Peripheral Component Interconnect Express — high-speed slot/lane interface for GPUs, NVMe, cards."},
        {"USB-C", "Reversible connector used by USB4 and Thunderbolt 3/4; carries data, video, and power."},
        {"HDMI / DisplayPort", "Digital display connectors carrying video + audio. DisplayPort is common on PCs, HDMI on TVs."},
        {"IP Address", "Numeric address identifying a device on a network (IPv4 like 192.168.1.10, or IPv6)."},
        {"Subnet Mask / CIDR", "Defines which part of an IP is network vs host. /24 = 255.255.255.0 = 254 usable hosts."},
        {"Gateway", "The router address devices send traffic to when leaving the local network."},
        {"MAC Address", "Hardware address burned into a network card; switches forward frames by MAC."},
        {"Switch vs Router", "Switch connects devices within one network (by MAC). Router connects networks (by IP)."},
        {"LAN / WAN", "Local Area Network (building) vs Wide Area Network (between sites / the internet)."},
        {"SSID", "Service Set Identifier — the Wi-Fi network name you see and join."},
        {"WPA3 / WPA2", "Wi-Fi security standards. WPA3 is current; WPA2-AES acceptable; WEP is broken."},
        {"VPN", "Virtual Private Network — encrypted tunnel over untrusted networks for privacy/remote access."},
        {"Port (network)", "Number identifying a service on a device: HTTPS 443, SSH 22, RDP 3389, DNS 53."},
        {"FTP / SFTP", "File Transfer Protocol (21, insecure) vs SFTP (secure, over SSH port 22)."},
        {"SMTP / IMAP / POP3", "Email: SMTP sends (25/587); IMAP (143) syncs mail on server; POP3 (110) downloads it."},
        {"SSH / Telnet", "Remote terminal: SSH (22) is encrypted; Telnet (23) is plaintext and obsolete."},
        {"RDP", "Remote Desktop Protocol (3389) — Microsoft's remote GUI access to Windows PCs."},
        {"APIPA", "169.254.x.x self-assigned address meaning DHCP failed — a classic troubleshooting clue."},
        {"Cat 6 / Cat 6a", "Twisted-pair Ethernet cable grades. Cat 6: 10 Gbps to 55 m. Cat 6a: 10 Gbps to 100 m."},
        {"RJ45", "8-pin plug terminating Ethernet cable. RJ11 is the smaller phone plug."},
        {"PoE", "Power over Ethernet — one cable carries data + power to APs, cameras, phones."},
        {"VLAN", "Virtual LAN — logically splitting one physical network into separate broadcast domains."},
        {"NAT", "Network Address Translation — router shares one public IP among many private devices."},
        {"Hypervisor", "Software that creates/runs virtual machines (Hyper-V, VMware, VirtualBox)."},
        {"VM / Snapshot", "Virtual Machine = a computer in software. Snapshot = saved state you can revert to."},
        {"SaaS / PaaS / IaaS", "Cloud models: finished Software, Platform to build on, raw Infrastructure (servers/storage)."},
        {"Cloud Elasticity", "Auto-scaling resources up/down with demand; you pay for what you use (metered)."},
        {"VDI / DaaS", "Virtual Desktop Infrastructure — desktops hosted on servers; DaaS is the cloud version."},
        {"Malware", "Malicious software umbrella term: viruses, worms, trojans, ransomware, spyware."},
        {"Ransomware", "Malware that encrypts files and demands payment. Offline backups are the defense."},
        {"Phishing", "Fraudulent messages tricking users into giving credentials or clicking malicious links."},
        {"Social Engineering", "Manipulating people for access/info — phishing, pretexting, tailgating."},
        {"Tailgating", "Following an authorized person through a secure door without badging."},
        {"Least Privilege", "Give users only the access their job needs — limits damage from errors/compromise."},
        {"BitLocker", "Windows full-disk encryption; stolen drive stays unreadable without the key."},
        {"Firewall", "Filters network traffic by rules — hardware appliance or software on the host."},
        {"Antivirus / EDR", "Anti-malware protection; EDR adds behavior monitoring and response for endpoints."},
        {"Zero-Day", "A vulnerability exploited before the vendor has a patch available."},
        {"Patch Management", "Keeping OS/apps updated on a schedule to close security holes."},
        {"NTFS / FAT32 / exFAT", "File systems: NTFS (Windows, permissions, big files), FAT32 (4 GB file cap), exFAT (flash drives)."},
        {"Registry", "Windows central settings database; edited with regedit — back up before changing."},
        {"Safe Mode", "Windows boot with minimal drivers/services for troubleshooting bad drivers/software."},
        {"msconfig", "System Configuration tool — startup programs and boot options."},
        {"Event Viewer", "Windows logs (System/Application/Security) — first stop for crash clues."},
        {"Device Manager", "Lists hardware; update/roll back drivers and spot error devices here."},
        {"Disk Management", "Partitions, formats, and assigns drive letters in Windows."},
        {"Task Manager", "Live processes and CPU/RAM/disk use; end frozen apps here (Ctrl+Shift+Esc)."},
        {"Group Policy", "Central Windows settings enforced on users/computers, usually via Active Directory."},
        {"Active Directory", "Microsoft directory service: accounts, groups, and policy for a Windows domain."},
        {"Domain vs Workgroup", "Domain = centrally managed (AD). Workgroup = peer PCs managing themselves."},
        {"chmod / chown", "Linux: chmod changes permissions, chown changes file owner."},
        {"sudo", "Linux/macOS: run a command with administrator (root) privileges."},
        {"Time Machine", "macOS built-in automatic backup to an external/network drive."},
        {"BSOD", "Blue Screen of Death — Windows stop error; note the code, check drivers/RAM/logs."},
        {"Driver", "Software letting the OS talk to hardware. Wrong/corrupt drivers cause many faults."},
        {"Firmware", "Low-level software embedded in hardware (BIOS/UEFI, printer, SSD controller)."},
        {"CMOS Battery", "CR2032 coin cell keeping BIOS settings/clock when unplugged. Dead = clock resets."},
        {"Thermal Paste", "Fills microscopic gaps between CPU and heatsink to transfer heat efficiently."},
        {"Form Factor", "Physical size/standard: ATX, Micro-ATX, Mini-ITX motherboards; 2.5 vs 3.5 inch drives."},
        {"Dongle / Adapter", "Small adapter adding a missing port, e.g. USB-to-Ethernet or USB-C-to-HDMI."},
        {"Docking Station", "One connection giving a laptop monitors, network, and USB peripherals."},
        {"NFC", "Near Field Communication — tap-distance radio for payments and pairing."},
        {"Digitizer", "Touch-sensing layer of a touchscreen; separate from the display panel."},
        {"OLED vs LCD", "OLED pixels self-light (true blacks). LCD needs a backlight (TN/IPS panels)."},
        {"Tethering / Hotspot", "Sharing a phone's cellular data with other devices via Wi-Fi/USB/Bluetooth."},
        {"MDM", "Mobile Device Management — IT enforces policy, pushes apps, wipes lost phones."},
        {"SLA", "Service Level Agreement — promised response/resolution times by priority."},
        {"Change Management", "Planned, approved, documented changes with rollback — reduces surprise outages."},
        {"3-2-1 Backup Rule", "3 copies, 2 different media, 1 offsite/offline."},
        {"Escalation", "Handing an issue to a higher support tier with notes on what was tried."},
        {"Troubleshooting Methodology", "Identify problem, theory, test theory, plan/implement, verify, document."},
    };
}
