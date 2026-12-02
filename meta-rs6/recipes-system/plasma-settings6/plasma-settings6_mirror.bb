SUMMARY = "Touch-friendly system settings application for KDE Plasma"
DESCRIPTION = "Plasma Settings provides a Kirigami-based interface for \
discovering, organizing and loading QML-based KDE configuration modules. \
It supports mobile and tablet layouts, module search, platform-aware \
filtering and direct access to individual configuration modules."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=plasma-mobile-settings"
HOMEPAGE = "https://invent.kde.org/plasma-mobile/plasma-settings"
SECTION = "utils"

LICENSE = "BSD-2-Clause AND CC-BY-4.0 AND CC0-1.0 AND GPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

LIC_FILES_CHKSUM = " \
    file://LICENSES/BSD-2-Clause.txt;md5=9e16594a228301089d759b4f178db91f \
    file://LICENSES/CC-BY-4.0.txt;md5=28bacf04b75cbad10cb7871e0b063188 \
    file://LICENSES/CC0-1.0.txt;md5=65d3616852dbf7b1a6d4b53b00626032 \
    file://LICENSES/GPL-2.0-or-later.txt;md5=9e2385fe012386d34dcc5c9863070881 \
    file://LICENSES/GPL-2.0-only.txt;md5=9e2385fe012386d34dcc5c9863070881 \
    file://LICENSES/GPL-3.0-only.txt;md5=49fc03046e56a282c0c743b5d3a55b7c \
    file://LICENSES/LicenseRef-KDE-Accepted-GPL.txt;md5=b4c280013bbbadfbe92219498dc5228c \
"

inherit rs6

PACKAGECONFIG:append = " \
    kcmutils \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    \
    kirigami6-addons \
    \
    kcrash6 \
    kdbusaddons6 \
    kirigami6 \
    kitemmodels6 \
    kitemviews6 \
    kservice6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kcmutils6-qmlplugins \
    kirigami6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    \
    plasma-integration6 \
"

FILES:${PN}:append = " \
    ${datadir}/plasma-settings/categories \
"
