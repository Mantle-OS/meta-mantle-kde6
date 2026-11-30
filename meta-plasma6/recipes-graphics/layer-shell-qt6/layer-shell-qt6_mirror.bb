SUMMARY = "Qt integration library for the Wayland layer shell protocol"
DESCRIPTION = "LayerShellQt provides C++ and QML interfaces for creating \
Wayland surfaces using the wlr-layer-shell protocol. It allows applications \
to control surface placement, anchoring, stacking layers, margins, \
exclusive screen regions and keyboard interactivity. The library enables \
the implementation of desktop panels, docks, overlays, notifications \
and other desktop shell components on compatible Wayland compositors."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=layer-shell-qt"
HOMEPAGE = "https://invent.kde.org/plasma/layer-shell-qt"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND LGPL-3.0-or-later AND MIT"

inherit plasma6 features_check pkgconfig
REQUIRED_DISTRO_FEATURES = "wayland"

DEPENDS:append = " \
    qtdeclarative6 \
    qtwayland6 qtwayland6-native \
    \
    wayland-native wayland \
    wayland-protocols \
    \
    libxkbcommon xkeyboard-config \
    pkgconfig-native \
"
