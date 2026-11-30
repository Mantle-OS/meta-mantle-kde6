SUMMARY = "Software discovery and package management center for KDE Plasma"
DESCRIPTION = "Discover provides a graphical software management interface \
for KDE Plasma. It allows users to browse, search, install, remove and \
update applications, system packages, firmware and desktop extensions. \
Discover uses a modular backend architecture supporting PackageKit, \
Flatpak, firmware updates and KDE's content distribution services, \
providing a unified interface for multiple software sources."

HOMEPAGE = "https://invent.kde.org/plasma/discover"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "admin"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND GPL-2.0-or-later AND GPL-3.0-only AND LGPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6

DEPENDS:append = " \
    appstream \
    qcoro \
    \
    qtdeclarative6 \
    \
    kirigami6 \
    kirigami6-addons \
    kcrash6 \
    kdbusaddons6 \
    karchive6 \
    kxmlgui6 \
    kio6 \
    kcmutils6 kcmutils6-native \
    kidletime6 \
    knotifications6 \
    purpose6 \
    kstatusnotifieritem6 \
    kiconthemes6 \
    kitemmodels6 \
    kjobwidgets6 \
    kwindowsystem6 \
"

# Software management backends
PACKAGECONFIG[packagekit] = "-DBUILD_PackageKitBackend=ON, -DBUILD_PackageKitBackend=OFF, packagekit-qt6, packagekit"
PACKAGECONFIG[flatpak] = "-DBUILD_FlatpakBackend=ON, -DBUILD_FlatpakBackend=OFF, flatpak, flatpak"
PACKAGECONFIG[fwupd] = "-DBUILD_FwupdBackend=ON, -DBUILD_FwupdBackend=OFF, fwupd, fwupd"
PACKAGECONFIG[appstream-preview] = "-DBUILD_AppStreamPreviewBackend=ON, -DBUILD_AppStreamPreviewBackend=OFF"
PACKAGECONFIG[dummy] = "-DBUILD_DummyBackend=ON, -DBUILD_DummyBackend=OFF"
PACKAGECONFIG[systemd-sysupdate] = "-DBUILD_SystemdSysupdateBackend=ON, -DBUILD_SystemdSysupdateBackend=OFF"

# Application integration
PACKAGECONFIG[notify] = "-DWITH_NOTIFIER=ON, -DWITH_NOTIFIER=OFF"
PACKAGECONFIG[kcm] = "-DWITH_KCM=ON, -DWITH_KCM=OFF"
PACKAGECONFIG[autoremove] = "-DPACKAGEKIT_AUTOREMOVE=ON, -DPACKAGEKIT_AUTOREMOVE=OFF"
PACKAGECONFIG[webview] = "-DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebView=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebView=ON, qtwebview6"
PACKAGECONFIG[feedback] = "-DCMAKE_DISABLE_FIND_PACKAGE_KF6UserFeedback=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KF6UserFeedback=ON, kuserfeedback6"

# KNewStuff backend is automatically detected
PACKAGECONFIG[kns] = ",, attica6 knewstuff6 kwidgetsaddons6"

# TODO: Discount provides libmarkdown
# PACKAGECONFIG[markdown] = ",, discount"

PACKAGECONFIG:append = " \
    packagekit \
    flatpak \
    fwupd \
    appstream-preview \
    notify \
    kcm \
    ${@bb.utils.contains('DISTRO_FEATURES', 'webengine', 'webview', '', d)} \
    feedback \
    kns \
"

EXTRA_OECMAKE:append = " \
    -DBUILD_HoloBackend=OFF \
    -DBUILD_SnapBackend=OFF \
    -DBUILD_RpmOstreeBackend=OFF \
    -DBUILD_AlpineApkBackend=OFF \
    -DCMAKE_SKIP_RPATH=OFF \
    -DCMAKE_INSTALL_RPATH=${libdir}/plasma-discover \
"

FILES:${PN} += " \
    ${datadir}/metainfo \
    ${datadir}/kxmlgui6 \
    ${datadir}/knotifications6 \
    ${datadir}/libdiscover \
    ${libdir}/plasma-discover/libDiscoverCommon.so \
    ${libdir}/plasma-discover/libDiscoverNotifiers.so \
"
