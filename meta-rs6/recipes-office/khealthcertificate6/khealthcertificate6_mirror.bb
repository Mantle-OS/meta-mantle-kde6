SUMMARY = "Digital health certificate parsing library"
DESCRIPTION = "Library and QML bindings for parsing digital vaccination, \
test and recovery certificates, with support for multiple international \
certificate formats and signature verification."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/pim/khealthcertificate"
SECTION = "libs"
LICENSE = "Apache-2.0 AND BSD-3-Clause AND CC-BY-3.0 AND CC-BY-4.0 AND CC0-1.0 AND EUPL-1.2 AND LGPL-2.0-or-later AND MIT"

inherit rs6

PACKAGECONFIG:append = " \
    ki18n \
"

DEPENDS:append = " \
    openssl \
    zlib \
    \
    qtdeclarative6 \
    \
    karchive6 \
    kcodecs6 \
"
