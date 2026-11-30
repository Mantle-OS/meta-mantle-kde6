SUMMARY = "Collection of arcade and casual games for KDE"
DESCRIPTION = "Arkade provides a collection of classic arcade, puzzle \
and strategy games developed using Qt Quick and Kirigami. It features \
a unified game launcher and a modular game architecture based on \
KPackage, including Samegame, Four in a Row and Block Tennis."
HOMEPAGE = "https://invent.kde.org/games/arkade"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "games"

LICENSE = "GPL-3.0-or-later AND BSD-2-Clause"
LIC_FILES_CHKSUM = " \
    file://LICENSES/GPL-3.0-or-later.txt;md5=1c76c4cc354acaac30ed4d5eefea7245 \
    file://LICENSES/BSD-2-Clause.txt;md5=63d6ee386b8aaba70b1bf15a79ca50f2 \
"

inherit kde6-ecm

SRC_URI = "git://invent.kde.org/games/arkade;branch=master;protocol=https"
SRCREV = "1d3b83eb262f55b8d270a4675d974589cb895733"

DEPENDS:append = " \
    qtdeclarative6 \
    qtsvg6 \
    \
    kdeclarative6 \
    kiconthemes6 \
    kirigami6 kirigami6-addons \
    \
    kpackage6-native \
    ki18n6 ki18n6-native \
"

FILES:${PN} += "\
    ${datadir}/game/packages/org.kde.arkade.fourinline \
    ${datadir}/game/packages/org.kde.arkade.samegame \
    ${datadir}/game/packages/org.kde.arkade.blocktennis \
    ${datadir}/metainfo \
"

EXTRA_OECMAKE:append:class-target = " -DKF6_HOST_TOOLING=${STAGING_LIBDIR_NATIVE}/cmake"
EXTRA_OECMAKE:append:class-nativesdk = " -DKF6_HOST_TOOLING=${STAGING_LIBDIR_NATIVE}/cmake"
