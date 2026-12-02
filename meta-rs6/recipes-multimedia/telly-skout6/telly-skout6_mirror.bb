SUMMARY = "Convergent television program guide for Plasma"
DESCRIPTION = "Telly Skout provides a Kirigami-based interface for browsing \
television schedules, viewing program information and managing favorite \
channels. It retrieves schedules from TV Spielfilm or local XMLTV files \
and stores program information in a local SQLite database."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/utilities/telly-skout"
SECTION = "multimedia"

LICENSE = "BSD-2-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND LGPL-2.1-or-later"

SRC_URI:append = " file://0001-Do-not-run-source-formatting-during-normal-builds.patch"

inherit rs6

PACKAGECONFIG[format-sources] = "-DFORMAT_SOURCES=ON, -DFORMAT_SOURCES=OFF, clang-native"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    \
    kirigami6-addons \
    \
    kcrash6 \
    kirigami6 \
    qqc2-desktop-style6 \
"

RDEPENDS:${PN}:append = " \
    ca-certificates \
    \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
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
