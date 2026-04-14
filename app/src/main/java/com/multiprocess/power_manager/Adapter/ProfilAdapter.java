package com.multiprocess.power_manager.Adapter;


import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.multiprocess.power_manager.Activity.Configuration.UsersActivity;
import com.multiprocess.power_manager.ModelData.ProfilS;
import com.multiprocess.power_manager.R;
import com.google.gson.Gson;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import java.util.Random;

public class ProfilAdapter extends RecyclerView.Adapter<ProfilViewHolder> {
    Context cnt;
    ProfilS colProfil;

    public ProfilAdapter(Context cnt, ProfilS col) {
        this.cnt = cnt;
        this.colProfil = col;
    }

    @Override
    public ProfilViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_profil, parent, false);

        return new ProfilViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ProfilViewHolder holder, int position) {

        Random rnd = new Random();
        //int currentColor = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
        int currentColor = Color.parseColor(GlobalConstante.mColors[position]);
        holder.framPr.setBackgroundColor(currentColor);

        holder.labelProfil.setText(colProfil.get(position).getLibelle());
        holder.descriptProfil.setText("");
        holder.totalProfil.setText("");


        holder.framPr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Gson gson = new Gson();
                //String jsonProfil = gson.toJson(colProfil);

                Intent intent = new Intent(cnt, UsersActivity.class);
                intent.putExtra("profil_name", colProfil.get(position).getLibelle());
                intent.putExtra("currentColor", currentColor);
                intent.putExtra("profilID", colProfil.get(position).getIdProfil());
               cnt.startActivity(intent);
            }
        });

    }


    @Override
    public int getItemCount() {
        return colProfil.size();
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }

}

class ProfilViewHolder extends RecyclerView.ViewHolder {
    TextView labelProfil,descriptProfil,totalProfil;
    FrameLayout framPr;

    public ProfilViewHolder(View itemView) {
        super(itemView);
        framPr = itemView.findViewById(R.id.frame_profil);
        labelProfil = itemView.findViewById(R.id.profil_libelle);
        descriptProfil = itemView.findViewById(R.id.profil_description);
        totalProfil = itemView.findViewById(R.id.profil_totalUser);

    }
}
