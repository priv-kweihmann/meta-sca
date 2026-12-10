SRC_URI += "https://proxy.golang.org/golang.org/x/term/@v/v0.49.0.zip;srcoutput=golang.org/x/term;srcinput=golang.org/x/term@v0.49.0;downloadfilename=golang-org-x-term-0.49.0.zip;name=golang-org-x-term"
SRC_URI[golang-org-x-term.sha256sum] = "e0fc940cf8fa0aeceb8badbdc36631aa16d62abe5f9f84de31b795236321dfa6"

GOSRC_LICENSE += "\
    BSD-3-Clause \
"
LIC_FILES_CHKSUM += "\
    file://golang.org/x/term/LICENSE;md5=7998cb338f82d15c0eff93b7004d272a \
"

GOSRC_INCLUDEGUARD += "golang.org-x-term-sources.inc"

require ${@bb.utils.contains('GOSRC_INCLUDEGUARD', 'golang.org-x-sys-sources.inc', '', 'golang.org-x-sys-sources.inc', d)}
