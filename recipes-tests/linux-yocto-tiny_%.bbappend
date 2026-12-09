inherit_defer ${@oe.utils.ifelse(d.getVar('DISTRO') == 'scatest', 'sca', '')}

## Limit the modules to a reasonable amount
SCA_ENABLED_MODULES:scatest = "\
    bashate \
    bitbake \
    checkbashism \
    kconfighard \
"
