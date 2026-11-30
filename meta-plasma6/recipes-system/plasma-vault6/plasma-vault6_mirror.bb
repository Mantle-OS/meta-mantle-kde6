SUMMARY = "Encrypted filesystem vault management for KDE Plasma"
DESCRIPTION = "Plasma Vault provides a graphical interface and background \
services for creating, mounting and managing encrypted filesystem vaults. \
It integrates with the Plasma system tray, KDE Activities and file managers, \
supporting on-demand access to encrypted data, automatic locking and \
optional network isolation through NetworkManager. Encryption is provided \
by external filesystem encryption backends."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-vault"
SECTION = "security"

LICENSE = "CC0-1.0 AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI:append = " \
    file://0001-Add-configurable-EncFS-major-version-support.patch \
"

inherit plasma6

PACKAGECONFIG[networkmanager] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6NetworkManagerQt=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6NetworkManagerQt=ON, networkmanager-qt6"
PACKAGECONFIG[encfs2] = "-DENCFS_VERSION=2, , , encfs, , encfs1"
PACKAGECONFIG[encfs1] = "-DENCFS_VERSION=1, , , encfs, , encfs2"
PACKAGECONFIG[cryfs] = ", , , cryfs"
PACKAGECONFIG[gocryptfs] = ", , , gocryptfs"

PACKAGECONFIG:append = " \
    networkmanager \
    encfs2 \
    cryfs \
    gocryptfs \
"

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kdbusaddons6 \
    kitemmodels6 \
    kio6 \
    kservice6 \
    \
    libplasma6 \
    libksysguard6 \
    plasma-activities6 \
"

RDEPENDS:${PN}:append = " \
    bash \
    fuse3-utils \
    lsof \
"

FILES:${PN}:append = " ${datadir}/plasma"
