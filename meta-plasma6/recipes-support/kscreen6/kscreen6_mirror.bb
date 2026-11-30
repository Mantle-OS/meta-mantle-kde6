SUMMARY = "Display configuration and management tools for KDE Plasma"
DESCRIPTION = "KScreen provides graphical and command-line tools for \
configuring and managing display outputs in KDE Plasma. It supports \
multi-monitor layouts, display resolutions, refresh rates, scaling, \
rotation, HDR calibration, color profiles and adaptive synchronization. \
It includes a System Settings module, display configuration plasmoid, \
on-screen display service and command-line management utilities."

HOMEPAGE = "https://invent.kde.org/plasma/kscreen"
BUGTRACKER = "https://bugs.kde.org/describecomponents.cgi?product=KScreen"
SECTION = "x11/base"

LICENSE = "GPL-2.0-or-later AND LGPL-2.0-or-later AND CC0-1.0 AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "wayland"

DEPENDS:append = " \
    kdbusaddons6 \
    kcmutils6-native \
    ksvg6 \
    kxmlgui6 \
    kcrash6 \
    kwindowsystem6 \
    kitemmodels6 \
    \
    qtdeclarative6 \
    qtwayland6 qtwayland6-native \
    \
    wayland wayland-native \
    wayland-protocols \
    \
    layer-shell-qt6 \
    libkscreen6 \
    libplasma6 \
    plasma5support6 \
"

FILES:${PN} += " \
    ${datadir}/kscreen \
    ${datadir}/kglobalaccel \
"

FILES:${PN}-bin += " \
    ${datadir}/fish/vendor_completions.d/kscreenctl.fish \
    ${KDE6_INSTALL_ZSHAUTOCOMPLETEDIR}/_kscreenctl \
"
