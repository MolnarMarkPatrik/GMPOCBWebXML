<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/">
        <html>
            <body>
                <p>
                    Elemek száma a dokumentumban:
                    <strong><xsl:value-of select="count(//*)"/></strong>
                </p>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>