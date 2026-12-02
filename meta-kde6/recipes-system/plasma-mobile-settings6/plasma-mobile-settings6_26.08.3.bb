DESCRIPTION = "Plasma Mobile Settings"
HOMEPAGE = "https://invent.kde.org/plasma-mobile/plasma-settings"
LICENSE = "GPL-2.0-or-later"
LIC_FILES_CHKSUM = "file://LICENSES/GPL-2.0-or-later.txt;md5=9e2385fe012386d34dcc5c9863070881"

inherit plasma6
# After plasma unless asked for.
SRC_URI = "git://invent.kde.org/plasma-mobile/plasma-settings.git;branch=release/26.08;protocol=https"
SRCREV = "e9ea06bad9aac82ffbb65f344fdef7e554d1dc61"

S = "${UNPACKDIR}/${BPN}-${PV}"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    kcmutils \
"
DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    \
    kirigami6-addons \
    \
    kcrash6 \
    kservice6 \
    kitemmodels6 \
    kitemviews6 \
"
