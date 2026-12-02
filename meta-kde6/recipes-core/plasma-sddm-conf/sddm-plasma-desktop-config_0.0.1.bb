SUMMARY = "LEGACY SDDM configuration for Plasma Desktop"
DESCRIPTION = "Provides the SDDM Wayland greeter configuration for Plasma \
Desktop, using KWin as the display compositor with desktop input integration."
SECTION = "base"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit allarch features_check

REQUIRED_DISTRO_FEATURES = "wayland x11 pam systemd"

FILESEXTRAPATHS:prepend := "${THISDIR}/plasma-sddm-conf:"

SRC_URI = " \
    file://sddm.conf.plasma-desktop \
"

RDEPENDS:${PN}:append = " \
    pam-plugin-permit \
    libpam-runtime \
    sddm \
"

do_install() {
    install -d ${D}${nonarch_libdir}/sddm/sddm.conf.d
    install -d ${D}${sysconfdir}/pam.d

    install -m 0644 ${UNPACKDIR}/sddm.conf.plasma-desktop ${D}${nonarch_libdir}/sddm/sddm.conf.d/10-plasma.conf
}

FILES:${PN}:append = " \
    ${nonarch_libdir}/sddm/sddm.conf.d/10-plasma.conf \
"
