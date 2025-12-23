DESCRIPTION = "ButterOS Packagegroup"
LICENSE = "MIT"

inherit packagegroup


PACKAGE_ARCH = "${MACHINE_ARCH}"
RDEPENDS:${PN} = " \
    phoc \
    phosh \
    "
