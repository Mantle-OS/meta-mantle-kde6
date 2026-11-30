require kdeplasma-addons6.inc

SRC_URI:append = " file://0001-Support-an-externally-packaged-Kameleon-QMK-helper.patch"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "opengl wayland"

PACKAGECONFIG[icu] = "-DCMAKE_DISABLE_FIND_PACKAGE_ICU=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_ICU=ON, icu"
PACKAGECONFIG[webengine] = "-DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebEngineQuick=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebEngineQuick=ON, qtwebengine6, qtwebengine6-qmlplugins"

# Runtime functionality for individual Plasma applets.
PACKAGECONFIG[purpose] = ", , purpose6, purpose6"
PACKAGECONFIG[itemmodels] = ", , kitemmodels6, kitemmodels6-qmlplugins"
PACKAGECONFIG[kirigami-addons] = ", , kirigami6-addons, kirigami6-addons-qmlplugins"
PACKAGECONFIG[quick3d] = ", , qtquick3d6, qtquick3d6-qmlplugins"

PACKAGECONFIG:append = " \
    icu \
    ${@bb.utils.filter('DISTRO_FEATURES', 'webengine', d)} \
    purpose \
    itemmodels \
    kirigami-addons \
    quick3d \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    \
    kcmutils6-native \
    kconfigwidgets6 \
    kdbusaddons6 \
    kdeclarative6 \
    kglobalaccel6 \
    kguiaddons6 \
    kholidays6 \
    kio6 \
    kirigami6 \
    kjobwidgets6 \
    knewstuff6 \
    knotifications6 \
    kpackage6 \
    krunner6 \
    kservice6 \
    ksvg6 \
    kunitconversion6 \
    kwidgetsaddons6 \
    kxmlgui6 \
    sonnet6 \
    \
    libplasma6 \
"

EXTRA_OECMAKE:append = " -DUSE_SYSTEM_KAMELEON_QMK_HELPER=ON"

RDEPENDS:${PN}:append = " kameleon-qmk-helper"

FILES:${PN}:append = " \
    ${datadir}/plasma \
    ${datadir}/kwin \
    ${datadir}/knsrcfiles \
    ${datadir}/knotifications6 \
    ${datadir}/polkit-1/actions \
"

FILES:${PN}-plugins:append = " ${KDE6_INSTALL_QTPLUGINDIR}/plasmacalendarplugins"
