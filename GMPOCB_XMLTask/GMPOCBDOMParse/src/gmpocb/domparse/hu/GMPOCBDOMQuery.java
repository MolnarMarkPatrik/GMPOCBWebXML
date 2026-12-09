package gmpocb.domparse.hu;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class GMPOCBDOMQuery {

    private static final String XML_PATH = "GMPOCBXML.xml";

    public static void main(String[] args) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File(XML_PATH));
            doc.getDocumentElement().normalize();

            // 1. lekérdezés: Miskolci lakhelyű tagok listázása
            System.out.println("=== 1. LEKÉRDEZÉS: Miskolci tagok ===");
            NodeList tagok = doc.getElementsByTagName("Tag");
            for (int i = 0; i < tagok.getLength(); i++) {
                Element tag = (Element) tagok.item(i);
                String varos = getText(tag, "Varos");
                if ("Miskolc".equalsIgnoreCase(varos)) {
                    System.out.println("- Tag [" + tag.getAttribute("Tkod") + "] | Város: " + varos
                            + " | Születési év: " + getText(tag, "SzuletesiEv"));
                }
            }

            // 2. lekérdezés: 15-nél nagyobb kapacitású termek
            System.out.println("\n=== 2. LEKÉRDEZÉS: 15-nél nagyobb kapacitású termek ===");
            NodeList termek = doc.getElementsByTagName("Terem");
            for (int i = 0; i < termek.getLength(); i++) {
                Element terem = (Element) termek.item(i);
                int kap = Integer.parseInt(getText(terem, "Kapacitas"));
                if (kap > 15) {
                    System.out.println("- Terem [" + terem.getAttribute("TeremKod") + "] | Szám: "
                            + getText(terem, "TeremSzam") + " | Kapacitás: " + kap);
                }
            }

            // 3. lekérdezés: Órák listázása az edző és terem adataival összekapcsolva (Okod alapján)
            System.out.println("\n=== 3. LEKÉRDEZÉS: Órák és a hozzájuk tartozó edzők és termek ===");
            NodeList orak = doc.getElementsByTagName("Ora");
            NodeList edzok = doc.getElementsByTagName("Edzo");
            for (int i = 0; i < orak.getLength(); i++) {
                Element ora = (Element) orak.item(i);
                String okod = ora.getAttribute("Okod");
                String edzoInfo = findEdzoByOkod(edzok, okod);
                String teremKod = findTeremKodByOkod(termek, okod);
                System.out.println("- Óra [" + okod + "]: "
                        + getText(ora, "Megnevezes") + " | Edző: " + edzoInfo
                        + " | Terem: " + teremKod);
            }

            // 4. lekérdezés: Aktív tagsági kártyák száma és listája
            System.out.println("\n=== 4. LEKÉRDEZÉS: Aktív tagsági kártyák ===");
            NodeList kartyak = doc.getElementsByTagName("TagsagiKartya");
            int aktivDb = 0;
            for (int i = 0; i < kartyak.getLength(); i++) {
                Element kartya = (Element) kartyak.item(i);
                String allapot = getText(kartya, "Allapot");
                if ("Aktiv".equalsIgnoreCase(allapot)) {
                    aktivDb++;
                    System.out.println("- Kártya [" + kartya.getAttribute("KartyaKod")
                            + "] | Tag: " + kartya.getAttribute("Tkod")
                            + " | Típus: " + getText(kartya, "Tipus"));
                }
            }
            System.out.println("Összes aktív kártya száma: " + aktivDb);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String findEdzoByOkod(NodeList edzok, String okod) {
        for (int i = 0; i < edzok.getLength(); i++) {
            Element edzo = (Element) edzok.item(i);
            if (okod.equals(edzo.getAttribute("Okod"))) {
                return getText(edzo, "Nev") + " (" + edzo.getAttribute("Ekod") + ")";
            }
        }
        return "Ismeretlen edző";
    }

    private static String findTeremKodByOkod(NodeList termek, String okod) {
        for (int i = 0; i < termek.getLength(); i++) {
            Element terem = (Element) termek.item(i);
            if (okod.equals(terem.getAttribute("Okod"))) {
                return terem.getAttribute("TeremKod");
            }
        }
        return "Ismeretlen terem";
    }

    private static String getText(Element parent, String tagName) {
        NodeList list = parent.getElementsByTagName(tagName);
        return (list.getLength() > 0) ? list.item(0).getTextContent().trim() : "";
    }
}