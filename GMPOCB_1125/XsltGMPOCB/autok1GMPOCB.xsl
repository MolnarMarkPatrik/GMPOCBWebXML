<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/">
        <html>
            <body>
                <h3>Autók rendszáma és ára (ár szerint)</h3>
                <ul>
                    <xsl:for-each select="autok/auto">
                        <xsl:sort select="ar" data-type="number"/>
                        <li>
                            <xsl:value-of select="@rsz"/> – <xsl:value-of select="normalize-space(ar)"/>
                        </li>
                    </xsl:for-each>
                </ul>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>