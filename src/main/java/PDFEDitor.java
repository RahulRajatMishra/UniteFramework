import com.itextpdf.text.DocumentException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.text.TextPosition;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.*;

/**
 * This is an example on how to get the x/y coordinates and size of each character in PDF
 */
public class PDFEDitor extends PDFTextStripper {
    static Float location=null;
    static Float locationX= null;
    static int Pagenumber= 0;

    public PDFEDitor() throws IOException {
    }

    /**
     * @throws IOException If there is an error parsing the document.
     */
    public static void main( String[] args ) throws IOException {
        PDDocument document = null;
        String fileName = "C:\\Users\\ashwanis\\OneDrive - 360 Logica Software Testing Company\\Desktop\\Kiran Kumar Nachegari_Vendor SOS_Extension 2.0_Signed.pdf";
        String output="C:\\Users\\ashwanis\\OneDrive - 360 Logica Software Testing Company\\Desktop\\Output\\Kiran Kumar Nachegari_Vendor SOS_Extension 2.0_Signed_Updated.pdf";
        String Sign="C:\\Users\\ashwanis\\OneDrive - 360 Logica Software Testing Company\\Desktop\\Sign.png";
        String wordout="C:\\Users\\ashwanis\\OneDrive - 360 Logica Software Testing Company\\Desktop\\Output\\Kiran Kumar Nachegari_Vendor SOS_Extension 2.0_Signed_Updated.docx";

        try {
            document = PDDocument.load( new File(fileName) );
            PDFTextStripper stripper = new PDFEDitor();
            stripper.setSortByPosition( false );

            stripper.setStartPage( 0 );
            stripper.setEndPage( document.getNumberOfPages() );

            Writer dummy = new OutputStreamWriter(new ByteArrayOutputStream());
            stripper.writeText(document, dummy);
            System.out.println("Y Location is "+location);
            System.out.println("X Location is "+locationX);
            System.out.println("Page Number "+Pagenumber);
            AddImageAbsolutePosition stamper=new AddImageAbsolutePosition();
            stamper.stamper(fileName,output,Sign,locationX,location,Pagenumber);
            WordEditor we=new WordEditor();
            we.converter(output,wordout);
            } catch (DocumentException e) {
            e.printStackTrace();
        } finally {
            if( document != null ) {
                document.close();
            }
        }
    }

    /**
     * Override the default functionality of PDFTextStripper.writeString()
     */

    @Override
    protected void writeString(String string, List<TextPosition> textPositions) throws IOException {

        String name="Shoba Prabhakaran";
        Map<Float,String> map=new HashMap<>();
        Map<Float, Float> map2=new HashMap<>();
        for (TextPosition text : textPositions) {
//            if(locationX==null){
//                locationX=text.getXDirAdj();
//                CordinateX=text.getX();
//
//            }
//            else if(locationX>text.getXDirAdj())
//            {
//                locationX=text.getXDirAdj();
//                CordinateX=text.getX();
//
//            }
            System.out.println(text.getY());
            map2.put(text.getX(), text.getPageHeight()-text.getY());
            try {
                map.put(text.getPageHeight() - text.getY(), map.get(text.getPageHeight() - text.getY()).contains("Pagenumber=") ? map.get(text.getPageHeight() - text.getY()) + text.getUnicode() : "Pagenumber=" + getCurrentPageNo()+"||" + map.get(text.getPageHeight() - text.getY()) + text.getUnicode());
            }
            catch (NullPointerException e)
            {
                map.put(text.getPageHeight() - text.getY(),  "Pagenumber=" + getCurrentPageNo() +"||"+ map.get(text.getPageHeight() - text.getY()) + text.getUnicode());

            }
            System.out.println("Value of Y"+map.toString());
            System.out.println("Value of X"+map2.toString());
        }

        Iterator<Float> it = map.keySet().iterator();
        Iterator<Float> it2 = map2.keySet().iterator(); //keyset is a method
        while(it.hasNext())
        {    Float i=it.next();
            if(map.get(i).contains(name))
            {
                location=i;
                String value=map.get(i);
                String number=value.substring(0,value.indexOf("||")).replace("Pagenumber=","");
                Pagenumber= Integer.parseInt(number);
                break;
            }
        }
        while(it2.hasNext())
        {    Float i=it2.next();
            if(map2.get(i).equals(location))
            {
                locationX=i;
                break;
            }
        }

//
//
//
//
//            List<Float> co = null;
//
//            float Ylocation=0;
//            for (int i=0;i<Name.length();i++)
//            {
//                SearchLocation(textPositions,Name.charAt(i),co);
//                for(int j=co.size();j>0;j--)
//                {
//                    //Matching with the
//                }
//            }


//            System.out.println(text.getUnicode()+ " [(X=" + text.getXDirAdj() + ",Y=" +
//                    text.getYDirAdj() + ") height=" + text.getHeightDir() + " width=" +
//                    text.getWidthDirAdj() + "]");

    }

//    public int SearchLocation(List<TextPosition> c, char e, List<Float> co) {
//
//        for (TextPosition text : c) {
//            if (text.getUnicode().charAt(0) == e) {
//                co.add(text.getYDirAdj());
//            }
//        }
//
//    }
}
