package kwinfo.com.br.recordfinds.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.os.Environment;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.journeyapps.barcodescanner.BarcodeEncoder;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import kwinfo.com.br.recordfinds.model.Record;

public class PdfBuilder {

    public static void createPdf(Record record) {
        // 1. Create a PdfDocument
        PdfDocument pdfDocument = new PdfDocument();

        // Page info: width=595, height=842 is ~ A4 size in points (72dpi)
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(595, 842, 1).create();
        PdfDocument.Page page = pdfDocument.startPage(pageInfo);

        Canvas canvas = page.getCanvas();
        Paint paint = new Paint();
        paint.setTextSize(16);

        // 2. Draw some text
        canvas.drawText("Registro de album", 280, 100, paint);
        canvas.drawText("Artista: " + record.artist(), 280, 140, paint);
        canvas.drawText("Disco: " + record.name(), 280, 180, paint);
        canvas.drawText("Data de lançamento: " + record.launchDate(), 280, 220, paint);
        canvas.drawText("Observações: " + record.observations(), 80, 350, paint);

        // 3. Generate QR code
        try {
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            final String text = String.format("RegistroDeAlbum_%s_%s", record.artist(), record.name());
            Bitmap qrBitmap = barcodeEncoder.encodeBitmap(text, BarcodeFormat.QR_CODE, 200, 200);
            canvas.drawBitmap(qrBitmap, 40, 100, null);
        } catch (WriterException e) {
            e.printStackTrace();
        }

        // Finish page
        pdfDocument.finishPage(page);

        // 4. Save the PDF
        File pdfFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "sample.pdf");
        try {
            pdfDocument.writeTo(new FileOutputStream(pdfFile));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Close document
        pdfDocument.close();
    }
}
