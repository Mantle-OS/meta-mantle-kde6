SUMMARY = "Barcode scanner and QR code generator for Plasma"
DESCRIPTION = "Qrca provides a Kirigami-based interface for scanning \
barcodes using a camera or existing images and generating QR codes. \
It recognizes URLs, contact details and Wi-Fi network information, \
with optional NetworkManager integration for connecting to wireless networks."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/utilities/qrca"
SECTION = "utils"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND GPL-2.0-or-later AND GPL-3.0-or-later AND LGPL-2.0-or-later AND LGPL-2.1-or-later"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    networkmanager \
"

PACKAGECONFIG[networkmanager] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6NetworkManagerQt=OFF, \
                                -DCMAKE_DISABLE_FIND_PACKAGE_KF6NetworkManagerQt=ON, \
    networkmanager-qt6, \
    networkmanager \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    kcontacts6 \
    kcrash6 \
    kdbusaddons6 \
    kio6 \
    kirigami6 \
    knotifications6 \
    kservice6 \
    prison6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-plugins \
    qtmultimedia6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kconfig6-qmlplugins \
    kirigami6-qmlplugins \
    prison6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    \
    plasma-integration6 \
"
