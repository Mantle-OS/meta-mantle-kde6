SUMMARY = "Core workspace and desktop shell infrastructure for KDE Plasma"
DESCRIPTION = "Plasma Workspace provides the core graphical workspace \
infrastructure for KDE Plasma environments. It includes the Plasma shell, \
session initialization and management, desktop containment infrastructure, \
application launchers, task management, notification services, system tray, \
clipboard management, wallpaper support, configuration modules and KRunner \
integration. It provides shared libraries and runtime services used by \
Plasma Desktop, Plasma Mobile and other Plasma-based environments."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-workspace"
SECTION = "desktop"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND ISC AND MIT AND CC0-1.0 AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND \
    LGPL-2.0-only AND LGPL-2.0-or-later AND \
    LGPL-2.1-or-later AND LGPL-3.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI:append = " \
    file://0001-init-x11-removal-for-kcms-colors-and-logout-greeter.patch \
    file://0002-Klipper-Remove-unused-netwm-header.patch \
    file://0003-second-pass-for-x11-extras-and-unuse-x11-extras.patch \
    file://0004-kwindowinfo-guard-against-non-x11-builds-in-menu-imp.patch \
    file://0005-kstartupinfo-gaurd-against-non-x11-builds.patch \
    file://0006-update-around-the-KUserTimestamp-in-soliduiserver-so.patch \
    file://0007-cross-compile-on-QTPATHS_PATH-allow-for-cache-on-the.patch \
"

inherit plasma6 systemd features_check

REQUIRED_DISTRO_FEATURES = "wayland systemd"

PACKAGECONFIG[sddm-wayland-session] = "-DINSTALL_SDDM_WAYLAND_SESSION=ON, -DINSTALL_SDDM_WAYLAND_SESSION=OFF"

PACKAGECONFIG[x11] = "-DWITH_X11=ON -DBUILD_xembed-sni-proxy=ON, \
    -DWITH_X11=OFF -DBUILD_xembed-sni-proxy=OFF, \
    virtual/libx11 \
    libice \
    libsm \
    libxau \
    libxcursor \
    libxfixes \
    libxft \
    libxrender \
    libxtst \
    libxcb \
    libxrandr \
    xcb-util \
    xcb-util-cursor \
    xcb-util-image \
    xcb-util-renderutil \
    xcb-util-wm \
"

PACKAGECONFIG[flatpak] = ",,flatpak"

PACKAGECONFIG[camera-indicator] = "-DBUILD_CAMERAINDICATOR=ON, -DBUILD_CAMERAINDICATOR=OFF, pipewire"

PACKAGECONFIG[networkmanager] = "-DBUILD_GEOTIMEZONED=ON, -DBUILD_GEOTIMEZONED=OFF, networkmanager-qt6"

PACKAGECONFIG[user-feedback] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6UserFeedback=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6UserFeedback=ON, kuserfeedback6"

PACKAGECONFIG[baloo] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6Baloo=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6Baloo=ON, baloo6"

PACKAGECONFIG[fontconfig] = "-DCMAKE_DISABLE_FIND_PACKAGE_Fontconfig=OFF -DCMAKE_DISABLE_FIND_PACKAGE_Freetype=OFF, \
    -DCMAKE_DISABLE_FIND_PACKAGE_Fontconfig=ON -DCMAKE_DISABLE_FIND_PACKAGE_Freetype=ON, \
    fontconfig freetype"

PACKAGECONFIG[package-kit-qt6] = "-DCMAKE_DISABLE_FIND_PACKAGE_PackageKitQt6=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_PackageKitQt6=ON, packagekit-qt6"

PACKAGECONFIG[appstream] = "-DCMAKE_DISABLE_FIND_PACKAGE_AppStreamQt=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_AppStreamQt=ON, appstream"

PACKAGECONFIG[kexiv2-kf6] = "-DCMAKE_DISABLE_FIND_PACKAGE_KExiv2Qt6=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KExiv2Qt6=ON, libkexiv2-kf6"

PACKAGECONFIG[glibc-locale] = "-DGLIBC_LOCALE=ON, -DGLIBC_LOCALE=OFF"

