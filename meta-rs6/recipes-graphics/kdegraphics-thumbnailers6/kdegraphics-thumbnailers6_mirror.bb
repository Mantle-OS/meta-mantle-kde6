SUMMARY = "Additional graphics and document thumbnailers for KDE"
DESCRIPTION = "KDE Graphics Thumbnailers provides KIO thumbnail plugins \
for camera RAW images, Blender project files, Mobipocket e-books and \
PostScript, PDF and DVI documents. It integrates with Dolphin and \
other applications using the KDE thumbnailing infrastructure."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/graphics/kdegraphics-thumbnailers"
SECTION = "graphics"

LICENSE = "BSD-2-Clause AND CC0-1.0 AND GPL-2.0-or-later AND LGPL-2.0-or-later AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"
LIC_FILES_CHKSUM = " \
    file://autotests/ossfuzz/CMakeLists.txt;beginline=1;endline=2;md5=24468a24cae8253f84c6cab788f3b04f \
    file://LICENSES/CC0-1.0.txt;md5=65d3616852dbf7b1a6d4b53b00626032 \
    file://LICENSES/GPL-2.0-or-later.txt;md5=9e2385fe012386d34dcc5c9863070881 \
    file://LICENSES/LGPL-2.0-or-later.txt;md5=da48810c4ddf8e49efa031294a26b98c \
    file://LICENSES/LGPL-2.1-only.txt;md5=147a320ed8b16b036829a0c71d424153 \
    file://LICENSES/LGPL-3.0-only.txt;md5=8d51f5b5fd447f7a1040c3dc9f0a8de6 \
    file://LICENSES/LicenseRef-KDE-Accepted-LGPL.txt;md5=e4b79a181b6483b37d39a27f4d75e60a \
"

inherit rs6

PACKAGECONFIG[blender] = "-DDISABLE_BLENDER=OFF,-DDISABLE_BLENDER=ON, karchive6"
PACKAGECONFIG[mobipocket] = "-DDISABLE_MOBIPOCKET=OFF, -DDISABLE_MOBIPOCKET=ON -DCMAKE_DISABLE_FIND_PACKAGE_QMobipocket6=ON, kdegraphics-mobipocket6"
PACKAGECONFIG[postscript] = "-DBUILD_ps=ON,-DBUILD_ps=OFF"
PACKAGECONFIG[raw] = "-DBUILD_raw=ON,-DBUILD_raw=OFF -DCMAKE_DISABLE_FIND_PACKAGE_KExiv2Qt6=ON -DCMAKE_DISABLE_FIND_PACKAGE_KDcrawQt6=ON, libkexiv2-kf6 libkdcraw6"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    \
    blender \
    mobipocket \
    postscript \
    raw \
"

DEPENDS:append = " kio6"
RDEPENDS:${PN}-plugins:append = " ${@bb.utils.contains('PACKAGECONFIG', 'postscript', 'ghostscript', '', d)}"
RRECOMMENDS:${PN}-plugins:append = " qtbase6-plugins"
