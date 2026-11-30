SUMMARY = "Minimalist sketchnoting application for graphics tablets"
DESCRIPTION = "WashiPad is a Qt and Kirigami based application for \
creating handwritten notes, sketches and illustrations using a graphics \
tablet or stylus. It provides a pressure-sensitive drawing canvas \
and a minimalist interface designed for visual note-taking."
HOMEPAGE = "https://apps.kde.org/washipad/"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "graphics"

LICENSE = "GPL-3.0-only"
LIC_FILES_CHKSUM = "file://LICENSES/GPL-3.0-only.txt;md5=49fc03046e56a282c0c743b5d3a55b7c"

PV = "1.0.0"
PR = "r0"

inherit kde6-ecm

SRC_URI = "git://invent.kde.org/graphics/washipad;nobranch=1;protocol=https"
SRCREV = "77a311837548ac4bfdc495d07476dcb260f7aff3"

DEPENDS:append = " \
    qtdeclarative6 \
    qtsvg6 \
    \
    kirigami6 \
    kirigami6-addons \
    ki18n6-native ki18n6 \
    kcoreaddons6 \
    kcrash6 \
"

FILES:${PN} += " \
    ${datadir}/metainfo \
"
