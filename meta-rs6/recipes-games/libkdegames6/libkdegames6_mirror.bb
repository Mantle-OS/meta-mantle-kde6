SUMMARY = "Common libraries and resources for KDE games"
DESCRIPTION = "LibKDEGames provides shared functionality for KDE games, \
including game rendering, themes, difficulty management, high scores, audio \
playback, multiplayer networking, card decks and reusable QML components."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/games/libkdegames"
SECTION = "libs"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND GFDL-1.2-or-later AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND ISC AND LGPL-2.0-only AND LGPL-2.0-or-later"

inherit rs6

PACKAGECONFIG[svg-checks] = "-DBUILD_SVG_CHECKS=ON, -DBUILD_SVG_CHECKS=OFF, imagemagick-native"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
"

DEPENDS:append = " \
    gzip-native \
    openal-soft \
    libsndfile1 \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtsvg6 \
    \
    karchive6 \
    kcolorscheme6 \
    kcompletion6 \
    kconfigwidgets6 \
    kdnssd6 \
    kguiaddons6 \
    kiconthemes6 \
    knewstuff6 \
    kxmlgui6 \
"

# Use the reproducible gzip fallback for card-deck generation.
EXTRA_OECMAKE:append = " \
    -DCMAKE_DISABLE_FIND_PACKAGE_7Zip=ON \
    -DCMAKE_DISABLE_FIND_PACKAGE_svgcleaner=ON \
"

RDEPENDS:${PN}-qmlplugins:append = " \
    qtdeclarative6-qmlplugins \
"

FILES:${PN}:append = " \
    ${datadir}/carddecks \
"
