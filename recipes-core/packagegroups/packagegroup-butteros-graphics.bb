
DESCRIPTION = "ButterOS Packagegroup"
LICENSE = "MIT"

inherit packagegroup

RDEPENDS:${PN} = "\
    libdrm \
    phosh \
    wayland \
    wayland-protocols \
    mesa \
    weston \
    weston-init \
    wayland-utils \
    xkeyboard-config \
"
