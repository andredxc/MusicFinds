package kwinfo.com.br.recordfinds.model;

import android.os.Parcelable;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.io.Writer;
import java.text.ParseException;
import java.util.Date;

import kwinfo.com.br.recordfinds.util.Util;

public class Record implements Serializable {

    private final static String TAG = "Record";
    String id;
    String name;
    String artist;
    String observations;
    Date launchDate;

    public Record(String name, String artist, String observations, String launchDateStr) throws ParseException {

        this.name = name;
        this.artist = artist;
        this.observations = observations;
        this.launchDate = Util.getDateFromStr(launchDateStr);
        this.id = createId(name, artist);
    }

    public String name() {
        return name;
    }

    public String artist() {
        return artist;
    }

    public String observations() {
        return observations;
    }

    public String launchDate() {
        return Util.getStrFromDate(this.launchDate);
    }

    private static String createId(String album, String artist) {
        return String.format("record_%s_%s", album.toLowerCase(), artist.toLowerCase());
    }

    public static String getFileName(String album, String artist) {
        return createId(album, artist) + ".json";

    }

    public boolean toJsonFile(File dir) {

        final String filename = getFileName(this.name, this.artist);
        File path = new File(dir, filename);

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String jsonContent = gson.toJson(this);
        Log.d(TAG, "toJsonFile(), jsonContent: " + jsonContent);

        try {
            Writer writer = new FileWriter(path);
            gson.toJson(this, writer);
            writer.flush();
            writer.close();
            Log.i(TAG, "Configuração salva no arquivo: " + path);
            return true;
        } catch (IOException e) {
            Log.e(TAG, "Erro escrevendo configuração no arquivo: " + e);
            return false;
        }
    }

    public static Record fromFile(String path) {

        File f = new File(path);
        if (!f.exists() || !f.isFile()) {
            Log.i(TAG, "Arquivo de configuração inexistente");
            return null;
        }

        String jsonContent = Util.readTextFile(path);

        if (jsonContent.isEmpty()) {
            Log.i(TAG, "Arquivo vazio!");
            return null;
        }

        try {
            Gson gson = new Gson();
            return gson.fromJson(jsonContent, Record.class);
        } catch (Exception e) {
            Log.e(TAG, "Erro lendo album do arquivoJSON: " + e);
            return null;
        }
    }
}
