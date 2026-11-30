SUMMARY = "KDE Plasma backend for XDG Desktop Portal"
DESCRIPTION = "Provides the KDE Plasma implementation of the XDG Desktop \
Portal interfaces for desktop application integration. It supports file \
selection, application launching, printing, screenshots, screen sharing, \
remote desktop sessions, input capture, global shortcuts, notifications \
and desktop settings through standardized D-Bus interfaces. It enables \
controlled access to desktop resources for sandboxed and native applications."

HOMEPAGE = "https://invent.kde.org/plasma/xdg-desktop-portal-kde"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "desktop"

LICENSE = "BSD-2-Clause AND MIT AND CC0-1.0 AND GPL-2.0-or-later AND LGPL-2.0-or-later AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "wayland"

DEPENDS:append = " \
    wayland wayland-native \
    wayland-protocols \
    libxkbcommon \
    pipewire \
    \
    qtdeclarative6 \
    qtwayland6 qtwayland6-native \
    \
    plasma-wayland-protocols-kf6 \
    \
    kglobalaccel6 \
    kio6 \
    kirigami6 \
    knotifications6 \
    kservice6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    kiconthemes6 \
    kstatusnotifieritem6 \
    kcrash6 \
    \
    kwayland6 \
    kpipewire6 \
"

# Next release add -> PACKAGECONFIG[libei] = ",, libei"
PACKAGECONFIG[kio-fuse] = ",,,,kio-fuse"
PACKAGECONFIG:append = " \
    kio-fuse \
"

EXTRA_OECMAKE:append = " \
    -DCMAKE_DISABLE_FIND_PACKAGE_KIOFuse=ON \
"

RDEPENDS:${PN} += " \
    xdg-desktop-portal \
"

FILES:${PN} += " \
    ${datadir}/xdg-desktop-portal \
    ${datadir}/knotifications6 \
"
