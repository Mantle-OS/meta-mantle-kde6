SUMMARY = "Ocean sound theme for KDE Plasma"
DESCRIPTION = "Ocean provides the default sound theme for KDE Plasma, \
including audio cues for desktop notifications, system events, warnings, \
errors and other user interface interactions."

HOMEPAGE = "https://invent.kde.org/plasma/ocean-sound-theme"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "multimedia"

LICENSE = "BSD-2-Clause AND CC-BY-SA-4.0 AND CC0-1.0"

inherit plasma6

FILES:${PN} += " \
    ${datadir}/sounds \
"
