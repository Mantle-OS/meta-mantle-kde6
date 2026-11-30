SUMMARY = "SMS and MMS messaging client for KDE Plasma Mobile"
DESCRIPTION = "SpaceBar provides a graphical messaging interface for \
sending and receiving SMS and MMS messages through cellular modems. \
It integrates with ModemManager, KDE contacts and desktop notifications, \
and supports multimedia attachments, conversation history and background \
message processing through a dedicated D-Bus daemon."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma-mobile/spacebar"
SECTION = "connectivity"

LICENSE = "BSD-2-Clause AND CC0-1.0 AND GPL-2.0-or-later AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

SRC_URI:append = " file://0001-Add-testing-flag-for-cmake-to-stop-spacebar-fakeserv.patch"
inherit plasma6

DEPENDS:append = " \
    c-ares \
    curl \
    \
    qtdeclarative6 \
    \
    futuresql6 \
    kirigami6-addons \
    libphonenumber-cpp \
    qcoro \
    \
    kcontacts6 \
    kcrash6 \
    kdbusaddons6 \
    kio6 \
    kirigami6 \
    knotifications6 \
    kpeople6 \
    kwindowsystem6 \
    modemmanager-qt6 \
"

RDEPENDS:${PN}:append = " \
    modemmanager \
    \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
    qt5compat6-qmlplugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kirigami6-qmlplugins \
    kpeople6-qmlplugins \
"

FILES:${PN}:append = " ${KDE6_INSTALL_KNOTIFY6RCDIR}"
