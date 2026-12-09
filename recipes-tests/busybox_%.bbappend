inherit_defer ${@oe.utils.ifelse(d.getVar('DISTRO') == 'scatest', 'sca', '')}

SCA_SCORE_SECURITY_ERROR:scatest = "0"
