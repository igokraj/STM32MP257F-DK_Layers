SUMMARY = "Restart Weston when HDMI gets connected"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://hdmi-hotplug.sh \
	   file://hdmi-hotplug.service \
	   file://90-hdmi-hotplug.rules"

S = "${WORKDIR}"

do_install() {
    install -d ${D}${bindir}
    install -d ${D}${systemd_system_unitdir}
    install -d ${D}${sysconfdir}/udev/rules.d

    install -m 0755 ${WORKDIR}/hdmi-hotplug.sh       ${D}${bindir}/
    install -m 0644 ${WORKDIR}/hdmi-hotplug.service  ${D}${systemd_system_unitdir}/
    install -m 0644 ${WORKDIR}/90-hdmi-hotplug.rules ${D}${sysconfdir}/udev/rules.d/
}  

FILES:${PN} += "${systemd_system_unitdir}/hdmi-hotplug.service"
