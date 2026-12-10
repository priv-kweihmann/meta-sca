SUMMARY = "Alternative regular expression module, to replace re"
HOMEPAGE = "https://bitbucket.org/mrabarnett/mrab-regex"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=7b5751ddd6b643203c31ff873051d069"

PYPI_PACKAGE = "regex"

SRC_URI[md5sum] = "24b3e58bbe3d92204251c2791790655f"
SRC_URI[sha256sum] = "1fe00ea3db025f9e659ae54effd018fe88f24c4935794ed3a9444be7d7c45459"

inherit pypi
inherit python_setuptools_build_meta
inherit_defer nativesdk
