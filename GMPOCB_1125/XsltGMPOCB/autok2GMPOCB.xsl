<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/">
        <html>
            <body>
                <p>
                    30000-nél drágább autók száma:
                    <strong><xsl:value-of select="count(autok/auto[number(ar) &gt; 30000])"/></strong>
                </p>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>