SUMMARY = "Core libraries and runtime components for KDE Plasma"
DESCRIPTION = "Libplasma provides the foundational libraries and runtime \
infrastructure for KDE Plasma workspaces. It includes C++ APIs and QML \
components for developing desktop shells, plasmoids, widgets and \
containments. The framework supports graphical themes, package loading, \
plugin management, workspace integration and Plasma-specific graphical \
controls shared across desktop and mobile environments."

HOMEPAGE = "https://invent.kde.org/plasma/libplasma"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"

LICENSE = "LGPL-2.1-only"

inherit plasma6
inherit features_check

REQUIRED_DISTRO_FEATURES = "opengl wayland"

SRC_URI:append = " \
    file://0001-no-left-over-x11.patch \
"

DEPENDS:append = " \
    wayland wayland-native \
    wayland-protocols \
    \
    qtdeclarative6 \
    qtwayland6 qtwayland6-native \
    qtsvg6 \
    qt5compat6 \
    \
    plasma-wayland-protocols-kf6 \
    \
    kglobalaccel6 \
    kguiaddons6 \
    kiconthemes6 \
    kio6 \
    kwindowsystem6 \
    knotifications6 \
    kpackage6 \
    kirigami6 \
    ksvg6 \
    kcolorscheme6 \
    kwidgetsaddons6 \
"

PACKAGECONFIG[activities] = "-DENABLE_ACTIVITIES=ON, -DENABLE_ACTIVITIES=OFF, plasma-activities6"
PACKAGECONFIG[gzip] = "-DGZIP_DESKTOPTHEME_SVG=ON, -DGZIP_DESKTOPTHEME_SVG=OFF, gzip-native"
PACKAGECONFIG[coverage] = "-DBUILD_COVERAGE=ON, -DBUILD_COVERAGE=OFF"
PACKAGECONFIG:append = " \
    activities \
    gzip \
"

FILES:${PN}:append = " ${datadir}/plasma/desktoptheme"
