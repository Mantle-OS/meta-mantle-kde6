SUMMARY = "Common KDE PIM widgets and utility library"
DESCRIPTION = "LibKDEPIM provides reusable widgets and utility classes for KDE \
personal information management applications. It includes progress reporting \
widgets, checkable combo boxes, editable field lists and D-Bus interface \
definitions for address book and mail transport services."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/pim/libkdepim"
SECTION = "libs"

LICENSE = "BSD-3-Clause AND CC0-1.0 AND \
    GPL-2.0-or-later AND LGPL-2.0-or-later AND MIT AND LicenseRef-Qt-Commercial-exception-1.0"
NO_GENERIC_LICENSE[Qt-Commercial-exception-1.0] = "LICENSES/LicenseRef-Qt-Commercial-exception-1.0.txt"

inherit rs6

PACKAGECONFIG[unity] = "-DUSE_UNITY_CMAKE_SUPPORT=ON,-DUSE_UNITY_CMAKE_SUPPORT=OFF"
PACKAGECONFIG[werror] = "-DWARNINGS_AS_ERRORS=ON,-DWARNINGS_AS_ERRORS=OFF"

PACKAGECONFIG:append = " \
    ki18n \
"

DEPENDS:append = " \
    kcompletion6 \
    kwidgetsaddons6 \
"
