SUMMARY = "Activity usage statistics and resource tracking library for KDE Plasma"
DESCRIPTION = "Plasma Activities Stats provides a C++ library for querying \
and monitoring resource usage information collected by the Plasma Activities \
system. It supports activity-aware searches, resource rankings, recent \
and frequently used documents, usage history and statistical filtering. \
The library provides query interfaces and Qt item models for integrating \
activity statistics into desktop shells and applications."

HOMEPAGE = "https://invent.kde.org/plasma/plasma-activities-stats"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"

LICENSE = "LGPL-2.0-or-later AND (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"
LIC_FILES_CHKSUM = "file://LICENSES/LGPL-2.1-only.txt;md5=fabba2a3bfeb22a6483d44e9ae824d3f"

inherit plasma6

DEPENDS:append = " \
    plasma-activities6 \
"

PACKAGECONFIG[testing] = "-DBUILD_TESTING=ON, -DBUILD_TESTING=OFF, boost"
