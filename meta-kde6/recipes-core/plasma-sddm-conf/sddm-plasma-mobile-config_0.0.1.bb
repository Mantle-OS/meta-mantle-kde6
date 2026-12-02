SUMMARY = "LEGACY SDDM configuration for Plasma Mobile"
DESCRIPTION = "Provides the SDDM Wayland greeter configuration for Plasma \
Mobile, using KWin as the display compositor with mobile input integration."
SECTION = "base"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit allarch features_check

# sadly the sddm is xcb bound
REQUIRED_DISTRO_FEATURES = "wayland x11 pam systemd"

FILESEXTRAPATHS:prepend := "${THISDIR}/plasma-sddm-conf:"

SRC_URI = " \
    file://sddm.conf.plasma-mobile \
    file://pam.d/pamd-sddm-autologin \
"

RDEPENDS:${PN}:append = " \
    pam-plugin-permit \
    pam-plugin-loginuid \
    libpam-runtime \
    sddm \
"

do_install() {
    install -d ${D}${nonarch_libdir}/sddm/sddm.conf.d
    install -d ${D}${sysconfdir}/pam.d

    install -m 0644 ${UNPACKDIR}/sddm.conf.plasma-mobile ${D}${nonarch_libdir}/sddm/sddm.conf.d/10-plasma.conf
}

CONFFILES:${PN}:append = " \
    ${sysconfdir}/pam.d/sddm-autologin \
"

FILES:${PN}:append = " \
    ${nonarch_libdir}/sddm/sddm.conf.d/10-plasma.conf \
    ${sysconfdir}/pam.d/sddm-autologin \
"
