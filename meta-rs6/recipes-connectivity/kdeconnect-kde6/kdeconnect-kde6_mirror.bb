SUMMARY = "Cross-device communication and integration for KDE"
DESCRIPTION = "KDE Connect integrates computers, smartphones and other \
paired devices over encrypted network connections. It provides file and \
clipboard sharing, notification synchronization, remote input and media \
control, SMS integration, device status monitoring and remote file browsing. \
It also provides a D-Bus service, desktop integrations and a QML module \
for applications such as Plasma Bigscreen."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://community.kde.org/KDEConnect"
SECTION = "network"

LICENSE = "Apache-2.0 AND BSD-2-Clause AND BSD-3-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND MIT AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI = " file://0001-remove-x11-headers-based-on-kf6-config-kwindowsystem.patch"

inherit rs6 features_check

REQUIRED_DISTRO_FEATURES = "wayland"

PACKAGECONFIG[x11] = "-DWITH_X11=ON,-DWITH_X11=OFF,virtual/libx11 libfakekey libxtst"
PACKAGECONFIG[pulseaudio] = "-DWITH_PULSEAUDIO=ON,-DWITH_PULSEAUDIO=OFF,pulseaudio-qt6"
PACKAGECONFIG[bluetooth] = "-DBLUETOOTH_ENABLED=ON,-DBLUETOOTH_ENABLED=OFF,qtconnectivity6"
PACKAGECONFIG[loopback] = "-DLOOPBACK_ENABLED=ON,-DLOOPBACK_ENABLED=OFF"
PACKAGECONFIG[ufw] = "-DINSTALL_UFW_APPLICATION_RULE=ON,-DINSTALL_UFW_APPLICATION_RULE=OFF"

# These optional components are discovered by upstream, not CMake options.
PACKAGECONFIG[digitizer] = ",,libevdev udev"
PACKAGECONFIG[modemmanager] = ",,modemmanager-qt6"

PACKAGECONFIG ??= "ufw modemmanager"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    kauth \
    kcmutils \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
    ${@bb.utils.filter('DISTRO_FEATURES', 'bluetooth pulseaudio', d)} \
"

DEPENDS:append = " \
    dbus \
    libei \
    libxkbcommon \
    openssl \
    wayland wayland-native \
    wayland-protocols \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtwayland6 qtwayland6-native \
    \
    kirigami6 kirigami6-addons \
    kpackage6 \
    kdbusaddons6 \
    kiconthemes6 \
    knotifications6 \
    kio6 \
    kcolorscheme6 \
    kservice6 \
    solid6 \
    kpeople6 \
    kwindowsystem6 \
    kguiaddons6 \
    kcrash6 \
    kitemmodels6 \
    kstatusnotifieritem6 \
    kwidgetsaddons6 \
    qqc2-desktop-style6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    \
    kconfig6-qmlplugins \
    kdeclarative6-qmlplugins \
    kirigami6-qmlplugins \
    kirigami6-addons-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
    \
    libplasma6-qmlplugins \
"

# An external consumer of org.kde.kdeconnect needs the daemon and its plugins.
RDEPENDS:${PN}-qmlplugins:append = " \
    ${PN}-bin \
    ${PN}-plugins \
"

RRECOMMENDS:${PN}:append = " \
    sshfs-fuse \
    xdg-desktop-portal \
    ${@bb.utils.contains('DISTRO_FEATURES', 'zeroconf', 'avahi-daemon', '', d)} \
"

FILES:${PN}:append = " \
    ${datadir}/solid/actions/solid_kdeconnect.desktop \
    ${datadir}/remoteview/kdeconnect-network.desktop \
    ${datadir}/contractor \
    ${datadir}/kdeconnect \
    ${datadir}/Thunar \
    ${datadir}/plasma \
    ${datadir}/nautilus-python \
    ${datadir}/deepin \
    ${KDE6_INSTALL_METAINFODIR}/org.kde.kdeconnect.metainfo.xml \
    ${KDE6_INSTALL_KNOTIFY6RCDIR} \
    ${KDE6_INSTALL_ZSHAUTOCOMPLETEDIR} \
"

FILES:${PN}-dev:remove = "${KDE6_INSTALL_METAINFODIR}"
