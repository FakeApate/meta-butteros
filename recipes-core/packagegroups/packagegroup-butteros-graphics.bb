
DESCRIPTION = "ButterOS Packagegroup"
LICENSE = "MIT"

inherit packagegroup

PACKAGE_ARCH = "${MACHINE_ARCH}"

RDEPENDS:${PN} = " \
    wayland \
    wayland-protocols \
    mesa \
    wayland-utils \
    xwayland \
"
