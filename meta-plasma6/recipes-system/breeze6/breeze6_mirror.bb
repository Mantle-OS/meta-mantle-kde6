SUMMARY = "Default graphical style, window decorations and cursor themes for KDE Plasma"
DESCRIPTION = "Breeze provides the default Qt application style and window \
decorations for KDE Plasma. It includes graphical controls, widget animations, \
color schemes, cursor themes, wallpapers and configuration modules. Breeze \
provides a consistent visual appearance across Qt Widgets, Qt Quick and \
KWin-managed application windows."

HOMEPAGE = "https://invent.kde.org/plasma/breeze"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "x11/themes"

LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://LICENSES/GPL-2.0-only.txt;md5=93e64b4a83c7e441e48bbdeeea05c977"

inherit plasma6

DEPENDS:append = " \
    kcmutils6-native \
    \
    qtsvg6 \
    \
    kcolorscheme6 \
    kconfigwidgets6 \
    kguiaddons6 \
    kiconthemes6 \
    kwindowsystem6 \
"

EXTRA_OECMAKE:append = " \
    -DBUILD_QT5=OFF \
    -DBUILD_QT6=ON \
"

PACKAGECONFIG[frameworkintegration] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6FrameworkIntegration=OFF, \
    -DCMAKE_DISABLE_FIND_PACKAGE_KF6FrameworkIntegration=ON, \
    frameworkintegration6 \
"

PACKAGECONFIG[quick] = "-DBUILD_WITH_QTQUICK=ON, -DBUILD_WITH_QTQUICK=OFF, qtdeclarative6"
PACKAGECONFIG[cursors] = "-DBUILD_CURSOR=ON, -DBUILD_CURSOR=OFF"
PACKAGECONFIG[decorations] = "-DWITH_DECORATIONS=ON, -DWITH_DECORATIONS=OFF, kdecoration6"
PACKAGECONFIG[wallpaper] = "-DWITH_WALLPAPERS=ON, -DWITH_WALLPAPERS=OFF"

PACKAGECONFIG:append = " \
    frameworkintegration \
    quick \
    cursors \
    decorations \
    wallpaper \
"

RDEPENDS:${PN} += " \
    breeze-icons6 \
"

FILES:${PN} += " \
    ${datadir}/kstyle \
    ${datadir}/QtCurve \
    ${datadir}/color-schemes \
    ${datadir}/wallpapers \
    ${datadir}/config.kcfg/breeze.kcfg \
    ${datadir}/config.kcfg/breeze-decoration.kcfg \
"
