SUMMARY = "Screen locking and session authentication infrastructure for KDE Plasma"
DESCRIPTION = "KScreenLocker provides screen locking, session protection \
and user authentication for KDE Plasma workspaces. It integrates with \
session management, idle detection, power management and global keyboard \
shortcuts. It includes a graphical QML-based lock screen, PAM authentication \
workers and a System Settings module for configuring automatic locking, \
appearance and authentication behavior."

HOMEPAGE = "https://invent.kde.org/plasma/kscreenlocker"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "x11/base"

LICENSE = "GPL-2.0-or-later AND BSD-3-Clause AND BSD-2-Clause AND CC0-1.0 AND \
    LGPL-2.1-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "wayland systemd pam"

SRC_URI:append = " \
    file://0001-Remove-X11-specific-KKeyServer-dependency-from-globa.patch \
    file://kde.pam \
    file://kscreenlockerrc \
    file://kscreensaverrc \
"

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kcrash6 \
    kcmutils6-native \
    kio6 \
    kglobalaccel6 \
    kidletime6 \
    knotifications6 \
    solid6 \
    kwindowsystem6 \
    kxmlgui6 \
    ksvg6 \
    kpackage6 \
    \
    libplasma6 \
    layer-shell-qt6 \
    libkscreen6 \
    \
    libpam \
"

EXTRA_OECMAKE:append = " \
    -Dloginctl_EXECUTABLE=${bindir}/loginctl \
    -DKSCREENLOCKER_PAM_PASSWORD_SERVICE=kde \
"

do_install:append() {
    install -d -m 0755 ${D}${sysconfdir}/pam.d
    install -m 0644 ${UNPACKDIR}/kde.pam ${D}${sysconfdir}/pam.d/kde

    install -d -m 0755 ${D}${sysconfdir}/xdg
    install -m 0644 ${UNPACKDIR}/kscreenlockerrc ${D}${sysconfdir}/xdg/
    install -m 0644 ${UNPACKDIR}/kscreensaverrc ${D}${sysconfdir}/xdg/
}

RDEPENDS:${PN} += " \
    ${PN}-bin \
    systemd \
    qqc2-breeze-style6 \
"

FILES:${PN} += " \
    ${datadir}/ksmserver \
    ${KDE6_INSTALL_KNOTIFY6RCDIR}/ksmserver.notifyrc \
    ${KDE6_INSTALL_KCFGDIR}/kscreenlockersettings.kcfg \
"

CONFFILES:${PN} += " \
    ${sysconfdir}/pam.d/kde \
    ${sysconfdir}/xdg/kscreenlockerrc \
    ${sysconfdir}/xdg/kscreensaverrc \
"
