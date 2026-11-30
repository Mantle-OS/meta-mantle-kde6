SUMMARY ?= "CXX Rust CSS parser implementation and C++ FFI bridge"
DESCRIPTION ?= "Provides the Rust implementation of KDE's CSS parsing library \
using the cssparser, cssparser-color and selectors crates. It supports \
parsing CSS style sheets, selectors, properties, declarations and color \
expressions. The library provides a generated C++ interoperability layer \
through CXX, allowing native C++ applications to access the Rust parser."

HOMEPAGE = "https://invent.kde.org/libraries/cxx-rust-cssparser"
BUGTRACKER = "https://invent.kde.org/libraries/cxx-rust-cssparser/-/issues"
SECTION = "libs"

LICENSE = "BSD-2-Clause AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"
LIC_FILES_CHKSUM = " \
    file://LICENSES/BSD-2-Clause.txt;md5=d0f280d1058e77e66264a9b9e10e6c89 \
    file://LICENSES/LGPL-2.1-only.txt;md5=310c7c93cf5181c6b0cc8229a1f3c6f6 \
    file://LICENSES/LGPL-3.0-only.txt;md5=852ecadc0ac7e6f4d7144d5544a3815b \
    file://LICENSES/LicenseRef-KDE-Accepted-LGPL.txt;md5=e4b79a181b6483b37d39a27f4d75e60a \
"

SRC_URI = " git://invent.kde.org/libraries/cxx-rust-cssparser.git;branch=master;protocol=https"
SRCREV = "855619191f3a57e3b5364322250316a4d5632ec5"

PV = "1.2.0"
