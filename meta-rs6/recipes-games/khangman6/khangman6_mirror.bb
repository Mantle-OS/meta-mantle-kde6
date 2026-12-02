SUMMARY = "Educational word guessing game for KDE"
DESCRIPTION = "KHangMan is a vocabulary learning game based on the classic \
hangman game. It provides multilingual word lists, vocabulary categories, \
hints, graphical themes and sound effects through a Kirigami-based interface. \
Additional vocabulary files can be downloaded using KDE's Get New Stuff \
infrastructure."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://apps.kde.org/khangman/"
SECTION = "games"

LICENSE = "BSD-2-Clause AND CC0-1.0 AND GFDL-1.2-or-later AND \
    GPL-2.0-only AND GPL-2.0-or-later AND LGPL-2.1-or-later AND LicenseRef-PD"

LIC_FILES_CHKSUM = " \
    file://COPYING;md5=cb56c8b10bbb1c97490192a78c4fb273 \
    file://COPYING.DOC;md5=28d73eafa40ebd0ccdc6b37df8de10a3 \
    file://src/CMakeLists.txt;beginline=1;endline=2;md5=5657fde06a72d217586c208e544115a7 \
    file://src/qml/Main.qml;beginline=1;endline=3;md5=26801b1669f103235abc1b7c37feff8f \
    file://org.kde.khangman.appdata.xml;beginline=2;endline=5;md5=cfbe9a494171d938a263b3f4d6490161 \
    file://themes/bees/khangman_bees.svg;beginline=7017;endline=7017;md5=abdd83bf57ad4feec5c4c848fde5b2b4 \
"

inherit rs6

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
    kdoctools \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    kcompletion6 \
    kcrash6 \
    kio6 \
    kirigami6 \
    knewstuff6 \
    knotifications6 \
    kwidgetsaddons6 \
    \
    libkeduvocdocument6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-qmlplugins \
    qtmultimedia6-plugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    knewstuff6-qmlplugins \
    \
    kdeedu-data6 \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
    ${datadir}/knsrcfiles \
    ${datadir}/khangman \
"
