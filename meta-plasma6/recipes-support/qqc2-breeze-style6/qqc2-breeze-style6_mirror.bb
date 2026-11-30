SUMMARY = "Breeze-inspired Qt Quick Controls 2 style"
DESCRIPTION = "Provides a Qt Quick Controls 2 style based on the KDE \
Breeze visual design. It includes graphical controls, platform theme \
integration, color scheme support, icon handling and Kirigami integration \
for consistent application styling across desktop and mobile environments."

HOMEPAGE = "https://invent.kde.org/plasma/qqc2-breeze-style"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"

LICENSE = "LGPL-3.0-only"
LIC_FILES_CHKSUM = "file://LICENSES/LGPL-3.0-only.txt;md5=852ecadc0ac7e6f4d7144d5544a3815b"

inherit plasma6

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kguiaddons6 \
    kcolorscheme6 \
    kirigami6 \
    kiconthemes6 \
"

PACKAGECONFIG[dbus] = "-DUSE_DBUS=ON, -DUSE_DBUS=OFF, dbus"
PACKAGECONFIG[x11] = "-DCMAKE_DISABLE_FIND_PACKAGE_X11=FALSE, -DCMAKE_DISABLE_FIND_PACKAGE_X11=TRUE, virtual/libx11"

PACKAGECONFIG:append = " \
    dbus \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
"
