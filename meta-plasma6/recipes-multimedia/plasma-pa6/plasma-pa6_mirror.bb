SUMMARY = "Audio volume control for KDE Plasma"
DESCRIPTION = "Plasma PA provides a system tray volume control applet, \
audio configuration module and global audio shortcuts for KDE Plasma. \
It manages playback and recording devices, application audio streams, \
volume levels and audio profiles through the PulseAudio API."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-pa"
SECTION = "multimedia"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND \
    LGPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "pulseaudio"

DEPENDS:append = " \
    glib-2.0 \
    libcanberra \
    pulseaudio \
    \
    qtdeclarative6 qtdeclarative6-native \
    \
    pulseaudio-qt6 \
    kirigami6-addons \
    \
    kcmutils6 kcmutils6-native \
    kdbusaddons6 \
    kdeclarative6 \
    kglobalaccel6 \
    kirigami6 \
    kitemmodels6 \
    kstatusnotifieritem6 \
    ksvg6 \
    \
    libplasma6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kcmutils6-qmlplugins \
    kconfig6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
    ksvg6-qmlplugins \
    \
    libplasma6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    sound-theme-freedesktop \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
"
