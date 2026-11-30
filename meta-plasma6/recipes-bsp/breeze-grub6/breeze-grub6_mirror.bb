SUMMARY = "Breeze graphical theme for the GNU GRUB bootloader"
DESCRIPTION = "Breeze GRUB provides a graphical bootloader theme based \
on the KDE Plasma Breeze visual style. It includes boot menu graphics, \
progress indicators, selection backgrounds and precompiled Unicode \
fonts for use with the GNU GRUB graphical terminal."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/breeze-grub"
SECTION = "bootloader"

LICENSE = "BSD-2-Clause AND \
    CC-BY-SA-4.0 AND \
    CC0-1.0 AND \
    (GPL-2.0-or-later WITH Font-exception-2.0) AND \
    (GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

inherit plasma6 allarch

PACKAGECONFIG:remove = " \
    kauth \
    kconfig \
    kcoreaddons \
    kdoctools \
    ki18n \
"

DEPENDS:remove = " \
    desktop-file-utils \
    shared-mime-info \
    \
    qtbase6 \
    \
    ecm-kf6 \
    kcmutils6 \
"

FILES:${PN}:append = " ${datadir}/grub/themes/breeze"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d ${D}${datadir}/grub/themes/breeze

    install -m 0644 \
        ${S}/breeze/theme.txt \
        ${S}/breeze/*.png \
        ${S}/breeze/*.pf2 \
        ${D}${datadir}/grub/themes/breeze/
}

python __anonymous() {
    bootloader = d.getVar("PREFERRED_PROVIDER_virtual/bootloader")
    efi_provider = d.getVar("EFI_PROVIDER")
    grub_providers = {"grub", "grub-efi"}

    grub_bootloader = bootloader in grub_providers
    grub_efi = bb.utils.contains("MACHINE_FEATURES", "efi", True, False, d) and efi_provider in grub_providers

    if not (grub_bootloader or grub_efi):
        raise bb.parse.SkipRecipe("Breeze GRUB requires a GRUB bootloader")
}


