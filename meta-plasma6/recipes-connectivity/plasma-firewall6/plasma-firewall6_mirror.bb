SUMMARY = "System firewall management for KDE Plasma"
DESCRIPTION = "Plasma Firewall provides a graphical interface for managing \
system firewall configuration through KDE System Settings. It supports \
FirewallD and Uncomplicated Firewall (UFW) backends, allowing users to \
manage firewall rules, configure policies and monitor active network \
connections."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-firewall"
SECTION = "security"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND FSFAP AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI:append = " \
    file://0001-so-version-to-the-firewall-core-lib.patch \
    file://0002-update-python-runtime-properties-for-the-ufw-helper.patch \
"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "systemd polkit"
REQUIRED_DISTRO_FEATURES:append = "${@bb.utils.contains('PACKAGECONFIG', 'firewalld', ' gobject-introspection-data', '', d)}"
REQUIRED_DISTRO_FEATURES:append = "${@bb.utils.contains('PACKAGECONFIG', 'ufw', ' ipv6', '', d)}"

PACKAGECONFIG[firewalld] = "-DBUILD_FIREWALLD_BACKEND=ON, -DBUILD_FIREWALLD_BACKEND=OFF, , firewalld"
PACKAGECONFIG[ufw] = "-DBUILD_UFW_BACKEND=ON, -DBUILD_UFW_BACKEND=OFF, , ufw"

PACKAGECONFIG:append = " firewalld"

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kcmutils6-native \
"

RDEPENDS:${PN}:append = " \
    iproute2-ss \
    \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
"

FILES:${PN}:append = " \
    ${datadir}/kcm_ufw \
    ${datadir}/polkit-1/actions \
"
