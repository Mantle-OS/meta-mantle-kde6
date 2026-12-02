SUMMARY = "BitTorrent protocol library for KDE applications"
DESCRIPTION = "LibKTorrent provides a reusable BitTorrent engine for KDE \
applications. It implements torrent creation and transfer management, \
peer discovery, magnet links, distributed hash tables, tracker communication, \
uTP transport, UPnP port mapping and encrypted peer connections."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/network/libktorrent"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND GPL-2.0-or-later AND MIT"

SRC_URI:append = " file://0001-FindLibGMP-use-pkg-config-for-cross-compilation.patch"

inherit rs6

PACKAGECONFIG[openssl] = "-DUSE_CRYPTO_BACKEND=OpenSSL,-DUSE_CRYPTO_BACKEND=LibGcrypt,openssl,openssl-ossl-module-legacy"
PACKAGECONFIG[xfs] = "-DWITH_XFS=ON,-DWITH_XFS=OFF,xfsprogs"

PACKAGECONFIG:append = " \
    kconfig \
    ki18n \
    openssl \
"

DEPENDS:append = " \
    boost \
    gmp \
    ${@bb.utils.contains('PACKAGECONFIG', 'openssl', '', 'libgcrypt', d)} \
    \
    karchive6 \
    kcrash6 \
    kio6 \
    solid6 \
"
