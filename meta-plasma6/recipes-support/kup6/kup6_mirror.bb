SUMMARY = "Automated backup management for KDE Plasma"
DESCRIPTION = "Kup provides automated file backup management through \
KDE Plasma System Settings. It supports synchronized filesystem backups \
using rsync and incremental versioned backups using bup. Kup includes \
backup scheduling, removable storage monitoring, notifications, \
archive browsing and file restoration capabilities."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/kup"
SECTION = "utils"

LICENSE = "GPL-2.0-only AND \
    GPL-2.0-or-later AND \
    (GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "opengl wayland"

PACKAGECONFIG[rsync] = ", , , rsync"
PACKAGECONFIG[bup] = ", , , python3-bup"

PACKAGECONFIG:append = " \
    rsync \
    bup \
"

DEPENDS:append = " \
    libgit2 \
    \
    qtdeclarative6 qtdeclarative6-native \
    \
    kcmutils6-native \
    kconfigwidgets6 \
    kcrash6 \
    kdbusaddons6 \
    kidletime6 \
    kio6 \
    kjobwidgets6 \
    knotifications6 \
    solid6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    kxmlgui6 \
    \
    libplasma6 \
"

RDEPENDS:${PN}-plugins:append = " \
    qtdeclarative6-qmlplugins \
    \
    kcmutils6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kirigami6-qmlplugins \
    \
    libplasma6-qmlplugins \
"

FILES:${PN}:append = " ${KDE6_INSTALL_KNOTIFY6RCDIR}"
