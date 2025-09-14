package kwinfo.com.br.recordfinds.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class HomeViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public HomeViewModel() {
        mText = new MutableLiveData<>();

        String presentation = "Bem vindo ao catálogo digital de música!";
        presentation += "\n\nAqui você pode catalogar sua coleção de discos e gerar etiquetas para facilitar sua organização";
        presentation += "\n\nClique no ícone \"Novo Disco\" abaixo para começar";

        mText.setValue(presentation);
    }

    public LiveData<String> getText() {
        return mText;
    }
}