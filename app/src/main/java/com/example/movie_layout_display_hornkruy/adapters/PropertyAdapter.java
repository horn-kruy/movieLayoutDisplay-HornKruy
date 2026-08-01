package com.example.movie_layout_display_hornkruy.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.movie_layout_display_hornkruy.R;
import com.example.movie_layout_display_hornkruy.models.PropertyModel;

import java.util.List;

public class PropertyAdapter extends RecyclerView.Adapter<PropertyAdapter.ViewHolder> {
    List<PropertyModel> data;

    public PropertyAdapter(List<PropertyModel> data) {
        this.data = data;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        var itemView = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.item_property, parent, false);
        return new ViewHolder(itemView);
    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.setData(data.get(position));
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        private ImageView imgPoster;
        private TextView tvRating;
        private TextView tvBadge;
        private TextView tvName;
        private TextView tvYear;
        private TextView tvDuration;
        private TextView tvAgeRating;
        private TextView tvGenre;
        private TextView tvType;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgPoster = itemView.findViewById(R.id.img_poster);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvBadge = itemView.findViewById(R.id.tvBadge);
            tvName = itemView.findViewById(R.id.tvName);
            tvYear = itemView.findViewById(R.id.tvYear);
            tvDuration = itemView.findViewById(R.id.tvDuration);
            tvAgeRating = itemView.findViewById(R.id.tvAgeRating);
            tvGenre = itemView.findViewById(R.id.tvGenre);
            tvType = itemView.findViewById(R.id.tvType);
        }

        public void setData(PropertyModel item) {
            imgPoster.setImageResource(item.getImg());
            tvRating.setText(item.getRatingStr());
            tvBadge.setText(item.getBadgeLabel());
            tvBadge.setBackgroundResource(
                    item.isPremium() ? R.drawable.premium_bg : R.drawable.free_bg
            );
            tvName.setText(item.getName());
            tvYear.setText(item.getYearStr());
            tvDuration.setText(item.getDurationStr());
            tvAgeRating.setText(item.getAgeRating());
            tvGenre.setText(item.getGenre());
            tvType.setText(item.getType());
        }
    }
}
