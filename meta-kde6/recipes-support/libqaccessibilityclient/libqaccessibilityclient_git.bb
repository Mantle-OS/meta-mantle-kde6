SUMMARY = "Qt client-side accessibility library"
DESCRIPTION = "QAccessibilityClient provides a Qt-based interface for \
accessing application accessibility information through the Assistive \
Technology Service Provider Interface (AT-SPI). It enables screen readers, \
magnifiers and other assistive technologies to discover accessible \
objects, monitor events and interact with application interfaces."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/libraries/libqaccessibilityclient"
SECTION = "libs"

LICENSE = "LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL"
LIC_FILES_CHKSUM = " \
    file://LICENSES/LGPL-2.1-only.txt;md5=147a320ed8b16b036829a0c71d424153 \
    file://LICENSES/LGPL-3.0-only.txt;md5=8d51f5b5fd447f7a1040c3dc9f0a8de6 \
    file://LICENSES/LicenseRef-KDE-Accepted-LGPL.txt;md5=e4b79a181b6483b37d39a27f4d75e60a \
"

PV = "0.6.0"

SRC_URI = "git://invent.kde.org/libraries/libqaccessibilityclient.git;branch=master;protocol=https;destsuffix=${BP}"
SRCREV = "e5264380c806f86832aeceb1c810edd5a3f6965e"

S = "${UNPACKDIR}/${BP}"

inherit kde6-ecm

RRECOMMENDS:${PN}:append = " at-spi2-core"
