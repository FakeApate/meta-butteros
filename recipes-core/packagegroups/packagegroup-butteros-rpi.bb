DESCRIPTION = "ButterOS Packagegroup"
LICENSE = "MIT"

inherit packagegroup

RDEPENDS:${PN} = "\
    bcm2835-tests \
    python3-rtimu \
    connman \
    connman-client \
    wireless-regdb-static \
    bluez5 \
    libiio \
"
