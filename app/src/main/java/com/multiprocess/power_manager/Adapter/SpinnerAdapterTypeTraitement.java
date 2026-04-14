package com.multiprocess.power_manager.Adapter;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.multiprocess.power_manager.ModelData.TypeTraitement;
import com.multiprocess.power_manager.ModelData.TypeTraitementS;


public class SpinnerAdapterTypeTraitement extends ArrayAdapter<TypeTraitement> {
    private Context context;
    private TypeTraitementS colTypeTraitement;

    public SpinnerAdapterTypeTraitement(Context context, int textViewResourceId, TypeTraitementS values) {
        super(context, textViewResourceId, values);
        this.context = context;
        this.colTypeTraitement = values;
    }

    @Override
    public int getCount(){
        return colTypeTraitement.size();
    }

    @Override
    public TypeTraitement getItem(int position){
        return colTypeTraitement.get(position);
    }

    @Override
    public long getItemId(int position){
        return position;
    }

    // And the "magic" goes here
    // This is for the "passive" state of the spinner
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // I created a dynamic TextView here, but you can reference your own  custom layout for each spinner item
        TextView label = (TextView) super.getView(position, convertView, parent);
        label.setTextColor(Color.BLACK);
        // Then you can get the current item using the values array (Users array) and the current position
        // You can NOW reference each method you has created in your bean object (User class)
        label.setText(colTypeTraitement.get(position).getLibelleTypeTraitement());
        Log.v("tag", colTypeTraitement.get(0).getIdTypeTraitement().toString());

        // And finally return your dynamic (or custom) view for each spinner item
        return label;
    }

    // And here is when the "chooser" is popped up
    // Normally is the same view, but you can customize it if you want
    @Override
    public View getDropDownView(int position, View convertView,
                                ViewGroup parent) {
        TextView label = (TextView) super.getDropDownView(position, convertView, parent);
        label.setTextColor(Color.BLACK);
        label.setText(colTypeTraitement.get(position).getLibelleTypeTraitement());

        return label;
    }
}
