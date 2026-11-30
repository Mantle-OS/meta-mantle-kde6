SUMMARY = "Rust CSS parser implementation and C++ FFI bridge"
DESCRIPTION = "Provides the Rust implementation of KDE's CSS parsing library \
using the cssparser, cssparser-color and selectors crates. It supports \
parsing CSS style sheets, selectors, properties, declarations and color \
expressions. The library provides a generated C++ interoperability layer \
through CXX, allowing native C++ applications to access the Rust parser."

require cxx-rust-cssparser.inc cxx-rust-cssparser-impl-bridge-crates.inc
inherit cargo cargo-update-recipe-crates pkgconfig

CARGO_SRC_DIR = "rust"
CARGO_LOCK_SRC_DIR = "${S}/rust"

CARGO_BUILD_FLAGS:append = " --lib"

export CARGO_PROFILE_RELEASE_PANIC = "unwind"

RUSTFLAGS:append = " -C relocation-model=pic"
CXXFLAGS:append = " -fPIC"

do_compile() {
    export RUSTFLAGS="${RUSTFLAGS}"

    if ! ${CARGO} rustc ${CARGO_BUILD_FLAGS} \
        -- --print=native-static-libs \
        > ${B}/native-static-libs.log 2>&1; then

        cat ${B}/native-static-libs.log
        bbfatal "Failed to compile CSS parser implementation"
    fi

    cat ${B}/native-static-libs.log

    sed -n 's/^.*native-static-libs: //p' \
        ${B}/native-static-libs.log \
        | tail -n 1 > ${B}/native-static-libs.txt
}

CXXBRIDGE_DIR = "${B}/target/${RUST_HOST_SYS}/cxxbridge"
do_install() {
    install -d ${D}${libdir}
    install -d ${D}${libdir}/pkgconfig
    install -d ${D}${includedir}/${BPN}/rust

    # Install the Rust implementation and compiled CXX bridge.
    install -m 0644 \
        ${B}/target/${CARGO_TARGET_SUBDIR}/libcxx_rust_cssparser_impl.a \
        ${D}${libdir}/lib${BPN}.a

    # Install the generated C++ interoperability header.
    install -m 0644 \
        ${CXXBRIDGE_DIR}/cxx-rust-cssparser-impl/src/ffi.rs.h \
        ${D}${includedir}/${BPN}/ffi.rs.h

    # Install the matching CXX support header.
    install -m 0644 \
        ${CXXBRIDGE_DIR}/rust/cxx.h \
        ${D}${includedir}/${BPN}/rust/cxx.h

    # Obtain the native libraries required by the Rust static archive.
    native_libs="$(cat ${B}/native-static-libs.txt)"

    # Create pkg-config metadata.
    cat > ${D}${libdir}/pkgconfig/${BPN}.pc <<EOF
prefix=${prefix}
exec_prefix=${exec_prefix}
libdir=${libdir}
includedir=${includedir}

Name: ${BPN}
Description: Rust CSS parser implementation and C++ FFI bridge
Version: ${PV}
Libs: -L${libdir} -l${BPN} $native_libs
Cflags: -I${includedir}/${BPN}
EOF
}

ALLOW_EMPTY:${PN} = "1"
