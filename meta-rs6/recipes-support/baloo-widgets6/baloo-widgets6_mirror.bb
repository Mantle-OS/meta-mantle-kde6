SUMMARY = "File metadata and tagging widgets for KDE"
DESCRIPTION = "Baloo Widgets provides Qt Widgets-based components for \
displaying file metadata, editing tags, ratings and comments, and \
integrating Baloo search metadata into KDE applications. It also \
provides KIO file properties and file item action plugins together \
with an on-demand file metadata extraction helper."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/libraries/baloo-widgets"
SECTION = "libs"

LICENSE = "LGPL-2.0-only AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL) AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    baloo6 \
    kfilemetadata6 \
    kio6 \
    kservice6 \
    kwidgetsaddons6 \
"

RDEPENDS:${PN}:append = " \
    ${PN}-bin \
"

RRECOMMENDS:${PN}-bin:append = " \
    kfilemetadata6-plugins \
"
