SUMMARY = "Music player for desktop and mobile devices"
DESCRIPTION = "Elisa is a convergent music player for browsing local music \
collections, managing playlists, displaying album artwork and track metadata, \
and playing music with desktop media control integration."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/multimedia/elisa"
SECTION = "multimedia"
LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND GPL-3.0-or-later AND LGPL-3.0-only AND LGPL-3.0-or-later AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit rs6 features_check

REQUIRED_DISTRO_FEATURES = "${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)}"
ANY_OF_DISTRO_FEATURES = "wayland kde_x11"

PACKAGECONFIG[vlc] = "-DCMAKE_DISABLE_FIND_PACKAGE_LIBVLC=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_LIBVLC=ON, vlc"
PACKAGECONFIG[metadata] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6FileMetaData=OFF,-DCMAKE_DISABLE_FIND_PACKAGE_KF6FileMetaData=ON, kfilemetadata6"
PACKAGECONFIG[xmlgui] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6XmlGui=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6XmlGui=ON, kxmlgui6"
PACKAGECONFIG[crash] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6Crash=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6Crash=ON, kcrash6"
PACKAGECONFIG[dbus-activation] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6DBusAddons=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6DBusAddons=ON, kdbusaddons6"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
    \
    metadata \
    xmlgui \
    crash \
    dbus-activation \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    kirigami6 \
    kiconthemes6 \
    kcolorscheme6 \
    kcodecs6 \
    kio6 \
"

# Upstream describes UPnPQt support as broken/experimental.
EXTRA_OECMAKE:append = " \
    -DCMAKE_DISABLE_FIND_PACKAGE_UPNPQT=ON \
"

RDEPENDS:${PN}-bin:append = " \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kirigami6-qmlplugins \
    kconfig6-qmlplugins \
    ki18n6-qmlplugins \
    kio6-bin kio6-plugins \
    qqc2-desktop-style6-qmlplugins \
    \
    ${@bb.utils.contains('PACKAGECONFIG', 'vlc', 'vlc', 'qtmultimedia6-plugins', d)} \
    ${@bb.utils.contains('PACKAGECONFIG', 'metadata', 'kfilemetadata6-plugins', '', d)} \
"

FILES:${PN}:append = " \
    ${libdir}/elisa \
"
