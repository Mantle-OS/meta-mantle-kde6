SUMMARY = "Activity management daemon for KDE Plasma"
DESCRIPTION = "KActivityManagerd provides the background service responsible \
for managing user activities within KDE Plasma. It exposes D-Bus interfaces \
for creating, switching and managing activities, tracks resource usage \
and application interactions, and maintains activity-specific information \
in a persistent database. Its plugin infrastructure integrates activity \
management with global shortcuts, application launching, recent resources \
and KRunner."

HOMEPAGE = "https://invent.kde.org/plasma/kactivitymanagerd"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "x11/base"

LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://LICENSES/GPL-2.0-only.txt;md5=93e64b4a83c7e441e48bbdeeea05c977"

inherit plasma6

SRC_URI:append = " file://0001-add-so-version-and-install-path-plugin.patch "

DEPENDS:append = " \
    boost \
    \
    kdbusaddons6 \
    kcrash6 \
    kio6 \
    \
    kxmlgui6 \
    kglobalaccel6 \
"

EXTRA_OECMAKE:append = " -DPROJECT_VERSION=${PV} "

FILES:${PN} += " \
   ${datadir}/krunner \
"

RDEPENDS:${PN} += " \
    bash \
"
