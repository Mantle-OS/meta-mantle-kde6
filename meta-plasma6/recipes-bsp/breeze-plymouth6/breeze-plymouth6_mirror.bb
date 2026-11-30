SUMMARY = "Breeze boot splash themes for Plymouth"
DESCRIPTION = "Breeze Plymouth provides graphical and text-mode boot \
splash themes based on the KDE Plasma Breeze visual style. It includes \
boot progress animations, password prompts, graphical assets and a \
native Plymouth text-mode plugin, with support for distribution branding."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/breeze-plymouth"
SECTION = "bootloader"

LICENSE = "BSD-2-Clause AND \
    GPL-2.0-only AND \
    GPL-2.0-or-later AND \
    (GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6

OVERRIDE_PRETTY_NAME ?= "${DISTRO} - ${DISTRO_NAME} ${DISTRO_CODENAME}"
PACKAGECONFIG[pretty-name] = '-DPRETTY_NAME:STRING="${OVERRIDE_PRETTY_NAME}",'

OVERRIDE_DISTRO_NAME ?= "${OVERRIDE_PRETTY_NAME}"
PACKAGECONFIG[distro-name] = '-DDISTRO_NAME:STRING="${OVERRIDE_DISTRO_NAME}",'

OVERRIDE_DISTRO_VERSION ?= "${DISTRO_VERSION}-${DISTRO_RELEASE}"
PACKAGECONFIG[distro-version] = '-DDISTRO_VERSION:STRING="${OVERRIDE_DISTRO_VERSION}",'

OVERRIDE_DISTRO_LOGO ?= "plasma"
PACKAGECONFIG[distro-logo] = "-DDISTRO_LOGO:STRING=${OVERRIDE_DISTRO_LOGO},"

OVERRIDE_BACKGROUND_TOP_COLOR ?= "black"
PACKAGECONFIG[top-color] = "-DBACKGROUND_TOP_COLOR:STRING=${OVERRIDE_BACKGROUND_TOP_COLOR},"

OVERRIDE_BACKGROUND_BOTTOM_COLOR ?= "black"
PACKAGECONFIG[bottom-color] = "-DBACKGROUND_BOTTOM_COLOR:STRING=${OVERRIDE_BACKGROUND_BOTTOM_COLOR},"

PACKAGECONFIG[install-broken-plymouth-data] = "-DINSTALL_BROKEN_PLYMOUTH_DATA=ON, -DINSTALL_BROKEN_PLYMOUTH_DATA=OFF"

PACKAGECONFIG:append = " \
    pretty-name \
    distro-name \
    distro-version \
    distro-logo \
    top-color \
    bottom-color \
"

DEPENDS:append = " plymouth"

RDEPENDS:${PN}:append = " plymouth"

FILES:${PN}:append = " \
    ${datadir}/plymouth/themes/breeze \
    ${datadir}/plymouth/themes/breeze-text \
    ${libdir}/plymouth/breeze-text.so \
"

python __anonymous() {
    splash = d.getVar("PREFERRED_PROVIDER_virtual/psplash") or d.getVar("SPLASH")
    if splash != "plymouth":
        raise bb.parse.SkipRecipe("Breeze Plymouth requires Plymouth as the splash provider")
}
