require cxx-rust-cssparser.inc

SRC_URI:append = " file://0001-Allow-using-an-externally-built-CSS-parser-implement.patch"

inherit kde6-ecm pkgconfig

DEPENDS:append = "  cxx-rust-cssparser-impl-bridge"

EXTRA_OECMAKE:append = " \
    -DBUILD_EXAMPLES=OFF \
    -DUSE_SYSTEM_CSSPARSER_BRIDGE=ON \
"
