SUMMARY = "Convergent weather forecast application for KDE Plasma"
DESCRIPTION = "KWeather provides current weather conditions, hourly and daily \
forecasts, sunrise and sunset information, and weather charts for multiple \
locations. It provides a Kirigami-based interface for desktop and mobile \
devices, animated weather backgrounds, configurable measurement units, \
and optional Plasma weather applet and KRunner integrations."
BUGTRACKER = "https://bugs.kde.org/describecomponents.cgi?product=kweather"
HOMEPAGE = "https://invent.kde.org/utilities/kweather"
SECTION = "utils"

LICENSE = "Apache-2.0 AND BSD-3-Clause AND CC-BY-4.0 AND CC0-1.0 AND GPL-2.0-or-later AND LGPL-2.1-or-later"

LIC_FILES_CHKSUM = " \
    file://LICENSES/Apache-2.0.txt;md5=3b83ef96387f14655fc854ddc3c6bd57 \
    file://LICENSES/BSD-3-Clause.txt;md5=71f739ef75581cae312e8c711bcdab16 \
    file://LICENSES/CC-BY-4.0.txt;md5=28bacf04b75cbad10cb7871e0b063188 \
    file://LICENSES/CC0-1.0.txt;md5=65d3616852dbf7b1a6d4b53b00626032 \
    file://LICENSES/GPL-2.0-or-later.txt;md5=4cc91856b08b094b4f406a29dc61db21 \
    file://LICENSES/LGPL-2.1-or-later.txt;md5=4fbd65380cdd255951079008b364516c \
"

inherit rs6 features_check
REQUIRED_DISTRO_FEATURES = "opengl"

PACKAGECONFIG[plasmoid] = "-DBUILD_PLASMOID=ON, -DBUILD_PLASMOID=OFF, libplasma6, libplasma6-qmlplugins"
PACKAGECONFIG[krunner] = "-DBUILD_KRUNNER=ON, -DBUILD_KRUNNER=OFF, krunner6"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    plasmoid \
    krunner \
"

DEPENDS:append = " \
    qtcharts6 \
    qtdeclarative6 qtdeclarative6-native \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    kcrash6 \
    kholidays6 \
    kirigami6 \
    knotifications6 \
    \
    kweathercore6 \
"

RDEPENDS:${PN}:append = " \
    qtcharts6-qmlplugins \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kconfig6-qmlplugins \
    kholidays6-qmlplugins \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    \
    plasma-integration6 \
"
