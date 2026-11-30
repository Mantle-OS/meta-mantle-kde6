SUMMARY = "FUSE filesystem interface for KDE KIO"
DESCRIPTION = "KIOFuse provides a FUSE-based filesystem interface to KDE's \
KIO infrastructure. It allows applications without native KIO support \
to access remote files and directories through standard filesystem \
operations. It provides a D-Bus activated service for mounting remote \
resources accessed through KIO protocols, including SFTP, FTP, SMB \
and WebDAV."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/system/kio-fuse"
SECTION = "utils"

LICENSE = "GPL-3.0-or-later"

PV = "6.0.0"

SRC_URI = "git://invent.kde.org/system/kio-fuse.git;branch=master;protocol=https"
SRCREV = "6b06dd4c9989d45abbfca093a03694281eb7b2a7"

inherit kde6-ecm

DEPENDS:append = " \
    fuse3 \
    \
    ki18n6 ki18n6-native\
    kconfig6 kconfig6-native \
    kcoreaddons6 \
    kio6 \
"

EXTRA_OECMAKE:append:class-target = " \
    -DKF6_HOST_TOOLING=${STAGING_LIBDIR_NATIVE}/cmake \
"

FILES:${PN} += " \
    ${nonarch_libdir}/tmpfiles.d/kio-fuse-tmpfiles.conf \
"
