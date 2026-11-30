SUMMARY = "Bluetooth device management for KDE Plasma"
DESCRIPTION = "BlueDevil provides Bluetooth integration for the KDE Plasma \
desktop, including device discovery, pairing, connection management and \
file transfers. It includes a system tray applet, a System Settings module, \
a background service, device pairing and file transfer wizards, and KIO \
workers for browsing Bluetooth devices and remote files."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/bluedevil"
SECTION = "connectivity"

LICENSE = "BSD-2-Clause AND CC0-1.0 AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND \
    LGPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "bluetooth"

DEPENDS:append = " \
    shared-mime-info-native \
    \
    qtdeclarative6 \
    \
    bluez-qt6 \
    kcmutils6-native \
    kdbusaddons6 \
    kirigami6 \
    kio6 \
    kjobwidgets6 \
    knotifications6 \
    kservice6 \
    ksvg6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    \
    libplasma6 \
"

RDEPENDS:${PN}:append = " \
    bluez5 \
    bluez5-obex \
    \
    kdeclarative6-qmlplugins \
    kirigami6-qmlplugins \
"

FILES:${PN}:append = " \
    ${datadir}/bluedevilwizard \
    ${datadir}/remoteview \
    ${datadir}/plasma \
    ${KDE6_INSTALL_KCFGDIR} \
    ${KDE6_INSTALL_KNOTIFY6RCDIR} \
"
