SUMMARY = "Photos gallery and media viewer for KDE"
DESCRIPTION = "A convergent photo and video gallery for desktop and mobile, \
with album browsing, image editing, slideshows, metadata management, \
location-based grouping and media sharing."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/graphics/koko"
SECTION = "graphics"
LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC-BY-4.0 AND CC0-1.0 AND GPL-2.0-or-later AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit rs6

PACKAGECONFIG[x11] = "-DCMAKE_DISABLE_FIND_PACKAGE_XCB=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_XCB=ON,libxcb"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
"

DEPENDS:append = " \
    exiv2 \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtpositioning6 \
    qtsvg6 \
    qtmultimedia6 \
    \
    kirigami6-addons \
    kirigami6-app-components \
    \
    kdeclarative6 \
    kconfigwidgets6 \
    kio6 \
    knotifications6 \
    kfilemetadata6 \
    kdbusaddons6 \
    kirigami6 \
    kcrash6 \
    kwindowsystem6 \
    purpose6 \
    \
    kquickimageeditor6 \
"

RDEPENDS:${PN}-bin:append = " \
    ${PN} \
    \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    qtmultimedia6-qmlplugins \
    qtmultimedia6-plugins \
    \
    kirigami6-addons-qmlplugins \
    kirigami6-app-components-qmlplugins \
    \
    kdeclarative6-qmlplugins \
    kconfig6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kirigami6-qmlplugins \
    purpose6-bin purpose6-plugins purpose6-qmlplugins \
    kio6-bin kio6-plugins \
    qqc2-desktop-style6-qmlplugins \
    \
    kquickimageeditor6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    qtimageformats6-plugins \
    \
    kimageformats6-plugins \
"

FILES:${PN}:append = " \
    ${datadir}/koko \
    ${KDE6_INSTALL_KNOTIFY6RCDIR}/koko.notifyrc \
"
