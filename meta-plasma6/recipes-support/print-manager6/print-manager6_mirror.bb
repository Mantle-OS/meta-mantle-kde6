SUMMARY = "Printer and print job management for KDE Plasma"
DESCRIPTION = "Plasma Print Manager provides graphical tools for \
discovering, configuring and managing printers and print queues. \
It integrates with KDE System Settings, the Plasma system tray and \
desktop notifications, providing access to CUPS printer configuration, \
print job management, consumable status and network printers. Optional \
PackageKit integration supports on-demand installation of additional \
printer configuration software."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/print-manager"
SECTION = "printing"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND \
    GPL-2.0-or-later AND LGPL-2.0-or-later AND \
    (GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI:append = " \
    file://0001-Fix-quoting-of-configurable-System-config-printer-pa.patch \
    file://0002-break-usertime-without-X11-support-in-KWindowSystem.patch \
"

inherit plasma6

PRINT_MANAGER_CUPS3_PROVIDER ?= "libcups3"
PRINT_MANAGER_SCP_PACKAGE ?= "system-config-printer"

PACKAGECONFIG[cups2] = "-DBUILD_WITH_CUPS3=OFF, , cups, , cups, cups3"

## this is broken needs upstream work
PACKAGECONFIG[cups3] = "-DBUILD_WITH_CUPS3=ON, , ${PRINT_MANAGER_CUPS3_PROVIDER}, , , cups2"

PACKAGECONFIG[packagekit] = "-DSCP_INSTALL=ON -DSCP_PACKAGE_NAME=${PRINT_MANAGER_SCP_PACKAGE}, \
    -DSCP_INSTALL=OFF -DCMAKE_DISABLE_FIND_PACKAGE_PackageKitQt6=ON, \
    packagekit-qt6, packagekit"

PACKAGECONFIG[samba] = ", -DCMAKE_DISABLE_FIND_PACKAGE_CupsSmb=ON, , smbclient"

PACKAGECONFIG:append = " \
    cups2 \
    packagekit \
    ${@bb.utils.contains('DISTRO_FEATURES', 'smbfs', 'samba', '', d)} \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    \
    kirigami6-addons \
    \
    kcmutils6-native \
    kconfigwidgets6 \
    kdbusaddons6 \
    kdeclarative6 \
    kio6 \
    kirigami6 \
    kitemmodels6 \
    knotifications6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    \
    libplasma6 \
"

RDEPENDS:${PN}:append = " \
    kconfig6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kdeclarative6-qmlplugins \
    kirigami6-qmlplugins \
    kirigami6-addons-qmlplugins \
    kitemmodels6-qmlplugins \
    libplasma6-qmlplugins \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KNOTIFY6RCDIR} \
    ${KDE6_INSTALL_LIBDIR}/libkcups.so \
"

FILES:${PN}-dev:remove = "${KDE6_INSTALL_LIBDIR}/lib*${SOLIBSDEV}"
