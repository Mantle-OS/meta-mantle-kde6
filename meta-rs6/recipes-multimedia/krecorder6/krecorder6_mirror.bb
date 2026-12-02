SUMMARY = "Audio recording application for KDE Plasma"
DESCRIPTION = "KRecorder is a convergent audio recorder for desktop and mobile \
devices. It provides microphone and audio input selection, configurable \
encoding and container formats, recording pause and resume, audio playback \
and live audio visualizations through a Kirigami-based interface."
BUGTRACKER = "https://bugs.kde.org/describecomponents.cgi?product=krecorder"
HOMEPAGE = "https://invent.kde.org/plasma-mobile/krecorder"
SECTION = "multimedia"

LICENSE = "BSD-3-Clause AND CC-BY-4.0 AND CC0-1.0 AND GPL-3.0-or-later"

LIC_FILES_CHKSUM = " \
    file://LICENSES/BSD-3-Clause.txt;md5=71f739ef75581cae312e8c711bcdab16 \
    file://LICENSES/CC-BY-4.0.txt;md5=28bacf04b75cbad10cb7871e0b063188 \
    file://LICENSES/CC0-1.0.txt;md5=65d3616852dbf7b1a6d4b53b00626032 \
    file://LICENSES/GPL-3.0-or-later.txt;md5=8da5784ab1c72e63ac74971f88658166 \
"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    qtdeclarative6 \
    qtmultimedia6 \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    kio6 \
    kirigami6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-qmlplugins \
    qtmultimedia6-plugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kconfig6-qmlplugins \
    kirigami6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    \
    plasma-integration6 \
"
