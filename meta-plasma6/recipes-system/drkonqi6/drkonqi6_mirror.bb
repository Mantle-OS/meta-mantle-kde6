SUMMARY = "Crash handling and diagnostic reporting for KDE Plasma"
DESCRIPTION = "DrKonqi provides crash detection, diagnostic information \
collection and interactive debugging facilities for KDE applications. \
It integrates with systemd-coredump, GDB, desktop notifications and \
PolicyKit to inspect crashed processes, generate backtraces and assist \
users with reporting software defects. It also provides optional \
integration with KDE Bugzilla and Sentry crash reporting services."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/drkonqi"
SECTION = "devel"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND CC0-1.0 AND \
    GPL-2.0-or-later AND LGPL-3.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND \
    (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "system polkit"

PACKAGECONFIG[python-vendoring] = "-DWITH_PYTHON_VENDORING=ON, -DWITH_PYTHON_VENDORING=OFF, python3-pip-native"
PACKAGECONFIG[global-notifier] = "-DWITH_GLOBAL_NOTIFIER=ON, -DWITH_GLOBAL_NOTIFIER=OFF"
PACKAGECONFIG[reporting] = "-DWITH_DRKONQI_REPORTING=ON, -DWITH_DRKONQI_REPORTING=OFF"

PACKAGECONFIG[polkit] = ",,polkit-qt6-1, polkit"
PACKAGECONFIG[flatpak] = ",,,,flatpak"

PACKAGECONFIG:append = " \
    global-notifier \
    polkit \
"

DEPENDS:append = " \
    systemd \
    \
    qtdeclarative6 qtdeclarative6-native \
    \
    kcmutils6-native \
    kcrash6 \
    kdbusaddons6 \
    kguiaddons6 \
    kidletime6 \
    kio6 \
    kjobwidgets6 \
    knotifications6 \
    kservice6 \
    kstatusnotifieritem6 \
    kwallet6 \
    kwidgetsaddons6 \
    kwindowsystem6 \
    syntax-highlighting6 \
"

RDEPENDS:${PN}:append = " \
    binutils \
    gdb \
    systemd \
    python3-core \
    python3-datetime \
    python3-json \
    python3-multiprocessing \
    python3-netclient \
    python3-psutil \
    python3-sentry-sdk \
    \
    qtdeclarative6-qmlplugins \
    \
    kconfig6-qmlplugins \
    kcoreaddons6-qmlplugins \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
    syntax-highlighting6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    elfutils \
    lsb-release \
"

FILES:${PN}:append = " \
    ${datadir}/drkonqi \
    ${datadir}/polkit-1/actions \
    ${KDE6_INSTALL_KCFGDIR} \
    ${KDE6_INSTALL_KNOTIFY6RCDIR} \
"
