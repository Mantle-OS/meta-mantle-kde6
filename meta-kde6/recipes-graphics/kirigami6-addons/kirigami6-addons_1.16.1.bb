SUMMARY = "Additional Kirigami QML components for KDE and Qt applications"
DESCRIPTION = "Kirigami Addons provides reusable Qt Quick components that \
extend the Kirigami framework. It includes form controls, configuration \
pages, date and time selectors, delegates, dialogs and other graphical \
components for building consistent and adaptive applications across \
desktop and mobile platforms."

HOMEPAGE = "https://invent.kde.org/libraries/kirigami-addons"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"

LICENSE = "BSD-2-Clause AND LGPL-2.1-or-later"

inherit kde6-ecm gettext

SRC_URI = "https://download.kde.org/stable/kirigami-addons/kirigami-addons-1.16.1.tar.xz"
SRC_URI[sha256sum] = "124b01267acf603c3afd9fb9599a33fee7a28d65756890163e9593a3932084dd"

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kconfig6 kconfig6-native\
    ki18n6 ki18n6-native gettext-native \
    kcoreaddons6 kcoreaddons6-native \
    \
    kirigami6 \
    kguiaddons6 \
    kcolorscheme6 \
    kcrash6 \
    kiconthemes6 \
    kglobalaccel6 \
"

S = "${UNPACKDIR}/kirigami-addons-${PV}"

EXTRA_OECMAKE:append:class-target = " \
    -DKF6_HOST_TOOLING=${STAGING_LIBDIR_NATIVE}/cmake \
"

EXTRA_OECMAKE:append:class-nativesdk = " \
    -DKF6_HOST_TOOLING=${STAGING_LIBDIR_NATIVE}/cmake \
"

