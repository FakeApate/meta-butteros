DESCRIPTION = "ButterOS Packagegroup"
LICENSE = "MIT"

inherit packagegroup

RDEPENDS:${PN} = " \
    kernel-modules \
    i2c-tools \
    util-linux \
    e2fsprogs-resize2fs \
    spidev-test \
    watchdog \
    atecc-util \
    feedbackd \
    kbd \
"
