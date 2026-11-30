SUMMARY = "Display configuration and output management library for KDE Plasma"
DESCRIPTION = "Libkscreen provides a Qt-based C++ API for discovering, \
configuring and monitoring display outputs. It supports display modes, \
resolutions, refresh rates, scaling, orientation, output positioning \
and display power management under Wayland. It also provides the \
kscreen-doctor command-line utility for inspecting and modifying \
display configurations."

HOMEPAGE = "https://invent.kde.org/plasma/libkscreen"
BUGTRACKER = "https://bugs.kde.org/describecomponents.cgi?product=KScreen"
SECTION = "libs"

LICENSE = "GPL-2.0-only OR GPL-3.0-only OR LGPL-2.1-or-later OR LicenseRef-KDE-Accepted-GPL"

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "wayland"

DEPENDS:append = " \
    wayland \
    wayland-native \
    \
    qtwayland6 \
    qtwayland6-native \
    \
    plasma-wayland-protocols-kf6 \
"

PACKAGECONFIG[jq] = ",,jq-native,jq"
PACKAGECONFIG:append = " jq"

FILES:${PN} += " ${datadir}/zsh"
