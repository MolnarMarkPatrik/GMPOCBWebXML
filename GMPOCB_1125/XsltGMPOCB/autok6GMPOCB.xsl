<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/">
        <html>
            <body>
                <h3>Városonkénti darabszám és összár</h3>
                <ul>
                    <xsl:for-each select="autok/auto[generate-id(.) = generate-id(/autok/auto[normalize-space(tulaj/varos) = normalize-space(current()/tulaj/varos)][1])]">
                        <xsl:variable name="varosNev" select="normalize-space(tulaj/varos)"/>
                        <xsl:variable name="varosAutok" select="/autok/auto[normalize-space(tulaj/varos) = $varosNev]"/>
                        <li>
                            <strong><xsl:value-of select="$varosNev"/></strong> –
                            Darabszám: <xsl:value-of select="count($varosAutok)"/> db,
                            Összár: <xsl:value-of select="sum($varosAutok/ar)"/>
                        </li>
                    </xsl:for-each>
                </ul>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>