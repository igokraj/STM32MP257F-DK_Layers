SUMMARY = "my ImGui app"
LICENSE = "CLOSED"

SRC_URI = "git://github.com/igokraj/ImGui_MQTT_STM32MP257F-DK_GUI.git;protocol=https;branch=scarthgap"
SRC_URI += "file://stm32-gui.service"

# Commit
SRCREV = "db61f165e410a43168b4af53605fd55cd5dfbf86"

S = "${WORKDIR}/git"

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
