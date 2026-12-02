SUMMARY = "OpenPGP and S/MIME key management library for KDE applications"
DESCRIPTION = "Libkleo provides cryptographic key and certificate management \
facilities for KDE applications using GnuPG and GPGME. It includes key \
selection and approval dialogs, key caches, certificate expiration checking, \
key generation, smartcard utilities and cryptographic configuration interfaces."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/pim/libkleo"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND GPL-2.0-only AND \
    GPL-2.0-or-later AND GPL-3.0-or-later AND LGPL-2.0-or-later"

inherit rs6

PACKAGECONFIG[unity] = "-DUSE_UNITY_CMAKE_SUPPORT=ON,-DUSE_UNITY_CMAKE_SUPPORT=OFF"
PACKAGECONFIG[devs-compliance] = "-DLIBKLEO_FEATURE_DEVS_COMPLIANCE=ON,-DLIBKLEO_FEATURE_DEVS_COMPLIANCE=OFF"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    boost \
    libgpg-error \
    \
    gpgmepp \
    gpgmeqt6 \
    \
    kcodecs6 \
    kcolorscheme6 \
    kcompletion6 \
    kitemmodels6 \
    kwidgetsaddons6 \
"

RDEPENDS:${PN}:append = " \
    gnupg \
"

FILES:${PN}:append = " \
    ${datadir}/libkleopatra \
    ${KDE6_INSTALL_CONFDIR}/libkleopatrarc \
"

FILES:${PN}-dev:append = " \
    ${datadir}/KPim6Libkleo \
"
