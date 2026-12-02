SUMMARY = "Clock, alarms, timers and stopwatch application for KDE Plasma"
DESCRIPTION = "KClock is a convergent Kirigami-based clock application for \
desktop and mobile devices. It provides world clocks, alarms, countdown \
timers and a stopwatch, with a background D-Bus daemon for alarm scheduling, \
notifications and audio playback. It supports Plasma applets, KRunner, \
picture-in-picture windows and Wayland lockscreen alarm integration."
BUGTRACKER = "https://bugs.kde.org/describecomponents.cgi?product=KClock"
HOMEPAGE = "https://invent.kde.org/plasma-mobile/kclock"
SECTION = "utils"

LICENSE = "CC-BY-4.0 AND CC0-1.0 AND GPL-2.0-or-later AND \
    GPL-3.0-or-later AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND MIT"

LIC_FILES_CHKSUM = " \
    file://LICENSES/CC-BY-4.0.txt;md5=28bacf04b75cbad10cb7871e0b063188 \
    file://LICENSES/CC0-1.0.txt;md5=65d3616852dbf7b1a6d4b53b00626032 \
    file://LICENSES/GPL-2.0-or-later.txt;md5=4cc91856b08b094b4f406a29dc61db21 \
    file://LICENSES/GPL-3.0-or-later.txt;md5=1ebbd3e34237af26da5dc08a4e440464 \
    file://LICENSES/LGPL-2.0-or-later.txt;md5=e3e049b303846e4de3eeafccf035a404 \
    file://LICENSES/LGPL-2.1-or-later.txt;md5=4fbd65380cdd255951079008b364516c \
    file://LICENSES/MIT.txt;md5=4dd71a82d66fd9e3ca0cc65b8be370c0 \
"

# FIXME Look at LockscreenUtils.cpp contains unguarded includes:


inherit rs6 features_check

REQUIRED_DISTRO_FEATURES = "wayland"

PACKAGECONFIG[plasmoid] = "-DBUILD_PLASMOID=ON,-DBUILD_PLASMOID=OFF, \
    kio6 kjobwidgets6 kpackage6-native libplasma6, \
    kcmutils6-qmlplugins libplasma6-qmlplugins"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    plasmoid \
"

DEPENDS:append = " \
    wayland wayland-native \
    wayland-protocols \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtsvg6 \
    qtwayland6 qtwayland6-native \
    \
    kirigami6-addons \
    \
    kcrash6 \
    kdbusaddons6 \
    kirigami6 \
    knotifications6 \
    kstatusnotifieritem6 \
    ksvg6 \
    kwindowsystem6 \
    plasma-wayland-protocols-kf6 \
"

# LockscreenUtils.cpp is not fully guarded when this option is disabled.
EXTRA_OECMAKE:append = " \
    -DKCLOCK_BUILD_SHELL_OVERLAY=ON \
"

RDEPENDS:${PN}:append = " \
    sound-theme-freedesktop \
    \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-qmlplugins \
    qtmultimedia6-plugins \
    qtsvg6-plugins \
    qtwayland6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kcoreaddons6-qmlplugins \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    ksvg6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    \
    plasma-integration6 \
    powerdevil6 \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_SYSCONFDIRAUTOSTARTDIR}/org.kde.kclockd-autostart.desktop \
    ${KDE6_INSTALL_KNOTIFY6RCDIR}/kclockd.notifyrc \
    ${datadir}/krunner/dbusplugins/org.kde.kclock.desktop \
    ${datadir}/plasma/plasmoids/org.kde.plasma.kclock_1x2 \
"
