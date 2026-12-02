SUMMARY = "Library for parsing and evaluating opening hours"
DESCRIPTION = "KOpeningHours provides parsing, validation and evaluation \
of OpenStreetMap opening hours expressions. It supports recurring time \
intervals, date selectors, public holidays, solar events and Schema.org \
opening hours data, together with a QML API for displaying opening times."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/libraries/kopeninghours"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND LGPL-2.0-or-later"

inherit rs6

PACKAGECONFIG:append = " \
    ki18n \
"

DEPENDS:append = " \
    bison-native \
    flex-native \
    \
    qtdeclarative6 qtdeclarative6-native \
    \
    kholidays6 \
"

EXTRA_OECMAKE:append = " \
    -DQT_MAJOR_VERSION=6 \
    -DVALIDATOR_ONLY=OFF \
    -DCMAKE_DISABLE_FIND_PACKAGE_Python=ON \
"

RDEPENDS:${PN}-qmlplugins:append = " \
    qtdeclarative6-qmlplugins \
"
