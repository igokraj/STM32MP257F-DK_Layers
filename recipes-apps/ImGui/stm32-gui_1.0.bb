SUMMARY = "my ImGui app"
LICENSE = "CLOSED"

SRC_URI = "file://STM32MP257F_GUI/"
S = "${WORKDIR}/STM32MP257F_GUI"

DEPENDS = "libsdl2 mosquitto virtual/libgles2 virtual/egl"
RDEPENDS:${PN} = "mosquitto"

inherit cmake

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${B}/app ${D}${bindir}/stm32-gui
}
