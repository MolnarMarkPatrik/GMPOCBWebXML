<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/">
        <html>
            <body>
                <h3>Autótípusok példányszáma (csökkenő)</h3>
                <ul>
                    <xsl:for-each select="autok/auto[generate-id(.) = generate-id(/autok/auto[normalize-space(tipus) = normalize-space(current()/tipus)][1])]">
                        <xsl:sort select="count(/autok/auto[normalize-space(tipus) = normalize-space(current()/tipus)])"
                                  data-type="number" order="descending"/>
                        <li>
                            <xsl:value-of select="normalize-space(tipus)"/>:
                            <xsl:value-of select="count(/autok/auto[normalize-space(tipus) = normalize-space(current()/tipus)])"/> db
                        </li>
                    </xsl:for-each>
                </ul>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>