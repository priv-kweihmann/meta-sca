SUMMARY = "SCA description for perl"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://${LAYERDIR_meta-sca}/LICENSE;md5=a4a2bbea1db029f21b3a328c7a059172"

DEPENDS += "perl-native"

S = "${UNPACKDIR}"

inherit sca-description
inherit_defer native

SCA_TOOL_DESCRIPTION = "perl"

do_configure[noexec] = True
do_compile[noexec] = True

FILES:${PN} += "${datadir}"

RDEPENDS:${PN}:class-nativesdk += "nativesdk-perl"
