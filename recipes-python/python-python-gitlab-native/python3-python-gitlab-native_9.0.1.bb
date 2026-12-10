SUMMARY = "Interact with GitLab API"
HOMEPAGE = "https://github.com/python-gitlab/python-gitlab"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "LGPL-3.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=b70895b5c1db69fe9503d38b20b5b91b"

DEPENDS += "\
            python3-requests-native \
            python3-requests-toolbelt-native \
           "

PYPI_PACKAGE = "python-gitlab"

SRC_URI[sha256sum] = "e494d3b727cf6ca4a398e65b7122b867c769bbd2d0a2ae5dcbe3331511c58c82"

inherit pypi
inherit pypi-old
inherit python_setuptools_build_meta
inherit_defer native
