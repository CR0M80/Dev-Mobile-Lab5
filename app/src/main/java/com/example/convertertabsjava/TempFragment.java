package com.example.convertertabsjava;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class TempFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_temp, container, false);

        Spinner  spinner  = view.findViewById(R.id.spinnerTemp);
        EditText input    = view.findViewById(R.id.etTempInput);
        Button   bouton   = view.findViewById(R.id.btnTempConvert);
        TextView resultat = view.findViewById(R.id.tvTempResult);

        bouton.setOnClickListener(v -> {
            String saisie = input.getText().toString().trim();
            if (TextUtils.isEmpty(saisie)) {
                Toast.makeText(getContext(), "Entrez une valeur", Toast.LENGTH_SHORT).show();
                return;
            }
            double val = Double.parseDouble(saisie);
            double res;
            String unite;

            if (spinner.getSelectedItemPosition() == 0) {
                res   = (val * 1.8) + 32;
                unite = " °F";
            } else {
                res   = (val - 32) / 1.8;
                unite = " °C";
            }
            resultat.setText("Resultat : " + String.format("%.2f", res) + unite);
        });

        return view;
    }
}