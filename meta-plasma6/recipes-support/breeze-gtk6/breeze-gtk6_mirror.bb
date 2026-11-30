SUMMARY = "Breeze themes for GTK applications"
DESCRIPTION = "Breeze GTK provides GTK 2, GTK 3 and GTK 4 application \
themes matching the KDE Plasma Breeze visual style. It includes light \
and dark variants, generated graphical assets and stylesheets derived \
from the KDE Breeze color schemes."
BUGTRACKER = "https://bugs.kde.org/"
HOMEPAGE = "https://invent.kde.org/plasma/breeze-gtk"
SECTION = "desktop"

LICENSE = "BSD-3-Clause AND CC0-1.0"

# FIXME  UNTESTED after wayland push and x11 try

inherit plasma6 features_check
REQUIRED_DISTRO_FEATURES = "kde_x11 x11"

DEPENDS:append = " \
    sassc-native \
    python3-pycairo-native \
    \
    breeze6 \
"

RRECOMMENDS:${PN}:append = " \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kde_x11', 'gtk+', '', d)} \
"

FILES:${PN}:append = " ${datadir}/themes"
