SUMMARY = "KDE Plasma PolicyKit authentication agent"
DESCRIPTION = "Provides a graphical authentication agent for PolicyKit \
authorization requests in KDE Plasma environments. It presents interactive \
authentication dialogs for privileged system operations and supports \
desktop, mobile and media center interfaces through Qt Quick and Kirigami."

HOMEPAGE = "https://invent.kde.org/plasma/polkit-kde-agent-1"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "security"

LICENSE = "CC0-1.0 AND GPL-2.0-or-later"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "polkit"

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kwindowsystem6 \
    knotifications6 \
    kdbusaddons6 \
    kcrash6 \
    \
    polkit-qt6-1 \
"

EXTRA_OECMAKE:append = " \
    -DCMAKE_DISABLE_FIND_PACKAGE_KF6Kirigami=ON \
"

RDEPENDS:${PN} += " \
    ${PN}-bin \
    polkit \
    kirigami6-qmlplugins \
    qtdeclarative6-qmlplugins \
"

FILES:${PN} += " \
    ${datadir}/knotifications6 \
"
