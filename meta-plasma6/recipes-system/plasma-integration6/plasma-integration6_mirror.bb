SUMMARY = "Qt platform integration for KDE Plasma"
DESCRIPTION = "Plasma Integration provides Qt platform theme plugins that \
integrate Qt applications with KDE Plasma desktop environments. It supports \
system color schemes, fonts, icon themes, native file dialogs, application \
launching, notification area icons, cursor themes and graphical settings. \
It also provides integration with Wayland, XDG Desktop Portal and optional \
X11 environments."

HOMEPAGE = "https://invent.kde.org/plasma/plasma-integration"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND GPL-2.0-only AND GPL-3.0-only AND LGPL-2.0-only AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND (LGPL-2.0-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "wayland"

DEPENDS:append = " \
    wayland wayland-native \
    \
    qtdeclarative6 \
    qtwayland6 qtwayland6-native \
    \
    plasma-wayland-protocols-kf6 \
    \
    kcolorscheme6 \
    kguiaddons6 \
    kiconthemes6 \
    kio6 \
    knotifications6 \
    kstatusnotifieritem6 \
    kwindowsystem6 \
"

PACKAGECONFIG[x11] = "-DWITH_X11=ON, -DWITH_X11=OFF, libxcb virtual/libx11 libxcursor"
PACKAGECONFIG[noto-sans] = ",,,, \
    noto-sans-hinted-regular \
    noto-sans-hinted-regularitalic \
    noto-sans-hinted-bold \
    noto-sans-hinted-bolditalic \
"
PACKAGECONFIG[noto-color-emoji] = ",,,,noto-color-emoji-unhinted"
PACKAGECONFIG[font-hack] = ",,,,fonthack"
PACKAGECONFIG[xdg-desktop-portal-kde] = ",,,,xdg-desktop-portal-kde6"

PACKAGECONFIG:append = " \
    noto-sans \
    noto-color-emoji \
    font-hack \
    xdg-desktop-portal-kde \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
"

RDEPENDS:${PN} += " \
    perl \
"

EXTRA_OECMAKE:append = " \
    -DBUILD_QT5=OFF \
    -DBUILD_QT6=ON \
    -DCMAKE_DISABLE_FIND_PACKAGE_FontNotoSans=ON \
    -DCMAKE_DISABLE_FIND_PACKAGE_FontNotoColorEmoji=ON \
    -DCMAKE_DISABLE_FIND_PACKAGE_FontHack=ON \
    -DCMAKE_DISABLE_FIND_PACKAGE_XDGDesktopPortalKDE=ON \
"
