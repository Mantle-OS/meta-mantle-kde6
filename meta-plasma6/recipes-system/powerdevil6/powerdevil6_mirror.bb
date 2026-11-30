DESCRIPTION = "Powerdevil"
HOMEPAGE = ""
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=5c213a7de3f013310bd272cdb6eb7a24"

inherit plasma6

DEPENDS:append = " \
    wayland wayland-native \
    \
    qtwayland6 qtwayland6-native \
    \
    qcoro \
    ddcutil \
    \
    plasma-wayland-protocols-kf6 \
    \
    kcrash6 \
    kdbusaddons6 \
    kidletime6 \
    kitemmodels6 \
    kglobalaccel6 \
    kio6 \
    kirigami6 \
    kcmutils6 kcmutils6-native \
    knotifications6 \
    krunner6 \
    solid6 \
    kwindowsystem6 \
    kxmlgui6 \
    \
    libplasma6 \
    plasma-activities6 \
    kscreen6 \
    plasma-workspace6 \
    \
"

#     libcap
#     libxrandr
#     libxext
#     libxcb

FILES:${PN} += " \
    ${datadir}/metainfo \
    ${datadir}/knotifications6 \
    ${datadir}/polkit-1 \
    ${datadir}/plasma \
"
