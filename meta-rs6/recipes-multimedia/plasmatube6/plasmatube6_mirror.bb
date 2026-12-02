SUMMARY = "Online video player for Plasma"
DESCRIPTION = "PlasmaTube provides a Kirigami-based interface for watching \
online videos from YouTube through Invidious and Piped, as well as \
PeerTube. It supports searching, subscriptions, playlists, playback queues, \
picture-in-picture playback and media controls using the MpvQt library."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/multimedia/plasmatube"
SECTION = "multimedia"

LICENSE = "CC-BY-SA-4.0 AND CC0-1.0 AND GPL-3.0-or-later AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit rs6 features_check

REQUIRED_DISTRO_FEATURES = "opengl"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtsvg6 \
    \
    qtkeychain \
    \
    kirigami6-addons \
    mpvqt \
    \
    kdbusaddons6 \
    kdeclarative6 \
    kirigami6 \
    kitemmodels6 \
    knotifications6 \
    kwindowsystem6 \
    purpose6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    python3-yt-dlp \
    \
    kirigami6-addons-qmlplugins \
    \
    kconfig6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kdeclarative6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
    knotifications6-qmlplugins \
    purpose6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    purpose6-plugins \
    \
    plasma-integration6 \
"
