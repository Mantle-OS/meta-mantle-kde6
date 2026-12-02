SUMMARY = "Web browser for Plasma Mobile and desktop"
DESCRIPTION = "Angelfish is a Qt WebEngine-based web browser designed for \
mobile devices and desktop Plasma workspaces. It provides adaptive navigation, \
tabbed browsing, bookmarks, browsing history, downloads, web application \
integration and optional content blocking."
BUGTRACKER = "https://bugs.kde.org/describecomponents.cgi?product=angelfish"
HOMEPAGE = "https://apps.kde.org/angelfish/"
SECTION = "network"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND MIT AND \
    GPL-2.0-or-later AND LGPL-2.0-only AND LGPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"


SRC_URI:append = " file://0001-Add-way-to-build-with-out-Corrosion.patch"

inherit rs6 features_check
REQUIRED_DISTRO_FEATURES = "webengine"

PACKAGECONFIG[qqc2] = ",-DCMAKE_DISABLE_FIND_PACKAGE_KF6QQC2DesktopStyle=ON, qqc2-desktop-style6, qqc2-desktop-style6-qmlplugins"
PACKAGECONFIG[adblocker] = ",,angelfish6-adblocker"

PACKAGECONFIG:append = " \
    kconfig \
    ki18n \
    kcoreaddons \
    qqc2 \
    adblocker \
"

DEPENDS:append = " \
    qtwebengine6 \
    qtdeclarative6 qtdeclarative6-native \
    qt5compat6 \
    qtsvg6 \
    \
    qcoro \
    \
    kirigami6-addons \
    futuresql6 \
    \
    kcrash6 \
    kdbusaddons6 \
    kirigami6 \
    knotifications6 \
    kwindowsystem6 \
    purpose6 \
"

RDEPENDS:${PN}:append = " \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
    qt5compat6-qmlplugins \
    qtwebengine6-qmlplugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kconfig6-qmlplugins \
    kirigami6-qmlplugins \
    purpose6-qmlplugins \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
    ${KDE6_INSTALL_KNOTIFY6RCDIR} \
"
