SUMMARY = "Weather forecast and alert processing library for KDE"
DESCRIPTION = "KWeatherCore provides asynchronous interfaces for retrieving \
weather forecasts, querying locations by name or coordinates, determining \
geographical time zones and resolving the current location. It provides \
hourly and daily forecast models, Common Alerting Protocol (CAP) parsing \
and QML-exposed alert data types for weather-aware KDE applications."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/libraries/kweathercore"
SECTION = "libs"

LICENSE = "BSD-2-Clause AND CC-BY-4.0 AND CC0-1.0 AND LGPL-2.0-or-later"

LIC_FILES_CHKSUM = " \
    file://src/qml/CMakeLists.txt;beginline=1;endline=2;md5=eb32198c553ac22321c6877999edae25 \
    file://LICENSES/CC-BY-4.0.txt;md5=9b33bbd06fb58995fb0e299cd38d1838 \
    file://LICENSES/CC0-1.0.txt;md5=65d3616852dbf7b1a6d4b53b00626032 \
    file://LICENSES/LGPL-2.0-or-later.txt;md5=6d2d9952d88b50a51a5c73dc431d06c7 \
"

inherit rs6

PACKAGECONFIG:append = " ki18n"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtpositioning6 \
    \
    kholidays6 \
"

RDEPENDS:${PN}-qmlplugins:append = " qtdeclarative6-qmlplugins"

RRECOMMENDS:${PN}:append = " \
    ca-certificates \
    \
    qtpositioning6-plugins \
"
