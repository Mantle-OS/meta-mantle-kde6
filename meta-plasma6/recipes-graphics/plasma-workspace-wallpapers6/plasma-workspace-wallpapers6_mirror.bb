SUMMARY = "Additional desktop wallpapers for KDE Plasma"
DESCRIPTION = "Plasma Workspace Wallpapers provides a collection of \
photographic, artistic and abstract desktop backgrounds for KDE Plasma. \
It includes historical Plasma wallpapers and additional community \
artwork in multiple resolutions."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-workspace-wallpapers"
SECTION = "graphics"

LICENSE = "GPL-2.0-only AND LGPL-3.0-only AND CC-BY-SA-4.0"
LIC_FILES_CHKSUM = " \
    file://COPYING;md5=5c213a7de3f013310bd272cdb6eb7a24 \
    file://Autumn/metadata.json;beginline=57;endline=57;md5=cacc0de7f7cc53588a43983a426f2b51 \
    file://IceCold/metadata.json;beginline=57;endline=57;md5=e27c47378d52a784c8eb07ff84fadb98 \
"

inherit plasma6

FILES:${PN}:append = " ${KDE6_INSTALL_WALLPAPERDIR}"
