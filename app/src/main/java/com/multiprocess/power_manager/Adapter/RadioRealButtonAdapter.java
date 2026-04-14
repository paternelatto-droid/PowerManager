package com.multiprocess.power_manager.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalConstante;


import co.ceryle.radiorealbutton.RadioRealButton;

public class RadioRealButtonAdapter extends RecyclerView.Adapter<RadioRealButtonAdapter.MyViewHolder> {
    private Activity context;

    public RadioRealButtonAdapter(Activity act) {
        this.context = act;
        GlobalConstante.activityGeneral = act;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.adapter_item_bg_chambre, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        for (int i=1;i<15;i++){
            holder.imgButton0.setDrawable(R.drawable.asset_bg1);
        }

    }

    @Override
    public int getItemCount() {
        return 15;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        RecyclerView rvRadioRealButton;
        RadioRealButton imgButton0;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            imgButton0 = itemView.findViewById(R.id.button0);
           }
    }
}
