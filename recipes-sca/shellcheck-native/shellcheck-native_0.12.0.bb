SUMMARY = "Static code analyzer for shell-scripts"
HOMEPAGE = "https://www.shellcheck.net/"
BUGTRACKER = "https://github.com/koalaman/shellcheck/issues"

COMPATIBLE_HOST = "^x86_64-linux|^aarch64-linux|^arm-linux|.*x86-64|.*aarch64|.*arm"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "GPL-3.0-only"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=1ebbd3e34237af26da5dc08a4e440464"

DEPENDS += "\
    dpkg-native \
    gmp-native \
    libffi-native \
"

SHELLCHECK_MANUAL_ARCH ?= ""

def shellcheck_arch_map(d):
    _arch = d.getVar("SHELLCHECK_MANUAL_ARCH") or d.getVar("BUILD_ARCH")
    if _arch == "x86_64":
        return "x86_64"
    elif _arch == "aarch64":
        return "aarch64"
    elif _arch == "arm":
        return "armv6hf"

SRC_URI = "https://github.com/koalaman/shellcheck/releases/download/v${PV}/shellcheck-v${PV}.linux.${@shellcheck_arch_map(d)}.tar.xz;name=blob_${@shellcheck_arch_map(d)}"

SRC_URI[blob_x86_64.sha256sum] = "28827970d4166f58329182a0593f506ea54b40e34f18414ff43392baff9dc754"
SRC_URI[blob_aarch64.sha256sum] = "67c620344c90f87fe229844d537bc45499c9e6bb93efeb136d0ccf05b6f51aed"
SRC_URI[blob_armv6hf.sha256sum] = "ebefe1e1ec65f38e6679d8158e3f67bb5554415e8b2ff1e8252e5265bd7b2bef"

UNPACKDIR ??= "${WORKDIR}/sources"
S = "${UNPACKDIR}/shellcheck-v${PV}"

do_patch[noexec] = True
do_configure[noexec] = True
do_compile[noexec] = True

inherit sca-description
inherit_defer native

SCA_TOOL_DESCRIPTION = "shellcheck"

WRAPPER_LIBPATH:class-native = "${STAGING_LIBDIR_NATIVE}"
WRAPPER_LIBPATH:class-nativesdk = "${libdir}"

do_install() {
    install -d ${D}${bindir}
    cp -R ${S}/shellcheck ${D}${bindir}

    # Add a wrapper script to fix the linking issues
    cat << EOF > ${D}${bindir}/shellcheck-wrapper
#!/bin/sh

if [ ! -e "${WRAPPER_LIBPATH}/libffi.so.7" -a -e "${WRAPPER_LIBPATH}/libffi.so.6" ]; then
   ln -s ${WRAPPER_LIBPATH}/libffi.so.6 ${WRAPPER_LIBPATH}/libffi.so.7
fi

LD_LIBRARY_PATH=${WRAPPER_LIBPATH} shellcheck \$@
EOF
    chmod 0755 ${D}${bindir}/shellcheck-wrapper
}

FILES:${PN} = "${bindir}"

UPSTREAM_CHECK_URI = "https://github.com/koalaman/shellcheck/tags"
UPSTREAM_CHECK_REGEX = "releases/tag/v(?P<pver>\d+\.\d+\.\d+)"

## We know it's already stripped - because we're using prebuild things
INSANE_SKIP:${PN} += "already-stripped arch"

RDEPENDS:${PN}:class-nativesdk += "\
    nativesdk-dpkg \
    nativesdk-gmp \
    nativesdk-libffi \
"
