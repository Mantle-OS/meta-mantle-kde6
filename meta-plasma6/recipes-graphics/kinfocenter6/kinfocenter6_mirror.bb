SUMMARY = "Hardware and system information modules for KDE Plasma"
DESCRIPTION = "KInfoCenter provides graphical modules for inspecting \
hardware, operating system information and system capabilities. It \
displays processor, memory, storage, USB, PCI, network, audio, graphics, \
display, power consumption and firmware security information. It \
integrates with KDE System Settings and uses external diagnostic \
utilities where appropriate."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/kinfocenter"
SECTION = "system"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND FSFAP AND \
    GPL-2.0-or-later AND LGPL-2.1-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL) AND \
    GFDL-1.2-no-invariants-or-later"

SRC_URI:append = " file://0001-check-if-QtBinariesDir-is-already-defined.patch"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "opengl vulkan polkit"

PACKAGECONFIG[kdoctools] = "-DBUILD_DOC=ON, -DBUILD_DOC=OFF, kdoctools6 kdoctools6-native libxslt-native karchive6-native"
PACKAGECONFIG[usb] = "-DCMAKE_DISABLE_FIND_PACKAGE_USB1=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_USB1=ON, libusb1"

PACKAGECONFIG:append = " \
    kcmutils \
    usb \
"

EXTRA_OECMAKE:append = " -DQtBinariesDir:PATH=${QT6_INSTALL_BINDIR}"

DEPENDS:append = " \
    libdrm \
    udev \
    virtual/egl \
    vulkan-headers \
    \
    qtdeclarative6 \
    qtgraphs \
    qtquick3d6 qtquick3d6-native \
    \
    kio6 \
    kirigami6 \
    kservice6 \
    solid6 \
"


RDEPENDS:${PN}:append = " \
    polkit \
    \
    qtdeclarative6-qmlplugins \
    qtgraphs-qmlplugins \
    \
    kcmutils6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kdeclarative6-qmlplugins \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    \
    systemsettings6 \
    systemsettings6-bin \
"

RRECOMMENDS:${PN}:append = " \
    avahi-daemon \
    hwdata \
    iproute2-ip \
    libdisplay-info-bin \
    lmsensors-sensors \
    pciutils \
    pulseaudio-pactl \
    upower \
    util-linux-lsblk \
    util-linux-lscpu \
    vulkan-tools \
    ${@bb.utils.contains('DISTRO_FEATURES', 'wayland', 'wayland-utils', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opencl', 'clinfo', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11 x11', 'xdpyinfo mesa-demos-info', '', d)} \
"

RRECOMMENDS:${PN}:append:x86 = " dmidecode"
RRECOMMENDS:${PN}:append:x86-64 = " dmidecode"
RRECOMMENDS:${PN}:append:arm = " dmidecode"
RRECOMMENDS:${PN}:append:aarch64 = " dmidecode"
RRECOMMENDS:${PN}:append:powerpc = " dmidecode"
RRECOMMENDS:${PN}:append:powerpc64 = " dmidecode"

RDEPENDS:${PN}-plugins:append = " \
    ${PN}-qmlplugins \
    ${PN}-bin \
"

FILES:${PN}:append = " \
    ${datadir}/kinfocenter \
    ${datadir}/polkit-1/actions \
"

FILES:${PN}-qmlplugins:append = " ${KDE6_INSTALL_LIBDIR}/libKInfoCenterInternal.so"
