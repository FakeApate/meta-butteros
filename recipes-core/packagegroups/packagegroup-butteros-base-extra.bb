SUMMARY = "Extra Base system packages for phone-like OS"
LICENSE = "MIT"

inherit packagegroup

RDEPENDS:${PN} = "\
    feedbackd \
    kbd \
    slurp \
    squeekboard \
"