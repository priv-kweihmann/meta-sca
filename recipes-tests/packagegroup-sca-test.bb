DESCRIPTION = "A packagegroup for testing with meta-sca"

inherit packagegroup
inherit sca

PACKAGES = "\
    packagegroup-sca-test \
    "

RDEPENDS:packagegroup-sca-test = "\
    bad-bitbake \
"

inherit features_check
REQUIRED_DISTRO_FEATURES = "scatest"
