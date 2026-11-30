SUMMARY = "Graphical SSH passphrase prompt for KDE Plasma"
DESCRIPTION = "KSSHAskPass provides a graphical authentication prompt for \
OpenSSH applications when a terminal is unavailable. It supports SSH key \
passphrases, password prompts and confirmation requests, with secure \
credential storage through QtKeychain."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/ksshaskpass"
SECTION = "security"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND GPL-2.0-or-later"

inherit plasma6

DEPENDS:append = " \
    qtkeychain \
    \
    kwidgetsaddons6 \
"
