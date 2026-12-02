SUMMARY = "Fediverse client for Plasma"
DESCRIPTION = "Tokodon provides a Kirigami-based interface for interacting \
with Mastodon and other compatible Fediverse services. It supports multiple \
accounts, timelines, conversations, notifications, media playback, post \
composition and moderation tools, with optional in-app authentication \
and UnifiedPush notification support."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=Tokodon"
HOMEPAGE = "https://invent.kde.org/network/tokodon"
SECTION = "network"

LICENSE = "AGPL-3.0-or-later AND BSD-2-Clause AND BSD-3-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND GPL-2.0-or-later AND GPL-3.0-or-later AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND MIT AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit rs6

PACKAGECONFIG[unifiedpush] = "-DCMAKE_DISABLE_FIND_PACKAGE_KUnifiedPush=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_KUnifiedPush=ON, openssl kunifiedpush6"
PACKAGECONFIG[webview] = "-DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebView=OFF, -DCMAKE_DISABLE_FIND_PACKAGE_Qt6WebView=ON, qtwebview6,qtwebview6-plugins qtwebview6-qmlplugins"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    \
    unifiedpush \
    ${@bb.utils.contains('DISTRO_FEATURES', 'webengine', 'webview', '', d)} \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtsvg6 \
    qtwebsockets6 \
    \
    qcoro \
    qtkeychain \
    \
    kirigami6-addons \
    \
    kcolorscheme6 \
    kdbusaddons6 \
    kdeclarative6 \
    kio6 \
    kirigami6 \
    kitemmodels6 \
    knotifications6 \
    kwindowsystem6 \
    prison6 \
    purpose6 \
    qqc2-desktop-style6 \
    sonnet6 \
"

RDEPENDS:${PN}:append = " \
    ca-certificates \
    \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-plugins \
    qtmultimedia6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kdeclarative6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
    knotifications6-qmlplugins \
    prison6-qmlplugins \
    purpose6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
    sonnet6-qmlplugins \
"

RDEPENDS:${PN}-plugins:append = " ${PN}-bin"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    kwallet6 \
    purpose6-plugins \
    \
    plasma-integration6 \
    \
    ${@bb.utils.contains('PACKAGECONFIG', 'unifiedpush', 'kunifiedpush6-distributor', '', d)} \
"

FILES:${PN}-bin += " \
    ${KDE6_INSTALL_KNOTIFY6RCDIR}/tokodon.notifyrc \
    ${KDE6_INSTALL_DBUSSERVICEDIR}/org.kde.tokodon.service \
"
