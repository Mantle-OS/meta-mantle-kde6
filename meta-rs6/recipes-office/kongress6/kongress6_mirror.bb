SUMMARY = "Companion application for conferences"
DESCRIPTION = "A conference companion providing event schedules, favourites, \
event reminders, venue maps and indoor navigation."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/utilities/kongress"
SECTION = "applications"
LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND GPL-3.0-or-later AND LGPL-3.0-or-later"

inherit rs6

PACKAGECONFIG[reminders] = "-DREMINDERS_ENABLED=ON, -DREMINDERS_ENABLED=OFF, kdbusaddons6 knotifications6"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    \
    reminders \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtsvg6 \
    qtpositioning6 \
    qtlocation6 \
    \
    kirigami6-addons \
    \
    kirigami6 \
    kcalendarcore6 \
    kcrash6 \
    \
    kosmindoormap6 \
"

RDEPENDS:${PN}-bin:append = " \
    qtdeclarative6-qmlplugins \
    qtpositioning6-qmlplugins \
    qtlocation6-qmlplugins \
    qtlocation6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kirigami6-qmlplugins \
    kcoreaddons6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
    \
    kosmindoormap6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    ca-certificates \
    \
    ${@bb.utils.contains('PACKAGECONFIG', 'reminders', 'powerdevil6', '', d)} \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KNOTIFY6RCDIR}/kongressac.notifyrc \
"
