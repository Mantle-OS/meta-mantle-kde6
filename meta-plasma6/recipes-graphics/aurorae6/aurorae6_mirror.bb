SUMMARY = "Themeable window decoration engines for KWin"
DESCRIPTION = "Aurorae provides themeable window decoration engines for \
the KDE Plasma window manager. It supports SVG-based themes, QML-based \
decorations, customizable window buttons and downloadable window decoration \
themes through KDE Get New Stuff. It also includes the Plastik decoration."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/aurorae"
SECTION = "desktop"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND GPL-2.0-or-later AND MIT"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "opengl"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qttools6 \
    \
    kcolorscheme6 \
    kcmutils6-native \
    knewstuff6 \
    kpackage6 \
    ksvg6 \
    \
    kdecoration6 \
"

RDEPENDS:${PN}-bin:append = " bash"

RDEPENDS:${PN}-plugins:append = " \
    ${PN} \
    ${PN}-qmlplugins \
    \
    kirigami6-qmlplugins \
    ksvg6-qmlplugins \
"

FILES:${PN}:append = " \
    ${datadir}/kwin/aurorae \
    ${datadir}/kwin/decorations \
    ${datadir}/knsrcfiles \
"
