SUMMARY = "Qt library for Mobipocket e-book documents"
DESCRIPTION = "QMobipocket provides a Qt-based library for reading \
Mobipocket e-books, extracting document metadata, text and cover images, \
and decoding compressed document records. It exports the QMobipocket6 \
CMake package for use by KDE thumbnailers and other applications."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/graphics/kdegraphics-mobipocket"
SECTION = "libs"

LICENSE = "CC0-1.0 AND GPL-2.0-or-later AND LGPL-2.1-or-later"
LIC_FILES_CHKSUM = " \
    file://LICENSES/GPL-2.0-or-later.txt;md5=3d26203303a722dedc6bf909d95ba815 \
    file://autotests/bitreadertest.cpp;beginline=1;endline=4;md5=be646563d6fe563ea090c53211e7e3e5 \
    file://.kde-ci.yml;beginline=1;endline=2;md5=c7f64081bf26f933500a65c78fdce178 \
"

inherit rs6

RRECOMMENDS:${PN}:append = " \
    qtbase6-plugins \
"
