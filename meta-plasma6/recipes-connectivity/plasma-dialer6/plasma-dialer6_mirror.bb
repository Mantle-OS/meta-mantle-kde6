SUMMARY = "Telephone dialer and call management for KDE Plasma Mobile"
DESCRIPTION = "Plasma Dialer provides a graphical interface for making \
and receiving telephone calls, managing call history, accessing contacts, \
blocking telephone numbers and processing USSD requests. It includes \
background telephony services, call audio routing, ringtone management \
and optional integration with the Plasma Wayland lockscreen."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma-mobile/plasma-dialer"
SECTION = "connectivity"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND GPL-2.0-or-later AND \
    LGPL-2.0-or-later AND LGPL-2.1-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6

# just here for the future of ofono
PACKAGECONFIG[modemmanager] = "-DMODEM_SUBSYSTEM=ModemManager, , modemmanager-qt6, modemmanager, ,"

PACKAGECONFIG[shell-overlay] = "-DDIALER_BUILD_SHELL_OVERLAY=ON, -DDIALER_BUILD_SHELL_OVERLAY=OFF, \
    wayland wayland-native \
    qtwayland6 qtwayland6-native \
    plasma-wayland-protocols-kf6 \
    kwindowsystem6 \
"
PACKAGECONFIG[tactile-feedback] = "-DCMAKE_DISABLE_FIND_PACKAGE_KTactileFeedback=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KTactileFeedback=ON, ktactilefeedback"

PACKAGECONFIG:append = " \
    modemmanager \
    tactile-feedback \
    ${@bb.utils.contains('DISTRO_FEATURES', 'wayland', 'shell-overlay', '', d)} \
"

DEPENDS:append = " \
    glib-2.0 \
    \
    qtdeclarative6 \
    qtmultimedia6 \
    \
    callaudiod \
    libphonenumber-cpp \
    \
    kirigami6-addons \
    \
    kcontacts6 \
    kcrash6 \
    kdbusaddons6 \
    kio6 \
    knotifications6 \
    kpeople6 \
"

RDEPENDS:${PN}:append = " \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-qmlplugins \
    qt5compat6-qmlplugins \
    \
    callaudiod \
    kirigami6-addons-qmlplugins \
    \
    kcontacts6-qmlplugins \
    kirigami6-qmlplugins \
    kpeople6-qmlplugins \
"

FILES:${PN}:append = " ${KDE6_INSTALL_KNOTIFY6RCDIR}"

