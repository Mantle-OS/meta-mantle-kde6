SUMMARY = "Educational anagram and vocabulary game for KDE"
DESCRIPTION = "Kanagram is a word puzzle game in which players rearrange \
scrambled letters to discover the original word. It provides multilingual \
vocabulary categories, hints, timed challenges, single-player and two-player \
game modes, sound effects and optional text-to-speech support. Vocabulary \
collections can be edited locally or downloaded through KDE's Get New Stuff \
infrastructure."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://apps.kde.org/kanagram/"
SECTION = "games"

LICENSE = "CC0-1.0 AND GFDL-1.2-or-later AND GPL-2.0-or-later"

LIC_FILES_CHKSUM = " \
    file://COPYING;md5=751419260aa954499f7abaabaa882bbe \
    file://COPYING.DOC;md5=28d73eafa40ebd0ccdc6b37df8de10a3 \
    file://org.kde.kanagram.appdata.xml;beginline=3;endline=5;md5=cb21806132b2c9622a5ede753f96c180 \
"

inherit rs6

PACKAGECONFIG[speech] = "-DCMAKE_DISABLE_FIND_PACKAGE_Qt6TextToSpeech=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_Qt6TextToSpeech=ON, qtspeech6, qtspeech6-plugins"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
    kdoctools \
    speech \
"

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kconfigwidgets6 \
    kcrash6 \
    kio6 \
    knewstuff6 \
    kxmlgui6 \
    sonnet6 \
    \
    libkeduvocdocument6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-qmlplugins \
    qtmultimedia6-plugins \
    qtsvg6-plugins \
    \
    kdeedu-data6 \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
    ${datadir}/knsrcfiles \
    ${datadir}/kanagram \
"
