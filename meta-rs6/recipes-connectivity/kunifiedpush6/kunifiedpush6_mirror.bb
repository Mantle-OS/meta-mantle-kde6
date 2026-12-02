SUMMARY = "UnifiedPush client library and distributor for KDE"
DESCRIPTION = "KUnifiedPush provides a client library for receiving \
push notifications through the UnifiedPush D-Bus protocol. It also \
provides an optional session distributor, a System Settings module \
and WebPush utilities, supporting Gotify, Mozilla WebPush, NextPush \
and ntfy push providers."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/libraries/kunifiedpush"
SECTION = "network"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND LGPL-2.0-or-later"

inherit rs6

PACKAGECONFIG[distributor] = "-DKUNIFIEDPUSH_CLIENT_ONLY=OFF,-DKUNIFIEDPUSH_CLIENT_ONLY=ON, \
    gettext-native \
    qtdeclarative6 qtdeclarative6-native qtwebsockets6 \
    kcmutils6 kcmutils6-native kcoreaddons6 kcoreaddons6-native \
    kcrash6 ki18n6 ki18n6-native kservice6 solid6 \
"
PACKAGECONFIG:append = " distributor"

DEPENDS:append = " openssl"

do_install:append() {
    # Womp womp .... Upstream installs the distributor defaults even in a client-only build.
    if ${@bb.utils.contains('PACKAGECONFIG', 'distributor', 'false', 'true', d)}; then
        rm -f ${D}${KDE6_INSTALL_CONFDIR}/KDE/kunifiedpush-distributor.conf
    fi
}

RDEPENDS:${PN}-bin:append = " ${@bb.utils.contains('PACKAGECONFIG', 'distributor', 'ca-certificates qtbase6-plugins', '', d)}"
RDEPENDS:${PN}-plugins:append = "${@bb.utils.contains('PACKAGECONFIG', 'distributor', 'ca-certificates qtbase6-plugins qtdeclarative6-qmlplugins kcmutils6-qmlplugins kirigami6-qmlplugins', '', d)}"

RRECOMMENDS:${PN}:append = " ${@bb.utils.contains('PACKAGECONFIG', 'distributor', '${PN}-distributor', '', d)}"

CONFFILES:${PN}-distributor = " ${KDE6_INSTALL_CONFDIR}/KDE/kunifiedpush-distributor.conf"
FILES:${PN}-plugins += " ${datadir}/applications/kcm_push_notifications.desktop"

PACKAGES =+ " ${PN}-distributor"
SUMMARY:${PN}-distributor = "UnifiedPush notification distributor for KDE"
DESCRIPTION:${PN}-distributor = "Session-level daemon that receives push \
notifications from remote push providers and delivers them to registered \
applications through the UnifiedPush D-Bus protocol. It supports Gotify, \
Mozilla WebPush, NextPush and ntfy, and provides session autostart and \
systemd user service integration."
FILES:${PN}-distributor = " \
    ${KDE6_INSTALL_BINDIR}/kunifiedpush-distributor \
    ${KDE6_INSTALL_SYSCONFDIRAUTOSTARTDIR}/org.kde.kunifiedpush-distributor.desktop \
    ${KDE6_INSTALL_CONFDIR}/KDE/kunifiedpush-distributor.conf \
    ${KDE6_INSTALL_SYSTEMDUSERUNITDIR}/kunifiedpush-distributor.service \
    ${KDE6_INSTALL_SYSTEMDUSERUNITDIR}/graphical-session.target.wants/kunifiedpush-distributor.service \
"
RDEPENDS:${PN}-distributor = " ${@bb.utils.contains('PACKAGECONFIG', 'distributor', 'ca-certificates qtbase6-plugins', '', d)}"


