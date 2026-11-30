SUMMARY = "Command-line utilities for KDE Plasma and KDE applications"
DESCRIPTION = "KDE CLI Tools provides command-line utilities for interacting \
with KDE desktop services and applications. It includes tools for file \
management through KIO, MIME type detection, file association management, \
application launching, privileged command execution, desktop notifications, \
system information and session inhibition."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/kde-cli-tools"
SECTION = "utils"

LICENSE = "Artistic-2.0 AND GPL-2.0-or-later AND LGPL-2.0-only AND LGPL-2.0-or-later AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6

## Startedf this upgrade

DEPENDS:append = " \
    qtsvg6 \
    qtdeclarative6 \
    \
    kiconthemes6 \
    kcmutils6 kcmutils6-native \
    kio6 \
    kservice6 \
    kwindowsystem6 \
"

PACKAGECONFIG[su] = ",, kdesu6 kparts6"
PACKAGECONFIG[widget-addons] = ",,kwidgetsaddons6"
PACKAGECONFIG[x11] = "-DWITH_X11=ON, -DWITH_X11=OFF, virtual/libx11"

PACKAGECONFIG:append = " \
    su \
    widget-addons \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
"

FILES:${PN} += " \
    ${datadir}/zsh \
"
