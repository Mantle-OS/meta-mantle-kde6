SUMMARY = "Qt Quick image editing and annotation library"
DESCRIPTION = "KQuickImageEditor provides reusable Qt Quick components \
for image editing, annotation and manipulation. It supports cropping, \
resizing, rotation, mirroring, drawing, text annotations, color \
adjustment and undo and redo operations. The library uses Highway \
for SIMD-accelerated image processing and Qt shaders for graphical effects."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/libraries/kquickimageeditor/"
SECTION = "libs"

LICENSE = "BSD-2-Clause AND \
    CC0-1.0 AND \
    LGPL-2.0-or-later AND \
    LGPL-2.1-or-later AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

LIC_FILES_CHKSUM = " \
    file://LICENSES/BSD-2-Clause.txt;md5=63d6ee386b8aaba70b1bf15a79ca50f2 \
    file://LICENSES/CC0-1.0.txt;md5=6fd064768b8d61c31ddd0540570fbd33 \
    file://LICENSES/LGPL-2.1-only.txt;md5=41890f71f740302b785c27661123bff5 \
    file://LICENSES/LGPL-2.1-or-later.txt;md5=2a4f4fd2128ea2f65047ee63fbca9f68 \
    file://LICENSES/LGPL-3.0-only.txt;md5=852ecadc0ac7e6f4d7144d5544a3815b \
    file://LICENSES/LicenseRef-KDE-Accepted-LGPL.txt;md5=e4b79a181b6483b37d39a27f4d75e60a \
"

SRC_URI = "git://invent.kde.org/libraries/kquickimageeditor;branch=master;protocol=https"
SRCREV = "5b0b3acd6650911319132c74f88e9a95c8501ad1"

inherit kde6-ecm features_check

REQUIRED_DISTRO_FEATURES = "opengl"

DEPENDS:append = " \
    highway \
    \
    qtdeclarative6 qtdeclarative6-native \
    qtshadertools6 qtshadertools6-native \
    \
    kconfig6 kconfig6-native \
    kirigami6 \
"

RDEPENDS:${PN}-qmlplugins:append = " \
    qtdeclarative6-qmlplugins \
    \
    kirigami6-qmlplugins \
"

EXTRA_OECMAKE:append:class-target = " -DKF6_HOST_TOOLING=${STAGING_LIBDIR_NATIVE}/cmake"
