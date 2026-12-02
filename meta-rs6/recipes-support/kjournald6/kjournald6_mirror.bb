SUMMARY = "Qt framework and browser for the systemd journal"
DESCRIPTION = "KJournald provides Qt item model abstractions for querying and \
filtering the systemd journal from Qt Widgets and QML applications. It also \
provides KJournalDBrowser, a graphical utility for browsing local and remote \
journal entries, filtering messages by boot, systemd unit and priority, and \
searching journal contents."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/system/kjournald"
SECTION = "utils"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND LGPL-2.1-or-later AND LGPL-3.0-or-later AND MIT"

inherit rs6 features_check

REQUIRED_DISTRO_FEATURES = "systemd"

PACKAGECONFIG[experimental-headers] = "-DINSTALL_EXPERIMENTAL_HEADERS=ON,-DINSTALL_EXPERIMENTAL_HEADERS=OFF"
PACKAGECONFIG[icons] = "-DINSTALL_ICONS=ON,-DINSTALL_ICONS=OFF"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
"

DEPENDS:append = " \
    systemd \
    \
    qtdeclarative6 qtdeclarative6-native \
    \
    kcrash6 \
    kirigami6 \
    kirigami6-addons \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    kirigami6-addons-qmlplugins \
"
