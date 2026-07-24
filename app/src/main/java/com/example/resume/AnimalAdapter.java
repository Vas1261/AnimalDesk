package com.example.resume;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder> {
    Context context;
    List<Animal> animalList;

    String [] animal={"Parrot","Cat","Dog","Sheep","Cow"};
    public AnimalAdapter(Context context, List<Animal> animalList) {
        this.context = context;
        this.animalList = animalList;
    }

    @NonNull
    @Override
    public AnimalAdapter.AnimalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater=LayoutInflater.from(context);
        View view=layoutInflater.inflate(R.layout.animals,null);

        return new AnimalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnimalAdapter.AnimalViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Animal animal=animalList.get(position);

        holder.imageView.setImageResource(animal.getImage());
        holder.textViewTitle.setText(animal.getTitle());
        holder.button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

              Intent intent3=new Intent(context,CatActivity.class);
                  intent3.putExtra("AnimalID",animal.getTitle());

                intent3.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                final String animal = toString().replace("AnimalID", "");
                  //intent3.putExtra("AnimalID", String.valueOf(animal));

                context.startActivity(intent3);





            }
        });




    }

    @Override
    public int getItemCount() {
        return animalList.size();
    }

    public class AnimalViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textViewTitle;
        Button button;
       // TextView textViewanimal;
        public AnimalViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView=itemView.findViewById(R.id.imageView);
            textViewTitle=itemView.findViewById(R.id.Title);
            button=itemView.findViewById(R.id.arro_button);
           // textViewanimal=itemView.findViewById(R.id.textViewanimal);
        }
    }
}
