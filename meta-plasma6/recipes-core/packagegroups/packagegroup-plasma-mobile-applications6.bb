SUMMARY = "KDE Plasma Mobile"
DESCRIPTION = "A complete KDE Plasma workspace for mobile devices, including \
the mobile shell, system configuration, communication, personal information \
management, multimedia, travel, photography, reading and everyday utilities."
SECTION = "packagegroups"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup features_check

REQUIRED_DISTRO_FEATURES = "wayland opengl"

PACKAGES = " \
    ${PN} \
    ${PN}-games \
    ${PN}-development \
    ${PN}-education \
    ${PN}-graphics \
    ${PN}-help \
    ${PN}-internet \
    ${PN}-multimedia \
    ${PN}-office \
    ${PN}-science \
    ${PN}-system \
    ${PN}-utils \
"

RDEPENDS:${PN} = " \
    plasma-mobile6 \
    plasma-settings6 \
    plasma-keyboard6 \
    \
    ${PN}-games \
    ${PN}-development \
    ${PN}-education \
    ${PN}-graphics \
    ${PN}-help \
    ${PN}-internet \
    ${PN}-multimedia \
    ${PN}-office \
    ${PN}-science \
    ${PN}-system \
    ${PN}-utils \
"

SUMMARY:${PN}-games = "KDE Plasma Mobile games"
DESCRIPTION:${PN}-games = "Games suitable for mobile and touchscreen devices."
RDEPENDS:${PN}-games = " \
    blinken6  \
    kanagram6  \
    khangman6  \
    kmines6  \
    kwordquiz6 \
"

SUMMARY:${PN}-development = "KDE Plasma Mobile development applications"
DESCRIPTION:${PN}-development = "Mobile-friendly software development tools."
RDEPENDS:${PN}-development = ""

SUMMARY:${PN}-education = "KDE Plasma Mobile educational applications"
DESCRIPTION:${PN}-education = "Educational and learning applications for mobile devices."
RDEPENDS:${PN}-education = " kdeedu-data6"

SUMMARY:${PN}-graphics = "KDE Plasma Mobile graphics applications"
DESCRIPTION:${PN}-graphics = "Photography, image viewing and graphics applications."
RDEPENDS:${PN}-graphics = " \
    gwenview6  \
    kirigami-gallery6  \
    koko6  \
    kontrast6  \
    okular6 \
"

SUMMARY:${PN}-help = "KDE Plasma Mobile help applications"
DESCRIPTION:${PN}-help = "Documentation and application help utilities."
RDEPENDS:${PN}-help = " kalm6"

#     kdeconnect-kde6
SUMMARY:${PN}-internet = "KDE Plasma Mobile internet applications"
DESCRIPTION:${PN}-internet = "Web browsing, communication and online content applications."
RDEPENDS:${PN}-internet = " \
    plasma-nm6 \
    plasma-pa6 \
    plasma-firewall6 \
    alligator6 \
    ${@bb.utils.contains('DISTRO_FEATURES', 'webengine', 'angelfish6 neochat6 marble6', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'bluetooth', 'bluedevil6', '', d)} \
"

SUMMARY:${PN}-multimedia = "KDE Plasma Mobile multimedia applications"
DESCRIPTION:${PN}-multimedia = "Audio recording, podcasts, music and video applications."
RDEPENDS:${PN}-multimedia = " \
    plasma-camera6 \
    audiotube6 \
    kasts6 \
    krecorder6 \
    plasmatube6 \
    telly-skout6 \
    dragon6 \
    elisa6 \
"

SUMMARY:${PN}-office = "KDE Plasma Mobile productivity applications"
DESCRIPTION:${PN}-office = "Personal information management, calendars, \
contacts, travel planning and document reading applications."
RDEPENDS:${PN}-office = " \
    plasma-phonebook6 \
    calindori6 \
    itinerary6 \
    kongress6 \
    ktrip6 \
    ${@bb.utils.contains('DISTRO_FEATURES', 'webengine', 'arianna6', '', d)} \
"

SUMMARY:${PN}-science = "KDE Plasma Mobile scientific applications"
DESCRIPTION:${PN}-science = "Scientific and mathematical applications for mobile devices."
RDEPENDS:${PN}-science = " kalk6 kweather6 "

#     discover6
SUMMARY:${PN}-system = "KDE Plasma Mobile system applications"
DESCRIPTION:${PN}-system = "System management and diagnostic applications."
RDEPENDS:${PN}-system = " \
    dolphin6 \
    konsole6 \
    powerdevil6 \
    qmlkonsole6 \
    kwalletmanager6 \
    \
    plasma-activities6 \
    plasma-disks6 \
    plasma-systemmonitor6 \
    plasma-settings6 \
"

SUMMARY:${PN}-utils = "KDE Plasma Mobile utilities"
DESCRIPTION:${PN}-utils = "Everyday utilities for mobile devices."
RDEPENDS:${PN}-utils = " \
    ark6 \
    filelight6 \
    kclock6 \
    kfind6 \
    keysmith6 \
    ksystemstats6 \
    kwrited6 \
    qrca6 \
"

