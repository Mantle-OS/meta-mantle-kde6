SUMMARY = "Application permissions management for KDE Plasma"
DESCRIPTION = "Provides a KDE System Settings module for managing \
application permissions, Flatpak sandbox configuration and desktop \
portal permissions. It supports filesystem access, environment \
variables, device access, D-Bus permissions and revocation of \
previously authorized portal sessions."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/flatpak-kcm"
SECTION = "security"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND \
    CC-BY-SA-4.0 AND GPL-2.0-or-later AND LGPL-2.1-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6

DEPENDS:append = " \
    flatpak \
    glib-2.0 \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtsvg6 \
    \
    kcmutils6-native \
    kitemmodels6 \
    kservice6 \
"

RDEPENDS:${PN}:append = " \
    flatpak \
    xdg-desktop-portal \
    \
    kcmutils6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
"
