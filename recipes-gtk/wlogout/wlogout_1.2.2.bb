SUMMARY = "Wayland logout menu for wlroots compositors"
HOMEPAGE = "https://github.com/ArtsyMacaw/wlogout"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=bded94fd10fede8649c30e13f4a50304"

PV = "1.2.2"

SRC_URI = "git://github.com/ArtsyMacaw/wlogout.git;protocol=https;branch=master"
SRCREV = "2db390f3bb1f57e73b3172a7c24f4c1fe35c0c96"
S = "${WORKDIR}/git"

inherit meson pkgconfig

DEPENDS = " \
    gtk+3 \
    gtk-layer-shell \
"

EXTRA_OEMESON += " \
    -Dman-pages=disabled \
    -Dbash-completions=false \
    -Dfish-completions=false \
    -Dzsh-completions=false \
"

RDEPENDS:${PN} += "gtk+3"


FILES:${PN} += " \
    ${sysconfdir}/wlogout \
    ${datadir}/wlogout \
"