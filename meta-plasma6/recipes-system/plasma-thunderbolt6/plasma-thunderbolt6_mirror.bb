SUMMARY = "Thunderbolt device management for KDE Plasma"
DESCRIPTION = "Plasma Thunderbolt provides graphical configuration and \
background services for managing Thunderbolt device authorization. \
It integrates with KDE System Settings and desktop notifications, \
allowing users to authorize, enroll and manage connected Thunderbolt \
devices through the Bolt system daemon."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-thunderbolt"
SECTION = "connectivity"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "polkit"

PACKAGECONFIG:append = " kcmutils"

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kdbusaddons6 \
    knotifications6 \
"

EXTRA_OECMAKE:append = " -DCMAKE_DISABLE_FIND_PACKAGE_Bolt=ON"

RDEPENDS:${PN}-plugins:append = " \
    bolt \
    \
    qtdeclarative6-qmlplugins \
    \
    kcmutils6-qmlplugins \
    kirigami6-qmlplugins \
    \
    kded6 \
"

FILES:${PN}:append = " ${KDE6_INSTALL_KNOTIFY6RCDIR}"

FILES:${PN}-plugins:append = " ${KDE6_INSTALL_LIBDIR}/libkbolt.so"
