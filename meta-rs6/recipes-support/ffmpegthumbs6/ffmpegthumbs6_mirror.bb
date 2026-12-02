SUMMARY = "FFmpeg-based video thumbnail generator for KDE"
DESCRIPTION = "FFmpegThumbs provides a KIO thumbnail creator for video files. \
It uses FFmpeg libraries to decode video frames and extract embedded cover \
images, allowing KDE file managers and other KIO applications to display \
video previews without launching an external media player."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/multimedia/ffmpegthumbs"
SECTION = "multimedia"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND GPL-2.0-or-later"

inherit rs6

PACKAGECONFIG[fuzzers] = "-DBUILD_FUZZERS=ON,-DBUILD_FUZZERS=OFF"
PACKAGECONFIG[fuzzers-qt-minimal] = "-DFUZZERS_USE_QT_MINIMAL_INTEGRATION_PLUGIN=ON,-DFUZZERS_USE_QT_MINIMAL_INTEGRATION_PLUGIN=OFF"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
"

DEPENDS:append = " \
    ffmpeg \
    \
    kio6 \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
    ${KDE6_INSTALL_METAINFODIR}/org.kde.ffmpegthumbs.metainfo.xml \
"

# FILES:${PN}-dev:remove = "${KDE6_INSTALL_METAINFODIR}"
