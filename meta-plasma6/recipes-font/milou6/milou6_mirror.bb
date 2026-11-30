SUMMARY = "Plasma search interface and KRunner integration"
DESCRIPTION = "Milou provides reusable Qt Quick components and a Plasma \
applet for searching applications, files and other system resources through \
KRunner. It provides an interactive search interface, result models, \
categorized search results and action handling for integration into \
KDE Plasma workspaces."

HOMEPAGE = "https://invent.kde.org/plasma/milou"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "kde"

LICENSE = "GPL-2.0-or-later AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6

DEPENDS:append = " \
    qtdeclarative6 \
    \
    krunner6 \
    ksvg6 \
    \
    libplasma6 \
"

FILES:${PN} += " \
    ${datadir}/metainfo \
    ${datadir}/plasma \
"
