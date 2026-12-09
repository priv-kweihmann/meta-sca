SUMMARY = "Bad json testcode"
DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://${LAYERDIR_meta-sca}/LICENSE;md5=a4a2bbea1db029f21b3a328c7a059172"

SRC_URI = "file://1.json;subdir=source file://2.json;subdir=source file://3.json;subdir=source"

S = "${UNPACKDIR}"

SCA_SCORE_SECURITY_ERROR = "0"
SCA_SCORE_FUNCTIONAL_ERROR = "0"
SCA_SCORE_STYLE_ERROR = "0"
inherit sca

inherit features_check
REQUIRED_DISTRO_FEATURES = "scatest"
