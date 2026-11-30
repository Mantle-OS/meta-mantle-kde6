SUMMARY = "Unified graphical style engine for KDE Plasma and Qt applications"
DESCRIPTION = "Union provides a graphical style engine for sharing visual \
style definitions across Qt Widgets, Qt Quick and Kirigami applications. \
It supports CSS-based style descriptions, configurable input plugins, \
graphical rendering backends, color schemes and desktop platform \
integration. Union is designed to provide consistent application styling \
while reducing duplication between independent Qt styling implementations."

HOMEPAGE = "https://invent.kde.org/plasma/union"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"

LICENSE = "BSD-2-Clause AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6

PACKAGECONFIG[tools] = "-DBUILD_TOOLS=ON, -DBUILD_TOOLS=OFF, zlib"

PACKAGECONFIG[examples] = "-DBUILD_EXAMPLES=ON, -DBUILD_EXAMPLES=OFF, kirigami6"

PACKAGECONFIG[frameworks] = "-DBUILD_WITH_KDEFRAMEWORKS=ON, -DBUILD_WITH_KDEFRAMEWORKS=OFF, \
    kguiaddons6 \
    kiconthemes6 \
    kcolorscheme6 \
"

PACKAGECONFIG[plasma] = "-DBUILD_PLATFORM_PLASMA=ON, -DBUILD_PLATFORM_PLASMA=OFF"

PACKAGECONFIG[css] = "-DBUILD_INPUT_CSS=ON, -DBUILD_INPUT_CSS=OFF, cxx-rust-cssparser"

PACKAGECONFIG[qtquick] = "-DBUILD_OUTPUT_QTQUICK=ON, -DBUILD_OUTPUT_QTQUICK=OFF, \
    qtdeclarative6 \
    qtshadertools6 qtshadertools6-native \
"

PACKAGECONFIG[kirigami] = "-DBUILD_OUTPUT_KIRIGAMI=ON, -DBUILD_OUTPUT_KIRIGAMI=OFF, kirigami6"
PACKAGECONFIG[qtwidgets] = "-DBUILD_OUTPUT_QTWIDGETS=ON, -DBUILD_OUTPUT_QTWIDGETS=OFF"

PACKAGECONFIG:append = " \
    tools \
    frameworks \
    plasma \
    css \
    qtquick \
    kirigami \
    qtwidgets \
"

EXTRA_OECMAKE:append = " \
    -DBUILD_INPUT_PLASMASVG=OFF \
"

FILES:${PN} += " \
    ${datadir}/union \
    ${datadir}/kstyle \
"
