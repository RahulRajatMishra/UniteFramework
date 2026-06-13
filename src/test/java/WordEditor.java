// Java program to Demonstrate Adding a jpg image
// To a Word Document

// Importing Input output package for basic file handling

import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfReaderContentParser;
import com.itextpdf.text.pdf.parser.SimpleTextExtractionStrategy;
import com.itextpdf.text.pdf.parser.TextExtractionStrategy;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.usermodel.Range;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.Units;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.BreakType;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import utils.EmailUtils;
import utils.MailClient;

import javax.mail.Message;
import java.io.*;
import java.util.List;

// Main class
// To add image into a word document
public class WordEditor {

    // Main driver method
    public static void main(String[] args) throws Exception
    {
 String input="C:\\Users\\ashwanis\\OneDrive - 360 Logica Software Testing Company\\Desktop\\Output\\Word_input\\Test.docx";
      String output="C:\\Users\\ashwanis\\OneDrive - 360 Logica Software Testing Company\\Desktop\\Output\\Output\\Test.docx";
        // Step 1: Creating a blank document
//        XWPFDocument document = new XWPFDocument();
//
//        // Step 2: Creating a Paragraph using
//        // createParagraph() method
//        XWPFParagraph paragraph
//                = document.createParagraph();
//        XWPFRun run = paragraph.createRun();
//
//        // Step 3: Creating a File output stream of word
//        // document at the required location
//        FileOutputStream fout = new FileOutputStream(
//                new File(input));
        String Sign="C:\\Users\\ashwanis\\OneDrive - 360 Logica Software Testing Company\\Desktop\\Sign.png";

        // Step 4: Creating a file input stream of image by
        // specifying its path
       // addingimage( input,output,Sign);
       // document.close();
        System.out.println("Length");
        Message[] m=MailClient.getOutlookOTP();
        System.out.println("Length"+m.length);
    }

    private static void addingimage(String input, String output, String Sign){
        String c22 = "OTHER WORD";
        String Name = "Name: Ashwani";
        try {
            XWPFDocument doc = new XWPFDocument(OPCPackage.open(input));
            XWPFWordExtractor ext = new XWPFWordExtractor(doc);

            for (XWPFParagraph p : doc.getParagraphs()) {
                List<XWPFRun> runs = p.getRuns();
                if (p.getParagraphText().contains(Name) ) {
                    String CurrentText=p.getParagraphText();
                    String text = null;
                    XWPFRun r1 = null;

                    XWPFRun r=p.createRun();
                        String imgFile = Sign;
                        try (FileInputStream is = new FileInputStream(imgFile)) {
                           // r.setText("Name:");
                            r.addPicture(is, XWPFDocument.PICTURE_TYPE_PNG, imgFile,
                                    Units.toEMU(200), Units.toEMU(200)); // 200x200 pixels
                            //text = text.replace("1ST WORD", c22);
                            //r.setText(CurrentText);
                            break;
                        }

                }
//                if (runs != null) {
//                    for (XWPFRun r : runs) {
//                        String text = r.text();
//                        if (p.getParagraphText().equals(Name) ) {
//                            String imgFile = Sign;
//                            try (FileInputStream is = new FileInputStream(imgFile)) {
//                                r.addPicture(is, XWPFDocument.PICTURE_TYPE_PNG, imgFile,
//                                        Units.toEMU(200), Units.toEMU(200)); // 200x200 pixels
//                                //text = text.replace("1ST WORD", c22);
//                            } // 200x200 pixels
//                           // r.setText(text, 0);
//                            System.out.println(p.getParagraphText());
//                        }
//                    }
//                }
            }
            doc.write(new FileOutputStream(output));
        }
        catch (IOException | InvalidFormatException m){ }
    }
    private void start() throws FileNotFoundException, IOException {

        POIFSFileSystem fsfilesystem = null;
        HWPFDocument hwpfdoc = null;

        InputStream resourceAsStream =  new FileInputStream("C:\\Users\\ashwanis\\OneDrive - 360 Logica Software Testing Company\\Desktop\\Output\\Word_input\\Test.docx");
        try {
            fsfilesystem = new POIFSFileSystem(resourceAsStream );
            hwpfdoc = new HWPFDocument(fsfilesystem);
            Range range = hwpfdoc.getRange();

            range.replaceText("${rma.number}","08739");
            range.replaceText("${customer.name}", "Roger Swann");

            FileOutputStream fos = new FileOutputStream(new File("C:\\Users\\ashwanis\\OneDrive - 360 Logica Software Testing Company\\Desktop\\Output\\Output\\Test.docx"));
            hwpfdoc.write(fos);
            fos.flush();
            fos.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void converter(String inputfile,String wordoutput) throws IOException {
        XWPFDocument doc = new XWPFDocument();

// Open the pdf file
        String pdf = inputfile;
        PdfReader reader = new PdfReader(pdf);
        PdfReaderContentParser parser = new PdfReaderContentParser(reader);

// Read the PDF page by page
        for (int i = 1; i <= reader.getNumberOfPages(); i++) {
            TextExtractionStrategy strategy = parser.processContent(i, new SimpleTextExtractionStrategy());
            // Extract the text
            String text=strategy.getResultantText();
            // Create a new paragraph in the word document, adding the extracted text
            XWPFParagraph p = doc.createParagraph();
            XWPFRun run = p.createRun();
            run.setText(text);
            // Adding a page break
            run.addBreak(BreakType.PAGE);
        }
// Write the word document
        FileOutputStream out = new FileOutputStream(wordoutput);
        doc.write(out);
// Close all open files
        out.close();
        reader.close();
    }



}