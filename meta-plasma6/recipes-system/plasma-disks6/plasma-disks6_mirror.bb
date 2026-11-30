SUMMARY = "Storage device health monitoring for KDE Plasma"
DESCRIPTION = "Plasma Disks monitors the health of S.M.A.R.T.-capable \
storage devices and notifies users of potential hardware failures. \
It integrates with KDE Solid for device discovery, KNotifications for \
health alerts and the Plasma Info Center for displaying drive health \
information. Privileged device queries are performed through KAuth \
using the smartctl utility provided by smartmontools."

HOMEPAGE = "https://invent.kde.org/plasma/plasma-disks"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "admin"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND FSFAP AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kdbusaddons6 \
    knotifications6 \
    solid6 \
    kservice6 \
    kio6 \
    kcmutils6-native \
"

PACKAGECONFIG[simulation] = "-DWITH_SIMULATION=ON, -DWITH_SIMULATION=OFF"

RDEPENDS:${PN} += " \
    smartmontools \
    kded6 \
"

FILES:${PN} += " \
    ${datadir}/metainfo \
    ${datadir}/knotifications6 \
    ${datadir}/polkit-1 \
"
