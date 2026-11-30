SUMMARY = "Oxygen sound theme for KDE Plasma"
DESCRIPTION = "Oxygen Sounds provides the Oxygen desktop sound theme \
for KDE Plasma, including notification sounds, system events and \
desktop feedback. It supports the freedesktop.org sound theme structure \
and optional legacy sound paths for KDE Frameworks 5 applications."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/oxygen-sounds"
SECTION = "multimedia"

LICENSE = "BSD-2-Clause AND CC0-1.0 AND CC-BY-3.0 AND LGPL-3.0-or-later"

inherit plasma6

PACKAGECONFIG[kf5-support] = "-DKF5_SUPPORT=ON, -DKF5_SUPPORT=OFF"

PACKAGECONFIG:append = " kf5-support"

FILES:${PN}:append = " ${KDE6_INSTALL_SOUNDDIR}"