PACKAGECONFIG[locale-gen] = "-DGLIBC_LOCALE_GEN=ON, -DGLIBC_LOCALE_GEN=OFF, polkit-qt6-1, polkit, , locale-pregenerated"

PACKAGECONFIG[locale-pregenerated] = "-DGLIBC_LOCALE_PREGENERATED=ON, -DGLIBC_LOCALE_PREGENERATED=OFF, , , , locale-gen"

PACKAGECONFIG:append = " \
    flatpak \
    camera-indicator \
    networkmanager \
    user-feedback \
    baloo \
    fontconfig \
    package-kit-qt6 \
    kexiv2-kf6 \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'wayland', 'sddm-wayland-session', '', d)} \
    ${@bb.utils.contains('TCLIBC', 'glibc', 'glibc-locale', '', d)} \
"

DEPENDS:append = " \
    dbus \
    icu \
    libcanberra \
    libxcrypt \
    libxkbcommon \
    systemd \
    wayland wayland-native \
    wayland-protocols \
    zlib \
    \
    qtdeclarative6 \
    qtlocation6 \
    qtpositioning6 \
    qtshadertools6 qtshadertools6-native \
    qtsvg6 \
    qtwayland6 qtwayland6-native \
    \
    qcoro \
    libqalculate \
    \
    plasma-wayland-protocols-kf6 \
    \
    karchive6 \
    kbookmarks6 \
    kcmutils6-native \
    kcolorscheme6 \
    kcompletion6 \
    kconfigwidgets6 \
    kcrash6 \
    kdbusaddons6 \
    kdeclarative6 \
    kded6 \
    kglobalaccel6 \
    kguiaddons6 \
    kholidays6 \
    kiconthemes6 \
    kidletime6 \
    kio6 \
    kitemmodels6 \
    kjobwidgets6 \
    knewstuff6 \
    knotifications6 \
    kpackage6 \
    kparts6 \
    krunner6 \
    kservice6 \
    kstatusnotifieritem6 \
    ksvg6 \
    ktexteditor6 \
    ktextwidgets6 \
    kwallet6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    kxmlgui6 \
    prison6 \
    solid6 \
    \
    knighttime6 \
    kscreen6 \
    kscreenlocker6 \
    kwayland6 \
    kwin6 \
    layer-shell-qt6 \
    libplasma6 \
    libksysguard6 \
    plasma-activities6 \
    plasma-activities-stats6 \
    union6 \
"

RDEPENDS:${PN}:append = " python3-core"

RRECOMMENDS:${PN}:append = " \
    accountsservice \
    iso-codes \
    \
    kirigami6 \
    kirigami6-addons \
    kquickcharts6 \
    \
    kio-fuse \
    kio-extras6 \
    ${@bb.utils.contains('PACKAGECONFIG', 'camera-indicator', 'kpipewire6-qmlplugins', '', d)} \
"

EXTRA_OECMAKE:append = " \
    -DUBUNTU_PACKAGEKIT=OFF \
    -DWITH_X11_SESSION=OFF \
    -DQTPATHS_PATH=${QT6_INSTALL_BINDIR}/qtpaths \
"

FILES:${PN}:append = " \
    ${datadir}/krunner \
    ${datadir}/metainfo \
    ${datadir}/solid \
    ${datadir}/kstyle \
    ${datadir}/kconf_update \
    ${datadir}/config.kcfg \
    ${datadir}/zsh \
    ${datadir}/knotifications6 \
    ${datadir}/polkit-1 \
    ${datadir}/wayland-sessions \
    ${datadir}/plasma \
    ${datadir}/knsrcfiles \
    ${datadir}/applications \
    ${datadir}/plasma5support \
    ${datadir}/xdg-desktop-portal \
    ${datadir}/kio_desktop \
    ${datadir}/timezonefiles \
    ${datadir}/desktop-directories \
    ${datadir}/kglobalaccel \
    \
    ${sysconfdir}/xdg \
    ${libdir}/kconf_update_bin \
    ${prefix}/lib/sddm/sddm.conf.d \
"

FILES:${PN}-plugins:append = " ${KDE6_INSTALL_QTPLUGINDIR}/plasmacalendarplugins"
