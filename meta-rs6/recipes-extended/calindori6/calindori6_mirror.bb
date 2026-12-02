SUMMARY = "Convergent calendar and task management application for KDE Plasma"
DESCRIPTION = "Calindori is a Kirigami-based calendar application designed \
for mobile and desktop devices. It provides event and task management, \
multiple local calendars, recurring events, attendee management, reminders \
and iCalendar import and export. Its background reminder client integrates \
with KDE notifications and power management services."
BUGTRACKER = "https://bugs.kde.org/describecomponents.cgi?product=calindori"
HOMEPAGE = "https://invent.kde.org/plasma-mobile/calindori"
SECTION = "utils"

LICENSE = "BSD-2-Clause AND CC-BY-4.0 AND CC-BY-SA-4.0 AND CC0-1.0 AND GPL-2.0-or-later AND GPL-3.0-or-later AND LGPL-2.0-or-later AND LGPL-3.0-or-later"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    qtdeclarative6 \
    qtsvg6 \
    \
    kcalendarcore6 \
    kdbusaddons6 \
    kirigami6 \
    knotifications6 \
    kpeople6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kirigami6-qmlplugins \
    kpeople6-plugins \
    kpeople6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    \
    plasma-integration6 \
    powerdevil6 \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_SYSCONFDIRAUTOSTARTDIR}/org.kde.calindac.desktop \
    ${KDE6_INSTALL_KNOTIFY6RCDIR}/calindac.notifyrc \
"
