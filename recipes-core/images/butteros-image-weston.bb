LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"
include recipes-graphics/images/core-image-weston.bb


IMAGE_INSTALL:append = " \
    seeed-linux-dtoverlays \
    packagegroup-butteros-base \
    packagegroup-butteros-net \
    packagegroup-butteros-rpi \
    packagegroup-butteros-devtools \
    butteros-runtime-config \
    "
IMAGE_FEATURES += "splash package-management ssh-server-dropbear hwcodecs"

QB_MEM = "-m 512"

PACKAGE_CLASSES ?= "package_ipk"

REQUIRED_DISTRO_FEATURES = "pam polkit seccomp"