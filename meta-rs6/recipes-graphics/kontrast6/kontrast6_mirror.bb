SUMMARY = "Color contrast checker for Plasma"
DESCRIPTION = "Kontrast provides a Kirigami-based interface for checking \
the contrast ratio between foreground and background colors. It helps \
evaluate color combinations against accessibility guidelines and stores \
favorite color pairs in a local SQLite database using FutureSQL."
BUGTRACKER = "https://invent.kde.org/accessibility/kontrast/-/issues"
HOMEPAGE = "https://invent.kde.org/accessibility/kontrast"
SECTION = "graphics"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND GPL-3.0-or-later"

inherit rs6

PACKAGECONFIG:append = " \
    kcoreaddons \
    ki18n \
    kdoctools \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtsvg6 \
    \
    qcoro \
    \
    futuresql6 \
    kirigami6-addons \
    \
    kcrash6 \
    kirigami6 \
"

RDEPENDS:${PN}:append = " \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kconfig6-qmlplugins \
    kirigami6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    qqc2-desktop-style6-qmlplugins \
    \
    plasma-integration6 \
"
