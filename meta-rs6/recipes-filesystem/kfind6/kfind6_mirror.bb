SUMMARY = "Graphical file search utility for KDE"
DESCRIPTION = "KFind provides a Qt Widgets-based interface for searching \
local and remote files by name, type, size, modification time, ownership \
and file contents. It uses KIO for filesystem traversal, KFileMetaData \
for document content extraction and optionally locate for accelerated searches."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=kfind"
HOMEPAGE = "https://invent.kde.org/utilities/kfind"
SECTION = "utils"

LICENSE = "GPL-2.0-or-later AND CC0-1.0 AND GFDL-1.2-or-later"

LIC_FILES_CHKSUM:append = " \
    file://src/org.kde.kfind.appdata.xml;beginline=4;endline=4;md5=d737f4fe6135a6a5ccfdcbaaa7184fc4 \
    file://doc/index.docbook;beginline=24;endline=24;md5=69b45f6f31f673294ac6d4d436e6e282 \
"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    kdoctools \
"

DEPENDS:append = " \
    qt5compat6 \
    \
    karchive6 \
    kcrash6 \
    kfilemetadata6 \
    kio6 \
    kjobwidgets6 \
    kwidgetsaddons6 \
    kxmlgui6 \
"

RDEPENDS:${PN}:append = " \
    kio6-bin \
    kio6-plugins \
"

RRECOMMENDS:${PN}:append = " \
    qtsvg6-plugins \
    \
    breeze-icons6 \
    kfilemetadata6-plugins \
    plasma-integration6 \
"
