SUMMARY = "Lists of reserved barewords and symbol names"
HOMEPAGE = "https://metacpan.org/pod/B::Keywords"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "Artistic-1.0 AND GPL-2.0-only"
LIC_FILES_CHKSUM = "file://LICENSE;md5=d4036f260a45870203aaf8c730d179d0"

SRC_URI = "https://cpan.metacpan.org/authors/id/R/RU/RURBAN/B-Keywords-${PV}.tar.gz"

SRC_URI[md5sum] = "be1a503c9d1d3c57467ffbe7a9f4fad1"
SRC_URI[sha256sum] = "f40bf9b1719854ee97eada2ba81a2603a5c9c9a17066492585f3686f7ce8cf7f"

UNPACKDIR ??= "${WORKDIR}/sources"
S = "${UNPACKDIR}/B-Keywords-${PV}"

inherit cpan
inherit cpan-fixups
inherit_defer native
