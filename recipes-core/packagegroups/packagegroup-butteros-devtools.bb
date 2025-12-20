DESCRIPTION = "ButterOS Packagegroup"
LICENSE = "MIT"

inherit packagegroup

RDEPENDS:${PN} = "\
    opkg \
    evtest \
"
