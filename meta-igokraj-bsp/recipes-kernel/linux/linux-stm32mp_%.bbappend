FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"
SRC_URI += "file://fragment-uhid.config"
KERNEL_CONFIG_FRAGMENTS:append = " ${WORKDIR}/fragment-uhid.config"
