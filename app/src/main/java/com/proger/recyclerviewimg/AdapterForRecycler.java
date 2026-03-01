package com.proger.recyclerviewimg;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import kotlin.jvm.internal.ShortCompanionObject;

public class AdapterForRecycler extends RecyclerView.Adapter<AdapterForRecycler.ViewHolder> {

    List<Animal> animals;

    public AdapterForRecycler(List<Animal> animals) {
        this.animals = animals;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_animal, parent, false);
        return new ViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Animal animal = animals.get(position);
        holder.textImageResId.setImageResource(animal.getImageResId());
        holder.textName.setText( animal.getName());
        holder.textType.setText("Тип: " + animal.getType());
        holder.textAge.setText("Возраст: " + animal.getAge());
    }

    @Override
    public int getItemCount() {

        return animals.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder{

        ImageView textImageResId;
        TextView textName;
        TextView textType;
        TextView textAge;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textImageResId = itemView.findViewById(R.id.imageResId);
            textName = itemView.findViewById(R.id.name);
            textType = itemView.findViewById(R.id.type);
            textAge = itemView.findViewById(R.id.age);
        }
    }
}
