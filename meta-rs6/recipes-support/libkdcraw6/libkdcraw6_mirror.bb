SUMMARY = "Qt6 interface to LibRaw for digital camera images"
DESCRIPTION = "LibKDcraw provides a C++ interface to LibRaw for KDE and Qt \
applications. It decodes digital camera RAW image files, extracts embedded \
previews and exposes image metadata and RAW conversion settings for image \
viewers and thumbnail generators."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/graphics/libkdcraw"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND GPL-2.0-or-later"

inherit rs6

DEPENDS:append = " libraw"
