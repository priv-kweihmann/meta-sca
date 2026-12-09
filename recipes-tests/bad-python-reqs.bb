SUMMARY = "Bad python requirements.txt test file"
DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://${LAYERDIR_meta-sca}/LICENSE;md5=a4a2bbea1db029f21b3a328c7a059172"

SRC_URI = "file://requirements.test;subdir=source \
           file://setup.py;subdir=source \
           file://foo.py;subdir=source \
           "

S = "${UNPACKDIR}/source"

do_configure:prepend() {
    cp ${S}/requirements.test ${S}/requirements.txt
}

inherit sca

inherit features_check
REQUIRED_DISTRO_FEATURES = "scatest"
