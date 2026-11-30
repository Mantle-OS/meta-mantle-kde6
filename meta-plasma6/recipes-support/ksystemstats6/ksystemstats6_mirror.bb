SUMMARY = "System resource statistics collection daemon for KDE Plasma"
DESCRIPTION = "KSystemStats provides a background daemon for collecting \
and publishing system resource statistics through D-Bus. It supports \
plugin-based monitoring of CPU utilization, memory consumption, network \
interfaces, storage devices, power consumption, GPU utilization, hardware \
sensors and Linux pressure stall information. It supplies system statistics \
to Plasma System Monitor, desktop widgets and other monitoring applications."

HOMEPAGE = "https://invent.kde.org/plasma/ksystemstats"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "admin"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6

DEPENDS:append = " \
    lmsensors \
    libnl \
    \
    solid6 \
    kio6 \
    kcrash6 \
    \
    libksysguard6 \
"

PACKAGECONFIG[networkmanager] = "-DWITH_NM=ON, -DWITH_NM=OFF, networkmanager-qt6"
PACKAGECONFIG[gpu] = "-DCMAKE_DISABLE_FIND_PACKAGE_UDev=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_UDev=ON, \
    systemd \
    libdrm \
    libcap libcap-native \
"

PACKAGECONFIG:append = " \
    networkmanager \
    ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', 'gpu', '', d)} \
"
