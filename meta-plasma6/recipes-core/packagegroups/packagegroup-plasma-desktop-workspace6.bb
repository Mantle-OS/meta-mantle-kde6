SUMMARY = "KDE Plasma Desktop"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup features_check
REQUIRED_DISTRO_FEATURES = "x11 kde_k11"

RDEPENDS:${PN} += " \
    bluedevil6 \
    breeze6 \
    kactivitymanagerd6 \
    kde6-cli-tools-kde6 \
    kdecoration6 \
    kscreenlocker6 \
    kwin6 \
    libkscreen6 \
    libksysguard6 \
    milou6 \
    plasma-disks6 \
    plasma-firewall6 \
    plasma-integration6 \
    plasma-nano6 \
    plasma-nm6 \
    plasma-pa6 \
    plasma-workspace6 \
    polkit-kde6-agent-1-kde6 \
    powerdevil6 \
    xdg-desktop-portal-kde6 \
    plasma-desktop6 \
    plasma-welcome6 \
    systemsettings6 \
"
