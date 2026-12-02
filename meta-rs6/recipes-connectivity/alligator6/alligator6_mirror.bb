SUMMARY = "Convergent RSS and Atom feed reader for KDE"
DESCRIPTION = "Alligator is a Kirigami-based feed reader designed for mobile \
and desktop devices. It provides RSS and Atom subscriptions, feed grouping, \
article browsing, read state tracking and OPML import and export through \
an adaptive user interface."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://apps.kde.org/alligator/"
SECTION = "network"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit rs6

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
    syndication6 \
    kcolorscheme6 \
    kirigami6 \
    kcrash6 \
"

RDEPENDS:${PN}:append = " \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kcoreaddons6-qmlplugins \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    qqc2-breeze-style6-qmlplugins \
"
