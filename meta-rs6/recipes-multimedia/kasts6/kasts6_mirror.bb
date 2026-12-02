SUMMARY = "Convergent podcast player for KDE"
DESCRIPTION = "Kasts is a Kirigami-based podcast application for mobile and \
desktop devices. It provides podcast discovery, feed subscriptions, episode \
downloads, playback queues, variable-speed audio playback, chapter navigation, \
MPRIS integration and subscription and playback synchronization through \
gPodder-compatible services."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=kasts"
HOMEPAGE = "https://apps.kde.org/kasts/"
SECTION = "multimedia"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND \
    GPL-2.0-or-later AND GPL-3.0-only AND GPL-3.0-or-later AND \
    LGPL-2.1-or-later AND LGPL-3.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit rs6

SRC_URI:append = " file://0001-add-so-version-to-kmediasession-lib.patch"

PACKAGECONFIG[breeze-icons] = ",-DCMAKE_DISABLE_FIND_PACKAGE_KF6BreezeIcons=ON,breeze-icons6"
PACKAGECONFIG[vlc] = ",-DCMAKE_DISABLE_FIND_PACKAGE_LIBVLC=ON,vlc"
PACKAGECONFIG[gstreamer] = "-DBUILD_GSTREAMER_BACKEND=ON,-DBUILD_GSTREAMER_BACKEND=OFF, \
    gstreamer1.0, \
    gstreamer1.0-plugins-base-playback gstreamer1.0-plugins-base-audioconvert gstreamer1.0-plugins-good-audiofx gstreamer1.0-plugins-good-autodetect"
PACKAGECONFIG[examples] = "-DBUILD_EXAMPLE_PLAYER=ON,-DBUILD_EXAMPLE_PLAYER=OFF"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    breeze-icons \
    gstreamer \
"

DEPENDS:append = " \
    taglib \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtsvg6 \
    \
    qtkeychain \
    \
    kirigami6-addons \
    \
    kcolorscheme6 \
    kcrash6 \
    kdbusaddons6 \
    kiconthemes6 \
    kirigami6 \
    kwindowsystem6 \
    syndication6 \
    threadweaver6 \
"

RDEPENDS:${PN}:append = " \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-plugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kconfig6-qmlplugins \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    qqc2-breeze-style6-qmlplugins \
"
