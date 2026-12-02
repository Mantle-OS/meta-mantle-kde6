SUMMARY = "Vocabulary document library for KDE educational applications"
DESCRIPTION = "KEduVocDocument provides a shared library for reading, writing \
and managing vocabulary documents used by KDE educational applications. It \
supports KVTML and other vocabulary file formats, translations, lessons, \
grammatical information, word types and language-specific learning data. \
The library is used by Kanagram, KHangMan, KWordQuiz and Parley."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/education/libkeduvocdocument"
SECTION = "libs"

LICENSE = "BSD-1-Clause AND CC0-1.0 AND GFDL-1.2-or-later AND GPL-2.0-or-later"

LIC_FILES_CHKSUM = " \
    file://LICENSES/BSD-1-Clause.txt;md5=dfedce47e8e5447be7896b171250c986 \
    file://LICENSES/GFDL-1.2-or-later.txt;md5=9f58808219e9a42ff1228309d6f83dc6 \
    file://LICENSES/GPL-2.0-or-later.txt;md5=9e2385fe012386d34dcc5c9863070881 \
    file://.gitlab-ci.yml;beginline=1;endline=2;md5=c7f64081bf26f933500a65c78fdce178 \
"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kauth \
    ki18n \
"

DEPENDS:append = " \
    karchive6 \
    kio6 \
"
