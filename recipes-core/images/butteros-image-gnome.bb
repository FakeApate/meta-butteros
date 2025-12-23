LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"
include recipes-core/images/butteros-image-base.bb


IMAGE_INSTALL:append = " \
    packagegroup-butteros-gnome \
    packagegroup-butteros-graphics \
    packagegroup-gnome-desktop \
    "
IMAGE_FEATURES += ""


REQUIRED_DISTRO_FEATURES = "wayland opengl systemd"

DISTRO_FEATURES_BACKFILL_CONSIDERED += "sysvinit"
VIRTUAL-RUNTIME_login_manager = "shadow-base"
VIRTUAL-RUNTIME_init_manager = "systemd"
VIRTUAL-RUNTIME_initscripts = "systemd-compat-units"
VIRTUAL-RUNTIME_graphical_init_manager = "gdm"