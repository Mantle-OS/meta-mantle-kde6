SUMMARY = "OSM multi-floor indoor map renderer"
DESCRIPTION = "Libraries and QML components for rendering multi-floor indoor \
maps from OpenStreetMap data, including floor selection, amenities, public \
transport integration and indoor routing support."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/libraries/kosmindoormap"
SECTION = "libs"
LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND LGPL-2.0-or-later AND LGPL-3.0-or-later AND MIT AND ODbL-1.0"

inherit rs6

PACKAGECONFIG[standalone] = "-DBUILD_STANDALONE_APP=ON,-DBUILD_STANDALONE_APP=OFF"
PACKAGECONFIG[tools-only] = "-DBUILD_TOOLS_ONLY=ON,-DBUILD_TOOLS_ONLY=OFF"

PACKAGECONFIG:append = " \
    ki18n \
    kconfig \
    kcoreaddons \
"

DEPENDS:append = " \
    zlib \
    flex-native \
    bison-native \
    \
    qtdeclarative6 qtdeclarative6-native \
    \
    kirigami6 \
    kirigami6-addons \
    kcontacts6 \
    kservice6 \
    \
    kopeninghours6 \
    kpublictransport6 \
"

# PBF support is disabled upstream when CMAKE_CROSSCOMPILING is true.
# OsmTools is only needed for regenerating OSM data.
EXTRA_OECMAKE:append = " \
    -DCMAKE_DISABLE_FIND_PACKAGE_Protobuf=ON \
    -DCMAKE_DISABLE_FIND_PACKAGE_OsmTools=ON \
"

RDEPENDS:${PN}-qmlplugins:append = " \
    qtdeclarative6-qmlplugins \
    \
    kirigami6-qmlplugins \
    kirigami6-addons-qmlplugins \
    kcontacts6-qmlplugins \
    \
    kopeninghours6-qmlplugins \
    kpublictransport6-qmlplugins \
"
