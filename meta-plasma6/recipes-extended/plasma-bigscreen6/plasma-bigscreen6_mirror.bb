SUMMARY = "KDE Plasma shell for televisions and large displays"
DESCRIPTION = "Plasma Bigscreen provides a television-oriented graphical \
shell for media centers, set-top boxes and other large-screen devices. \
Built on KDE Plasma and Wayland, it provides remote and game controller \
navigation, application launching, task switching, display and audio \
configuration, KDE Connect integration, web application support and \
USB camera viewing."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-bigscreen"
SECTION = "x11/wm"

LICENSE = "CC-BY-SA-4.0 AND CC0-1.0 AND MIT AND \
    GPL-2.0-or-later AND LGPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI:append = " file://0001-No-args-for-you-remove-xwayland-args.patch"

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "wayland opengl systemd"

PACKAGECONFIG[cec] = ",,libcec"
PACKAGECONFIG[systemd] = ",,systemd"

PACKAGECONFIG:append = " \
    cec \
    ${@bb.utils.filter('DISTRO_FEATURES', 'systemd', d)} \
"

DEPENDS:append = " \
    wayland wayland-native \
    libsdl3 \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtwebengine6 \
    qtwayland6 qtwayland6-native \
    \
    qcoro \
    \
    plasma-wayland-protocols-kf6 \
    \
    kcmutils6 kcmutils6-native \
    bluez-qt6 \
    kcolorscheme6 \
    kconfigwidgets6 \
    kdbusaddons6 \
    kglobalaccel6 \
    kiconthemes6 \
    kio6 \
    kjobwidgets6 \
    knotifications6 \
    kpackage6 \
    kservice6 \
    ksvg6 \
    kwindowsystem6 \
    kirigami6 \
    solid6 \
    \
    libkscreen6 \
    libplasma6 \
    plasma-activities6 \
    plasma-activities-stats6 \
    plasma-workspace6 \
    \
    kdeconnect-kde6 \
"

RDEPENDS:${PN}:append = " \
    qt5compat6-qmlplugins \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-qmlplugins \
    qtwebengine6-qmlplugins \
    \
    bluez-qt6-qmlplugins \
    kcmutils6-qmlplugins \
    kdeclarative6-qmlplugins \
    kirigami6-qmlplugins \
    \
    libplasma6-qmlplugins \
    plasma-nano6-qmlplugins \
    plasma-nm6-qmlplugins \
    plasma-pa6-qmlplugins \
    plasma-workspace6 \
    plasma-workspace6-bin \
    plasma-workspace6-qmlplugins \
    \
    kdeconnect-kde6-qmlplugins \
"

FILES:${PN}:append = " \
    ${datadir}/wayland-sessions \
    ${datadir}/plasma \
    ${KDE6_INSTALL_SOUNDDIR}/plasma-bigscreen \
    ${KDE6_INSTALL_LIBDIR}/udev/rules.d/40-uinput.rules \
    ${KDE6_INSTALL_METAINFODIR}/org.kde.plasma.bigscreen.metainfo.xml \
"

FILES:${PN}-dev:remove = "${KDE6_INSTALL_METAINFODIR}"
