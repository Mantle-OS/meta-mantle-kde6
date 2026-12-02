SUMMARY = "KDE Plasma desktop shell and configuration modules"
DESCRIPTION = "Plasma Desktop provides the desktop shell, panels, application \
launchers, task management applets and desktop containments for KDE Plasma. \
It also provides system settings modules for input devices, keyboard layouts, \
accessibility, activities, shortcuts and desktop behavior."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-desktop"
SECTION = "kde"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND \
    GFDL-1.2-or-later AND GPL-2.0-or-later AND \
    LGPL-2.0-only AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND \
    MIT AND Unicode-DFS-2016 AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"


SRC_URI:append = " \
    file://0001-fisrt-commit-on-no-x11-desktop.patch \
    file://0002-comeback-add-check-functions-unclude-in-ConfigureChe.patch \
"

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "wayland opengl pam polkit systemd"

PACKAGECONFIG[kcm-tablet] = "-DBUILD_KCM_TABLET=ON, -DBUILD_KCM_TABLET=OFF, \
    libcanberra \
    libwacom \
    wayland wayland-native \
    wayland-protocols \
    qtwayland6 qtwayland6-native \
"

PACKAGECONFIG[gamecontroller] = "-DCMAKE_DISABLE_FIND_PACKAGE_SDL2=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_SDL2=ON, virtual/libsdl2 udev"
PACKAGECONFIG[baloo] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6Baloo=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6Baloo=ON, baloo6"
PACKAGECONFIG[packagekit] = "-DCMAKE_DISABLE_FIND_PACKAGE_PackageKitQt6=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_PackageKitQt6=ON, packagekit-qt6"
PACKAGECONFIG[glib2] = ",,glib-2.0"
PACKAGECONFIG[sddm] = "-DINSTALL_SDDM_THEME=ON,-DINSTALL_SDDM_THEME=ON"

# PACKAGECONFIG[kim-panel] = ",,, ibus gobject-introspection"
PACKAGECONFIG[x11] = "-DBUILD_X11=ON, -DBUILD_X11=OFF, \
    libxcb \
    virtual/libx11 \
    libxkbfile \
"

PACKAGECONFIG:append = " \
    kcm-tablet \
    baloo \
    sddm \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
"

EXTRA_OECMAKE:append = " \
    -DCMAKE_DISABLE_FIND_PACKAGE_AccountsQt6=ON \
    -DCMAKE_DISABLE_FIND_PACKAGE_KAccounts6=ON \
"

DEPENDS:append = " \
    xkeyboard-config \
    libxkbcommon \
    \
    qt5compat6 \
    qtdeclarative6 qtdeclarative6-native \
    qtshadertools6 qtshadertools6-native \
    qtsvg6 \
    \
    polkit-qt6-1 \
    kirigami6-addons \
    \
    kauth6 \
    kcrash6 \
    kcmutils6 kcmutils6-native \
    knewstuff6 \
    kio6 \
    knotifications6 \
    knotifyconfig6 \
    attica6 \
    krunner6 \
    kglobalaccel6 \
    kguiaddons6 \
    kdbusaddons6 \
    kwidgetsaddons6 \
    kcodecs6 \
    sonnet6 \
    kpackage6 \
    kiconthemes6 \
    kxmlgui6 \
    ksvg6 \
    kitemviews6 \
    kitemmodels6 \
    kservice6 \
    kwindowsystem6 \
    solid6 \
    kded6 \
    \
    kpipewire6 \
    plasma5support6 \
    libplasma6 \
    plasma-activities6 \
    plasma-activities-stats6 \
    libksysguard6 \
    kscreenlocker6 \
    kwin6 \
    plasma-workspace6 \
    ${@bb.utils.contains('PACKAGECONFIG', 'x11', 'kcompletion6', '', d)} \
"

RDEPENDS:${PN}:append = " \
    bash \
    gawk \
    dbus-tools \
    xdg-user-dirs \
    xkeyboard-config \
    noto-color-emoji-unhinted \
    \
    qtdeclarative6-qmlplugins \
    qt5compat6-qmlplugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kconfig6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kcmutils6-qmlplugins \
    kdeclarative6-qmlplugins \
    kiconthemes6-qmlplugins \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
    knewstuff6-qmlplugins \
    ksvg6-qmlplugins \
    kwindowsystem6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
    qqc2-desktop-style6-bin \
    kio6-plugins \
    kded6 kded6-bin \
    \
    kpipewire6-qmlplugins \
    libplasma6-qmlplugins \
    plasma5support6-qmlplugins \
    plasma-activities6-qmlplugins \
    plasma-pa6-qmlplugins \
    kactivitymanagerd6 kactivitymanagerd6-bin \
    kscreenlocker6-bin \
    kscreenlocker6-qmlplugins \
    kwin6-bin \
    plasma-workspace6-bin \
    plasma-workspace6-plugins \
    plasma-workspace6-qmlplugins \
    \
    ${@bb.utils.contains('PACKAGECONFIG', 'baloo', 'baloo6-bin baloo6-qmlplugins', '', d)} \
    ${@bb.utils.contains('PACKAGECONFIG', 'x11', 'setxkbmap xkbcomp', '', d)} \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
    ${KDE6_INSTALL_KCONFUPDATEDIR} \
    ${KDE6_INSTALL_KNOTIFY6RCDIR} \
    ${KDE6_INSTALL_APPDIR} \
    ${KDE6_INSTALL_METAINFODIR}/org.kde.plasmashell.metainfo.xml \
    ${KDE6_INSTALL_SYSCONFDIRAUTOSTARTDIR} \
    ${datadir}/plasma \
    ${datadir}/knsrcfiles \
    ${datadir}/kglobalaccel \
    ${datadir}/kcmkeys \
    ${datadir}/kcmmouse \
    ${datadir}/kcm_recentFiles \
    ${datadir}/kcmsolidactions \
    ${datadir}/solid/devices \
"

PACKAGES =+ "sddm-breeze-theme"
SUMMARY:sddm-breeze-theme = "Breeze login theme for SDDM"
DESCRIPTION:sddm-breeze-theme = "The KDE Plasma Breeze login theme for SDDM, \
providing user authentication, session selection, keyboard layout selection, \
virtual keyboard integration and system power controls."
FILES:sddm-breeze-theme = " ${datadir}/sddm/themes/breeze"
RDEPENDS:sddm-breeze-theme = " \
    qtdeclarative6-qmlplugins \
    qt5compat6-qmlplugins \
    \
    sddm \
    \
    breeze-icons6 \
    kirigami6-qmlplugins \
    \
    breeze6 \
    libplasma6-qmlplugins \
    plasma-workspace6-qmlplugins \
"

RRECOMMENDS:sddm-breeze-theme = " \
    qtvirtualkeyboard6-qmlplugins \
"
