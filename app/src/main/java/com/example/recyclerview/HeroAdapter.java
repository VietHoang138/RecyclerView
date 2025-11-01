package com.example.recyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class HeroAdapter extends RecyclerView.Adapter<HeroAdapter.HeroViewHolder> {

    private Context mContext;
    private ArrayList<Hero> mHeros;

    public HeroAdapter(Context context, ArrayList<Hero> heros) {
        this.mContext = context;
        this.mHeros = heros;
    }

    @NonNull
    @Override
    public HeroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.item_hero, parent, false);
        return new HeroViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HeroViewHolder holder, int position) {
        Hero hero = mHeros.get(position);
        holder.tvName.setText(hero.getName());
        holder.ivHero.setImageResource(hero.getImage());

        // 👇 Khi click item → hiển thị Toast
        holder.itemView.setOnClickListener(v ->
                Toast.makeText(mContext, "Hero: " + hero.getName(), Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public int getItemCount() {
        return mHeros.size();
    }

    public static class HeroViewHolder extends RecyclerView.ViewHolder {
        ImageView ivHero;
        TextView tvName;

        public HeroViewHolder(@NonNull View itemView) {
            super(itemView);
            ivHero = itemView.findViewById(R.id.imageHero);
            tvName = itemView.findViewById(R.id.textHeroName);
        }
    }
}
