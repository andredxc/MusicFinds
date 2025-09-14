package kwinfo.com.br.recordfinds.ui.search;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import java.io.File;

import kwinfo.com.br.recordfinds.databinding.FragmentSearchBinding;
import kwinfo.com.br.recordfinds.model.Record;
import kwinfo.com.br.recordfinds.util.PdfBuilder;

public class SearchFragment extends Fragment {

    private final static String TAG = "NotificationsFragment";
    private FragmentSearchBinding binding;
    private Record record;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentSearchBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        binding.searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onSearchPressed();
            }
        });

        binding.searchButtonCreatePdf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onCreateTickedPressed();
            }
        });

        boolean hasRecord = false;
        if (getArguments() != null) {
            Record rec = (Record) getArguments().getSerializable("record");

            if (rec != null) {
                hasRecord = true;
                drawRecord(rec);
                getArguments().clear();
                binding.searchLayoutForm.setVisibility(View.GONE);
                binding.searchLayoutResult.setVisibility(View.VISIBLE);
            }
        }

        if (!hasRecord) {
            Log.d(TAG, "Exibindo campos de consulta");
            binding.searchLayoutResult.setVisibility(View.GONE);
            binding.searchLayoutForm.setVisibility(View.VISIBLE);
            clearRecordFields();
        }

        return root;
    }

    private void drawRecord(Record rec) {
        this.record = rec;
        if (rec != null) {
            setRecordFields(rec.artist(), rec.name(), rec.observations(), rec.launchDate());
        } else {
            Log.e(TAG, "Record é nulo!");
        }
    }

    private void clearRecordFields() {
        setRecordFields("", "", "", "");
    }

    private void setRecordFields(String artist, String album, String obs, String launch) {
        binding.searchTvArtist.setText(artist);
        binding.searchTvAlbum.setText(album);
        binding.searchTvObservations.setText(obs);
        binding.searchTvLaunchDate.setText(launch);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private void onSearchPressed() {
        String album = binding.searchFormEtAlbum.getText().toString().toLowerCase();
        String artist = binding.searchFormEtArtist.getText().toString().toLowerCase();

        Log.d(TAG, "Vai pesquisar por album, nome=" + album + ", artista=" + artist);
        String filename = Record.getFileName(album, artist);
        File f = new File(requireContext().getFilesDir(), filename);
        Log.d(TAG, "Procurando arquivo com nome=" + f.getAbsolutePath());

        if (f.exists()) {
            Record rec = Record.fromFile(f.getAbsolutePath());
            drawRecord(rec);
            binding.searchLayoutResult.setVisibility(View.VISIBLE);
        } else {
            Toast.makeText(requireContext(), "Album não encontrado", Toast.LENGTH_SHORT).show();
            binding.searchLayoutResult.setVisibility(View.GONE);
        }
    }

    private void onCreateTickedPressed() {
        PdfBuilder.createPdf(this.record);
        Toast.makeText(requireContext(), "PDF gerado", Toast.LENGTH_SHORT).show();
    }
}