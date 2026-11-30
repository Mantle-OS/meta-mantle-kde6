SUMMARY = "Activity management client libraries for KDE Plasma"
DESCRIPTION = "Plasma Activities provides C++ and QML interfaces for \
integrating applications with the KDE Plasma activity management system. \
It enables applications to query, create, modify and switch activities, \
monitor activity state changes and associate resources with specific \
user activities. The library communicates with the KActivityManagerd \
service over D-Bus and provides models and interfaces for activity-aware \
applications and desktop workspace components."
HOMEPAGE = "https://invent.kde.org/plasma/plasma-activities"
BUGTRACKER = "https://bugs.kde.org/"
SECTION = "libs"

LICENSE = "LGPL-2.1-only"

inherit plasma6

# option (PLASMA_ACTIVITIES_LIBRARY_ONLY "If true, compiles only the PlasmaActivities library, without the QML imports." OFF)
PACKAGECONFIG[qml] = "-DPLASMA_ACTIVITIES_LIBRARY_ONLY=OFF, -DPLASMA_ACTIVITIES_LIBRARY_ONLY=ON, qtdeclarative6"
PACKAGECONFIG:append:class-target = " qml"
