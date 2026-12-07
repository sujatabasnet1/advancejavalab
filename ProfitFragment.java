package com.example.lab3qn3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfitFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profit, container, false);

        EditText etCP = view.findViewById(R.id.etCP);
        EditText etSP = view.findViewById(R.id.etSP);
        Button btnCalc = view.findViewById(R.id.btnCalc);
        TextView tvResult = view.findViewById(R.id.tvResult);

        btnCalc.setOnClickListener(v -> {
            String cpText = etCP.getText().toString().trim();
            String spText = etSP.getText().toString().trim();

            if (cpText.isEmpty() || spText.isEmpty()) {
                tvResult.setText("Please enter both CP and SP.");
                return;
            }

            double cp = Double.parseDouble(cpText);
            double sp = Double.parseDouble(spText);

            if (cp == 0) {
                tvResult.setText("Cost price cannot be zero.");
                return;
            }

            if (sp > cp) {
                tvResult.setText(String.format("Profit = %.2f%%", ((sp - cp) / cp) * 100));
            } else if (sp < cp) {
                tvResult.setText(String.format("Loss = %.2f%%", ((cp - sp) / cp) * 100));
            } else {
                tvResult.setText("No profit, no loss.");
            }
        });

        return view;
    }
}