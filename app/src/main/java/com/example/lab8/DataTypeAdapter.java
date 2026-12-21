package com.example.lab8;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class DataTypeAdapter extends ArrayAdapter<JavaDataType> {

    private final LayoutInflater inflater;

    public DataTypeAdapter(@NonNull Context context, @NonNull List<JavaDataType> dataTypes) {
        super(context, 0, dataTypes);
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View rowView = convertView;
        ViewHolder holder;
        if (rowView == null) {
            rowView = inflater.inflate(R.layout.item_data_type, parent, false);
            holder = new ViewHolder();
            holder.tvBadge = rowView.findViewById(R.id.tv_item_badge);
            holder.tvSize = rowView.findViewById(R.id.tv_item_size);
            holder.tvRange = rowView.findViewById(R.id.tv_item_range);
            holder.tvDescription = rowView.findViewById(R.id.tv_item_description);
            rowView.setTag(holder);
        } else {
            holder = (ViewHolder) rowView.getTag();
        }

        JavaDataType item = getItem(position);
        if (item != null) {
            holder.tvBadge.setText(item.getName());
            String sizeText = item.getBytes() + " байт (" + item.getBits() + " бит)";
            holder.tvSize.setText(sizeText);

            String rangeText = "Диапазон: [" + item.getMinValue() + " .. " + item.getMaxValue() + "]";
            holder.tvRange.setText(rangeText);
            holder.tvDescription.setText(item.getDescription());

            // Custom badge rounded background with color
            GradientDrawable drawable = new GradientDrawable();
            drawable.setShape(GradientDrawable.RECTANGLE);
            drawable.setCornerRadius(12f);
            try {
                drawable.setColor(Color.parseColor(item.getBadgeColorHex()));
            } catch (Exception e) {
                drawable.setColor(Color.BLUE);
            }
            holder.tvBadge.setBackground(drawable);
        }

        return rowView;
    }

    private static class ViewHolder {
        TextView tvBadge;
        TextView tvSize;
        TextView tvRange;
        TextView tvDescription;
    }
}
