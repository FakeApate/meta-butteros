SUMMARY = "Local runtime configuration (network + opkg feeds)"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit allarch systemd

SRC_URI = "\
    file://wlan0.network \
    file://wpa_supplicant-wlan0.conf \
    file://base-feeds.conf \
    file://authorized_keys \
    file://99-sane-defaults.sh \
"

do_install() {
    # systemd-networkd
    install -d ${D}${sysconfdir}/systemd/network
    install -m 0644 ${WORKDIR}/wlan0.network ${D}${sysconfdir}/systemd/network/wlan0.network

    # wpa_supplicant per-interface
    install -d ${D}${sysconfdir}/wpa_supplicant
    install -m 0600 ${WORKDIR}/wpa_supplicant-wlan0.conf ${D}${sysconfdir}/wpa_supplicant/wpa_supplicant-wlan0.conf

    # opkg feed configuration
    install -d ${D}${sysconfdir}/opkg
    install -m 0644 ${WORKDIR}/base-feeds.conf ${D}${sysconfdir}/opkg/base-feeds.conf

    # enable wpa_supplicant for interface wlan0
    install -d ${D}${sysconfdir}/systemd/system/multi-user.target.wants
    ln -s ${nonarch_base_libdir}/systemd/system/wpa_supplicant@.service ${D}${sysconfdir}/systemd/system/multi-user.target.wants/wpa_supplicant@wlan0.service

    # install ssh keys
    install -d ${D}/root/.ssh
    install -m 600 ${WORKDIR}/authorized_keys ${D}/root/.ssh/authorized_keys

    # add sane bash defaults
    install -d ${D}${sysconfdir}/profile.d
    install -m 644 ${WORKDIR}/99-sane-defaults.sh ${D}${sysconfdir}/profile.d/99-sane-defaults.sh
}

post_install_ontarget() {
    sed -i -E 's/^(command ?= ?").*("$)/\1\/usr\/bin\/sway-session\2/' /etc/greetd/config.toml
    sed -i -E 's/^(user ?= ?").*("$)/\1auto\2/' /etc/greetd/config.toml
}

FILES:${PN} += "\
    ${sysconfdir}/systemd/network/wlan0.network \
    ${sysconfdir}/wpa_supplicant/wpa_supplicant-wlan0.conf \
    ${sysconfdir}/opkg/base-feeds.conf \
    ${sysconfdir}/profile.d/99-sane-defaults.sh \
    /root/.ssh/authorized_keys \
"
