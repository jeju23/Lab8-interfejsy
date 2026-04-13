package com.example.zwierzeta;

import android.content.Context;
import android.widget.Toast;

public class Krowka implements Animal {

    @Override
    public String getName() {
        return "Krowa";
    }

    @Override
    public void makeSound(Context context) {
        Toast.makeText(context, "Muu muu!", Toast.LENGTH_SHORT).show();
    }
}