LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

include recipes-core/images/butteros-image-base.bb

REQUIRED_DISTRO_FEATURES = "wayland opengl systemd"

DISTRO_FEATURES_BACKFILL_CONSIDERED += "sysvinit"
VIRTUAL-RUNTIME_login_manager = "shadow-base"
VIRTUAL-RUNTIME_init_manager = "systemd"
VIRTUAL-RUNTIME_initscripts = "systemd-compat-units"
VIRTUAL-RUNTIME_graphical_init_manager = "greetd"

IMAGE_INSTALL:append = " \
    sway \
    xdg-desktop-portal-wlr \
    swaybg \
    swayidle \
    swaync \
    greetd \
    sway-session \
    xkeyboard-config \
    nwg-drawer \
"
IMAGE_FEATURES += ""

BAD_RECOMMENDATIONS:append = " sway-contrib foot"

