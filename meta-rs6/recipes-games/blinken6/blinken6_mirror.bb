SUMMARY = "Memory enhancement game for KDE"
DESCRIPTION = "Blinken is an educational memory game in which players repeat \
progressively longer sequences of coloured buttons and sounds. It provides \
multiple difficulty levels, high scores and a choice of traditional Qt Widgets \
or Kirigami-based QML interfaces."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://apps.kde.org/blinken/"
SECTION = "games"

LICENSE = "CC0-1.0 AND GFDL-1.2-only AND GPL-2.0-or-later AND (GPL-2.0-or-later WITH Font-exception-2.0)"
inherit rs6

PACKAGECONFIG[qml-desktop] = "-DQML_VERSION_FOR_DESKTOP=ON, -DQML_VERSION_FOR_DESKTOP=OFF, \
    kirigami6 kirigami6-addons kconfigwidgets6, \
    qtdeclarative6-qmlplugins kirigami6-qmlplugins kirigami6-addons-qmlplugins qtsvg6-plugins"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
    kdoctools \
"

DEPENDS:append = " \
    qtmultimedia6 \
    qtdeclarative6 qtdeclarative6-native \
    ${@bb.utils.contains('PACKAGECONFIG', 'qml-desktop', '', 'qtsvg6', d)} \
    \
    kguiaddons6 \
    ${@bb.utils.contains('PACKAGECONFIG', 'qml-desktop', '', 'kxmlgui6 kdbusaddons6 kcrash6', d)} \
"

RDEPENDS:${PN}:append = " \
    qtmultimedia6-plugins \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
    ${datadir}/blinken \
"
