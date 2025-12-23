DESCRIPTION = "ButterOS Packagegroup"
LICENSE = "MIT"

inherit packagegroup features_check

REQUIRED_DISTRO_FEATURES = "x11 polkit systemd pam gobject-introspection-data"

PACKAGE_ARCH = "${MACHINE_ARCH}"

RDEPENDS:${PN} = ""
