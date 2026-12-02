SUMMARY = "Universal document viewer for KDE"
DESCRIPTION = "A desktop and mobile document viewer supporting PDF, electronic \
books, comic books, images and other document formats, with annotations, \
forms, digital signatures, bookmarks and printing."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://okular.kde.org/"
SECTION = "graphics"
LICENSE = "BSD-2-Clause AND BSD-3-Clause AND GFDL-1.2-or-later AND GPL-2.0-or-later AND GPL-3.0-or-later AND (GPL-2.0-only OR GPL-3.0-only) AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND LGPL-2.0-only AND LGPL-2.0-or-later AND MIT AND X11"

inherit rs6 features_check

REQUIRED_DISTRO_FEATURES = "${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)}"
ANY_OF_DISTRO_FEATURES = "wayland kde_x11"

SRC_URI:append = " \
    file://0001-okular-make-x11-integration-optional.patch \
    file://0002-use-HAVE_X11-in-shell.cpp-when-using-kwindowsystem.patch \
"

PACKAGECONFIG[x11] = "-DWITH_X11=ON,-DWITH_X11=OFF"
PACKAGECONFIG[dbus] = "-DUSE_DBUS=ON,-DUSE_DBUS=OFF"
PACKAGECONFIG[wallet] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6Wallet=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6Wallet=ON, kwallet6"
PACKAGECONFIG[purpose] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6Purpose=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6Purpose=ON, purpose6"
PACKAGECONFIG[speech] = "-DCMAKE_DISABLE_FIND_PACKAGE_Qt6TextToSpeech=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_Qt6TextToSpeech=ON, qtspeech6"
PACKAGECONFIG[phonon] = "-DCMAKE_DISABLE_FIND_PACKAGE_Phonon4Qt6=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_Phonon4Qt6=ON, phonon-kf6"
PACKAGECONFIG[tiff] = "-DCMAKE_DISABLE_FIND_PACKAGE_TIFF=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_TIFF=ON, tiff"
PACKAGECONFIG[exiv2] = "-DCMAKE_DISABLE_FIND_PACKAGE_KExiv2Qt6=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KExiv2Qt6=ON, libkexiv2-kf6"
PACKAGECONFIG[epub] = "-DCMAKE_DISABLE_FIND_PACKAGE_EPub=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_EPub=ON, ebook-tools"
PACKAGECONFIG[spectre] = "-DCMAKE_DISABLE_FIND_PACKAGE_LibSpectre=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_LibSpectre=ON, libspectre"
PACKAGECONFIG[djvu] = "-DCMAKE_DISABLE_FIND_PACKAGE_DjVuLibre=OFF,-DCMAKE_DISABLE_FIND_PACKAGE_DjVuLibre=ON, djvulibre"
PACKAGECONFIG[mobipocket] = "-DCMAKE_DISABLE_FIND_PACKAGE_QMobipocket6=OFF,-DCMAKE_DISABLE_FIND_PACKAGE_QMobipocket6=ON, kdegraphics-mobipocket6"
# PACKAGECONFIG[markdown] = "-DCMAKE_DISABLE_FIND_PACKAGE_Discount=OFF,-DCMAKE_DISABLE_FIND_PACKAGE_Discount=ON, discount"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
    kdoctools \
    \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
    dbus \
    wallet \
    purpose \
    speech \
    phonon \
    tiff \
    exiv2 \
    epub \
    spectre \
    djvu \
    mobipocket \
"

DEPENDS:append = " \
    zlib \
    poppler \
    freetype \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    karchive6 \
    kbookmarks6 \
    kcompletion6 \
    kconfigwidgets6 \
    kio6 \
    threadweaver6 \
    kwindowsystem6 \
    kxmlgui6 \
    kparts6 \
    kcolorscheme6 \
    kcrash6 \
    kiconthemes6 \
    kitemviews6 \
    kitemmodels6 \
    ktextwidgets6 \
    kwidgetsaddons6 \
    kservice6 \
    kirigami6 \
"

OKULAR_OPTIONAL_DEPENDENCIES = "KF6Wallet;KF6DocTools;KF6Purpose;Qt6TextToSpeech;Phonon4Qt6;TIFF;KExiv2Qt6;EPub;LibSpectre;DjVuLibre;QMobipocket6;QMobiPocket6;Discount"

EXTRA_OECMAKE:append = " \
    -DOKULAR_UI=both \
    -DFORCE_NOT_REQUIRED_DEPENDENCIES='${OKULAR_OPTIONAL_DEPENDENCIES}' \
"

RDEPENDS:${PN}-bin:append = " \
    ${PN}-plugins \
    ${PN}-qmlplugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kitemmodels6-qmlplugins \
"

RDEPENDS:${PN}-qmlplugins:append = " \
    ${PN}-plugins \
    \
    qtdeclarative6-qmlplugins \
    \
    kirigami6-qmlplugins \
"

RDEPENDS:${PN}-plugins:append = " \
    qtsvg6-plugins \
    ${@bb.utils.contains('PACKAGECONFIG', 'speech', 'qtspeech6-plugins', '', d)} \
    \
    kio6-bin kio6-plugins \
    ${@bb.utils.contains('PACKAGECONFIG', 'purpose', 'purpose6-bin purpose6-plugins purpose6-qmlplugins', '', d)} \
"

RRECOMMENDS:${PN}:append = " \
    ghostscript \
    \
    qtimageformats6-plugins \
    \
    kimageformats6-plugins \
    qqc2-desktop-style6-qmlplugins \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
    ${datadir}/okular \
"
