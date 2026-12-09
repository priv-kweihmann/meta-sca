SUMMARY = "Additional utilities for click."
HOMEPAGE = "https://github.com/domdfcoding/consolekit"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=d60877ca6cdf71706616f32e1e177f40"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
DEPENDS += "\
    python3-click-native \
    python3-colorama-native \
    python3-deprecation-alias-native \
    python3-domdf-python-tools-native \
    python3-mistletoe-native \
    python3-typing-extensions-native \
"

SRC_URI[sha256sum] = "c25677cda6272368e0385e28ce5931ffc4db1f9d47dfc8b675874199282ded3e"

inherit pypi
inherit python_flit_core
inherit_defer native

do_configure:prepend() {
    # can be remove once this project actually releases ever again
    sed -i 's#flit-core<4,>=3.2#flit-core>=3.2#g' ${S}/pyproject.toml
}

PYPI_PACKAGE = "consolekit"
