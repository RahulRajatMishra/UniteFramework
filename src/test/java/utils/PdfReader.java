package utils;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import fr.bmartel.speedtest.SpeedTestReport;
import fr.bmartel.speedtest.SpeedTestSocket;
import fr.bmartel.speedtest.inter.ISpeedTestListener;
import fr.bmartel.speedtest.model.SpeedTestError;
import org.testng.Assert;

public class PdfReader {

    String Filename;
    Document document;
    PdfPTable table;
    PdfPCell cell;

    Phrase ph;
    PdfWriter PdfWriter;
    Font boldFont = new Font(Font.FontFamily.TIMES_ROMAN, 14, Font.BOLD);

    public void onStartTest()
    {
        //pdf Document
        document = new Document(PageSize.A4, 20, 20, 20, 20);
        // creating table and set the column width

        table= new PdfPTable(6);
        float widths[] = { 3, 4, 3,4,3,4 };
        try {
            table.setWidths(widths);
        } catch (DocumentException e) {
            e.printStackTrace();
        }
        table.setSpacingBefore(40);

        table.setHeaderRows(1);
        // add cell of table - header cell
        cell = new PdfPCell(new Phrase("US_ID"));
        cell.setBackgroundColor(new BaseColor(0, 173, 239));
        table.addCell(cell);
        cell = new PdfPCell(new Phrase("US Des"));
        cell.setBackgroundColor(new BaseColor(0, 173, 239));
        table.addCell(cell);
        cell = new PdfPCell(new Phrase("TC ID"));
        cell.setBackgroundColor(new BaseColor(0, 173, 239));
        table.addCell(cell);
        cell = new PdfPCell(new Phrase("TC Des"));
        cell.setBackgroundColor(new BaseColor(0, 173, 239));
        table.addCell(cell);
        cell = new PdfPCell(new Phrase("TC Status"));
        cell.setBackgroundColor(new BaseColor(0, 173, 239));
        table.addCell(cell);
        cell = new PdfPCell(new Phrase("Fail Reason"));
        cell.setBackgroundColor(new BaseColor(0, 173, 239));
        table.addCell(cell);
    }

    public void onFinishTest() {
        //Pdf Document
        try {
            PdfWriter.getInstance(document, new FileOutputStream(".//PdfReport.pdf"));
        } catch (DocumentException e) {
            e.printStackTrace();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        document.open();
        Image image1 = null;
        try {
            image1 = Image.getInstance(".//360logica.jpg");
        } catch (BadElementException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        image1.setAlignment(Element.PARAGRAPH);
        image1.scaleAbsolute(60, 60);
//Add to document
        try {
            document.add(image1);
        } catch (DocumentException e) {
            e.printStackTrace();
        }

        Font boldFont1 = new Font(Font.FontFamily.TIMES_ROMAN, 14, Font.BOLD);
        try {

            Paragraph preface = new Paragraph("360 Logica Advance Report for TestCase Management",boldFont1);
            preface.setSpacingBefore(12f);
            preface.setAlignment(Element.ALIGN_CENTER);
            document.add(preface);
        } catch (DocumentException e) {
            e.printStackTrace();
        }
        try {

            Paragraph preface = new Paragraph("A leader in software testing services and quality assurance, 360logica offers high-end software testing programs and test solutions to independent software vendors (ISVs), software product companies, and SMEs. We strive to quickly understand and formulate the testing strategy with a precision that reduce time required and cost while giving the best value for money.");
            preface.setSpacingBefore(12f);
            preface.setAlignment(Element.ALIGN_LEFT);
            preface.setSpacingBefore(20f);
            document.add(preface);
        } catch (DocumentException e) {
            e.printStackTrace();
        }
        try {
            document.add(table);
        } catch (DocumentException e) {
            e.printStackTrace();
        }
        document.close();
        System.out.println("Successfull.");
    }

    public void onSuccessTest(String Description )
    {


        String[] parts = Description.split(",");
        cell = new PdfPCell();
        cell.setPaddingTop(20);
        cell.setMinimumHeight(40f);
        ph = new Phrase(parts[0]);
        cell.addElement(ph);
        table.addCell(cell);

        cell = new PdfPCell();

        ph = new Phrase(parts[1]);
        cell.addElement(ph);
        table.addCell(cell);

        cell = new PdfPCell();
        ph = new Phrase(parts[2]);
        cell.addElement(ph);
        table.addCell(cell);
        cell = new PdfPCell();
        ph = new Phrase(parts[3]);
        cell.addElement(ph);
        table.addCell(cell);

        cell = new PdfPCell();
        ph = new Phrase("Passed", boldFont);
        cell.addElement(ph);
        table.addCell(cell);

        cell = new PdfPCell();
        ph = new Phrase("");
        cell.addElement(ph);
        table.addCell(cell);

    }

    public void onFailedTest(String Description, String Message )
    {
        String[] parts = Description.split(",");
        cell = new PdfPCell();
        cell.setMinimumHeight(25f);
        ph = new Phrase(parts[0]);
        cell.addElement(ph);
        table.addCell(cell);

        cell = new PdfPCell();
        ph = new Phrase(parts[1]);
        cell.addElement(ph);
        table.addCell(cell);

        cell = new PdfPCell();
        ph = new Phrase(parts[2]);
        cell.addElement(ph);
        table.addCell(cell);
        cell = new PdfPCell();
        ph = new Phrase(parts[3]);
        cell.addElement(ph);
        table.addCell(cell);

        cell = new PdfPCell();
        cell.setBackgroundColor(new BaseColor(255, 0, 0));

        ph = new Phrase("");
        Chunk chunk = new Chunk("Failed", boldFont);
        chunk.setAnchor(".//ExtentReports//ExtentReportResults.html");
        ph.add(chunk);
        cell.addElement(ph);
        table.addCell(cell);

        cell = new PdfPCell();
        ph = new Phrase(Message);
        cell.addElement(ph);
        table.addCell(cell);
    }

    public static PdfPCell createImageCell(String path) throws DocumentException, IOException {
        Image img = Image.getInstance(path);
        PdfPCell cell = new PdfPCell(img, true);
        return cell;
    }
    public static PdfPCell createTextCell(String text) throws DocumentException, IOException {
        PdfPCell cell = new PdfPCell();
        Paragraph p = new Paragraph(text);
        p.setAlignment(Element.ALIGN_RIGHT);
        cell.addElement(p);
        cell.setVerticalAlignment(Element.ALIGN_BOTTOM);
        cell.setBorder(Rectangle.NO_BORDER);
        return cell;
    }


        public void CheckInternetConnection() {
            try {
                URL url = new URL("http://www.google.com");
                URLConnection connection = url.openConnection();
                connection.connect();
                System.out.println("Internet is connected, Proceeding with Test Execution!  ");
            } catch (MalformedURLException e) {
                System.out.println("Internet is not connected");

                Assert.assertEquals("Internet is not Connected! ", "Internet Connection should Connect to Proceed with Test Execution");
            } catch (IOException e) {
                System.out.println("Internet is not connected");
                Assert.assertEquals("Internet is not Connected! ", "Internet Connection should Connect to Proceed with Test Execution");

            }
        }



}
