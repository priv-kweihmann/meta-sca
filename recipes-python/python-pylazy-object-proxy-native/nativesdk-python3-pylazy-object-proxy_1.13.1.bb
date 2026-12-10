SUMMARY = "A fast and thorough lazy object proxy for Python"
HOMEPAGE = "https://python-lazy-object-proxy.readthedocs.io/"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=1d907de309286ace60c424a81666867d"

DEPENDS += "python3-setuptools-scm-native"

PYPI_PACKAGE = "lazy_object_proxy"

SRC_URI[md5sum] = "506b3ae38d9d3789e8e7e2e024061fcf"
SRC_URI[sha256sum] = "e92e2ab8b239fba9aea66daed97ac2c0c6eeba237329032f1320c0cc2ad12714"

inherit pypi
inherit python_setuptools_build_meta
inherit_defer nativesdk

RDEPENDS:${PN}:class-nativesdk += "nativesdk-python3-core"
