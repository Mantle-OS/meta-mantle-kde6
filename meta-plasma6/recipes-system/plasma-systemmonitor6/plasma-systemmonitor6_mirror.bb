SUMMARY = "System resource and process monitoring application for KDE Plasma"
DESCRIPTION = "Plasma System Monitor provides a graphical interface for \
monitoring system performance, hardware sensors, resource utilization, \
running applications and processes. It supports customizable monitoring \
pages, interactive charts, historical statistics and process management. \
System metrics are collected through KSystemStats and presented using \
the sensor and visualization components provided by Libksysguard."

HOMEPAGE = "https://invent.kde.org/plasma/plasma-systemmonitor"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "admin"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND LGPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI:append = "  file://0001-set-target-so-versions-on-table-and-page.patch"

inherit plasma6

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kcrash6 \
    kservice6 \
    kglobalaccel6 \
    kio6 \
    kdbusaddons6 \
    knewstuff6 \
    kirigami6-addons \
    kitemmodels6 \
    kwindowsystem6 \
    kpackage6 \
    \
    libksysguard6 \
"

RDEPENDS:${PN} += " \
    ksystemstats6 \
    ksystemstats6-bin \
    kirigami6-qmlplugins \
    kirigami6-addons-qmlplugins \
    kquickcharts6-qmlplugins \
    kiconthemes6-qmlplugins \
    libksysguard6-qmlplugins \
    qtdeclarative6-qmlplugins \
    python3 \
"

FILES:${PN} += " \
    ${datadir}/metainfo \
    ${datadir}/kconf_update \
    ${datadir}/config.kcfg \
    ${datadir}/plasma-systemmonitor \
    ${datadir}/plasma \
    ${datadir}/knsrcfiles \
    ${datadir}/ksysguard \
    ${datadir}/kglobalaccel \
"
