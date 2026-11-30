require kdeplasma-addons6.inc

SUMMARY = "QMK and VIA keyboard color management helper"
DESCRIPTION = "Kameleon QMK Helper provides a privileged D-Bus service \
for detecting QMK and VIA compatible keyboards and applying KDE Plasma \
accent colors to their lighting systems. Access to privileged operations \
is controlled through PolicyKit authorization."

PLASMA6_MODULE = "kdeplasma-addons6"

PV = "${KDE6_PLASMA_VERSION}"
PR = "r0"

SRC_URI = "${KDE6_PLASMA_MIRROR}/kdeplasma-addons-${PV}.tar.xz;name=${PLASMA6_MODULE}"

S = "${UNPACKDIR}/kdeplasma-addons-${PV}"

inherit plasma6-checksums kde6-licenses
inherit cargo cargo-update-recipe-crates pkgconfig

require kameleon-qmk-helper-crates.inc

CARGO_SRC_DIR = "kdeds/kameleon/qmk/kameleon-qmk-helper"
CARGO_LOCK_SRC_DIR = "${S}/${CARGO_SRC_DIR}"
CARGO_MANIFEST_PATH = "${S}/${CARGO_SRC_DIR}/Cargo.toml"

CARGO_BUILD_FLAGS:append = " --bin kameleon-qmk-helper"

export CARGO_PROFILE_RELEASE_PANIC = "unwind"

DEPENDS:append = " udev"

RDEPENDS:${PN}:append = " \
    dbus \
    polkit \
"

FILES:${PN}:append = " \
    ${libexecdir}/kf6/kameleon-qmk-helper \
    ${datadir}/dbus-1/system.d \
    ${datadir}/dbus-1/system-services \
    ${datadir}/polkit-1/actions \
"

do_install() {
    install -d ${D}${libexecdir}/kf6
    install -d ${D}${datadir}/dbus-1/system.d
    install -d ${D}${datadir}/dbus-1/system-services
    install -d ${D}${datadir}/polkit-1/actions

    install -m 0755 \
        ${B}/target/${CARGO_TARGET_SUBDIR}/kameleon-qmk-helper \
        ${D}${libexecdir}/kf6/

    install -m 0644 \
        ${CARGO_LOCK_SRC_DIR}/org.kde.kameleon.qmk.helper.conf \
        ${D}${datadir}/dbus-1/system.d/

    install -m 0644 \
        ${CARGO_LOCK_SRC_DIR}/org.kde.kameleon.qmk.helper.policy \
        ${D}${datadir}/polkit-1/actions/

    sed -e 's|@KDE_INSTALL_FULL_LIBEXECDIR_KF@|${libexecdir}/kf6|g' \
        ${CARGO_LOCK_SRC_DIR}/org.kde.kameleon.qmk.helper.service.in \
        > ${D}${datadir}/dbus-1/system-services/org.kde.kameleon.qmk.helper.service
}
