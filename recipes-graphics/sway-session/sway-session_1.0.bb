SUMMARY = "Sway session startup script and greetd configuration for auto user"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    file://sway-session \
"

S = "${WORKDIR}"

inherit allarch

RDEPENDS:${PN} = "greetd sway"

do_install() {
    # Install sway-session launcher
    install -d ${D}${bindir}
    install -m 0755 ${WORKDIR}/sway-session ${D}${bindir}/sway-session
}
FILES:${PN} += " \
    ${bindir}/sway-session \
"
