SUMMARY = "System monitoring and process management libraries for KDE Plasma"
DESCRIPTION = "Libksysguard provides libraries and components for monitoring \
system resources, hardware sensors, running processes and application \
resource consumption. It includes interfaces for collecting CPU, memory, \
network and GPU statistics, managing processes, formatting sensor data \
and displaying configurable sensor visualizations through Qt and QML. \
It provides the underlying infrastructure used by Plasma System Monitor \
and system monitoring widgets."

HOMEPAGE = "https://invent.kde.org/plasma/libksysguard"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"

LICENSE = "LGPL-2.1-only"
LIC_FILES_CHKSUM = "file://LICENSES/LGPL-2.1-only.txt;md5=147a320ed8b16b036829a0c71d424153"

inherit plasma6

DEPENDS:append = " \
    zlib \
    libnl \
    lmsensors \
    libdrm \
    \
    qtdeclarative6 \
    \
    kservice6 \
    kpackage6 \
    knewstuff6 \
    solid6 \
"

PACKAGECONFIG[kauth-helper] = "-DENABLE_KAUTH_HELPER=ON, -DENABLE_KAUTH_HELPER=OFF"
PACKAGECONFIG[network] = "-DCMAKE_DISABLE_FIND_PACKAGE_libpcap=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_libpcap=ON, \
    libpcap libcap libcap-native \
"
PACKAGECONFIG[udev] = "-DCMAKE_DISABLE_FIND_PACKAGE_UDev=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_UDev=ON, systemd"

PACKAGECONFIG:append = " \
    kauth-helper \
    network \
    ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', 'udev', '', d)} \
"

FILES:${PN} += " \
    ${datadir}/ksysguard \
    ${datadir}/knsrcfiles \
    ${datadir}/polkit-1 \
"
