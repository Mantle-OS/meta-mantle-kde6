SUMMARY = "Graphical archive manager for Plasma"
DESCRIPTION = "Ark provides a Qt Widgets-based interface for creating, \
browsing, extracting and modifying compressed archives. It uses the \
Kerfuffle archive framework with libarchive, optional libzip and \
command-line archive backends, and provides KIO file item actions \
for integration with Dolphin and other KDE applications."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=ark"
HOMEPAGE = "https://invent.kde.org/utilities/ark"
SECTION = "utils"

LICENSE = "BSD-2-Clause AND CC0-1.0 AND GPL-2.0-or-later AND LGPL-3.0-only AND MIT"

inherit rs6

PACKAGECONFIG[libzip] = "-DCMAKE_DISABLE_FIND_PACKAGE_LibZip=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_LibZip=ON, libzip zlib"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    kdoctools \
    libzip \
"


DEPENDS:append = " \
    libarchive \
    \
    kcolorscheme6 \
    kconfigwidgets6 \
    kcrash6 \
    kdbusaddons6 \
    kfilemetadata6 \
    kiconthemes6 \
    kio6 \
    kjobwidgets6 \
    kparts6 \
    kpty6 \
    kservice6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    kxmlgui6 \
"

RDEPENDS:${PN}:append = " \
    python3-core \
"

RDEPENDS:${PN}:append:libc-glibc = " ldd"

RDEPENDS:${PN}-bin:append = " ${PN}-plugins"

RRECOMMENDS:${PN}:append = " \
    7zip \
    unzip \
    zip \
    \
    qtsvg6-plugins \
    \
    breeze-icons6 \
    \
    plasma-integration6 \
"

FILES:${PN} += " \
    ${KDE6_INSTALL_KCFGDIR}/ark.kcfg \
    ${KDE6_INSTALL_CONFDIR}/arkrc \
    ${KDE6_INSTALL_KCONFUPDATEDIR}/ark_move_dirhistory_to_state_config.upd \
    ${KDE6_INSTALL_KCONFUPDATEDIR}/ark_move_dirhistory_to_state_config.py \
"
