package com.example.lab3qn3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ResultFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_result, container, false);
        TextView tvResult = view.findViewById(R.id.tvResult);

        Bundle b = getArguments();
        if (b != null) {
            double l = b.getDouble("length");
            double w = b.getDouble("width");
            double h = b.getDouble("height");

            double area = 2 * (l * w + w * h + h * l);   // surface area of the box
            double volume = l * w * h;

            tvResult.setText(String.format(
                    "Area (surface) = %.2f\nVolume = %.2f", area, volume));
        }
        return view;
    }
}