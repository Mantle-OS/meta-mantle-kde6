SUMMARY = "Network connection management for KDE Plasma"
DESCRIPTION = "Plasma Network Management provides graphical interfaces \
for managing network connections through NetworkManager. It supports \
wired and wireless networks, mobile broadband, VPN connections, network \
hotspots and connection monitoring. It includes a Plasma applet, System \
Settings modules, connection editors and a background service for \
connection management and authentication."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-nm"
SECTION = "connectivity"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND \
    GPL-2.0-or-later AND LGPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI:append = " \
    file://0001-Add-shared-library-versioning-to-Plasma-NM.patch \
    file://0001-so-version-to-cellular.patch \
    file://0002-ask-the-kwindowsystem-if-we-have-x11.patch \
    file://0003-ask-kwindow-system-part-2-of-x11-removal.patch \
"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "3g opengl"

PACKAGECONFIG[open-connect] = "-DBUILD_OPENCONNECT=ON, -DBUILD_OPENCONNECT=OFF, openconnect qtwebengine6, networkmanager-openconnect"
PACKAGECONFIG[editorqml] = "-DBUILD_EDITORQML=ON, -DBUILD_EDITORQML=OFF"
PACKAGECONFIG[openvpn] = ", , , networkmanager-openvpn"
PACKAGECONFIG[fortisslvpn] = ", , , networkmanager-fortisslvpn"

PACKAGECONFIG:append = " \
    ${@bb.utils.contains('DISTRO_FEATURES', 'webengine', 'open-connect', '', d)} \
"

DEPENDS:append = " \
    mobile-broadband-provider-info \
    networkmanager \
    openssl \
    \
    qtdeclarative6 \
    \
    qcoro \
    qtkeychain \
    \
    kirigami6-addons \
    \
    kcmutils6-native \
    kcolorscheme6 \
    kcompletion6 \
    kdbusaddons6 \
    kio6 \
    kirigami6 \
    kjobwidgets6 \
    knotifications6 \
    kservice6 \
    modemmanager-qt6 \
    networkmanager-qt6 \
    prison6 \
    solid6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    \
    libplasma6 \
"

RDEPENDS:${PN}:append = " \
    mobile-broadband-provider-info \
    networkmanager-daemon \
    \
    kirigami6-addons-qmlplugins \
    \
    kdeclarative6-qmlplugins \
    kirigami6-qmlplugins \
    kquickcharts6-qmlplugins \
    prison6-qmlplugins \
"

FILES:${PN}:append = " \
    ${datadir}/kcm_networkmanagement \
    ${KDE6_INSTALL_KNOTIFY6RCDIR} \
    ${datadir}/plasma \
"
