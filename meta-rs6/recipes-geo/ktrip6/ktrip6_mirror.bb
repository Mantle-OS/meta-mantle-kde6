SUMMARY = "Public transport journey planner"
DESCRIPTION = "KTrip is a public transport assistant for desktop and mobile \
devices, providing journey searches, departure boards, stop information and \
connection details through the KPublicTransport library."
BUGTRACKER = "https://invent.kde.org/utilities/ktrip/-/issues"
HOMEPAGE = "https://invent.kde.org/utilities/ktrip"
SECTION = "applications"
LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND CC-BY-SA-4.0 AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND LGPL-2.0-or-later"

inherit rs6 features_check

REQUIRED_DISTRO_FEATURES = "${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)}"
ANY_OF_DISTRO_FEATURES = "wayland kde_x11"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    \
    kirigami6-addons \
    \
    qqc2-desktop-style6 \
    kcrash6 \
    kirigami6 \
    \
    kpublictransport6 \
"

RDEPENDS:${PN}-bin:append = " \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    qqc2-desktop-style6-qmlplugins \
    kcoreaddons6-qmlplugins \
    kirigami6-qmlplugins \
    \
    kpublictransport6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    ca-certificates \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR}/ktripsettings.kcfg \
"
