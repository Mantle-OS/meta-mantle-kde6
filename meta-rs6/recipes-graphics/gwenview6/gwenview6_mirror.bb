SUMMARY = "Image and video viewer for KDE"
DESCRIPTION = "Gwenview is an image and video viewer with thumbnail browsing, \
fullscreen slideshows, image editing, lossless JPEG transformations, metadata \
management, colour management and photo import support."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://apps.kde.org/gwenview/"
SECTION = "graphics"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND GPL-2.0-or-later AND GFDL-1.2-no-invariants-or-later AND IJG AND LGPL-2.1-or-later AND MIT"

# Legacy upstream license layout, not a REUSE LICENSES directory.
LIC_FILES_CHKSUM = " \
    file://COPYING;md5=5a3169a2d39a757efd8b7aa66a69d97b \
    file://COPYING.DOC;md5=28d73eafa40ebd0ccdc6b37df8de10a3 \
    file://CMakePresets.json.license;md5=8b3475ccf40d3bda67e66c4ec2b39b4f \
    file://app/org.kde.gwenview.appdata.xml;beginline=1;endline=5;md5=d2c03e7f6256a79f9f351845400c56d7 \
    file://lib/libjpeg-62/README.jpeg;md5=b2c4ba2a8ce80468db498a6b331f900d \
    file://lib/imageformats/fitsformat/bayer.c;beginline=1;endline=22;md5=1940acc9cd3857d84fb3ae48714ab848 \
    file://lib/cms/iccjpeg.c;beginline=1;endline=22;md5=2da4555b0530f1e0fbfb065c8cc6cb49 \
"

inherit rs6 features_check

REQUIRED_DISTRO_FEATURES = "opengl"
ANY_OF_DISTRO_FEATURES = "wayland kde_x11"

PACKAGECONFIG[x11] = "-DWITHOUT_X11=OFF, -DWITHOUT_X11=ON, virtual/libx11"
PACKAGECONFIG[wayland] = "-DGWENVIEW_NO_WAYLAND_GESTURES=OFF, -DGWENVIEW_NO_WAYLAND_GESTURES=ON, \
    wayland wayland-native \
    wayland-protocols \
    qtwayland6 qtwayland6-native \
"

PACKAGECONFIG[kimageannotator] = "-DGWENVIEW_IMAGEANNOTATOR=ON, -DGWENVIEW_IMAGEANNOTATOR=OFF, kcolorpicker kimageannotator"
PACKAGECONFIG[baloo] = "-DGWENVIEW_SEMANTICINFO_BACKEND=Baloo, -DGWENVIEW_SEMANTICINFO_BACKEND=None, baloo6 kfilemetadata6"
PACKAGECONFIG[purpose] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6Purpose=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6Purpose=ON, purpose6"
PACKAGECONFIG[activities] = "-DCMAKE_DISABLE_FIND_PACKAGE_PlasmaActivities=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_PlasmaActivities=ON, plasma-activities6"
PACKAGECONFIG[tiff] = "-DCMAKE_DISABLE_FIND_PACKAGE_TIFF=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_TIFF=ON, tiff"

# PACKAGECONFIG[fits] = "-DCMAKE_DISABLE_FIND_PACKAGE_CFitsio=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_CFitsio=ON, cfitsio"
PACKAGECONFIG[raw] = "-DCMAKE_DISABLE_FIND_PACKAGE_KDcrawQt6=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KDcrawQt6=ON, libkdcraw6"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
    \
    ${@bb.utils.contains('DISTRO_FEATURES', 'wayland', 'wayland', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11 kimageannotator', '', d)} \
    baloo \
    purpose \
    activities \
    tiff \
    raw \
"

DEPENDS:append = " \
    libjpeg-turbo \
    libpng \
    lcms \
    exiv2 \
    \
    qtsvg6 \
    qtmultimedia6 \
    \
    kio6 \
    kitemmodels6 \
    kparts6 \
    kwindowsystem6 \
    kiconthemes6 \
    knotifications6 \
    kguiaddons6 \
    kwidgetsaddons6 \
    kcrash6 \
    kxmlgui6 \
    kconfigwidgets6 \
    kcolorscheme6 \
    kjobwidgets6 \
    kservice6 \
    solid6 \
"

RDEPENDS:${PN}-bin:append = " \
    qtsvg6-plugins \
    qtmultimedia6-plugins \
    \
    kio6-bin \
    kio6-plugins \
    \
    ${@bb.utils.contains('PACKAGECONFIG', 'purpose', 'purpose6-bin purpose6-plugins purpose6-qmlplugins', '', d)} \
"

RDEPENDS:${PN}-plugins:append = " ${PN}-bin"

RRECOMMENDS:${PN}:append = " \
    qtimageformats6-plugins \
    \
    kimageformats6-plugins \
    ${@bb.utils.contains('PACKAGECONFIG', 'baloo', 'baloo6-bin', '', d)} \
    \
    ${@bb.utils.contains('PACKAGECONFIG', 'activities', 'kactivitymanagerd6', '', d)} \
"

FILES:${PN}:append = " \
    ${datadir}/solid/actions \
    ${datadir}/gwenview \
"
