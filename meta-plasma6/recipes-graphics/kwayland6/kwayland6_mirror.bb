SUMMARY = "Qt-based Wayland client library for KDE Plasma"
DESCRIPTION = "KWayland provides a Qt-style C++ API for interacting with \
Wayland compositors and protocol extensions. It wraps low-level Wayland \
client interfaces using Qt signals, objects and data types, simplifying \
the management of connections, registries, surfaces, outputs and input \
devices. The library integrates with the QtWayland platform plugin and \
supports standard Wayland protocols and KDE Plasma-specific extensions."
HOMEPAGE = "https://invent.kde.org/plasma/kwayland"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"
HOMEPAGE = "https://api.kde.org/frameworks/kwayland/html/index.html"

LICENSE = "BSD-3-Clause AND MIT AND MIT-CMU AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6 
inherit features_check

REQUIRED_DISTRO_FEATURES = "wayland opengl"

DEPENDS:append = " \
    plasma-wayland-protocols-kf6 \
    qtwayland6 qtwayland6-native \
    wayland-native wayland wayland-protocols \
    virtual/egl \
"

