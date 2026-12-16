SUMMARY = "go.mod: golang.org/x/tools"
HOMEPAGE = "https://pkg.go.dev/golang.org/x/tools"
DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
# License is determined by the modules included and will be therefore computed
LICENSE = "${@' AND '.join(sorted(set(x for x in (d.getVar('GOSRC_LICENSE') or '').split(' ') if x)))}"

# inject the needed sources
require golang.org-x-tools-sources.inc

EXTRA_DEPENDS += "\
    github.com-google-go-cmp-native \
    github.com-yuin-goldmark-native \
    golang.org-x-mod-native \
    golang.org-x-net-native \
    golang.org-x-sync-native \
    golang.org-x-telemetry-native \
"

GO_IMPORT = "golang.org/x/tools"

# needs CGO
do_compile[noexec] = True

inherit gosrc
inherit_defer native
