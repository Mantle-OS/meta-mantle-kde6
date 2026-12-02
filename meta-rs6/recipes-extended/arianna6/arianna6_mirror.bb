SUMMARY = "E-book reader and library manager for Plasma"
DESCRIPTION = "Arianna provides a Kirigami-based interface for managing \
and reading electronic books. It uses Qt WebEngine and the bundled \
Foliate JavaScript reader to render book content, with library indexing, \
reading progress tracking and configurable typography and color schemes."
BUGTRACKER = "https://bugs.kde.org/enter_bug.cgi"
HOMEPAGE = "https://invent.kde.org/graphics/arianna"
SECTION = "utils"

LICENSE = "Apache-2.0 AND BSD-2-Clause AND BSD-3-Clause AND CC-BY-SA-4.0 AND CC0-1.0 AND GPL-3.0-only AND \
    GPL-3.0-or-later AND LGPL-2.0-or-later AND LGPL-2.1-or-later AND LGPL-3.0-or-later AND MIT AND \
    (GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL) AND (LGPL-2.1-only OR LGPL-3.0-only OR LicenseRef-KDE-Accepted-LGPL)"

LIC_FILES_CHKSUM = " \
    file://LICENSES/BSD-2-Clause.txt;md5=d0f280d1058e77e66264a9b9e10e6c89 \
    file://LICENSES/BSD-3-Clause.txt;md5=71f739ef75581cae312e8c711bcdab16 \
    file://LICENSES/CC-BY-SA-4.0.txt;md5=7130783469368ceb248a4f03e89ea4b8 \
    file://LICENSES/CC0-1.0.txt;md5=65d3616852dbf7b1a6d4b53b00626032 \
    file://LICENSES/GPL-2.0-only.txt;md5=3d26203303a722dedc6bf909d95ba815 \
    file://LICENSES/GPL-3.0-only.txt;md5=8da5784ab1c72e63ac74971f88658166 \
    file://LICENSES/GPL-3.0-or-later.txt;md5=8da5784ab1c72e63ac74971f88658166 \
    file://LICENSES/LGPL-2.0-or-later.txt;md5=e3e049b303846e4de3eeafccf035a404 \
    file://LICENSES/LGPL-2.1-only.txt;md5=41890f71f740302b785c27661123bff5 \
    file://LICENSES/LGPL-2.1-or-later.txt;md5=41890f71f740302b785c27661123bff5 \
    file://LICENSES/LGPL-3.0-only.txt;md5=852ecadc0ac7e6f4d7144d5544a3815b \
    file://LICENSES/LGPL-3.0-or-later.txt;md5=852ecadc0ac7e6f4d7144d5544a3815b \
    file://LICENSES/LicenseRef-KDE-Accepted-GPL.txt;md5=b4c280013bbbadfbe92219498dc5228c \
    file://LICENSES/LicenseRef-KDE-Accepted-LGPL.txt;md5=e4b79a181b6483b37d39a27f4d75e60a \
    file://LICENSES/MIT.txt;md5=7dda4e90ded66ab88b86f76169f28663 \
    file://src/qml/foliate-js/LICENSE;md5=b7c7dc0febae1147d1d20b8eeef1d2a7 \
    file://src/qml/foliate-js/vendor/pdfjs/pdf.js;beginline=1;endline=21;md5=e3a7df3e2c000e22efbc2eb7e771d0c3 \
    file://src/qml/jszip.min.js;beginline=1;endline=11;md5=f0b6fd1e078ceb06eaca321032b02e9e \
"

inherit rs6 features_check

REQUIRED_DISTRO_FEATURES = "webengine"

PACKAGECONFIG:append = " \
    kconfig \
    kcoreaddons \
    ki18n \
"

DEPENDS:append = " \
    qtdeclarative6 qtdeclarative6-native \
    qthttpserver6 \
    qtsvg6 \
    qtwebchannel6 \
    qtwebengine6 \
    qtwebsockets6 \
    \
    kirigami6-addons \
    \
    baloo6 \
    karchive6 \
    kcolorscheme6 \
    kcrash6 \
    kdbusaddons6 \
    kfilemetadata6 \
    kirigami6 \
    kitemmodels6 \
    kquickcharts6 \
    kwindowsystem6 \
    qqc2-desktop-style6 \
"

RDEPENDS:${PN}:append = " \
    qtbase6-plugins \
    qtdeclarative6-qmlplugins \
    qtsvg6-plugins \
    qtwebchannel6-qmlplugins \
    qtwebengine6-qmlplugins \
    \
    kirigami6-addons-qmlplugins \
    \
    kconfig6-qmlplugins \
    kirigami6-qmlplugins \
    kitemmodels6-qmlplugins \
    kquickcharts6-qmlplugins \
    qqc2-desktop-style6-qmlplugins \
"

RRECOMMENDS:${PN}:append = " \
    baloo6-bin \
    breeze-icons6 \
    \
    plasma-integration6 \
"
