package kwinfo.com.br.recordfinds.util;

import android.util.Log;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Util {

    private final static String TAG = "Util";

    public static Date getDateFromStr(String dateStr) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        return sdf.parse(dateStr);
    }

    public static String getStrFromDate(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        return sdf.format(date);
    }

    public static String readTextFile(String filePath) {
        String content;
        StringBuilder builder = new StringBuilder();
        File f = new File(filePath);
        if (!f.exists()) {
            Log.i(TAG, "Arquivo não existe " + filePath);
            return "";
        }

        try {
            String line;
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            while ((line = br.readLine()) != null) {
                builder.append(line).append("\n");
            }
            content = builder.toString();
        } catch (Exception e) {
            Log.e(TAG, "Exceção ao ler arquivo " + filePath + " : " + e);
            content = "";
        }
        return content;
    }
}
