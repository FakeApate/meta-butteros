SUMMARY = "Local runtime configuration (network + opkg feeds)"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit allarch systemd

SRC_URI = "\
    file://org.gnome.mutter.gschema.xml\
    file://org.gnome.mutter.wayland.gschema.xml \
"

do_install() {

    install -d ${D}${datadir}/glib-2.0/schemas
    install -m 06444 ${WORKDIR}/org.gnome.mutter.gschema.xml ${D}${datadir}/glib-2.0/schemas/org.gnome.mutter.gschema.xml
    install -m 06444 ${WORKDIR}/org.gnome.mutter.wayland.gschema.xml ${D}${datadir}/glib-2.0/schemas/org.gnome.mutter.wayland.gschema.xml
}

FILES:${PN} += "\
    ${datadir}/glib-2.0/schemas/org.gnome.mutter.gschema.xml \
    ${datadir}/glib-2.0/schemas/org.gnome.mutter.wayland.gschema.xml \
"
