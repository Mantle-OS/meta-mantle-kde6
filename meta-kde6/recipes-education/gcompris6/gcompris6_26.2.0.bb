SUMMARY = "Interactive educational software suite for children"
DESCRIPTION = "GCompris is a comprehensive educational software suite \
designed for children aged 2 to 10. It provides interactive learning \
activities covering mathematics, literacy, science, geography, logic, \
memory, music and computer skills. The suite combines educational games \
with progressive difficulty levels and supports multilingual learning \
through keyboard, mouse and touchscreen interactions."

HOMEPAGE = "https://gcompris.net/"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "education"

LICENSE = "GPL-3.0-only"
LIC_FILES_CHKSUM = "file://LICENSES/GPL-3.0-only.txt;md5=49fc03046e56a282c0c743b5d3a55b7c"

inherit kde6-ecm kf6-packageconfig features_check
ANY_OF_DISTRO_FEATURES = "opengl wayland"

SRC_URI = "git://invent.kde.org/education/gcompris;nobranch=1;protocol=https"
SRCREV = "5e659cedb2ba815f776988bf77e61dba06edf055"

DEPENDS:append = " \
    qml-box2d \
    openssl \
    libogg \
    7zip-native \
    python3-native \
    git-native \
    qtdeclarative6 \
    qtmultimedia6 \
    qtsvg6 \
    qttools6-native \
    qtsensors6 \
    qtcharts6 \
    qtgraphs \
    qtquick3d6 qtquick3d6-native \
    ${@bb.utils.contains('DISTRO_FEATURES', 'wayland', 'qtwayland6', '', d)} \
    kcrash6 \
    kio6 \
    phonon-kf6 \
"

RDEPENDS:${PN} += " \
    qml-box2d \
"

PACKAGECONFIG[icu] = "-DSHIP_SYSTEM_ICU=ON, -DSHIP_SYSTEM_ICU=OFF, icu"
PACKAGECONFIG[compile-docs] = "-DCOMPILE_DOC=ON, -DCOMPILE_DOC=OFF"

PACKAGECONFIG[package] = "-DPACKAGE_GCOMPRIS=ON, -DPACKAGE_GCOMPRIS=OFF"

PACKAGECONFIG[server] = "-DBUILD_SERVER=ON, -DBUILD_SERVER=OFF"
PACKAGECONFIG[package-server] = "-DPACKAGE_SERVER=ON, -DPACKAGE_SERVER=OFF"

PACKAGECONFIG[rcc] = "-DWITH_RCC=ON, -DWITH_RCC=OFF, "

# option(WITH_DOWNLOAD "Internal download" ON)
PACKAGECONFIG[with-download] = "-DWITH_DOWNLOAD=ON, -DWITH_DOWNLOAD=OFF"

# set(GRAPHICAL_RENDERER "auto" CACHE STRING "Policy for choosing the renderer backend [opengl|software|auto]")
OVERRIDE_GRAPHICAL_RENDERER ?= "auto"
PACKAGECONFIG[override-graphical-renderer] = "-DOVERRIDE_GRAPHICAL_RENDERER=${OVERRIDE_GRAPHICAL_RENDERER},,"

PACKAGECONFIG[skip-translations] = "-DSKIP_TRANSLATIONS=ON, -DSKIP_TRANSLATIONS=OFF, "
PACKAGECONFIG[kiosk] = "-DWITH_KIOSK_MODE=ON, -DWITH_KIOSK_MODE=OFF"
PACKAGECONFIG[ubuntu-touch] = "-DUBUNTU_TOUCH=ON, -DUBUNTU_TOUCH=OFF"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    kauth \
    ki18n \
    server \
    rcc \
"

EXTRA_OECMAKE:append = " \
    -DUSE_16KB_PAGESIZE=OFF \
    -DBUILD_STANDALONE=OFF \
    -DQML_BOX2D_MODULE=system \
    -DQML_BOX2D_LIBRARY=${STAGING_DIR_HOST}${QT6_INSTALL_QMLDIR}/Box2D/libqmlbox2d.so \
"

FILES:${PN} += " \
    ${datadir}/gcompris-qt/rcc \
    ${datadir}/gcompris-qt/translations \
    ${datadir}/metainfo \
"
