SUMMARY = "Pomodoro timer for Plasma"
DESCRIPTION = "Francis provides a Kirigami-based interface for managing \
focused work sessions using the Pomodoro technique. It supports \
configurable work intervals, short and long breaks, session progress, \
desktop notifications and taskbar progress integration over D-Bus."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=Francis"
HOMEPAGE = "https://invent.kde.org/utilities/francis"
SECTION = "utils"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND GPL-3.0-or-later AND LGPL-2.0-or-later AND LGPL-2.1-or-later"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    kdbusaddons6 \
    kirigami6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kconfig6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kirigami6-qmlplugins \
    knotifications6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    \
    plasma-integration6 \
"
