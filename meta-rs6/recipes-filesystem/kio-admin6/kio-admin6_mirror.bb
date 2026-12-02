SUMMARY = "Administrative file operations for KDE applications"
DESCRIPTION = "KIO Admin provides the admin:// protocol for performing \
privileged file operations through KDE's KIO framework. It uses a \
D-Bus-activated helper and Polkit authorization to access files as \
an administrator without running the file manager itself as root."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/system/kio-admin"
SECTION = "utils"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND FSFAP AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit rs6 features_check

REQUIRED_DISTRO_FEATURES = "polkit"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
"

DEPENDS:append = " \
    dbus \
    polkit \
    \
    polkit-qt6-1 \
    \
    kio6 \
"

FILES:${PN}-bin += " \
    ${KDE6_INSTALL_DBUSDIR}/system.d/org.kde.kio.admin.conf \
    ${datadir}/dbus-1/system-services/org.kde.kio.admin.service \
    ${datadir}/polkit-1/actions/org.kde.kio.admin.policy \
"

RDEPENDS:${PN}-plugins:append = " \
    ${PN}-bin \
"

RDEPENDS:${PN}-bin:append = " \
    dbus \
    polkit \
"
