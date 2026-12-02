SUMMARY = "Secret Service password manager for Plasma"
DESCRIPTION = "KeepSecret provides a Kirigami-based interface for managing \
passwords and other secrets stored by a Secret Service compatible provider. \
It supports browsing and editing secret collections and entries, unlocking \
collections and importing and exporting secrets through a graphical interface."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=Keepsecret"
HOMEPAGE = "https://invent.kde.org/utilities/keepsecret"
SECTION = "utils"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC-BY-4.0 AND CC0-1.0 AND FSFAP AND GPL-2.0-or-later AND LGPL-2.0-or-later AND LGPL-2.1-or-later"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    libsecret \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtsvg6 \
    \
    kirigami6-addons \
    kirigami6-app-components \
    \
    kcrash6 \
    kdbusaddons6 \
    kirigami6 \
    kitemmodels6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    kirigami6-app-components-qmlplugins \
    \
    kconfig6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    kwallet6 \
    \
    plasma-integration6 \
"
