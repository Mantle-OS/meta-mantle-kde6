SUMMARY = "Touch-friendly terminal emulator for KDE"
DESCRIPTION = "QMLKonsole provides a Kirigami-based terminal emulator designed \
for Plasma Mobile and other touch-oriented devices. It supports multiple \
terminal tabs, configurable fonts and color schemes, saved commands and \
an on-screen toolbar for commonly used terminal keys."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=QMLKonsole"
HOMEPAGE = "https://invent.kde.org/plasma-mobile/qmlkonsole"
SECTION = "utils"

LICENSE = "CC0-1.0 AND GPL-2.0-or-later AND LGPL-2.0-or-later"

inherit rs6

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
"

DEPENDS:append = " \
    qt5compat6 \
    qtdeclarative6 \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    kirigami6 \
    kpty6 \
    kwindowsystem6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kirigami6-qmlplugins \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_APPDIR} \
    ${KDE6_INSTALL_KCFGDIR} \
    ${KDE6_INSTALL_METAINFODIR}/org.kde.qmlkonsole.appdata.xml \
"

FILES:${PN}-dev:remove = "${KDE6_INSTALL_METAINFODIR}"
