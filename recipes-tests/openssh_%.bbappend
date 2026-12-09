inherit_defer ${@oe.utils.ifelse(d.getVar('DISTRO') == 'scatest', 'sca', '')}

SCA_ENABLED_MODULES:scatest = "detectsecrets"
