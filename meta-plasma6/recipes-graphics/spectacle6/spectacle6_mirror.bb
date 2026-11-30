SUMMARY = "Screenshot and screen recording utility for KDE Plasma"
DESCRIPTION = "Spectacle provides tools for capturing screenshots and \
recording screen content in KDE Plasma. It supports full-screen, window \
and rectangular region capture, image annotation, optical character \
recognition, barcode scanning and integration with desktop sharing \
services. Screen recording is provided through PipeWire and the KWin \
Wayland screencasting protocols."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/spectacle"
SECTION = "graphics"

LICENSE = "BSD-3-Clause AND \
    GFDL-1.2-or-later AND \
    GPL-2.0-or-later AND \
    LGPL-2.0-only AND \
    LGPL-2.0-or-later AND \
    LGPL-2.1-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "wayland opengl"

PACKAGECONFIG[purpose] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6Purpose=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6Purpose=ON, purpose6"
PACKAGECONFIG[x11] = "-DWITH_X11=ON, -DWITH_X11=OFF, \
    libxcb \
    xcb-util \
    xcb-util-image \
    xcb-util-cursor \
"

PACKAGECONFIG:append = " \
    purpose \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
"

DEPENDS:append = " \
    tesseract \
    wayland wayland-native \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtwayland6 qtwayland6-native \
    \
    kquickimageeditor6 \
    plasma-wayland-protocols-kf6 \
    \
    kcrash6 \
    kdbusaddons6 \
    kglobalaccel6 \
    kguiaddons6 \
    kio6 \
    kirigami6 \
    knotifications6 \
    kstatusnotifieritem6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    kxmlgui6 \
    prison6 \
    \
    kpipewire6 \
    layer-shell-qt6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-qmlplugins \
    \
    kquickimageeditor6-qmlplugins \
    \
    kirigami6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " tesseract-lang-eng"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
    ${KDE6_INSTALL_KCONFUPDATEDIR} \
    ${KDE6_INSTALL_KNOTIFY6RCDIR} \
    ${KDE6_INSTALL_LIBDIR}/kconf_update_bin \
    ${datadir}/kglobalaccel \
"
