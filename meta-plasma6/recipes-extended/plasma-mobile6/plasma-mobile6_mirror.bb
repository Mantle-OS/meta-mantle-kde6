SUMMARY = "KDE Plasma shell for mobile and touchscreen devices"
DESCRIPTION = "Plasma Mobile provides a touch-oriented graphical shell \
for smartphones, tablets and other mobile devices. Built on KDE Plasma, \
KWin, Wayland and Kirigami, it provides mobile-oriented panels, application \
navigation, task switching, lock screen, quick settings, cellular and \
network integration, device-specific configuration and adaptive layouts \
for convergent mobile and desktop environments."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-mobile"
SECTION = "x11/wm"

LICENSE = "Apache-2.0 AND BSD-2-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND MIT AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND \
    LGPL-2.0-or-later AND LGPL-2.1-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "wayland"

SRC_URI:append = " file://0001-comment-out-xcb-can-not-find-others-using-it-yet.patch"

## Leaave these comments for now
# option(INSTALL_SYSTEMD_SERVICE "Install a systemd service file to start the session" OFF) This is good but also bad because it hardcodes tty1 as the default.
# Might want to turn this on by default but then let the users override as a file

## Pointless atm
# set(KF_IGNORE_PLATFORM_CHECK ON CACHE BOOL "Don't check platform that is being built on")

DEPENDS:append = " \
    wayland wayland-native \
    gobject-introspection libgudev \
    libepoxy \
    systemd udev \
    \
    qtdeclarative6 \
    qtwayland6 qtwayland6-native \
    \
    qcoro \
    \
    plasma-wayland-protocols-kf6 \
    \
    kglobalaccel6 \
    kio6 \
    kdbusaddons6 \
    kitemmodels6 \
    kservice6 \
    knotifications6 \
    modemmanager-qt6 \
    networkmanager-qt6 \
    kcmutils6-native \
    kpackage6 \
    kjobwidgets6 \
    kwindowsystem6 \
    kirigami6-addons \
    kirigami6 \
    \
    libplasma6 \
    plasma-activities6 \
    kscreen6 \
    kwayland6 \
    kpipewire6 \
    kwin6 \
    layer-shell-qt6 \
    plasma-workspace6 \
"

## Douvble check
RDEPENDS:${PN} += " \
    qtdeclarative6-qmlplugins \
    \
    kirigami6-qmlplugins \
    kirigami6-addons-qmlplugins \
    \
    kpipewire6-qmlplugins \
"

FILES:${PN}:append = " \
    ${datadir}/wayland-sessions \
    ${datadir}/polkit-1/actions \
    ${datadir}/plasma-mobile-apn-info \
    ${datadir}/plasma-mobile-device-presets \
    ${datadir}/kwin \
    ${datadir}/plasma \
    ${KDE6_INSTALL_KNOTIFY6RCDIR} \
"
