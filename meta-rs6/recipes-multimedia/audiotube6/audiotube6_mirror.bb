SUMMARY = "YouTube Music client for Plasma"
DESCRIPTION = "AudioTube provides a Kirigami-based interface for searching \
and streaming music from YouTube Music. It supports albums, artists, \
playlists, lyrics, playback history and a local music library, using \
embedded Python for music metadata and stream URL extraction and \
Qt Multimedia with the GStreamer backend for audio playback."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/multimedia/audiotube"
SECTION = "multimedia"

LICENSE = "BSD-2-Clause AND CC0-1.0 AND GPL-2.0-or-later AND LGPL-2.1-or-later AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit rs6 python3targetconfig

SRC_URI:append = " file://0001-Skip-runtime-Python3-module-checks-when-cross-compil.patch"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    python3-pybind11 \
    \
    qt5compat6 \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtsvg6 \
    \
    qcoro \
    \
    futuresql6 \
    kirigami6-addons \
    \
    kcrash6 \
    kiconthemes6 \
    kirigami6 \
    kwindowsystem6 \
    purpose6 \
"

RDEPENDS:${PN}:append = " \
    gstreamer1.0-plugins-base-opus \
    gstreamer1.0-plugins-base-playback \
    gstreamer1.0-plugins-good-matroska \
    gstreamer1.0-plugins-good-soup \
    \
    qtbase6-plugins \
    qt5compat6-qmlplugins \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-plugins \
    qtmultimedia6-qmlplugins \
    qtsvg6-plugins \
    \
    python3-yt-dlp \
    python3-ytmusicapi (>= 1.10.2) \
    \
    kirigami6-addons-qmlplugins \
    \
    kconfig6-qmlplugins \
    kirigami6-qmlplugins \
    purpose6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    gstreamer1.0-libav \
    gstreamer1.0-plugins-good-isomp4 \
    \
    breeze-icons6 \
    purpose6-plugins \
    \
    breeze6-plugins \
    plasma-integration6 \
"
