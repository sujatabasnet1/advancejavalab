package com.example.lab3qn3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class InputFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_input, container, false);

        EditText etLength = view.findViewById(R.id.etLength);
        EditText etWidth = view.findViewById(R.id.etWidth);
        EditText etHeight = view.findViewById(R.id.etHeight);
        Button btnCompute = view.findViewById(R.id.btnCompute);

        btnCompute.setOnClickListener(v -> {
            String l = etLength.getText().toString().trim();
            String w = etWidth.getText().toString().trim();
            String h = etHeight.getText().toString().trim();

            if (l.isEmpty() || w.isEmpty() || h.isEmpty()) {
                Toast.makeText(getContext(), "Enter length, width and height",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Bundle b = new Bundle();
            b.putDouble("length", Double.parseDouble(l));
            b.putDouble("width", Double.parseDouble(w));
            b.putDouble("height", Double.parseDouble(h));

            ResultFragment result = new ResultFragment();
            result.setArguments(b);

            FragmentTransaction ft = getParentFragmentManager().beginTransaction();
            ft.replace(R.id.containerResult, result);
            ft.commit();
        });

        return view;
    }
}