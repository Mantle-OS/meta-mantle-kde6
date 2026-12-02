SUMMARY = "Advanced terminal emulator for KDE"
DESCRIPTION = "Konsole provides a graphical terminal emulator for running \
command-line applications and interactive shell sessions. It supports \
tabbed terminals, split views, configurable profiles, color schemes, \
scrollback history, session management and integration with KDE \
applications through its embeddable terminal component."
BUGTRACKER = "https://bugs.kde.org/describecomponents.cgi?product=konsole"
HOMEPAGE = "https://konsole.kde.org/"
SECTION = "utils"

LICENSE = "CC0-1.0 AND MIT AND GPL-2.0-or-later AND LGPL-2.0-only AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit rs6

DEPENDS:append = " \
    icu \
    zlib \
    \
    qtmultimedia6 \
    \
    kbookmarks6 \
    kconfigwidgets6 \
    kcrash6 \
    kguiaddons6 \
    kiconthemes6 \
    kio6 \
    knewstuff6 \
    knotifications6 \
    knotifyconfig6 \
    kparts6 \
    kservice6 \
    ktextwidgets6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    kxmlgui6 \
    \
    kpty6 \
"

PACKAGECONFIG[x11] = "-DWITH_X11=ON, -DWITH_X11=OFF, virtual/libx11"
PACKAGECONFIG[dbus] = "-DUSE_DBUS=ON, -DUSE_DBUS=OFF, kglobalaccel6 kdbusaddons6"
PACKAGECONFIG[ssh] = "-DWITH_LIBSSH=ON, -DWITH_LIBSSH=OFF, libssh"
PACKAGECONFIG[ssh-manager] = "-DENABLE_PLUGIN_SSHMANAGER=ON,-DENABLE_PLUGIN_SSHMANAGER=OFF"
PACKAGECONFIG[quick-commands] = "-DENABLE_PLUGIN_QUICKCOMMANDS=ON, -DENABLE_PLUGIN_QUICKCOMMANDS=OFF"
PACKAGECONFIG[install-icons] = "-DINSTALL_ICONS=ON, -DINSTALL_ICONS=OFF"

## maybe later
# option(WITH_KAPSULE "Build with Kapsule container support" OFF)


PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'x11', '', d)} \
    dbus \
    ssh ssh-manager \
    quick-commands \
    install-icons \
"

FILES:${PN} += " \
    ${datadir}/metainfo \
    ${datadir}/zsh \
    ${datadir}/knotifications6 \
    ${datadir}/kio \
    ${datadir}/kglobalaccel \
"
