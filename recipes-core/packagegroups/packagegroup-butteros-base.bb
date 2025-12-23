DESCRIPTION = "ButterOS Packagegroup"
LICENSE = "MIT"

inherit packagegroup

PACKAGE_ARCH = "${MACHINE_ARCH}"

RDEPENDS:${PN} = " \
    wpa-supplicant \
    iw \
    curl \
    vim \
    bash-completion \
    which \
    kmod \
    systemd \
    dbus \
    polkit \
    udev \
    dconf \
    shared-mime-info \
"
