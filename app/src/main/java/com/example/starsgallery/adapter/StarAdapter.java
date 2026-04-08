package com.example.starsgallery.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.starsgallery.R;
import com.example.starsgallery.beans.Star;
import com.example.starsgallery.service.StarService;

import java.util.ArrayList;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class StarAdapter extends RecyclerView.Adapter<StarAdapter.StarViewHolder> implements Filterable {

    private List<Star> listeStarsComplete;
    private List<Star> listeStarsFiltree;
    private Context contexte;
    private StarFilter filtre;

    public StarAdapter(Context contexte, List<Star> listeStars) {
        this.contexte = contexte;
        this.listeStarsComplete = listeStars;
        this.listeStarsFiltree = new ArrayList<>(listeStars);
        this.filtre = new StarFilter();
    }

    @NonNull
    @Override
    public StarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vue = LayoutInflater.from(contexte).inflate(R.layout.star_item, parent, false);
        final StarViewHolder holder = new StarViewHolder(vue);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Star star = listeStarsFiltree.get(holder.getAdapterPosition());
                View popupView = LayoutInflater.from(contexte).inflate(R.layout.star_edit_item, null, false);

                TextView textId = popupView.findViewById(R.id.edit_id_star);
                CircleImageView imagePopup = popupView.findViewById(R.id.edit_image_star);
                RatingBar ratingBarPopup = popupView.findViewById(R.id.edit_rating_bar);

                textId.setText(String.valueOf(star.getId()));
                Glide.with(contexte).load(star.getImageRes()).into(imagePopup);
                ratingBarPopup.setRating(star.getNote());

                AlertDialog dialog = new AlertDialog.Builder(contexte)
                        .setTitle("⭐ Modifier la note")
                        .setMessage("Note actuelle : " + star.getNote() + " / 5")
                        .setView(popupView)
                        .setPositiveButton("Valider", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                float nouvelleNote = ratingBarPopup.getRating();
                                int idStar = Integer.parseInt(textId.getText().toString());
                                Star starAModifier = StarService.getInstance().trouverParId(idStar);
                                if (starAModifier != null) {
                                    starAModifier.setNote(nouvelleNote);
                                    StarService.getInstance().modifier(starAModifier);
                                    for (int i = 0; i < listeStarsFiltree.size(); i++) {
                                        if (listeStarsFiltree.get(i).getId() == idStar) {
                                            listeStarsFiltree.get(i).setNote(nouvelleNote);
                                            break;
                                        }
                                    }
                                    notifyItemChanged(holder.getAdapterPosition());
                                }
                            }
                        })
                        .setNegativeButton("Annuler", null)
                        .create();
                dialog.show();
            }
        });
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull StarViewHolder holder, int position) {
        Star star = listeStarsFiltree.get(position);
        holder.nom.setText(star.getNom());
        holder.ratingBar.setRating(star.getNote());
        Glide.with(contexte).load(star.getImageRes()).into(holder.image);
    }

    @Override
    public int getItemCount() {
        return listeStarsFiltree.size();
    }

    @Override
    public Filter getFilter() {
        return filtre;
    }

    static class StarViewHolder extends RecyclerView.ViewHolder {
        CircleImageView image;
        TextView nom;
        RatingBar ratingBar;

        public StarViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.imgStar);
            nom = itemView.findViewById(R.id.tvName);
            ratingBar = itemView.findViewById(R.id.rating);
        }
    }

    private class StarFilter extends Filter {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            FilterResults results = new FilterResults();
            List<Star> listeFiltree = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                listeFiltree.addAll(listeStarsComplete);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (Star star : listeStarsComplete) {
                    if (star.getNom().toLowerCase().contains(filterPattern)) {
                        listeFiltree.add(star);
                    }
                }
            }
            results.values = listeFiltree;
            results.count = listeFiltree.size();
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            listeStarsFiltree = (List<Star>) results.values;
            notifyDataSetChanged();
        }
    }
}