SUMMARY = "SDDM login screen configuration module for KDE Plasma"
DESCRIPTION = "SDDM KCM provides a graphical interface for configuring \
the Simple Desktop Display Manager through KDE System Settings. It supports \
login screen theme management, background customization, automatic login, \
session selection and synchronization of Plasma appearance settings with \
the SDDM greeter. Privileged configuration operations are performed \
through a KAuth helper."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/sddm-kcm"
SECTION = "desktop"

LICENSE = "CC0-1.0 AND GPL-2.0-or-later AND \
    (GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6

PACKAGECONFIG:append = " kcmutils"

DEPENDS:append = " \
    qtdeclarative6 \
    \
    karchive6 \
    kio6 \
    knewstuff6 \
    kservice6 \
    kwidgetsaddons6 \
"

EXTRA_OECMAKE:append = " \
    -DSDDM_CONFIG_FILE:PATH=${sysconfdir}/sddm.conf \
    -DSDDM_CONFIG_DIR:PATH=${sysconfdir}/sddm.conf.d \
    -DSDDM_SYSTEM_CONFIG_DIR:PATH=${nonarch_libdir}/sddm/sddm.conf.d \
    -DXSESSIONS_DIR:PATH=${datadir}/xsessions \
    -DWAYLAND_SESSIONS_DIR:PATH=${datadir}/wayland-sessions \
"

RDEPENDS:${PN}:append = " \
    polkit \
    \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-qmlplugins \
    \
    sddm \
    \
    kcmutils6-qmlplugins \
    kirigami6-qmlplugins \
    knewstuff6-qmlplugins \
"

FILES:${PN}:append = " \
    ${datadir}/knsrcfiles \
    ${datadir}/polkit-1/actions \
"
