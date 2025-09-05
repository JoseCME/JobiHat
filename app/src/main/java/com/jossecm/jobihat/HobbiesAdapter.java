package com.jossecm.jobihat;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HobbiesAdapter extends RecyclerView.Adapter<HobbiesAdapter.HobbyViewHolder> {

    private List<Hobby> hobbies;
    private OnHobbyListener listener;

    public interface OnHobbyListener {
        void onEditHobby(Hobby hobby);
        void onDeleteHobby(Hobby hobby);
    }

    public HobbiesAdapter(OnHobbyListener listener) {
        this.hobbies = new ArrayList<>();
        this.listener = listener;
    }

    public void setHobbies(List<Hobby> hobbies) {
        this.hobbies = hobbies;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HobbyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hobby, parent, false);
        return new HobbyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HobbyViewHolder holder, int position) {
        Hobby hobby = hobbies.get(position);
        holder.bind(hobby);
    }

    @Override
    public int getItemCount() {
        return hobbies.size();
    }

    class HobbyViewHolder extends RecyclerView.ViewHolder {
        private TextView tvNombre;
        private TextView tvDificultad;
        private Button btnEditar;
        private Button btnEliminar;

        public HobbyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDificultad = itemView.findViewById(R.id.tvDificultad);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }

        public void bind(Hobby hobby) {
            tvNombre.setText(hobby.getNombre());
            tvDificultad.setText(hobby.getDificultad());

            // Cambiar color según dificultad
            int colorResId;
            switch (hobby.getDificultad()) {
                case "Fácil":
                    colorResId = R.color.success_color;
                    break;
                case "Medio":
                    colorResId = R.color.secondary_color;
                    break;
                case "Difícil":
                    colorResId = R.color.error_color;
                    break;
                default:
                    colorResId = R.color.text_secondary;
                    break;
            }
            tvDificultad.setTextColor(itemView.getContext().getColor(colorResId));

            btnEditar.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onEditHobby(hobby);
                }
            });

            btnEliminar.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onDeleteHobby(hobby);
                }
            });
        }
    }
}
