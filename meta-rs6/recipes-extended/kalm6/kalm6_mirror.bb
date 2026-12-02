SUMMARY = "Guided breathing exercises for Plasma"
DESCRIPTION = "Kalm provides a Kirigami-based interface for guided \
breathing exercises, including box breathing, resonant breathing \
and other techniques. It uses animated visual cues to guide \
inhalation, exhalation and breath timing."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/utilities/kalm"
SECTION = "utils"

LICENSE = "BSD-2-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND LGPL-2.1-or-later"

inherit rs6

SRC_URI:append = " file://0001-Make-build-time-source-formatting-optional.patch"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

PACKAGECONFIG[format-sources] = "-DFORMAT_SOURCES=ON -DKDE_CLANG_FORMAT_EXECUTABLE=${STAGING_BINDIR_NATIVE}/clang-format, -DFORMAT_SOURCES=OFF, clang-native"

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
