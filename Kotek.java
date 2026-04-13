package com.example.zwierzeta;

import android.content.Context;
import android.widget.Toast;

public class Kotek implements Animal {

    @Override
    public String getName() {
        return "Kot";
    }

    @Override
    public void makeSound(Context context) {
        Toast.makeText(context, "Miau miau 67!", Toast.LENGTH_SHORT).show();
    }
}