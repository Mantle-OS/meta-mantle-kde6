SUMMARY = "Plymouth boot splash configuration module for KDE Plasma"
DESCRIPTION = "Plymouth KCM provides a graphical interface for managing \
Plymouth boot splash themes through KDE System Settings. It supports \
theme selection, previews, installation and removal of themes, and \
downloading additional themes through KDE NewStuff. Privileged operations \
are performed through a KAuth helper."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/plymouth-kcm"
SECTION = "bootloader"

LICENSE = "BSD-2-Clause AND CC0-1.0 AND GPL-2.0-or-later"

inherit plasma6

DEPENDS:append = " \
    plymouth \
    \
    qtdeclarative6 \
    \
    karchive6 \
    kcmutils6-native \
    kio6 \
    knewstuff6 \
"

EXTRA_OECMAKE:append = " \
    -DPLYMOUTH_THEMES_DIR:STRING=${datadir}/plymouth/themes/ \
    -DPLYMOUTH_CONFIG_PATH:STRING=${sysconfdir}/plymouth/plymouthd.conf \
"

RDEPENDS:${PN}:append = " \
    plymouth \
    polkit \
    \
    kirigami6-qmlplugins \
    kcmutils6-qmlplugins \
    knewstuff6-qmlplugins \
"

FILES:${PN}:append = " \
    ${datadir}/knsrcfiles \
    ${datadir}/polkit-1/actions \
"

python __anonymous() {
    splash = d.getVar("PREFERRED_PROVIDER_virtual/psplash") or d.getVar("SPLASH")

    if splash != "plymouth":
        raise bb.parse.SkipRecipe("Plymouth KCM requires Plymouth as the splash provider")
}
