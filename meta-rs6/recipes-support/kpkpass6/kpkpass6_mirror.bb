SUMMARY = "Apple Wallet pass handling library for KDE"
DESCRIPTION = "KPkPass provides C++ and QML interfaces for reading Apple \
Wallet pass files and pass bundles. It exposes pass metadata, localized \
content, graphical assets, barcodes, boarding passes and other structured \
information used by KDE applications such as Itinerary."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/pim/kpkpass"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND GPL-2.0-or-later AND \
    LGPL-2.0-or-later AND MIT"

inherit rs6

PACKAGECONFIG[unity] = "-DUSE_UNITY_CMAKE_SUPPORT=ON,-DUSE_UNITY_CMAKE_SUPPORT=OFF"

DEPENDS:append = " \
    shared-mime-info-native \
    \
    qtdeclarative6 qtdeclarative6-native \
    \
    karchive6 \
"

RDEPENDS:${PN}-qmlplugins:append = " \
    qtdeclarative6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    shared-mime-info \
"
