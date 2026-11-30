SUMMARY = "Minimal Plasma shell for embedded devices"
DESCRIPTION = "Plasma Nano provides a lightweight KDE Plasma shell \
configuration intended for embedded devices and specialized graphical \
environments. It includes minimal desktop and containment interfaces, \
application startup feedback, fullscreen overlays and reusable QML \
components for developing customized Plasma-based user interfaces."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plasma-nano"
SECTION = "desktop"

LICENSE = "CC0-1.0 AND GPL-2.0-or-later AND LGPL-2.0-or-later AND MIT"

SRC_URI:append = " file://0001-Remove-KX11Extras-when-kwindowsystem-does-not-suppor.patch"

inherit plasma6

DEPENDS:append = " \
    qtdeclarative6 \
    qtsvg6 \
    \
    kwindowsystem6 \
    kservice6 \
    kitemmodels6 \
    \
    libplasma6 \
    kwayland6 \
"

FILES:${PN} += " \
    ${datadir}/plasma \
"
