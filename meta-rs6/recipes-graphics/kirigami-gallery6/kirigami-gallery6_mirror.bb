SUMMARY = "Kirigami user interface component gallery"
DESCRIPTION = "An interactive collection of Kirigami and Qt Quick Controls \
examples demonstrating responsive layouts, navigation, controls, dialogs, \
theming and user interface design patterns for desktop and mobile."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/sdk/kirigami-gallery"
SECTION = "graphics"
LICENSE = "CC0-1.0 AND LGPL-2.0-or-later"

# Legacy upstream license layout, not a REUSE LICENSES directory.
LIC_FILES_CHKSUM = " \
    file://LICENSE.LGPL-2;md5=5f30f0716dfdd0d91eb439ebec522ec2 \
    file://org.kde.kirigami2.gallery.appdata.xml;beginline=135;endline=135;md5=d737f4fe6135a6a5ccfdcbaaa7184fc4 \
"

inherit rs6

PACKAGECONFIG[qml-profile] = "-DENABLE_QML_PROFILING=ON,-DENABLE_QML_PROFILING=OFF"

PACKAGECONFIG:append = " \
    qml-profile \
"

DEPENDS:append = " \
    qtsvg6 \
    qtdeclarative6 qtdeclarative6-native \
    \
    kirigami6 \
    kitemmodels6 \
"

RDEPENDS:${PN}-bin:append = " \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"
