SUMMARY = "Simple video and audio player for KDE"
DESCRIPTION = "Dragon Player provides straightforward playback of local media \
files and network streams, with a Kirigami interface, Qt Multimedia playback \
and MPRIS integration for desktop media controls."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=dragonplayer"
HOMEPAGE = "https://invent.kde.org/multimedia/dragon"
SECTION = "multimedia"
LICENSE = "BSD-2-Clause AND CC0-1.0 AND GPL-2.0-or-later AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND LGPL-3.0-or-later"

inherit rs6

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
"

DEPENDS:append = " \
    ffmpeg \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    \
    kirigami6 \
    kcrash6 \
    kio6 \
    kservice6 \
    kwindowsystem6 \
"

RDEPENDS:${PN}-bin:append = " \
    ${PN}-qmlplugins \
    \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-qmlplugins \
    qtmultimedia6-plugins \
    qtsvg6-plugins \
    \
    kirigami6-qmlplugins \
    kconfig6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kio6-bin kio6-plugins \
    qqc2-desktop-style6-qmlplugins \
"
