SUMMARY = "KDE Plasma Wayland compositor and window manager"
DESCRIPTION = "KWin provides the Wayland compositor and window management \
infrastructure for KDE Plasma. It manages application windows, display \
outputs, input devices, graphical effects, virtual desktops, activities, \
window decorations and desktop compositing. It supports DRM/KMS display \
backends, hardware-accelerated rendering, color management, HDR, variable \
refresh rates, screen locking, PipeWire-based screen sharing and optional \
Xwayland compatibility for legacy X11 applications."

HOMEPAGE = "https://invent.kde.org/plasma/kwin"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "x11/wm"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND MIT AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND \
    LGPL-2.0-only AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI:append = " \
    file://kwinrc \
    file://0001-Install-the-native-Wayland-scanner-executable.patch \
    file://0002-Add-argument-for-kwin_wayland_wrapper-and-its-plasma.patch \
"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES:class-target = "opengl wayland systemd"
REQUIRED_DISTRO_FEATURES:class-native = "opengl wayland"

DEPENDS:class-target = " \
    ${PN}-native \
    \
    qt5compat6 \
    qtdeclarative6 \
    qtwayland6 qtwayland6-native \
    qtsvg6 \
    qttools6 \
    \
    plasma-wayland-protocols-kf6 \
    \
    kcolorscheme6 \
    kcrash6 \
    kdbusaddons6 \
    kglobalaccel6 \
    kguiaddons6 \
    kidletime6 \
    kpackage6 \
    kservice6 \
    ksvg6 \
    kirigami6 \
    kwidgetsaddons6 \
    \
    kwindowsystem6 \
    kwayland6 \
    knighttime6 \
    libplasma6 \
    kdecoration6 \
    \
    virtual/egl \
    virtual/libgbm \
    libdrm \
    vulkan-headers \
    vulkan-loader \
    wayland wayland-native \
    wayland-protocols \
    \
    libxkbcommon \
    libinput \
    libxcvt \
    libcanberra \
    libepoxy \
    lcms \
    hwdata \
    libcap libcap-native \
    systemd \
    libdisplay-info \
    pipewire \
"

DEPENDS:class-native = " \
    qtbase6-native \
    ecm-kf6-native \
"

PACKAGECONFIG[decorations] = "-DKWIN_BUILD_DECORATIONS=ON, -DKWIN_BUILD_DECORATIONS=OFF,,,"
PACKAGECONFIG[breeze-decorations] = ",,,,breeze6"
PACKAGECONFIG[aurorae-decorations] = ",,,,aurorae6"

PACKAGECONFIG[kcms] = "-DKWIN_BUILD_KCMS=ON, -DKWIN_BUILD_KCMS=OFF, \
    kdeclarative6 \
    kcmutils6 kcmutils6-native \
    knewstuff6 \
    kservice6 \
    kxmlgui6 \
"

PACKAGECONFIG[notifications] = "-DKWIN_BUILD_NOTIFICATIONS=ON, -DKWIN_BUILD_NOTIFICATIONS=OFF, knotifications6"
PACKAGECONFIG[screen-locker] = "-DKWIN_BUILD_SCREENLOCKER=ON, -DKWIN_BUILD_SCREENLOCKER=OFF, kscreenlocker6"
PACKAGECONFIG[tabbox] = "-DKWIN_BUILD_TABBOX=ON, -DKWIN_BUILD_TABBOX=OFF"
PACKAGECONFIG[global-shortcuts] = "-DKWIN_BUILD_GLOBALSHORTCUTS=ON, -DKWIN_BUILD_GLOBALSHORTCUTS=OFF, kglobalacceld6"
PACKAGECONFIG[runners] = "-DKWIN_BUILD_RUNNERS=ON, -DKWIN_BUILD_RUNNERS=OFF"
PACKAGECONFIG[overview] = "-DKWIN_BUILD_OVERVIEW=ON, -DKWIN_BUILD_OVERVIEW=OFF, krunner6, milou6-qmlplugins kcmutils6-qmlplugins"
PACKAGECONFIG[activities] = "-DKWIN_BUILD_ACTIVITIES=ON, -DKWIN_BUILD_ACTIVITIES=OFF, plasma-activities6"

PACKAGECONFIG[eis] = "-DKWIN_BUILD_EIS=ON, -DKWIN_BUILD_EIS=OFF, libei"
PACKAGECONFIG[gamecontroller] = "-DKWIN_BUILD_GAMECONTROLLER=ON, -DKWIN_BUILD_GAMECONTROLLER=OFF, libevdev"

PACKAGECONFIG[accessibility] = "-DKWIN_BUILD_QACCESSIBILITYCLIENT=ON, -DKWIN_BUILD_QACCESSIBILITYCLIENT=OFF, libqaccessibilityclient"

PACKAGECONFIG[x11] = "-DKWIN_BUILD_X11=ON -DXwayland_EXECUTABLE=${bindir}/Xwayland, \
                      -DKWIN_BUILD_X11=OFF, \
    virtual/libx11 libxcb xcb-util-cursor  xcb-util-keysyms  xcb-util-wm  libxi xwayland, \
  xwayland \
"

PACKAGECONFIG:append:class-target = " \
    accessibility \
    decorations breeze-decorations aurorae-decorations \
    kcms \
    notifications \
    screen-locker \
    tabbox \
    global-shortcuts \
    runners \
    overview \
    activities \
    eis \
    gamecontroller \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
"

OECMAKE_SOURCEPATH:class-native = "${S}/src/wayland/tools"
EXTRA_OECMAKE:append:class-target = " \
    -DQTWAYLANDSCANNER_KDE_EXECUTABLE=${STAGING_DIR_NATIVE}/${bindir}/qtwaylandscanner_kde \
"

FILES_SOLIBSDEV = ""

RDEPENDS:${PN}:append:class-target = " \
    qtwayland6-plugins \
    kirigami6-qmlplugins \
    libplasma6-qmlplugins \
    hwdata \
    perl \
"

FILES:${PN} += " \
    ${libdir}/kconf_update_bin \
    ${datadir}/krunner \
    ${datadir}/kwin-wayland \
    ${datadir}/kconf_update \
    ${datadir}/config.kcfg \
    ${datadir}/knotifications6 \
    ${datadir}/knsrcfiles \
    ${datadir}/kwin \
"

BBCLASSEXTEND = "native"
