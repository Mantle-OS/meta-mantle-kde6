SUMMARY = "Public transport data and journey planning library"
DESCRIPTION = "KPublicTransport provides unified access to public transport \
services for location searches, realtime departures and arrivals, journey \
planning, vehicle and platform layouts, rental vehicles and accessibility \
information. It also provides onboard transport status APIs and reusable \
Qt Quick user interface components."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/libraries/kpublictransport"
SECTION = "libs"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND MIT AND ODbL-1.0"

inherit rs6

PACKAGECONFIG:append = " \
    kcoreaddons \
    ki18n \
    networkmanager \
"

PACKAGECONFIG[networkmanager] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6NetworkManagerQt=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6NetworkManagerQt=ON, networkmanager-qt6, networkmanager"

DEPENDS:append = " \
    zlib \
    protobuf protobuf-native \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtlocation6 \
    qtpositioning6 \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    kirigami6 \
    kitemmodels6 \
"

EXTRA_OECMAKE:append:class-target = " \
    -DCMAKE_DISABLE_FIND_PACKAGE_OsmTools=ON \
    -DCMAKE_DISABLE_FIND_PACKAGE_Protobuf=ON \
"

RDEPENDS:${PN}-qmlplugins:append = " \
    qtdeclarative6-qmlplugins \
    qtlocation6-plugins \
    qtlocation6-qmlplugins \
    qtpositioning6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kcoreaddons6-qmlplugins \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    ca-certificates \
"

RRECOMMENDS:${PN}-qmlplugins:append = " \
    qtpositioning6-plugins \
    \
    breeze-icons6 \
"
