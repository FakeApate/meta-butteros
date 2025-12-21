LICENSE = "MIT"
include recipes-graphics/images/core-image-base.bb

IMAGE_INSTALL:append = " \
    seeed-linux-dtoverlays \
    packagegroup-butteros-base \
    packagegroup-butteros-devtools \
    packagegroup-butteros-graphics \
    packagegroup-butteros-input \
    packagegroup-butteros-net \
    packagegroup-butteros-rpi \
    "
IMAGE_FEATURES += "splash package-management ssh-server-dropbear hwcodecs weston"

QB_MEM = "-m 512"

PACKAGE_CLASSES="package_ipk"
MACHINE="reterminal"
IMAGE_FSTYPES="wic wic.bmap"

REQUIRED_DISTRO_FEATURES = "wayland pam polkit opengl x11 seccomp"
