SUMMARY = "my ImGui app"
LICENSE = "CLOSED"

SRC_URI = "file://STM32MP257F_GUI/ \
           file://stm32-gui.service"

S = "${WORKDIR}/STM32MP257F_GUI"

DEPENDS = "libsdl2 mosquitto nlohmann-json virtual/libgles2 virtual/egl"
RDEPENDS:${PN} = "mosquitto"
SYSTEMD_SERVICE:${PN} = "stm32-gui.service"
SYSTEMD_AUTO_ENABLE = "enable"

inherit systemd
inherit cmake

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${B}/app ${D}${bindir}/stm32-gui

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/stm32-gui.service ${D}${systemd_system_unitdir}/
}
