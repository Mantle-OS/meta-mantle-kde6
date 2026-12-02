SUMMARY = "Application components for Kirigami"
DESCRIPTION = "Kirigami App Components provides reusable application \
infrastructure for Kirigami-based applications. It includes a C++ and \
QML action collection library with standard application actions, \
configurable keyboard shortcuts and a graphical shortcut editor."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/libraries/kirigami-app-components"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND FSFAP AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND (LGPL-2.1-or-later OR LicenseRef-KDE-Accepted-LGPL)"

SRC_URI = "git://github.com/KDE/kirigami-app-components.git;branch=master;protocol=https"
SRCREV = "cfff86d6441faa9a061614bd5646657d864a9946"

inherit kde6-ecm

DEPENDS:append = " \
    gettext-native \
    \
    qtdeclarative6 qtdeclarative6-native \
    \
    ki18n6 ki18n6-native \
    kconfig6 kconfig6-native \
    kcoreaddons6 kcoreaddons6-native \
    kguiaddons6 \
    kirigami6 \
    kitemmodels6 \
"

EXTRA_OECMAKE:append:class-target = " \
    -DKF6_HOST_TOOLING=${STAGING_LIBDIR_NATIVE}/cmake \
"

RDEPENDS:${PN}-qmlplugins:append = " \
    qtdeclarative6-qmlplugins \
    \
    kcoreaddons6-qmlplugins \
    ki18n6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
"

