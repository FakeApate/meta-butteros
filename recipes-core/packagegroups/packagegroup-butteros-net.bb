DESCRIPTION = "ButterOS Packagegroup"
LICENSE = "MIT"

inherit packagegroup


RDEPENDS:${PN} = "\
    wpa-supplicant \
    iw \
    curl \
"