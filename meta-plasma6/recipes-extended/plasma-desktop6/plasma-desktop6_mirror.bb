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

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "kde_x11 systemd"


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

# missing scim
PACKAGECONFIG[kim-panel] = ",,, ibus gobject-introspection"

PACKAGECONFIG[x11] = ",,\
    libxcb \
    virtual/libx11 \
    libxkbfile \
    xkeyboard-config \
    libxkbcommon \
"

PACKAGECONFIG:append = " \
    kcm-tablet \
    baloo \
    sddm \
"

EXTRA_OECMAKE:append = " \
    -DCMAKE_DISABLE_FIND_PACKAGE_AccountsQt6=ON \
    -DCMAKE_DISABLE_FIND_PACKAGE_KAccounts6=ON \
"

# X11 remains required upstream by tastenbrett (keyboard preview).
# Do not gate these dependencies on kde_x11 until the source is patched.
DEPENDS:append = " \
    noto-color-emoji-unhinted \
    udevb systemd \
    \
    qt5compat6 \
    qtdeclarative6 qtdeclarative6-native \
    qtshadertools6 qtshadertools6-native \
    qtsvg6 \
    \
    polkit-qt6-1 \
    kirigami6-addons \
    \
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
    \
    plasma5support6 \
    libplasma6 \
    plasma-activities6 \
    plasma-activities-stats6 \
    \
    kcompletion6 \
    kdeclarative6 \
    kded6 \
    kirigami6 \
    kitemmodels6 \
    kservice6 \
    kwindowsystem6 \
    qqc2-desktop-style6 \
    solid6 \
    \
    ksysguard6 \
    kwin6 \
    plasma-workspace6 \
"

RDEPENDS:${PN}:append = " \
    gawk \
    xdg-user-dirs \
    xkeyboard-config \
    \
    qtdeclarative6-qmlplugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kcmutils6-qmlplugins \
    kdeclarative6-qmlplugins \
    kded6 \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
    ksvg6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
    \
    kpipewire6-qmlplugins \
    libplasma6-qmlplugins \
    plasma-pa6-qmlplugins \
    plasma-workspace6-qmlplugins \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
    ${KDE6_INSTALL_KCONFUPDATEDIR} \
    ${KDE6_INSTALL_KNOTIFY6RCDIR} \
    ${KDE6_INSTALL_APPDIR} \
    ${KDE6_INSTALL_METAINFODIR}/org.kde.plasmashell.metainfo.xml \
    ${KDE6_INSTALL_SYSCONFDIRAUTOSTARTDIR} \
    ${datadir}/plasma \
    ${datadir}/sddm/themes/breeze \
    ${datadir}/knsrcfiles \
    ${datadir}/kglobalaccel \
    ${datadir}/kcmkeys \
    ${datadir}/kcmmouse \
    ${datadir}/kcm_recentFiles \
    ${datadir}/kcmsolidactions \
"

FILES:${PN}-dev:remove = "${KDE6_INSTALL_METAINFODIR}"
