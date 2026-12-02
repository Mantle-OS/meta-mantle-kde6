SUMMARY = "Shared educational data and artwork for KDE applications"
DESCRIPTION = "KDE Education Data provides shared vocabulary documents, word \
lists and graphical resources for KDE educational applications. It includes \
KVTML learning materials in multiple languages for applications such as \
KHangMan, Kanagram, Parley and KWordQuiz, and shared educational icons."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/education/kdeedu-data"
SECTION = "education"

LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=b234ee4d69f5fce4486a80fdaf4a4263"

inherit rs6

FILES:${PN}:append = " \
    ${datadir}/apps/kvtml \
"
