SUMMARY = "System configuration and settings application for KDE Plasma"
DESCRIPTION = "System Settings provides a centralized graphical interface \
for configuring KDE Plasma workspaces and system preferences. It integrates \
KDE configuration modules (KCMs) for managing appearance, hardware, input \
devices, networking, accessibility, regional settings, security and desktop \
behavior. It also provides searchable configuration categories and KRunner \
integration for discovering and launching individual settings modules."

HOMEPAGE = "https://invent.kde.org/plasma/systemsettings"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "admin"

LICENSE = "BSD-2-Clause AND CC0-1.0 AND GPL-2.0-or-later AND LGPL-2.0-only AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kcrash6 \
    kitemviews6 \
    kitemmodels6 \
    kcmutils6-native \
    kio6 \
    kservice6 \
    kiconthemes6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    kxmlgui6 \
    kdbusaddons6 \
    kguiaddons6 \
    kirigami6 \
    kjobwidgets6 \
    krunner6 \
    kcolorscheme6 \
    \
    plasma-activities6 \
"

FILES:${PN} += " \
    ${datadir}/metainfo \
    ${datadir}/systemsettings \
    ${datadir}/zsh \
    ${datadir}/kglobalaccel \
    ${datadir}/config.kcfg/systemsettings-config.kcfg \
"
