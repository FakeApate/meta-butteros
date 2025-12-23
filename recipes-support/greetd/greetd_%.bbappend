inherit systemd

SYSTEMD_SERVICE:${PN} = "greetd.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"