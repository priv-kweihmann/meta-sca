SUMMARY = "SCA description for golint"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://${LAYERDIR_meta-sca}/LICENSE;md5=a4a2bbea1db029f21b3a328c7a059172"

DEPENDS += "nativesdk-golang.org-x-lint"

S = "${UNPACKDIR}"

inherit sca-description
inherit_defer nativesdk
SCA_TOOL_DESCRIPTION = "golint"
do_configure[noexec] = True
do_compile[noexec] = True
RDEPENDS:${PN}:class-nativesdk += "nativesdk-golang.org-x-lint"
