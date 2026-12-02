SUMMARY = "KDE wallet and password management application"
DESCRIPTION = "KWalletManager provides a graphical interface for creating \
and managing KDE wallets, inspecting stored credentials, controlling \
application access and configuring wallet services."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=kwalletmanager"
HOMEPAGE = "https://invent.kde.org/utilities/kwalletmanager"
SECTION = "applications"
LICENSE = "CC0-1.0 AND FSFAP AND GFDL-1.2-no-invariants-or-later AND GPL-2.0-or-later AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND LGPL-2.0-only AND LGPL-2.0-or-later"

inherit rs6

# PACKAGECONFIG[kauth] = "-DENABLE_KAUTH=ON,-DENABLE_KAUTH=OFF,kauth6 kauth6-native"
# PACKAGECONFIG[kdoctools] = "-DBUILD_DOC=ON,-DBUILD_DOC=OFF,kdoctools6 kdoctools6-native"

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
    kcmutils \
"

DEPENDS:append = " \
    kauth6 kauth6-native \
    \
    karchive6 \
    kcodecs6 \
    kconfigwidgets6 \
    kcrash6 \
    kdbusaddons6 \
    kcmutils6 \
    kio6 \
    kitemviews6 \
    kjobwidgets6 \
    kservice6 \
    kstatusnotifieritem6 \
    kwallet6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    kxmlgui6 \
"

EXTRA_OECMAKE:append = " -DENABLE_KAUTH=ON"

RDEPENDS:${PN}-bin:append = " \
    kwallet6-bin \
    kio6-bin kio6-plugins \
    qtsvg6-plugins \
    ${@bb.utils.contains('PACKAGECONFIG', 'kauth', 'kauth6-plugins kcmutils6-bin', '', d)} \
"

RRECOMMENDS:${PN}-bin:append = " \
    ${@bb.utils.contains('PACKAGECONFIG', 'kauth', '${PN}-plugins', '', d)} \
"

RDEPENDS:${PN}-plugins:append = " \
    ${@bb.utils.contains('PACKAGECONFIG', 'kauth', '${PN} ${PN}-bin kauth6-plugins', '', d)} \
"

FILES:${PN}:append = " \
    ${datadir}/polkit-1/actions/org.kde.kcontrol.kcmkwallet5.policy \
"

FILES:${PN}-bin:append = " \
    ${libexecdir}/kf6/kauth/kcm_kwallet_helper5 \
"
