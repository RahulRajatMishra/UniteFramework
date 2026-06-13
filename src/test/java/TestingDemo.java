import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.Node;
import utils.EmailUtils;
import utils.xmlreader;

import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import utils.MailClient;

public class TestingDemo {

    public static void main(String[] args) throws Exception {
        MailClient.getOutlookOTP();
//        try {
//            xmlreader xml = new xmlreader("src/test/resources/locators/HomePage.xml");
//            Node locator = xml.getlocator1("//locators//C4C//Username");
//            System.out.println(xml.fileloaction);
////        org.dom4j.Element locator2=(org.dom4j.Element)locator;
////        locator2.addAttribute("image","Testing");
//            //  xml.updateAttribute(locator);
//            locator.setText("New Value");
//            ((Element) locator).addAttribute("image", "Testing");
//            FileWriter out = new FileWriter(xml.fileloaction);
//            xml.doc.write(out);
//            out.close();
//        }
//        catch (Exception e)
//        {
//            System.out.println(e.getMessage());
//        }

    }

}
