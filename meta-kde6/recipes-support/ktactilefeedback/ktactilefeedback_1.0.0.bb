SUMMARY = "Tactile and audio feedback library for Qt6 applications"
DESCRIPTION = "KTactileFeedback provides C++ and QML interfaces for \
generating tactile and audio feedback in Qt6 applications. It provides \
an abstraction for feedback actuators, haptic effects and themed \
feedback through pluggable backends supporting Feedbackd, HFD Service \
and Qt Multimedia."
BUGTRACKER = "https://invent.kde.org/jbbgameich/ktactilefeedback/-/issues"
HOMEPAGE = "https://invent.kde.org/jbbgameich/ktactilefeedback"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND \
    GFDL-1.3-no-invariants-only AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND \
    GPL-3.0-only AND \
    (GPL-3.0-only WITH Qt-GPL-exception-1.0) AND \
    LGPL-3.0-only AND \
    (LGPL-3.0-only OR GPL-2.0-only OR GPL-3.0-only)"

LIC_FILES_CHKSUM = " \
    file://LICENSES/BSD-3-Clause.txt;md5=71f739ef75581cae312e8c711bcdab16 \
    file://LICENSES/CC0-1.0.txt;md5=65d3616852dbf7b1a6d4b53b00626032 \
    file://LICENSES/GFDL-1.3-no-invariants-only.txt;md5=a22d0be1ce2284b67950a4d1673dd1b0 \
    file://LICENSES/GPL-2.0-only.txt;md5=9e2385fe012386d34dcc5c9863070881 \
    file://LICENSES/GPL-2.0-or-later.txt;md5=9e2385fe012386d34dcc5c9863070881 \
    file://LICENSES/GPL-3.0-only.txt;md5=49fc03046e56a282c0c743b5d3a55b7c \
    file://LICENSES/GPL-3.0-or-later.txt;md5=49fc03046e56a282c0c743b5d3a55b7c \
    file://LICENSES/LGPL-3.0-only.txt;md5=8d51f5b5fd447f7a1040c3dc9f0a8de6 \
    file://LICENSES/Qt-GPL-exception-1.0.txt;md5=13e09810b134f5f3b0985a8becc0d856 \
"

SRC_URI = "git://invent.kde.org/jbbgameich/ktactilefeedback.git;branch=master;protocol=https"
SRCREV = "da7858aaa125588d4c309f273afefff93222e8f9"

inherit kde6-ecm

PACKAGECONFIG[qtmultimedia] = "-DENABLE_QTMULTIMEDIA_BACKEND=ON, -DENABLE_QTMULTIMEDIA_BACKEND=OFF"

PACKAGECONFIG:append = " qtmultimedia"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qttools6 \
"
