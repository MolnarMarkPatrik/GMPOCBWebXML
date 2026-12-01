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
            NodeList tagok = doc.getElementsByTagName("tag");
            for (int i = 0; i < tagok.getLength(); i++) {
                Element tag = (Element) tagok.item(i);
                String varos = getText(tag, "varos");
                if ("Miskolc".equalsIgnoreCase(varos)) {
                    System.out.println("- Tag [" + tag.getAttribute("tkod") + "] | Város: " + varos
                            + " | Születési év: " + getText(tag, "szuletesiEv"));
                }
            }

            // 2. lekérdezés: 15-nél nagyobb kapacitású termek
            System.out.println("\n=== 2. LEKÉRDEZÉS: 15-nél nagyobb kapacitású termek ===");
            NodeList termek = doc.getElementsByTagName("terem");
            for (int i = 0; i < termek.getLength(); i++) {
                Element terem = (Element) termek.item(i);
                int kap = Integer.parseInt(getText(terem, "kapacitas"));
                if (kap > 15) {
                    System.out.println("- Terem [" + terem.getAttribute("teremKod") + "] | Szám: "
                            + getText(terem, "teremSzam") + " | Kapacitás: " + kap);
                }
            }

            // 3. lekérdezés: Órák listázása az edző nevével összekapcsolva (ekod alapján)
            System.out.println("\n=== 3. LEKÉRDEZÉS: Órák és a hozzájuk tartozó edzők ===");
            NodeList orak = doc.getElementsByTagName("ora");
            NodeList edzok = doc.getElementsByTagName("edzo");
            for (int i = 0; i < orak.getLength(); i++) {
                Element ora = (Element) orak.item(i);
                String ekod = ora.getAttribute("ekod");
                String edzoNev = findEdzoNevByEkod(edzok, ekod);
                System.out.println("- Óra [" + ora.getAttribute("okod") + "]: "
                        + getText(ora, "megnevezes") + " | Edző: " + edzoNev
                        + " (" + ekod + ") | Terem: " + ora.getAttribute("teremKod"));
            }

            // 4. lekérdezés: Aktív tagsági kártyák száma és listája
            System.out.println("\n=== 4. LEKÉRDEZÉS: Aktív tagsági kártyák ===");
            NodeList kartyak = doc.getElementsByTagName("tagsagiKartya");
            int aktivDb = 0;
            for (int i = 0; i < kartyak.getLength(); i++) {
                Element kartya = (Element) kartyak.item(i);
                String allapot = getText(kartya, "allapot");
                if ("Aktiv".equalsIgnoreCase(allapot)) {
                    aktivDb++;
                    System.out.println("- Kártya [" + kartya.getAttribute("kartyaKod")
                            + "] | Tag: " + kartya.getAttribute("tkod")
                            + " | Típus: " + getText(kartya, "tipus"));
                }
            }
            System.out.println("Összes aktív kártya száma: " + aktivDb);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String findEdzoNevByEkod(NodeList edzok, String ekod) {
        for (int i = 0; i < edzok.getLength(); i++) {
            Element edzo = (Element) edzok.item(i);
            if (ekod.equals(edzo.getAttribute("ekod"))) {
                return getText(edzo, "nev");
            }
        }
        return "Ismeretlen edző";
    }

    private static String getText(Element parent, String tagName) {
        NodeList list = parent.getElementsByTagName(tagName);
        return (list.getLength() > 0) ? list.item(0).getTextContent().trim() : "";
    }
}
