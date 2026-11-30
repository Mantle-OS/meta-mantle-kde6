SUMMARY = "Oxygen desktop and application style for KDE Plasma"
DESCRIPTION = "Oxygen provides the classic KDE desktop visual style, \
including Qt application styling, native KWin window decorations, \
color schemes, cursor themes, Plasma desktop themes, global themes \
and wallpapers. It includes both Oxygen and Air visual styles."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/oxygen"
SECTION = "desktop"

LICENSE = "CC0-1.0 AND MIT AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND \
    LGPL-2.0-only AND LGPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI:append = " file://0001-Fix-Oxygen-decoration-builds-without-X11-support.patch"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "opengl"

PACKAGECONFIG[gzip-svg] = "-DGZIP_DESKTOPTHEME_SVG=ON, -DGZIP_DESKTOPTHEME_SVG=OFF, gzip-native"
PACKAGECONFIG[x11] = "-DCMAKE_DISABLE_FIND_PACKAGE_XCB=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_XCB=ON, libxcb"

PACKAGECONFIG:append = " \
    gzip-svg \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    \
    frameworkintegration6 \
    kcmutils6-native \
    kcompletion6 \
    kconfigwidgets6 \
    kguiaddons6 \
    kiconthemes6 \
    kservice6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    \
    kdecoration6 \
    libplasma6 \
"

EXTRA_OECMAKE:append = " \
    -DBUILD_QT5=OFF \
    -DBUILD_QT6=ON \
"

RRECOMMENDS:${PN}:append = " \
    oxygen-icons-kf6 \
    \
    oxygen-sounds6 \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_WALLPAPERDIR} \
    ${datadir}/color-schemes \
    ${datadir}/kstyle \
    ${datadir}/plasma \
"
