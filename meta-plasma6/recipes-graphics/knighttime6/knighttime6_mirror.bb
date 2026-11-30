SUMMARY = "Dark and light cycle scheduling library and service for KDE Plasma"
DESCRIPTION = "KNightTime provides a C++ client library and D-Bus service \
for calculating and distributing day and night transition schedules. \
It supports time-based and solar-based scheduling using geographic \
location information, allowing applications and desktop components to \
coordinate automatic color scheme changes and display color temperature \
adjustments."

HOMEPAGE = "https://invent.kde.org/plasma/knighttime"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND MIT AND CC0-1.0 AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL) AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6

DEPENDS:append = " \
    qtpositioning6 \
    \
    kdbusaddons6 \
    kholidays6 \
"

FILES:${PN} += " \
    ${KDE6_INSTALL_APPDIR}/org.kde.knighttimed.desktop \
"
