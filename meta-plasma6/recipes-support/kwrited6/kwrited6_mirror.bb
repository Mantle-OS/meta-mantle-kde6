SUMMARY = "Local system message notification daemon for KDE Plasma"
DESCRIPTION = "KWriteD monitors local terminal messages sent through \
the write and wall utilities and presents them as desktop notifications. \
It uses a pseudoterminal to receive messages and can operate as either \
a KDED module or a standalone daemon."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/kwrited"
SECTION = "utils"

LICENSE = "CC0-1.0 AND GPL-2.0-or-later"

inherit plasma6

PACKAGECONFIG[kded] = "-DBUILD_AS_EXECUTABLE=OFF, -DBUILD_AS_EXECUTABLE=ON, kdbusaddons6, kded6"

PACKAGECONFIG:append = " kded"

DEPENDS:append = " \
    knotifications6 \
    kpty6 \
"

FILES:${PN}:append = " ${KDE6_INSTALL_KNOTIFY6RCDIR}"

# Prevent silent fallback to the standalone executable when
# KPty is built without utempter support.
do_configure:append() {
    if ${@bb.utils.contains('PACKAGECONFIG', 'kded', 'true', 'false', d)}; then
        if grep -q '^#define BUILD_AS_EXECUTABLE 1' ${B}/config-kwrited.h; then
            bbfatal "KWriteD requires KPty with utempter support for KDED integration"
        fi
    fi
}
