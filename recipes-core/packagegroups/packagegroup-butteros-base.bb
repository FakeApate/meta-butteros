DESCRIPTION = "ButterOS Packagegroup"
LICENSE = "MIT"

inherit packagegroup

PACKAGE_ARCH = "aarch64"

RDEPENDS:${PN} = " \
    wpa-supplicant \
    iw \
    curl \
    vim \
    bash-completion \
    which \
    kmod \
    systemd \
    polkit \
    udev \
    dconf \
    shared-mime-info \
    libiio \
"
