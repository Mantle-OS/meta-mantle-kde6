SUMMARY = "Online avatar lookup and caching library for KDE applications"
DESCRIPTION = "LibGravatar provides asynchronous retrieval of avatar images \
associated with email addresses using the Gravatar and Libravatar services. \
It includes local image caching, avatar download widgets and configuration \
dialogs for KDE personal information management applications."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/pim/libgravatar"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND LGPL-2.0-or-later AND MIT"

inherit rs6

PACKAGECONFIG[unity] = "-DUSE_UNITY_CMAKE_SUPPORT=ON,-DUSE_UNITY_CMAKE_SUPPORT=OFF"
PACKAGECONFIG[werror] = "-DWARNINGS_AS_ERRORS=ON,-DWARNINGS_AS_ERRORS=OFF"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    kconfigwidgets6 \
    kwidgetsaddons6 \
"
