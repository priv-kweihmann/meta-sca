SRC_URI += "https://proxy.golang.org/golang.org/x/mod/@v/v0.44.0.zip;srcoutput=golang.org/x/mod;srcinput=golang.org/x/mod@v0.44.0;downloadfilename=golang-org-x-mod-0.44.0.zip;name=golang-org-x-mod"
SRC_URI[golang-org-x-mod.sha256sum] = "8affc4bf325b5460f294b757d51a7a33cecd9419ab212a7f42a411f6e99429ad"

GOSRC_LICENSE += "\
    BSD-3-Clause \
"
LIC_FILES_CHKSUM += "\
    file://golang.org/x/mod/LICENSE;md5=7998cb338f82d15c0eff93b7004d272a \
"

GOSRC_INCLUDEGUARD += "golang.org-x-mod-sources.inc"

