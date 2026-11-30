SUMMARY = "Application menu editor for KDE Plasma"
DESCRIPTION = "KMenuEdit provides a graphical interface for managing \
application menus and desktop entries in KDE Plasma. It supports creating, \
editing, organizing and removing application launchers, modifying icons, \
assigning keyboard shortcuts and customizing application execution settings \
according to the XDG desktop menu specification."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/kmenuedit"
SECTION = "desktop"

LICENSE = "CC0-1.0 AND GPL-2.0-only AND GPL-2.0-or-later AND \
    GFDL-1.2-no-invariants-or-later"

inherit plasma6

PACKAGECONFIG[kdoctools] = "-DBUILD_DOC=ON, -DBUILD_DOC=OFF, kdoctools6 kdoctools6-native libxslt-native karchive6-native"

DEPENDS:append = " \
    kcrash6 \
    kdbusaddons6 \
    kglobalaccel6 \
    kiconthemes6 \
    kio6 \
    kitemviews6 \
    kwindowsystem6 \
    kxmlgui6 \
    sonnet6 \
"

RRECOMMENDS:${PN}:append = " kglobalacceld6"

FILES:${PN}:append = " ${datadir}/kmenuedit"
