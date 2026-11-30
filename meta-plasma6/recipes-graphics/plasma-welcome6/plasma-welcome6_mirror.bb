SUMMARY = "KDE Plasma Welcome Center"
DESCRIPTION = "An onboarding application for KDE Plasma that introduces \
users to desktop features, system customization, network connectivity, \
software management and the KDE community."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=plasma-welcome"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-welcome"
SECTION = "help"
LICENSE = "GPL-3.0-only AND GPL-2.0-or-later AND CC-BY-SA-4.0 AND CC0-1.0 AND BSD-2-Clause"

inherit plasma6

OVERRIDE_DISTRO_CUSTOM_PAGE_FOLDER = "${datadir}/plasma/plasma-welcome/extra-pages/"
PACKAGECONFIG[override-distro-custom-page-folder] = "-DDISTRO_CUSTOM_PAGE_FOLDER=${OVERRIDE_DISTRO_CUSTOM_PAGE_FOLDER},"

OVERRIDE_DISTRO_CUSTOM_INTRO_FILE = "${datadir}/plasma/plasma-welcome/intro-customization.desktop"
PACKAGECONFIG[override-distro-custom-intro-file] = "-DDISTRO_CUSTOM_INTRO_FILE=${OVERRIDE_DISTRO_CUSTOM_INTRO_FILE},"

DEPENDS:append = " \
    qtdeclarative6 \
    qtsvg6 \
    \
    kconfigwidgets6 \
    kirigami6 kirigami6-addons \
    kdbusaddons6 \
    kio6 \
    knewstuff6 \
    kservice6 \
    kwindowsystem6 \
    kcmutils6-native \
    ksvg6 \
    kjobwidgets6 \
    kglobalaccel6 \
    \
    libplasma6 \
"

FILES:${PN} += " \
    ${datadir}/metainfo \
    ${datadir}/config.kcfg/plasma-welcome.kcfg \
"

RDEPENDS:${PN}:append = " kuserfeedback6"
