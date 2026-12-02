SUMMARY = "Rust adblocker for angelfish(rust)"
SECTION = "libs"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND MIT AND \
    GPL-2.0-or-later AND LGPL-2.0-only AND LGPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit cargo cargo-update-recipe-crates pkgconfig
require angelfish6-adblocker-crates.inc
inherit kde6-licenses

SRC_URI:append = " \
    ${KDE6_RS_MIRROR}/angelfish-${KDE6_RS_VERSION}.tar.xz;name=angelfish-adblocker \
    file://0001-Add-way-to-build-with-out-Corrosion.patch \
"

SRC_URI[angelfish-adblocker.sha256sum] = "97a937d8710a2a15e63bbd7f5332fc2a3682f631c35917b4af9fed3d6919e7f4"

S = "${UNPACKDIR}/angelfish-${KDE6_RS_VERSION}"

CARGO_MANIFEST_PATH = "${S}/Cargo.toml"
CARGO_INSTALL_LIBRARIES = "1"

export CARGO_PROFILE_RELEASE_PANIC = "unwind"
RUSTFLAGS:append = " -C panic=unwind"

cargo_do_install:append() {

    install -d ${D}${libdir}/pkgconfig
    install -d ${D}${includedir}/angelfish-adblock
    
    install -m0644 ${B}/target/${CARGO_TARGET_SUBDIR}/libangelfish_adblock.a ${D}${libdir}/
    install -m0644 ${B}/target/${CARGO_TARGET_SUBDIR}/libangelfish_adblock.so ${D}${libdir}/
    install -m0644 \
        ${B}/target/${RUST_TARGET_SYS}/cxxbridge/angelfish-adblock/src/adblock.rs.h \
        ${D}${includedir}/angelfish-adblock

    cat > ${D}${libdir}/pkgconfig/angelfish-adblocker.pc <<'EOF'
prefix=${prefix}
exec_prefix=${exec_prefix}
libdir=${libdir}
includedir=${includedir}
Name: angelfish-adblock
Description: AngelFish Adblock (Rust)
Version: ${PV}
Libs: -L${libdir}
Cflags: -I${includedir}/angelfish-adblock
EOF
}


PACKAGES =+ " ${PN}-rlib"

FILES_SOLIBSDEV = ""    

FILES:${PN}-rlib = " ${libdir}/rustlib"
FILES:${PN} = " \
    ${libdir}/libangelfish_adblock.so \
    ${libdir}/pkgconfig/angelfish-adblocker.pc \
"

BBCLASSEXTEND = "native"
