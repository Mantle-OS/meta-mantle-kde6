SUMMARY = "Two-factor authentication code generator for Plasma"
DESCRIPTION = "Keysmith provides a Kirigami-based interface for managing \
two-factor authentication accounts and generating time-based and \
counter-based one-time passwords. It supports QR code enrollment, \
account import and encrypted local storage."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/utilities/keysmith"
SECTION = "utils"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND GPL-3.0-or-later AND LGPL-2.1-or-later AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

LIC_FILES_CHKSUM = " \
    file://LICENSES/BSD-2-Clause.txt;md5=63d6ee386b8aaba70b1bf15a79ca50f2 \
    file://LICENSES/BSD-3-Clause.txt;md5=f225922a2c12dfa5218fb70c49db3ea6 \
    file://LICENSES/CC-BY-SA-4.0.txt;md5=4b39cb11ffa11c92d3f7a3431390e0d9 \
    file://LICENSES/CC0-1.0.txt;md5=6fd064768b8d61c31ddd0540570fbd33 \
    file://LICENSES/GPL-3.0-or-later.txt;md5=1c76c4cc354acaac30ed4d5eefea7245 \
    file://src/stateconfig.kcfgc;beginline=2;endline=2;md5=79979fc1adb97b4b451c15517900ae0b \
    file://po/ca/keysmith.po;beginline=3;endline=4;md5=6b470259a90d13041c26cf6fcd994355 \
    file://po/ca@valencia/keysmith.po;beginline=3;endline=4;md5=6b470259a90d13041c26cf6fcd994355 \
    file://po/uk/keysmith.po;beginline=3;endline=4;md5=6b470259a90d13041c26cf6fcd994355 \
"

SRC_URI:append = " file://0001-remove-dead-KStartupInfo-in-cli-app.patch"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    libsodium \
    openssl \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    kdbusaddons6 \
    kirigami6 \
    kwindowsystem6 \
    prison6 \
    qqc2-desktop-style6 \
"

EXTRA_OECMAKE += "-DBUILD_EXTERNAL=OFF"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-plugins \
    qtmultimedia6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kirigami6-qmlplugins \
    prison6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    \
    plasma-integration6 \
"
