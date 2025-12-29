SUMMARY = "ButterOS greetd default config"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    file://greetd-config.toml \
    file://butteros-greetd-config.service \
"

inherit systemd

SYSTEMD_SERVICE:${PN} = "butteros-greetd-config.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

do_install() {
    install -d ${D}${datadir}/butteros/greetd
    install -m 0644 ${WORKDIR}/greetd-config.toml \
        ${D}${datadir}/butteros/greetd/config.toml

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/butteros-greetd-config.service \
        ${D}${systemd_system_unitdir}/
}

FILES:${PN} += " \
    ${datadir}/butteros/greetd/config.toml \
    ${systemd_system_unitdir}/butteros-greetd-config.service \
"
