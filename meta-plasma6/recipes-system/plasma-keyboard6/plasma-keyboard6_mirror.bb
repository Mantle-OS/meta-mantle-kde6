SUMMARY = "Virtual keyboard for KDE Plasma"
DESCRIPTION = "Plasma Keyboard provides an on-screen keyboard based on \
Qt Virtual Keyboard for Wayland-based Plasma environments. It includes \
multilingual keyboard layouts, input method integration, candidate \
selection, diacritic overlays, text expansion, sound effects, haptic \
feedback and a System Settings configuration module."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-keyboard"
SECTION = "inputmethods"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND FSFAP AND \
    GPL-2.0-or-later AND GPL-3.0-only AND GPL-3.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "opengl wayland"

# Upstream uses inconsistent spelling for the sound configuration option.
PACKAGECONFIG[sounds] = "-DPLASMA_KEYBOARD_SOUNDS_ENABLED=ON -DPLASMA_KEYBOARD_SOUND_ENABLED=ON, -DPLASMA_KEYBOARD_SOUNDS_ENABLED=OFF -DPLASMA_KEYBOARD_SOUND_ENABLED=OFF"
PACKAGECONFIG[vibration] = "-DPLASMA_KEYBOARD_VIBRATION_ENABLED=ON, -DPLASMA_KEYBOARD_VIBRATION_ENABLED=OFF"

PACKAGECONFIG:append = " \
    sounds \
    vibration \
"

DEPENDS:append = " \
    libxkbcommon \
    wayland wayland-native \
    wayland-protocols \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtvirtualkeyboard6 \
    qtwayland6 qtwayland6-native \
    \
    kcmutils6-native \
    kcrash6 \
    kirigami6 \
    \
    libplasma6 \
"

RDEPENDS:${PN}:append = " \
    qtvirtualkeyboard6-plugins \
    qtvirtualkeyboard6-qmlplugins \
    \
    kirigami6-qmlplugins \
    kcmutils6-qmlplugins \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
    ${datadir}/plasma/keyboard \
"
