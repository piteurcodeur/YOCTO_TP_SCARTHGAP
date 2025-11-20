# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# WARNING: the following LICENSE and LIC_FILES_CHKSUM values are best guesses - it is
# your responsibility to verify that the values are complete and correct.
SUMMARY = "ESME package group"
DESCRIPTION = "Package group for ESME custom packages"
LICENSE = "CLOSED"
LIC_FILES_CHKSUM = ""

inherit packagegroup

RDEPENDS:${PN} += "esme-gpio-toggle"
