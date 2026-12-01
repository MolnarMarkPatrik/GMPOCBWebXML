package gmpocb.domparse.hu;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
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
            NodeList termek = doc.getElementsByTagName("terem");
            if (termek.getLength() > 0) {
                Element elsoTerem = (Element) termek.item(0);
                setChildText(elsoTerem, "kapacitas", "25");
            }

            // 2. módosítás: Az első óra (O01) megnevezésének frissítése
            NodeList orak = doc.getElementsByTagName("ora");
            if (orak.getLength() > 0) {
                Element elsoOra = (Element) orak.item(0);
                setChildText(elsoOra, "megnevezes", "Reggeli funkcionális köredzés");
            }

            // 3. módosítás: Új telefonszám hozzáadása az első taghoz (T01)
            NodeList tagok = doc.getElementsByTagName("tag");
            if (tagok.getLength() > 0) {
                Element elsoTag = (Element) tagok.item(0);
                NodeList telefonokList = elsoTag.getElementsByTagName("telefonok");
                if (telefonokList.getLength() > 0) {
                    Element telefonokEl = (Element) telefonokList.item(0);
                    Element ujTelefon = doc.createElement("telefon");
                    ujTelefon.setTextContent("+3612345678");
                    telefonokEl.appendChild(ujTelefon);
                }
            }

            // 4. módosítás: Új jelentkezés példány felvétele a jelentkezesek gyűjtőbe
            NodeList jelentkezesekList = doc.getElementsByTagName("jelentkezesek");
            if (jelentkezesekList.getLength() > 0) {
                Element jelentkezesekEl = (Element) jelentkezesekList.item(0);
                Element ujJelentkezes = doc.createElement("jelentkezes");
                ujJelentkezes.setAttribute("tkod", "T01");
                ujJelentkezes.setAttribute("okod", "O02");

                Element datumEl = doc.createElement("jelentkezDatum");
                datumEl.setTextContent("2026-12-01");
                ujJelentkezes.appendChild(datumEl);

                jelentkezesekEl.appendChild(ujJelentkezes);
            }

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