SUMMARY = "Remote desktop server and RDP library for KDE Plasma"
DESCRIPTION = "KRdp provides a Remote Desktop Protocol server and library \
for sharing graphical desktop sessions and enabling remote input. It \
integrates with KDE Plasma, PipeWire, FreeRDP and the XDG Desktop Portal, \
providing remote desktop configuration through System Settings, TLS \
certificate management and user authentication."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/krdp"
SECTION = "connectivity"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND \
    GPL-2.0-or-later AND LGPL-2.0-or-later AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6 systemd features_check

REQUIRED_DISTRO_FEATURES = "opengl pam systemd wayland"

PACKAGECONFIG[plasma-session] = "-DBUILD_PLASMA_SESSION=ON, -DBUILD_PLASMA_SESSION=OFF, wayland wayland-native qtwayland6-native plasma-wayland-protocols-kf6"

PACKAGECONFIG:append = " plasma-session"

DEPENDS:append = " \
    freerdp3 \
    libei \
    libpam \
    libxkbcommon \
    systemd \
    \
    qtdeclarative6 \
    qtwayland6 \
    \
    kirigami6-addons \
    qtkeychain \
    \
    kcmutils6-native \
    kcrash6 \
    kdbusaddons6 \
    kguiaddons6 \
    kstatusnotifieritem6 \
    \
    kpipewire6 \
"

RDEPENDS:${PN}:append = " \
    openssl-bin \
    xdg-desktop-portal \
    \
    kirigami6-addons-qmlplugins \
    kirigami6-qmlplugins \
    \
    xdg-desktop-portal-kde6 \
"

# ECM expects the systemd root directory when installing user presets.
KDE6_INSTALL_SYSTEMDUNITDIR = "${systemd_unitdir}"

FILES:${PN}:append = " ${KDE6_INSTALL_KCFGDIR}"

SYSTEMD_SERVICE:${PN} = "app-org.kde.krdpserver.service"
SYSTEMD_AUTO_ENABLE:${PN} = "disable"
