package com.example.zwierzeta;

import android.content.Context;
import android.widget.Toast;

public class Pies implements Animal {

    @Override
    public String getName() {
        return "Pies";
    }

    @Override
    public void makeSound(Context context) {
        Toast.makeText(context, "Hau hau!", Toast.LENGTH_SHORT).show();
    }
}