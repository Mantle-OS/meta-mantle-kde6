SUMMARY = "Additional KIO workers and filesystem integration for KDE applications"
DESCRIPTION = "KIO Extras extends the KDE input/output framework with \
additional filesystem workers, network protocols, device access and \
thumbnail generation capabilities. It provides transparent access to \
remote filesystems, archives, mobile devices, recently accessed files \
and activity-associated resources. It also includes configuration modules \
for network preferences, proxy settings, web shortcuts and trash management."

HOMEPAGE = "https://invent.kde.org/network/kio-extras"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND MIT AND CC0-1.0 AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND \
    LGPL-2.0-only AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit rs6

DEPENDS:append = " \
    qtsvg6 \
    \
    karchive6 \
    kconfig6 kconfig6-native \
    kcoreaddons6 kcoreaddons6-native \
    ki18n6 ki18n6-native gettext-native \
    kio6 \
    solid6 \
    syntax-highlighting6 \
"

# Core functionality
PACKAGECONFIG[dbus] = "-DUSE_DBUS=ON, -DUSE_DBUS=OFF, kdbusaddons6"

PACKAGECONFIG[kcms] = "-DBUILD_KCMS=ON, -DBUILD_KCMS=OFF, kcmutils6 kcmutils6-native"

PACKAGECONFIG[activities] = "-DBUILD_ACTIVITIES=ON, -DBUILD_ACTIVITIES=OFF, \
    plasma-activities6 \
    plasma-activities-stats6 \
"

PACKAGECONFIG[handbook] = "-DBUILD_DOC=ON, -DBUILD_DOC=OFF, \
    kdoctools6 \
    kdoctools6-native \
    libxslt-native \
    karchive6-native \
"

PACKAGECONFIG[libproxy] = "-DWITH_LIBPROXY=ON, -DWITH_LIBPROXY=OFF, \
    libproxy \
    knotifications6 \
"

# Network protocols
PACKAGECONFIG[sftp] = "-DCMAKE_DISABLE_FIND_PACKAGE_libssh=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_libssh=ON, \
    libssh \
    qcoro \
    kwidgetsaddons6 \
"

PACKAGECONFIG[nfs] = "-DCMAKE_DISABLE_FIND_PACKAGE_TIRPC=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_TIRPC=ON, libtirpc"

PACKAGECONFIG[smb] = "-DCMAKE_DISABLE_FIND_PACKAGE_Samba=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_Samba=ON, \
    samba \
    kdnssd6 \
    kdsoap-ws-discovery-client \
    shared-mime-info-native \
"

# Mobile devices
PACKAGECONFIG[mtp] = "-DCMAKE_DISABLE_FIND_PACKAGE_Libmtp=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_Libmtp=ON, libmtp"

PACKAGECONFIG[afc] = "-DCMAKE_DISABLE_FIND_PACKAGE_IMobileDevice=OFF -DCMAKE_DISABLE_FIND_PACKAGE_PList=OFF, \
    -DCMAKE_DISABLE_FIND_PACKAGE_IMobileDevice=ON -DCMAKE_DISABLE_FIND_PACKAGE_PList=ON, \
    libimobiledevice \
    libplist \
"

# Manual pages
PACKAGECONFIG[man] = "-DCMAKE_DISABLE_FIND_PACKAGE_Gperf=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_Gperf=ON, \
    gperf-native \
    kcodecs6 \
"

# Thumbnail generators
PACKAGECONFIG[openexr] = "-DCMAKE_DISABLE_FIND_PACKAGE_OpenEXR=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_OpenEXR=ON, openexr"
PACKAGECONFIG[appimage] = "-DCMAKE_DISABLE_FIND_PACKAGE_libappimage=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_libappimage=ON, libappimage"
PACKAGECONFIG[taglib] = "-DCMAKE_DISABLE_FIND_PACKAGE_Taglib=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_Taglib=ON, taglib"
PACKAGECONFIG[kexiv2] = "-DCMAKE_DISABLE_FIND_PACKAGE_KExiv2Qt6=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KExiv2Qt6=ON, libkexiv2-kf6"
PACKAGECONFIG[x11] = "-DWITHOUT_X11=OFF, -DWITHOUT_X11=ON, virtual/libx11 libxcursor"

PACKAGECONFIG:append = " \
    dbus \
    kcms \
    activities \
    handbook \
    libproxy \
    sftp \
    nfs \
    openexr \
    taglib \
    kexiv2 \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
"

EXTRA_OECMAKE:append = " \
    -DBUILD_FUZZERS=OFF \
    -DFUZZERS_USE_QT_MINIMAL_INTEGRATION_PLUGIN=OFF \
"

RDEPENDS:${PN} += " \
    perl \
"

FILES:${PN} += " \
    ${datadir}/konqueror \
    ${datadir}/remoteview \
    ${datadir}/solid \
    ${datadir}/kio_info \
    ${datadir}/kio_filenamesearch \
    ${datadir}/config.kcfg \
"

FILES:${PN}-plugins += " \
    ${KDE6_INSTALL_QTPLUGINDIR}/kcm_trash.so \
"
