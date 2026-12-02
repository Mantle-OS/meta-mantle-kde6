SUMMARY = "Travel reservation data model and extraction library"
DESCRIPTION = "Library for extracting structured travel reservation information \
from tickets, booking confirmations, boarding passes, emails, PDF documents \
and barcodes, with a common data model and travel knowledge database."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/pim/kitinerary"
SECTION = "libs"
LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND LGPL-2.0-or-later AND ODbL-1.0"

inherit rs6

PACKAGECONFIG[unity-cmake] = "-DUSE_UNITY_CMAKE_SUPPORT=ON,-DUSE_UNITY_CMAKE_SUPPORT=OFF"
PACKAGECONFIG[tools] = "-DBUILD_TOOLS=ON,-DBUILD_TOOLS=OFF"

PACKAGECONFIG:append = " \
    kconfig \
    ki18n \
"

DEPENDS:append = " \
    shared-mime-info-native \
    poppler \
    zlib \
    libxml2 \
    openssl \
    boost \
    \
    qtdeclarative6 \
    \
    zxing-cpp \
    libphonenumber-cpp \
    \
    karchive6 \
    kcodecs6 \
    kcontacts6 \
    kcalendarcore6 \
    kmime6 \
    \
    kpkpass6 \
"

EXTRA_OECMAKE:append = " \
    -DCMAKE_DISABLE_FIND_PACKAGE_OsmTools=ON \
"

RDEPENDS:${PN}:append = " \
    shared-mime-info \
"
