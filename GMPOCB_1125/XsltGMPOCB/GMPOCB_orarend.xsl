<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:template match="/">
        <html>
            <head>
                <title>GMPOCB Órarend – 2026. I. félév.</title>
                <style>
                    body {
                    font-family: Arial, sans-serif;
                    margin: 20px;
                    background-color: #f7f9fb;
                    }
                    h2 {
                    color: #1f4e78;
                    text-align: center;
                    margin-bottom: 16px;
                    }
                    table {
                    border-collapse: collapse;
                    width: 100%;
                    background-color: #ffffff;
                    }
                    th, td {
                    border: 1px solid #b8c4d0;
                    padding: 8px 10px;
                    text-align: center;
                    }
                    th {
                    background-color: #1f4e78;
                    color: #ffffff;
                    font-weight: bold;
                    }
                    tr:nth-child(even) {
                    background-color: #e9f1f8;
                    }
                </style>
            </head>
            <body>
                <h2>GMPOCB Órarend – 2026. I. félév.</h2>
                <table>
                    <tr>
                        <th>ID</th>
                        <th>Tantárgy</th>
                        <th>Típus</th>
                        <th>Nap</th>
                        <th>Kezdés</th>
                        <th>Befejezés</th>
                        <th>Helyszín</th>
                        <th>Oktató</th>
                        <th>Szak</th>
                    </tr>
                    <xsl:for-each select="MM_orarend/ora">
                        <tr>
                            <td><xsl:value-of select="@id"/></td>
                            <td><xsl:value-of select="targy"/></td>
                            <td><xsl:value-of select="@típus"/></td>
                            <td><xsl:value-of select="idopont/nap"/></td>
                            <td><xsl:value-of select="idopont/tol"/></td>
                            <td><xsl:value-of select="idopont/ig"/></td>
                            <td><xsl:value-of select="helyszin"/></td>
                            <td><xsl:value-of select="oktato"/></td>
                            <td><xsl:value-of select="szak"/></td>
                        </tr>
                    </xsl:for-each>
                </table>
            </body>
        </html>
    </xsl:template>

</xsl:stylesheet>