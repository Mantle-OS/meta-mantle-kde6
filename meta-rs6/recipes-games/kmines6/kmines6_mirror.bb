SUMMARY = "Classic Minesweeper game for KDE"
DESCRIPTION = "KMines is a puzzle game in which players uncover squares on a \
minefield using numerical clues to locate hidden mines without detonating them. \
It provides multiple difficulty levels, configurable minefields, high scores \
and graphical themes."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://apps.kde.org/kmines/"
SECTION = "games"

LICENSE = "BSD-3-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND GFDL-1.2-or-later AND GPL-2.0-or-later"

inherit rs6

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
    kdoctools \
"

DEPENDS:append = " \
    gzip-native \
    \
    kconfigwidgets6 \
    kcrash6 \
    kdbusaddons6 \
    kiconthemes6 \
    ktextwidgets6 \
    kwidgetsaddons6 \
    kxmlgui6 \
    \
    libkdegames6 \
"

EXTRA_OECMAKE:append = " \
    -DCMAKE_DISABLE_FIND_PACKAGE_7Zip=ON \
"

FILES:${PN}:append = " \
    ${datadir}/kmines \
"
