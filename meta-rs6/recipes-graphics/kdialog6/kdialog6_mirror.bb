SUMMARY = "Graphical dialog boxes for shell scripts and command-line applications"
DESCRIPTION = "KDialog provides graphical message boxes, input dialogs, \
password prompts, file and directory selectors, list dialogs, notifications \
and progress reporting for shell scripts and command-line applications. \
It uses Qt and KDE Frameworks to integrate with the desktop environment."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/utilities/kdialog"
SECTION = "utils"

LICENSE = "CC0-1.0 AND GPL-2.0-or-later"

inherit rs6

PACKAGECONFIG[x11] = "-DWITHOUT_X11=OFF, -DWITHOUT_X11=ON, virtual/libx11"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
"

DEPENDS:append = " \
    kdbusaddons6 \
    kguiaddons6 \
    kiconthemes6 \
    kio6 \
    knotifications6 \
    ktextwidgets6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
"
