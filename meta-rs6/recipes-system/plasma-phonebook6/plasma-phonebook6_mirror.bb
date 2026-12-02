SUMMARY = "Contact management application for Plasma Mobile"
DESCRIPTION = "Plasma Phonebook provides a Kirigami-based interface for \
viewing, searching, creating, editing and removing contacts. It uses \
KPeople for contact discovery and management, and KContacts for vCard \
processing. It supports contact importing, telephone and messaging \
integration, and provides a KPeople contact actions plugin."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi?product=Plasma%20Mobile%20Phonebook"
HOMEPAGE = "https://invent.kde.org/plasma-mobile/plasma-phonebook"
SECTION = "utils"

LICENSE = "CC0-1.0 AND GPL-3.0-or-later AND LGPL-2.0-or-later AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL)"

SRC_URI:append = " file://0001-qt6-port-use-Qt5Compat-where-needed.patch"

inherit rs6

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    qt5compat6 \
    qtdeclarative6 qtdeclarative6-native \
    qtsvg6 \
    \
    kirigami6-addons \
    \
    kcontacts6 \
    kirigami6 \
    kpeople6 \
"

RDEPENDS:${PN}:append = " \
    qtbase6-plugins \
    qt5compat6-qmlplugins \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kcontacts6-qmlplugins \
    kirigami6-qmlplugins \
    kpeople6-plugins \
    kpeople6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    breeze-icons6 \
    qqc2-desktop-style6-qmlplugins \
    \
    plasma-integration6 \
"
