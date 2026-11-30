SUMMARY = "PAM integration for KDE Wallet"
DESCRIPTION = "Provides a Pluggable Authentication Modules (PAM) module \
for integrating KDE Wallet with system authentication. It enables automatic \
wallet unlocking using the user's login credentials and provides session \
initialization components for connecting the wallet daemon to the graphical \
desktop session."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/kwallet-pam"
SECTION = "security"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND LGPL-2.1-or-later"

inherit plasma6 features_check

REQUIRED_DISTRO_FEATURES = "pam systemd"

DEPENDS:append = " \
    libpam \
    libgcrypt \
    kwallet6 \
"

EXTRA_OECMAKE:append = " \
    -DKWALLETD_BIN_PATH=${bindir}/kwalletd6 \
"

RDEPENDS:${PN} += " \
    socat \
    kwallet6-bin \
    ${PN}-bin \
"

FILES:${PN} += " \
    ${libdir}/security/pam_kwallet5.so \
"
