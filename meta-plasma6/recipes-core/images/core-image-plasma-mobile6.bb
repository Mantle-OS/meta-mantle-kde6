SUMMARY = "Mantle OS Plasma Mobile image"
DESCRIPTION = "A Wayland-based Mantle OS image providing the KDE Plasma Mobile \
workspace, mobile applications, multimedia support and graphical login."
LICENSE = "MIT"

require recipes-core/images/mantle-image-full.bb

inherit features_check

REQUIRED_DISTRO_FEATURES = "wayland opengl systemd polkit pam"

IMAGE_FEATURES:append = " \
    splash \
    hwcodecs \
"

PREFERRED_PROVIDER_virtual/psplash = "plymouth"
IMAGE_INSTALL:append = " \
    wayland \
    dbus \
    breeze-grub6 \
    packagegroup-plasma-mobile-workspace6 \
    packagegroup-plasma-mobile-applications6 \
"

SYSTEMD_DEFAULT_TARGET = "graphical.target"

