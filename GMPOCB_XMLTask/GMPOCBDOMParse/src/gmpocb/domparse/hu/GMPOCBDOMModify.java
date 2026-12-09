package gmpocb.domparse.hu;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.io.StringWriter;

public class GMPOCBDOMModify {

    private static final String XML_PATH = "GMPOCBXML.xml";

    public static void main(String[] args) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File(XML_PATH));
            doc.getDocumentElement().normalize();

            // 1. módosítás: Az első terem (TR01) kapacitásának növelése 20-ról 25-re
            NodeList termek = doc.getElementsByTagName("Terem");
            if (termek.getLength() > 0) {
                Element elsoTerem = (Element) termek.item(0);
                setChildText(elsoTerem, "Kapacitas", "25");
            }

            // 2. módosítás: Az első óra (O01) megnevezésének frissítése
            NodeList orak = doc.getElementsByTagName("Ora");
            if (orak.getLength() > 0) {
                Element elsoOra = (Element) orak.item(0);
                setChildText(elsoOra, "Megnevezes", "Reggeli funkcionális köredzés");
            }

            // 3. módosítás: Új telefonszám hozzáadása az első taghoz (T01) a SzuletesiEv elé
            NodeList tagok = doc.getElementsByTagName("Tag");
            if (tagok.getLength() > 0) {
                Element elsoTag = (Element) tagok.item(0);
                Element ujTelefon = doc.createElement("Telefon");
                ujTelefon.setTextContent("+3612345678");

                Node szuletesiEvNode = elsoTag.getElementsByTagName("SzuletesiEv").item(0);
                if (szuletesiEvNode != null) {
                    elsoTag.insertBefore(ujTelefon, szuletesiEvNode);
                } else {
                    elsoTag.appendChild(ujTelefon);
                }
            }

            // 4. módosítás: Új jelentkezés példány felvétele a gyökérelembe
            Element root = doc.getDocumentElement();
            Element ujJelentkezes = doc.createElement("Jelentkezes");
            ujJelentkezes.setAttribute("Tkod", "T01");
            ujJelentkezes.setAttribute("Okod", "O02");

            Element datumEl = doc.createElement("JelentkezDatum");
            datumEl.setTextContent("2026-12-01");
            ujJelentkezes.appendChild(datumEl);

            root.appendChild(ujJelentkezes);

            // Módosított dokumentum kiírása a konzolra
            System.out.println("=== MÓDOSÍTOTT XML DOKUMENTUM ===");
            System.out.println(documentToString(doc));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void setChildText(Element parent, String tagName, String newValue) {
        NodeList list = parent.getElementsByTagName(tagName);
        if (list.getLength() > 0) {
            list.item(0).setTextContent(newValue);
        }
    }

    private static String documentToString(Document doc) throws Exception {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

        StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(doc), new StreamResult(writer));
        return writer.toString();
    }
}