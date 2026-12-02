SUMMARY = "Convergent calculator application for KDE Plasma"
DESCRIPTION = "Kalk is a Kirigami-based calculator designed for mobile \
and desktop devices. It provides mathematical expression evaluation, \
scientific functions, binary calculations, calculation history and \
unit conversion using libqalculate and KDE Unit Conversion."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=Kalk"
HOMEPAGE = "https://invent.kde.org/utilities/kalk"
SECTION = "utils"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC-BY-4.0 AND CC0-1.0 AND GPL-2.0-or-later AND GPL-3.0-or-later"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    \
    libqalculate \
    \
    kirigami6 \
    kunitconversion6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kcoreaddons6-qmlplugins \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    \
    plasma-integration6 \
"
