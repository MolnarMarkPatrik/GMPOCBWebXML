package gmpocb.domparse.hu;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

public class GMPOCBDOMRead {

    private static final String XML_PATH = "GMPOCBXML.xml";
    private static final String OUTPUT_TXT_PATH = "GMPOCBReadOutput.txt";

    public static void main(String[] args) {
        try {
            // DOM parser létrehozása és XML fájl beolvasása
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File(XML_PATH));
            doc.getDocumentElement().normalize();

            StringBuilder sb = new StringBuilder();
            sb.append("=== FITNESZ NYILVÁNTARTÁS (DOM BLOCK READ) ===\n\n");

            // 1. Edzők blokk
            sb.append("--- EDZŐK ---\n");
            NodeList edzoList = doc.getElementsByTagName("Edzo");
            for (int i = 0; i < edzoList.getLength(); i++) {
                Element e = (Element) edzoList.item(i);
                sb.append("Edző [Ekod=").append(e.getAttribute("Ekod"))
                  .append(", Okod=").append(e.getAttribute("Okod")).append("]\n");
                sb.append("  Név: ").append(getTagText(e, "Nev")).append("\n");
                sb.append("  Szakirány: ").append(getTagText(e, "Szakirany")).append("\n");
                sb.append("  Email: ").append(getTagText(e, "Email")).append("\n\n");
            }

            // 2. Termek blokk
            sb.append("--- TERMEK ---\n");
            NodeList teremList = doc.getElementsByTagName("Terem");
            for (int i = 0; i < teremList.getLength(); i++) {
                Element t = (Element) teremList.item(i);
                sb.append("Terem [TeremKod=").append(t.getAttribute("TeremKod"))
                  .append(", Okod=").append(t.getAttribute("Okod")).append("]\n");
                sb.append("  Terem szám: ").append(getTagText(t, "TeremSzam")).append("\n");
                sb.append("  Kapacitás: ").append(getTagText(t, "Kapacitas")).append("\n");
                sb.append("  Emelet: ").append(getTagText(t, "Emelet")).append("\n\n");
            }

            // 3. Órák blokk
            sb.append("--- ÓRÁK ---\n");
            NodeList oraList = doc.getElementsByTagName("Ora");
            for (int i = 0; i < oraList.getLength(); i++) {
                Element o = (Element) oraList.item(i);
                sb.append("Óra [Okod=").append(o.getAttribute("Okod")).append("]\n");
                sb.append("  Megnevezés: ").append(getTagText(o, "Megnevezes")).append("\n");
                sb.append("  Időpont: ").append(getTagText(o, "Idopont")).append("\n");
                sb.append("  Max létszám: ").append(getTagText(o, "MaxLetszam")).append("\n\n");
            }

            // 4. Tagok blokk (összetett cím + többértékű telefonok)
            sb.append("--- TAGOK ---\n");
            NodeList tagList = doc.getElementsByTagName("Tag");
            for (int i = 0; i < tagList.getLength(); i++) {
                Element tag = (Element) tagList.item(i);
                sb.append("Tag [Tkod=").append(tag.getAttribute("Tkod")).append("]\n");

                Element cimEl = (Element) tag.getElementsByTagName("Cim").item(0);
                if (cimEl != null) {
                    sb.append("  Cím: ")
                      .append(getTagText(cimEl, "Varos")).append(", ")
                      .append(getTagText(cimEl, "Utca")).append(" ")
                      .append(getTagText(cimEl, "Hazszam")).append("\n");
                }

                NodeList telList = tag.getElementsByTagName("Telefon");
                sb.append("  Telefonok: ");
                for (int j = 0; j < telList.getLength(); j++) {
                    if (j > 0) sb.append(", ");
                    sb.append(telList.item(j).getTextContent().trim());
                }
                sb.append("\n");
                sb.append("  Születési év: ").append(getTagText(tag, "SzuletesiEv")).append("\n\n");
            }

            // 5. Tagsági kártyák blokk
            sb.append("--- TAGSÁGI KÁRTYÁK ---\n");
            NodeList kartyaList = doc.getElementsByTagName("TagsagiKartya");
            for (int i = 0; i < kartyaList.getLength(); i++) {
                Element k = (Element) kartyaList.item(i);
                sb.append("Tagsági kártya [KartyaKod=").append(k.getAttribute("KartyaKod"))
                  .append(", Tkod=").append(k.getAttribute("Tkod")).append("]\n");
                sb.append("  Típus: ").append(getTagText(k, "Tipus")).append("\n");
                sb.append("  Állapot: ").append(getTagText(k, "Allapot")).append("\n");
                sb.append("  Kiadva: ").append(getTagText(k, "KiadvaDatum")).append("\n\n");
            }

            // 6. Jelentkezések blokk
            sb.append("--- JELENTKEZÉSEK ---\n");
            NodeList jelList = doc.getElementsByTagName("Jelentkezes");
            for (int i = 0; i < jelList.getLength(); i++) {
                Element jel = (Element) jelList.item(i);
                sb.append("Jelentkezés [Tkod=").append(jel.getAttribute("Tkod"))
                  .append(", Okod=").append(jel.getAttribute("Okod")).append("]\n");
                sb.append("  Jelentkezés dátuma: ").append(getTagText(jel, "JelentkezDatum")).append("\n\n");
            }

            String outputText = sb.toString();

            // Kiírás a konzolra
            System.out.print(outputText);

            // Mentés fájlba
            try (PrintWriter writer = new PrintWriter(new FileWriter(OUTPUT_TXT_PATH, false))) {
                writer.print(outputText);
            }
            System.out.println("A blokk formátumú tartalom elmentve ide: " + OUTPUT_TXT_PATH);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Segédfüggvény egy adott gyerekelem szövegtartalmának kiolvasásához
    private static String getTagText(Element parent, String tagName) {
        NodeList list = parent.getElementsByTagName(tagName);
        if (list.getLength() > 0 && list.item(0).getNodeType() == Node.ELEMENT_NODE) {
            return list.item(0).getTextContent().trim();
        }
        return "";
    }
}