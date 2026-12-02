SUMMARY = "Graphical disk usage analyzer for Plasma"
DESCRIPTION = "Filelight provides a Kirigami-based interface for analyzing \
disk usage and visualizing directory sizes with interactive radial maps. \
It supports local and remote filesystem scanning through KIO, navigation \
of large directory trees and integration with KDE file manager service menus."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=filelight"
HOMEPAGE = "https://invent.kde.org/utilities/filelight"
SECTION = "utils"

LICENSE = "CC0-1.0 AND FSFAP AND GFDL-1.2-or-later AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

LIC_FILES_CHKSUM:append = " \
    file://src/qml/qml.qrc;beginline=2;endline=2;md5=ee571c6214a7e7e831f6c16aa19c92d8 \
    file://misc/org.kde.filelight.appdata.xml;beginline=4;endline=4;md5=a796abfcc7e0d1239d7092f2a9645a62 \
"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    kdoctools \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtsvg6 \
    \
    kcolorscheme6 \
    kcrash6 \
    kio6 \
    kirigami6 \
    qqc2-desktop-style6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kconfig6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kio6-bin \
    kio6-plugins \
    kirigami6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    plasma-integration6 \
"

FILES:${PN} += " \
    ${datadir}/kio/servicemenus/filelight.desktop \
"
