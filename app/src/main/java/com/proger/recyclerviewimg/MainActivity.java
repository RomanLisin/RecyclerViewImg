package com.proger.recyclerviewimg;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
private RecyclerView recyclerView;


private int[] images = {R.drawable.badger, R.drawable.cat, R.drawable.dog, R.drawable.fox,
R.drawable.chameleon, R.drawable.gopher, R.drawable.monkey, R.drawable.panda,
R.drawable.raccoon, R.drawable.rooster, R.drawable.sloth, R.drawable.squirrel, R.drawable.zebra};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.recyclerView);
        //RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);

        //recyclerView.setLayoutManager(layoutManager);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal("Барсук","Млекопитающее", 3, images[0]));
        animals.add(new Animal("Кот","Млекопитающее", 8,images[1]));
        animals.add(new Animal("Собака","Млекопитающее", 5, images[2]));
        animals.add(new Animal("Лиса","Млекопитающее", 2, images[3]));
        animals.add(new Animal("Хамелеон","Пресмыкающиеся", 1, images[4]));
        animals.add(new Animal("Суслик","Млекопитающее", 3, images[5]));
        animals.add(new Animal("Обезьяна","Млекопитающее", 10, images[6]));;
        animals.add(new Animal("Панда","Млекопитающее", 6, images[7]));
        animals.add(new Animal("Енот","Млекопитающее", 3, images[8]));;
        animals.add(new Animal("Петух","Птица", 1, images[9]));
        animals.add(new Animal("Ленивец","Млекопитающее", 2, images[10]));
        animals.add(new Animal("Белка","Млекопитающее", 2, images[11]));
        animals.add(new Animal("Зебра","Млекопитающее", 3, images[12]));;

        AdapterForRecycler adapter = new AdapterForRecycler(animals);
        recyclerView.setAdapter(adapter);
    }
}