SUMMARY = "Typing stubs for psutil"
HOMEPAGE = "https://github.com/python/typeshed"
LICENSE = "Apache-2.0"
# does not provide a license file
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=89aea4e17d99a7cacdbeed46a0096b10"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"

SRC_URI[sha256sum] = "a65f97235ac33751c85cee0c5679f6aa4e70fb874b2913f6ded27e44a8b0c6b7"

inherit pypi
inherit python_setuptools_build_meta
inherit_defer nativesdk

PYPI_PACKAGE = "types_psutil"
