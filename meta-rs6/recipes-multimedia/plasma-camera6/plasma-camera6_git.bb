SUMMARY = "Libcamera-based camera application for Plasma Mobile"
DESCRIPTION = "Plasma Camera provides a Kirigami-based interface for taking \
photographs and recording video. It accesses camera devices directly through \
libcamera, supports configurable capture resolutions, exposure and white \
balance controls, camera selection, orientation sensing and EXIF metadata, \
and uses Qt Multimedia for video and audio recording."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/plasma-mobile/plasma-camera"
SECTION = "multimedia"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND GPL-2.0-or-later AND GPL-3.0-or-later AND LGPL-2.1-or-later AND (LGPL-3.0-only OR GPL-2.0-only OR GPL-3.0-only)"

SRC_URI:append = " file://0001-use-std-span-and-update-libcamera-calls-as-needed.patch"
inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    exiv2 \
    libcamera \
    \
    qtdeclarative6 \
    qtmultimedia6 \
    qtsensors6 \
    qtsvg6 \
    \
    kirigami6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-plugins \
    qtmultimedia6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kirigami6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    qtsensors6-plugins \
    \
    breeze-icons6 \
    qqc2-desktop-style6-qmlplugins \
    \
    plasma-integration6 \
"
