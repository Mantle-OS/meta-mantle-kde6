SUMMARY = "PipeWire multimedia streaming and recording libraries for KDE"
DESCRIPTION = "KPipeWire provides C++ libraries and QML components for \
integrating PipeWire multimedia streams into KDE and Qt applications. \
It supports audio and video stream capture, DMA-BUF buffer handling, \
hardware-accelerated rendering, media stream monitoring and multimedia \
recording through FFmpeg, including software and hardware video encoding."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/kpipewire"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND Apache-2.0 AND GPL-2.0-or-later AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "opengl wayland"

DEPENDS:append = " \
    qtdeclarative6 \
    \
    libdrm \
    virtual/egl \
    virtual/libgbm \
    \
    pipewire \
    ffmpeg \
    libepoxy \
    libva \
"

RDEPENDS:${PN} += " \
    pipewire \
"
