SUMMARY = "Virtual globe, world atlas and geographical mapping library"
DESCRIPTION = "Marble provides a virtual globe and interactive world atlas, \
with offline map themes, geodata visualization, route planning, positioning, \
desktop and mobile mapping applications, and reusable Qt and QML mapping APIs."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=marble"
HOMEPAGE = "https://marble.kde.org/"
SECTION = "applications"
LICENSE = "Apache-2.0 AND BSD-3-Clause AND BSL-1.0 AND CC0-1.0 AND GFDL-1.2-no-invariants-or-later AND GPL-3.0-only \
    AND GPL-3.0-or-later AND LGPL-2.0-or-later AND LGPL-2.1-only AND LGPL-2.1-or-later AND LGPL-3.0-only AND MIT AND ODbL-1.0"

inherit rs6

PACKAGECONFIG[mobile] = "-DMOBILE=ON,-DMOBILE=OFF"
PACKAGECONFIG[touch] = "-DBUILD_TOUCH=ON,-DBUILD_TOUCH=OFF"
PACKAGECONFIG[qtandkde] = "-DBUILD_QT_AND_KDE=ON,-DBUILD_QT_AND_KDE=OFF"
PACKAGECONFIG[dbus] = "-DBUILD_WITH_DBUS=ON,-DBUILD_WITH_DBUS=OFF"
PACKAGECONFIG[apps] = "-DBUILD_MARBLE_APPS=ON,-DBUILD_MARBLE_APPS=OFF,kirigami6 kirigami6-addons"
PACKAGECONFIG[marble-tools] = "-DBUILD_MARBLE_TOOLS=ON,-DBUILD_MARBLE_TOOLS=OFF"
PACKAGECONFIG[marble-examples] = "-DBUILD_MARBLE_EXAMPLES=ON,-DBUILD_MARBLE_EXAMPLES=OFF"
PACKAGECONFIG[designer] = "-DWITH_DESIGNER_PLUGIN=ON,-DWITH_DESIGNER_PLUGIN=OFF,qttools6 qttools6-native"

PACKAGECONFIG[webengine] = "-DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebChannel=OFF -DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebEngineWidgets=OFF -DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebEngineQuick=OFF,-DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebChannel=ON -DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebEngineWidgets=ON -DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebEngineQuick=ON,qtwebengine6 qtwebchannel6"
PACKAGECONFIG[protobuf] = "-DCMAKE_DISABLE_FIND_PACKAGE_Protobuf=OFF -DProtobuf_PROTOC_EXECUTABLE=${STAGING_BINDIR_NATIVE}/protoc,-DCMAKE_DISABLE_FIND_PACKAGE_Protobuf=ON,protobuf protobuf-native abseil-cpp"
PACKAGECONFIG[gpsd] = "-DWITH_libgps=ON,-DWITH_libgps=OFF,gpsd"
PACKAGECONFIG[positioning] = "-DCMAKE_DISABLE_FIND_PACKAGE_Qt6Positioning=OFF,-DCMAKE_DISABLE_FIND_PACKAGE_Qt6Positioning=ON,qtpositioning6"
PACKAGECONFIG[aprs] = "-DCMAKE_DISABLE_FIND_PACKAGE_Perl=OFF,-DCMAKE_DISABLE_FIND_PACKAGE_Perl=ON,perl-native qtserialport6"
PACKAGECONFIG[phonon] = "-DWITH_Phonon4Qt6=ON,-DWITH_Phonon4Qt6=OFF,phonon-kf6"
PACKAGECONFIG[runner] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6Runner=OFF,-DCMAKE_DISABLE_FIND_PACKAGE_KF6Runner=ON,krunner6"
PACKAGECONFIG[plasma] = "-DWITH_Plasma=ON,-DWITH_Plasma=OFF,libplasma6"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
    kdoctools \
    \
    qtandkde \
    dbus \
    apps \
    protobuf \
    gpsd \
    positioning \
    aprs \
    phonon \
    runner \
    plasma \
    \
    ${@bb.utils.contains('DISTRO_FEATURES', 'webengine', 'webengine', '', d)} \
"

DEPENDS:append = " \
    zlib \
    shared-mime-info shared-mime-info-native \
    \
    qtsvg6 \
    qtdeclarative6 qtdeclarative6-native \
    qt5compat6 \
    \
    kcrash6 \
    kparts6 \
    kio6 \
"

EXTRA_OECMAKE:append = " \
    -DWITH_libshp=OFF \
    -DWITH_libwlocate=OFF \
    -DMARBLE_DATA_PATH=${datadir}/marble/data \
    -DMARBLE_DATA_INSTALL_PATH=${datadir}/marble/data \
    -DMARBLE_PLUGIN_PATH=${QT6_INSTALL_PLUGINSDIR}/marble \
    -DMARBLE_PLUGIN_INSTALL_PATH=${QT6_INSTALL_PLUGINSDIR}/marble \
    -DQT_PLUGINS_DIR=${QT6_INSTALL_PLUGINSDIR} \
    -DMARBLE_PRI_INSTALL_USE_QT_SYS_PATHS=OFF \
    -DMARBLE_PRI_INSTALL_DIR=${QT6_INSTALL_ARCHDATADIR}/mkspecs/modules \
"

PACKAGES =+ "${PN}-plasma"

RDEPENDS:${PN}-bin:append = " \
    ${PN}-plugins \
    ${PN}-qmlplugins \
    \
    qtdeclarative6-qmlplugins \
    qt5compat6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-qmlplugins \
    kirigami6-addons-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RDEPENDS:${PN}-qmlplugins:append = " \
    ${PN}-plugins \
"

RDEPENDS:${PN}-plugins:append = " \
    qtbase6-plugins \
    ${@bb.utils.contains('PACKAGECONFIG', 'positioning', 'qtpositioning6-plugins', '', d)} \
"

RDEPENDS:${PN}-plasma = " \
    ${PN}-qmlplugins \
    qtdeclarative6-qmlplugins \
    libplasma6-qmlplugins \
    plasma5support6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    ca-certificates \
    ${@bb.utils.contains('PACKAGECONFIG', 'plasma', '${PN}-plasma', '', d)} \
"

RRECOMMENDS:${PN}-plugins:append = " \
    ${@bb.utils.contains('PACKAGECONFIG', 'gpsd', 'gpsd gpsd-machine-conf', '', d)} \
"


FILES:${PN}:append = " \
    ${datadir}/kxmlgui6 \
    ${datadir}/plasma/plasmoids \
    ${datadir}/marble \
    ${KDE6_INSTALL_KCFGDIR}/marble.kcfg \
    ${KDE6_INSTALL_KXMLGUIDIR}/marble \
"

FILES:${PN}-plugins:append = " \
    ${QT6_INSTALL_PLUGINSDIR}/libmarble_part.so \
    ${QT6_INSTALL_PLUGINSDIR}/marble \
"

FILES:${PN}-plasma = " \
    ${datadir}/plasma/applets/org.kde.plasma.worldclock \
    ${datadir}/plasma/wallpapers/org.kde.plasma.worldmap \
"

FILES:${PN}-dev:append = " \
    ${QT6_INSTALL_ARCHDATADIR}/mkspecs/modules/qt_Marble.pri \
"
