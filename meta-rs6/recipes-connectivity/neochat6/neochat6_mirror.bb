SUMMARY = "Matrix messaging client for Plasma"
DESCRIPTION = "NeoChat provides a Kirigami-based client for the Matrix \
decentralized communication protocol. It supports encrypted messaging, \
rooms and spaces, media attachments, voice messages, location sharing, \
device verification, notifications and multiple accounts."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=neochat"
HOMEPAGE = "https://invent.kde.org/network/neochat"
SECTION = "network"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND GPL-2.0-or-later AND GPL-3.0-only AND GPL-3.0-or-later AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND MIT AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI:append = " file://0001-Remove-hardcoded-x11-flags.patch"

inherit rs6 features_check
REQUIRED_DISTRO_FEATURES = "webengine"

PACKAGECONFIG[unifiedpush] = "-DWITH_UNIFIEDPUSH=ON, -DWITH_UNIFIEDPUSH=OFF, kunifiedpush6"
PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    unifiedpush \
"

DEPENDS:append = " \
    cmark \
    icu \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtlocation6 \
    qtmultimedia6 \
    qtpositioning6 \
    qtspeech6 \
    qtsvg6 \
    qtwebview6 \
    \
    libquotient \
    qcoro \
    \
    kirigami6-addons \
    kquickimageeditor6 \
    \
    kcolorscheme6 \
    kcrash6 \
    kdbusaddons6 \
    kiconthemes6 \
    kio6 \
    kirigami6 \
    kitemmodels6 \
    knotifications6 \
    kquickcharts6 \
    kwindowsystem6 \
    prison6 \
    purpose6 \
    qqc2-desktop-style6 \
    sonnet6 \
    syntax-highlighting6 \
"
EXTRA_OECMAKE:append = " -DCMAKE_DISABLE_FIND_PACKAGE_KF6DocTools=ON"
RDEPENDS:${PN}:append = " \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
    qtlocation6-plugins \
    qtlocation6-qmlplugins \
    qtmultimedia6-plugins \
    qtmultimedia6-qmlplugins \
    qtpositioning6-qmlplugins \
    qtwebview6-plugins \
    qtwebview6-qmlplugins \
    \
    libquotient-qmlplugins \
    \
    kirigami6-addons-qmlplugins \
    kquickimageeditor6-qmlplugins \
    \
    kconfig6-qmlplugins \
    kcoreaddons6-qmlplugins \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
    knotifications6-qmlplugins \
    kquickcharts6-qmlplugins \
    prison6-qmlplugins \
    purpose6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
    sonnet6-qmlplugins \
    syntax-highlighting6-qmlplugins \
"

RDEPENDS:${PN}-plugins:append = " ${PN}-bin"

RRECOMMENDS:${PN}:append = " \
    qtpositioning6-plugins \
    qtspeech6-plugins \
    qtsvg6-plugins \
    \
    breeze-icons6 \
    kwallet6 \
    purpose6-plugins \
    \
    plasma-integration6 \
    ${@bb.utils.contains('PACKAGECONFIG', 'unifiedpush', 'kunifiedpush6-distributor', '', d)} \
"

FILES:${PN} += " \
    ${KDE6_INSTALL_KCFGDIR}/neochatconfig.kcfg \
    ${KDE6_INSTALL_KNOTIFY6RCDIR}/neochat.notifyrc \
    ${datadir}/krunner/dbusplugins/org.kde.neochat.desktop \
"
