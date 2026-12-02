SUMMARY = "KDE Plasma Mobile workspace"
DESCRIPTION = "The Plasma Mobile shell and Wayland session, including system \
settings, workspace integration, networking, audio, power management, \
screen locking and desktop portal services."
SECTION = "packagegroup"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup features_check

REQUIRED_DISTRO_FEATURES = "wayland opengl"

RDEPENDS:${PN}:append = " \
    plymouth \
    breeze-plymouth6 \
    \
    sddm \
    sddm-breeze-theme \
    \
    plasma-mobile6 \
    plasma-workspace6 \
    plasma-nano6 \
    \
    kwin6 \
    kscreen6 \
    kscreenlocker6 \
    kdecoration6 \
    libkscreen6 \
    kwayland6 \
    \
    libplasma6 \
    plasma5support6 \
    kactivitymanagerd6 \
    libksysguard6 \
    milou6 \
    \
    breeze6 \
    qqc2-breeze-style6 \
    qqc2-breeze-style6-qmlplugins \
    plasma-integration6 \
    ocean-sound-theme6 \
    \
    kirigami6-qmlplugins \
    kirigami6-addons-qmlplugins \
    kpipewire6 \
    kpipewire6-qmlplugins \
    \
    ttf-roboto \
    noto-sans-hinted-regular \
    noto-sans-hinted-regularitalic \
    noto-sans-hinted-medium \
    noto-sans-hinted-bold \
    noto-sans-hinted-bolditalic \
    noto-sans-mono-hinted-regular \
    noto-sans-mono-hinted-bold \
    noto-color-emoji-unhinted \
    \
    kde6-cli-tools-kde6 \
    polkit-kde6-agent-1-kde6 \
    xdg-desktop-portal-kde6 \
"
