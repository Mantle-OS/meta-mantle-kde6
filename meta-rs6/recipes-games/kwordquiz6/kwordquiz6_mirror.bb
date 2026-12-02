SUMMARY = "Vocabulary and flashcard trainer for KDE"
DESCRIPTION = "KWordQuiz is a vocabulary learning application that uses flashcards, \
multiple-choice questions and question-and-answer exercises to help users \
learn words and other material. It provides a Kirigami-based interface, \
vocabulary document editing, audio-assisted study and downloadable learning \
materials."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://apps.kde.org/kwordquiz/"
SECTION = "education"

LICENSE = "CC0-1.0 AND GFDL-1.2-or-later AND GPL-2.0-or-later AND \
    GPL-3.0-or-later AND LGPL-2.0-only AND LGPL-2.0-or-later"

inherit rs6

PACKAGECONFIG:append = " \
    kcoreaddons \
    kconfig \
    ki18n \
    kdoctools \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qtmultimedia6 \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    kcrash6 \
    kdbusaddons6 \
    kirigami6 \
    kitemmodels6 \
    knewstuff6 \
    \
    libkeduvocdocument6 \
"

RDEPENDS:${PN}:append = " \
    qtdeclarative6-qmlplugins \
    qtmultimedia6-qmlplugins \
    qtmultimedia6-plugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
    knewstuff6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    qqc2-breeze-style6-qmlplugins \
"

FILES:${PN}:append = " \
    ${KDE6_INSTALL_KCFGDIR} \
    ${datadir}/kwordquiz \
    ${datadir}/knsrcfiles \
"
