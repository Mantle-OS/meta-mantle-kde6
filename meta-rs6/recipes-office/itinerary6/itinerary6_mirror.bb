SUMMARY = "Itinerary and boarding pass management application"
DESCRIPTION = "A travel assistant for managing reservations, boarding passes, \
tickets and travel documents, with public transport information, indoor maps, \
journey planning and offline access to travel details."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/pim/itinerary"
SECTION = "applications"
LICENSE = "Apache-2.0 AND BSD-3-Clause AND CC0-1.0 AND LGPL-2.0-or-later"

inherit rs6

PACKAGECONFIG[crash] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6Crash=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6Crash=ON, kcrash6"
PACKAGECONFIG[metadata] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6FileMetaData=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6FileMetaData=ON, kfilemetadata6"
PACKAGECONFIG[thumbnailer] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6KIO=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6KIO=ON, kio6"
PACKAGECONFIG[location-sharing] = "-DCMAKE_DISABLE_FIND_PACKAGE_QuotientQt6=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_QuotientQt6=ON, libquotient"
PACKAGECONFIG[health-certificate] = "-DCMAKE_DISABLE_FIND_PACKAGE_KHealthCertificate=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KHealthCertificate=ON, khealthcertificate6"
PACKAGECONFIG[ical] = "-DCMAKE_DISABLE_FIND_PACKAGE_LibIcal=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_LibIcal=ON, libical"
PACKAGECONFIG[maplibre] = "-DCMAKE_DISABLE_FIND_PACKAGE_QMapLibre=OFF,-DCMAKE_DISABLE_FIND_PACKAGE_QMapLibre=ON,maplibre-native-qt"
PACKAGECONFIG:append = " \
    ki18n \
    kconfig \
    kcoreaddons \
    \
    crash \
    metadata \
    thumbnailer \
    location-sharing \
    health-certificate \
    maplibre \
"

DEPENDS:append = " \
    zlib \
    shared-mime-info-native \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtpositioning6 \
    qtlocation6 \
    qtmultimedia6 \
    \
    qtkeychain \
    qcoro \
    \
    kirigami6-addons \
    \
    kirigami6 \
    kcontacts6 \
    kcalendarcore6 \
    kholidays6 \
    kunitconversion6 \
    kmime6 \
    knotifications6 \
    kdbusaddons6 \
    kwindowsystem6 \
    kguiaddons6 \
    kitemmodels6 \
    prison6 \
    qqc2-desktop-style6 \
    \
    kpkpass6 \
    kitinerary6 \
    kpublictransport6 \
    kosmindoormap6 \
    kopeninghours6 \
"


RDEPENDS:${PN}-bin:append = " \
    qtdeclarative6-qmlplugins \
    qtpositioning6-qmlplugins \
    qtlocation6-qmlplugins \
    qtlocation6-plugins \
    qtmultimedia6-qmlplugins \
    qtmultimedia6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kirigami6-qmlplugins \
    kcontacts6-qmlplugins \
    kcalendarcore6-qmlplugins \
    kcoreaddons6-qmlplugins \
    ki18n6-qmlplugins \
    knotifications6-qmlplugins \
    kguiaddons6-qmlplugins \
    kitemmodels6-qmlplugins \
    prison6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
    \
    kpkpass6-qmlplugins \
    kpublictransport6-qmlplugins \
    kosmindoormap6-qmlplugins \
    kopeninghours6-qmlplugins \
    \
    ${@bb.utils.contains('PACKAGECONFIG', 'health-certificate', 'khealthcertificate6-qmlplugins', '', d)} \
    ${@bb.utils.contains('PACKAGECONFIG', 'location-sharing', 'libquotient-qmlplugins', '', d)} \
    ${@bb.utils.contains('PACKAGECONFIG', 'maplibre', 'maplibre-native-qt-plugins maplibre-native-qt-qmlplugins', '', d)} \
"



RRECOMMENDS:${PN}:append = " \
    ca-certificates \
    \
    powerdevil6 \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KNOTIFY6RCDIR}/itinerary.notifyrc \
"
