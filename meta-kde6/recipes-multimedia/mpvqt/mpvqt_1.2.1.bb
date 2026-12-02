SUMMARY = "Qt Quick wrapper library for libmpv"
DESCRIPTION = "MpvQt provides a Qt Quick framebuffer item and a controller \
for embedding the libmpv media playback engine into Qt applications. \
It exposes playback commands, properties and events and integrates the \
OpenGL rendering interface with the Qt Quick scene graph."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/libraries/mpvqt"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND MIT AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI = " \
    git://github.com/KDE/mpvqt.git;branch=master;protocol=https \
    file://0001-guard-QPA-native-display-interfaces.patch \
"

SRCREV = "8a4d1ae9d1a1c5c94cd96bccb5330b83c1704b99"

inherit kde6-ecm features_check
REQUIRED_DISTRO_FEATURES = "opengl"

DEPENDS:append = " \
    mpv \
    \
    qtdeclarative6 \
"

PACKAGECONFIG[examples] = "-DBUILD_EXAMPLES=ON, -DBUILD_EXAMPLES=OFF, qtdeclarative6-native"
