SUMMARY = "Compatibility framework for legacy Plasma data engines"
DESCRIPTION = "Plasma5Support provides compatibility libraries and runtime \
components to assist migration from Plasma 5 to Plasma 6. It preserves \
the legacy DataEngine and Service APIs, provides QML integration and \
includes data engines for weather, hardware devices, power management, \
network information, activities and other system resources."

HOMEPAGE = "https://invent.kde.org/plasma/plasma5support"
BUGTRACKER = "https://bugs.kde.org/"

SECTION = "libs"

LICENSE = "GPL-2.0-or-later AND LGPL-2.0-or-later AND CC0-1.0"

inherit plasma6

DEPENDS:append = " \
    qtdeclarative6 \
    \
    kguiaddons6 \
    knotifications6 \
    solid6 \
    kservice6 \
    kidletime6 \
    kio6 \
    kunitconversion6 \
    kholidays6 \
    kwindowsystem6 \
    networkmanager-qt6 \
    \
    libksysguard6 \
    plasma-activities6 \
"

PACKAGECONFIG[coverage] = "-DBUILD_COVERAGE=ON, -DBUILD_COVERAGE=OFF"

FILES:${PN} += " \
    ${datadir}/plasma5support \
    ${datadir}/plasma/weather_legacy \
"

