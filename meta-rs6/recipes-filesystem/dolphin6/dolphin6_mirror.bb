SUMMARY = "File manager for KDE Plasma"
DESCRIPTION = "Dolphin is a graphical file manager for KDE Plasma that provides \
local and remote file browsing, split views, tabbed navigation, file previews, \
file metadata, search, service menu integration and an optional embedded \
terminal. It uses KDE KIO to access local and network resources."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://apps.kde.org/dolphin/"
SECTION = "utils"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND MIT AND \
    GPL-2.0-or-later AND LGPL-2.0-only AND LGPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit rs6

SRC_URI:append = " file://0001-add-option-for-building-with-x11.patch"

PACKAGECONFIG[user-feedback] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6UserFeedback=OFF,-DCMAKE_DISABLE_FIND_PACKAGE_KF6UserFeedback=ON,kuserfeedback6"
PACKAGECONFIG[packagekit] = "-DCMAKE_DISABLE_FIND_PACKAGE_PackageKitQt6=OFF,-DCMAKE_DISABLE_FIND_PACKAGE_PackageKitQt6=ON,packagekit-qt6"

PACKAGECONFIG[baloo] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6Baloo=OFF -DCMAKE_DISABLE_FIND_PACKAGE_KF6BalooWidgets=OFF, \
                        -DCMAKE_DISABLE_FIND_PACKAGE_KF6Baloo=ON -DCMAKE_DISABLE_FIND_PACKAGE_KF6BalooWidgets=ON, \
    baloo6 baloo-widgets6 qtmultimedia6"

PACKAGECONFIG[flatpak] = "-DFLATPAK=ON,-DFLATPAK=OFF"

PACKAGECONFIG[x11] = "-DWITH_X11=ON, -DWITH_X11=OFF, libxcb"

PACKAGECONFIG:append = " \
    kcmutils \
    kconfig \
    kcoreaddons \
    ki18n \
    user-feedback \
    packagekit \
    baloo \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11 x11', 'x11', '', d)} \
"

DEPENDS:append = " \
    kbookmarks6 \
    kcodecs6 \
    kcolorscheme6 \
    kcompletion6 \
    kcrash6 \
    kdbusaddons6 \
    kfilemetadata6 \
    kguiaddons6 \
    kiconthemes6 \
    kio6 \
    knewstuff6 \
    knotifications6 \
    kparts6 \
    ktextwidgets6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    kxmlgui6 \
    solid6 \
"

RDEPENDS:${PN}:append = " \
    python3-core \
    python3-xml \
    \
    kio6-bin \
    kio6-plugins \
    kio-admin6-plugins \
    filelight6 filelight6-bin \
    kfind6 kfind6-bin \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    kfilemetadata6-plugins \
    plasma-integration6 \
    ${@bb.utils.contains('PACKAGECONFIG', 'baloo', 'qtmultimedia6-plugins', '', d)} \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCONFUPDATEDIR} \
    ${KDE6_INSTALL_KCFGDIR} \
    ${KDE6_INSTALL_ZSHAUTOCOMPLETEDIR} \
    ${datadir}/dolphin \
    ${datadir}/knsrcfiles \
    ${datadir}/kglobalaccel \
    ${KDE6_INSTALL_LIBDIR}/kconf_update_bin \
"
