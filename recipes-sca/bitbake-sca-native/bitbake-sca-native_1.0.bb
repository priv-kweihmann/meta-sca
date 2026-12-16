SUMMARY = "SCA description for bitbake"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://${LAYERDIR_meta-sca}/LICENSE;md5=a4a2bbea1db029f21b3a328c7a059172"

S = "${UNPACKDIR}"

inherit sca-description
inherit_defer native

do_configure[noexec] = True
do_compile[noexec] = True

SCA_TOOL_DESCRIPTION = "bitbake"
