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

public class DistanceFragment extends Fragment {

    private static final double KM_TO_MILES = 0.621371;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_distance, container, false);

        Spinner  spinner  = view.findViewById(R.id.spinnerDist);
        EditText input    = view.findViewById(R.id.etDistInput);
        Button   bouton   = view.findViewById(R.id.btnDistConvert);
        TextView resultat = view.findViewById(R.id.tvDistResult);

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
                res   = val * KM_TO_MILES;
                unite = " mi";
            } else {
                res   = val / KM_TO_MILES;
                unite = " km";
            }
            resultat.setText("Resultat : " + String.format("%.2f", res) + unite);
        });

        return view;
    }
}