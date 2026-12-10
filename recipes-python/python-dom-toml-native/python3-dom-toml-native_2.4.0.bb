SUMMARY = "Dom's tools for Tom's Obvious, Minimal Language."
HOMEPAGE = "https://github.com/domdfcoding/dom_toml"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=2a484934fb535cddc2470eef202da5a2"

DEPENDS += "\
    python3-domdf-python-tools-native \
    python3-tomli-native \
"

SRC_URI[sha256sum] = "b9127955144f0001e6cf83a79a48013d9f5336be3cda23426fd5dcbe812732ee"

inherit pypi
inherit pypi-old
inherit python_flit_core
inherit_defer native

do_configure:prepend() {
    # can be remove once this project actually releases ever again
    sed -i 's#flit-core<4,>=3.2#flit-core>=3.2#g' ${S}/pyproject.toml
}

PYPI_PACKAGE = "dom-toml"
