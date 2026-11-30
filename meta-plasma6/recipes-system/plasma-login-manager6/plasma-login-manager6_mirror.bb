SUMMARY = "Display and session manager for KDE Plasma"
DESCRIPTION = "Plasma Login Manager provides graphical user authentication \
and desktop session management for KDE Plasma. It includes a Wayland-based \
greeter, wallpaper integration, PAM authentication, systemd-logind session \
management and a System Settings module for configuring login behavior."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-login-manager"
SECTION = "x11/displaymanagers"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND \
    GPL-2.0-or-later AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6 systemd features_check

REQUIRED_DISTRO_FEATURES = "opengl pam systemd wayland x11"

# Explicitly select an upstream PAM profile when enabling pam-config.
PLASMALOGIN_PAM_OS_CONFIGURATION ?= ""

PACKAGECONFIG[pam-config] = "-DINSTALL_PAM_CONFIGURATION=ON -DPAM_OS_CONFIGURATION=${PLASMALOGIN_PAM_OS_CONFIGURATION}, -DINSTALL_PAM_CONFIGURATION=OFF"

# TODO: Provide Mantle-specific PAM configuration.

DEPENDS:append = " \
    libpam \
    libxau \
    systemd \
    virtual/libx11 \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtshadertools6 qtshadertools6-native \
    \
    kcmutils6-native \
    kdbusaddons6 \
    kio6 \
    kpackage6 \
    kservice6 \
    kwindowsystem6 \
    \
    layer-shell-qt6 \
    libkscreen6 \
    libplasma6 \
    plasma-workspace6 \
"

EXTRA_OECMAKE:append = " \
    -DPAM_CONFIG_DIR=${sysconfdir}/pam.d \
    -DLOGIN_DEFS_PATH=${sysconfdir}/login.defs \
"

RDEPENDS:${PN}:append = " \
    ${PN}-bin \
    dbus \
    polkit \
    \
    kwin6 \
    plasma-workspace6 \
"

RRECOMMENDS:${PN}:append = " plasma-keyboard6"

SYSTEMD_SERVICE:${PN} = "plasmalogin.service"
SYSTEMD_AUTO_ENABLE:${PN} = "disable"

FILES:${PN}:append = " \
    ${datadir}/plasmalogin \
    ${datadir}/polkit-1/actions \
    ${nonarch_libdir}/sysusers.d/plasmalogin.conf \
    ${nonarch_libdir}/tmpfiles.d/plasmalogin.conf \
    ${sysconfdir}/pam.d/plasmalogin* \
"
