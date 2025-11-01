package com.example.recyclerview;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class HeroActivity extends AppCompatActivity {

    private ArrayList<Hero> mHeros;
    private RecyclerView mRecyclerHero;
    private HeroAdapter mHeroAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mRecyclerHero = findViewById(R.id.recyclerView);
        mHeros = new ArrayList<>();

        createHeroList();

        mHeroAdapter = new HeroAdapter(this, mHeros);
        mRecyclerHero.setAdapter(mHeroAdapter);
        mRecyclerHero.setLayoutManager(new LinearLayoutManager(this));
    }

    private void createHeroList() {
        mHeros.add(new Hero("Thor", R.drawable.image_thor));
        mHeros.add(new Hero("IronMan", R.drawable.image_ironman));
        mHeros.add(new Hero("Hulk", R.drawable.image_hulk));
        mHeros.add(new Hero("SpiderMan", R.drawable.image_spiderman));
        mHeros.add(new Hero("Ant Man", R.drawable.image_antman));
        mHeros.add(new Hero("Batman", R.drawable.image_batman));
        mHeros.add(new Hero("Captain America", R.drawable.image_captain));
        mHeros.add(new Hero("Cyborg", R.drawable.image_cyborg));
        mHeros.add(new Hero("The Flash", R.drawable.image_theplash));
        mHeros.add(new Hero("Wonder Woman", R.drawable.image_wonderwoman));
    }
}
