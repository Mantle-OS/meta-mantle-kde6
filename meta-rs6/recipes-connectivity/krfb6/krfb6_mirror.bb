SUMMARY = "Remote desktop sharing server for KDE"
DESCRIPTION = "KRfb provides remote desktop sharing through the Remote Framebuffer \
(RFB) protocol, allowing VNC clients to view and interact with a KDE session. \
It supports X11 framebuffer capture and input handling, optional PipeWire-based \
screen sharing and remote desktop portal integration, and virtual monitors."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/network/krfb"
SECTION = "network"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND GPL-2.0-or-later AND GPL-3.0-or-later AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

# FIXME: Recheck the old zlib linkage patch when building with X11 enabled.

inherit rs6 features_check

REQUIRED_DISTRO_FEATURES = "kde_x11 x11"

PACKAGECONFIG[pipewire] = "-DDISABLE_PIPEWIRE=OFF,-DDISABLE_PIPEWIRE=ON,kpipewire6 pipewire plasma-wayland-protocols-kf6 kwayland6 wayland wayland-native qtwayland6 qtwayland6-native"

PACKAGECONFIG:append = " \
    kconfig \
    ki18n \
    kcoreaddons \
    kdoctools \
    pipewire \
"

DEPENDS:append = " \
    libvncserver \
    zlib \
    virtual/libx11 \
    libxcb \
    libxdamage \
    libxext \
    libxtst \
    xcb-util-image \
    \
    kcrash6 \
    kdbusaddons6 \
    kdnssd6 \
    knotifications6 \
    kstatusnotifieritem6 \
    kwallet6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    kxmlgui6 \
"


FILES:${PN}:append = " \
    ${datadir}/krfb \
"
