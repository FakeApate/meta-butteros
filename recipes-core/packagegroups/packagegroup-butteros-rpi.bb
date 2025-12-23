DESCRIPTION = "ButterOS Packagegroup"
LICENSE = "MIT"

inherit packagegroup

PACKAGE_ARCH = "${MACHINE_ARCH}"

RDEPENDS:${PN} = "\
    bcm2835-tests \
    python3-rtimu \
    wireless-regdb-static \
    bluez5 \
    kernel-modules \
    i2c-tools \
    util-linux \
    e2fsprogs-resize2fs \
    spidev-test \
    watchdog \
    atecc-util \
"
