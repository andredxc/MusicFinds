package kwinfo.com.br.recordfinds.ui.new_album;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigation;

import java.text.ParseException;

import kwinfo.com.br.recordfinds.R;
import kwinfo.com.br.recordfinds.databinding.FragmentNewAlbumBinding;
import kwinfo.com.br.recordfinds.model.Record;

public class NewAlbumFragment extends Fragment {

    private final static String TAG = "DashboardFragment";
    private FragmentNewAlbumBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentNewAlbumBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final Button saveButton = binding.saveButton;
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onSavePressed();
            }
        });
        return root;
    }

    private void onSavePressed() {

        try {
            final String artist = binding.newRecordEtArtist.getText().toString();
            final String album = binding.newRecordEtAlbum.getText().toString();
            final String launchDateStr = binding.newRecordEtLaunchDate.getText().toString();
            final String observations = binding.newRecordEtObservations.getText().toString();

            Record rec = new Record(album, artist, observations, launchDateStr);
            rec.toJsonFile(requireContext().getFilesDir());
            Log.d(TAG, "Criou novo album: " + rec);

            // Volta para a tela de boas vindas
            NavController navController = Navigation.findNavController(requireActivity(),
                    R.id.nav_host_fragment_activity_main);

            Bundle bundle = new Bundle();
            bundle.putSerializable("record", rec);

            NavOptions navOptions = new NavOptions.Builder()
                            .setPopUpTo(R.id.navigation_new_album, true)
                            .build();

            navController.navigate(R.id.action_new_album_to_search, bundle, navOptions);

        } catch (NullPointerException e1) {
            Log.e(TAG, "Erro obtendo dados do disco: " + e1);
        } catch (ParseException e2) {
            Log.e(TAG, "Data inválida: " + e2);
            Toast.makeText(requireContext(), "Data inválida!", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}