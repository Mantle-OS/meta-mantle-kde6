SUMMARY = "Global keyboard shortcut management infrastructure for KDE Plasma"
DESCRIPTION = "KGlobalAccelD provides the backend infrastructure for \
registering, managing and activating global keyboard shortcuts. It \
integrates with the KDE global accelerator framework and desktop \
compositors to support application actions, system commands, shortcut \
contexts and configurable shortcut allowlists for restricted desktop \
and kiosk environments."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/kglobalacceld"
SECTION = "libs"

LICENSE = "LGPL-2.0-or-later"

inherit plasma6

DEPENDS:append = " \
    kglobalaccel6 \
    kservice6 \
    kio6 \
    kjobwidgets6 \
"
