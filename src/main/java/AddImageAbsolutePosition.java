import java.awt.*;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Image;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.itextpdf.text.pdf.PdfWriter;


public class AddImageAbsolutePosition {
    public  void stamper(String input_file,String outputfile,String sign,float x,float y,int pagenumber) throws DocumentException, MalformedURLException, IOException {
        PdfReader reader = new PdfReader(input_file);
        PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(outputfile));
        PdfContentByte over = stamper.getOverContent(pagenumber);
        Image img = Image.getInstance(sign);
        img.scaleAbsolute(img.getWidth(),img.getWidth());
        img.setAbsolutePosition(x,y);
        over.addImage(img,false);
        stamper.close();

    }
}