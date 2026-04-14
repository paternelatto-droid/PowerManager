package com.multiprocess.power_manager.Adapter;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.multiprocess.power_manager.Activity.Configuration.UsersDetailActivity;
import com.multiprocess.power_manager.ModelData.Utilisateur;
import com.multiprocess.power_manager.ModelData.UtilisateurS;
import com.multiprocess.power_manager.R;
import com.google.gson.Gson;


public class UtilisateurAdapter extends RecyclerView.Adapter<UtilisateurViewHolder> {
    Context cnt;
    UtilisateurS colUtilisateur;

    public UtilisateurAdapter(Context cnt, UtilisateurS col) {
        this.cnt = cnt;
        this.colUtilisateur = col;
    }

    @Override
    public UtilisateurViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_item_user, parent, false);

       return new UtilisateurViewHolder(view);
    }

    @Override
    public void onBindViewHolder(UtilisateurViewHolder holder, int position) {

        holder.user_name.setText(colUtilisateur.get(position).getNomUtil());
        holder.user_prenom.setText(colUtilisateur.get(position).getPrenomUtil());
       // holder.user_email.setText(colUtilisateur.get(position).getAdresseMail());

        holder.lnUser.setOnClickListener(e-> {
            Gson gson = new Gson();
           // String jsonProfil = gson.toJson(colProfil);

            Intent intent = new Intent(cnt, UsersDetailActivity.class);
            intent.putExtra("user_name", colUtilisateur.get(position).getNomUtil());
            intent.putExtra("user_prenom", colUtilisateur.get(position).getPrenomUtil());
            intent.putExtra("user_email", colUtilisateur.get(position).getAdresseMail());
            intent.putExtra("user_motDePasse", colUtilisateur.get(position).getMotDePasse());
            intent.putExtra("user_login", colUtilisateur.get(position).getLogin());
            intent.putExtra("user_numero", colUtilisateur.get(position).getNumTel());
            intent.putExtra("profilID", colUtilisateur.get(position).getIdProfil());
            intent.putExtra("etatActif", colUtilisateur.get(position).getActif());
            intent.putExtra("idUtil", colUtilisateur.get(position).getIdUtil());
            //intent.putExtra("colProfil", jsonProfil);
            cnt.startActivity(intent);
        });
    }


    @Override
    public int getItemCount() {
        return colUtilisateur.size();
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }

    public void removeItem(int position) {
        colUtilisateur.remove(position);
        notifyDataSetChanged();
    }
    public Utilisateur getEntity(int adapterPosition) {
        return colUtilisateur.get(adapterPosition);
    }

}

class UtilisateurViewHolder extends RecyclerView.ViewHolder {
    TextView user_name, user_prenom;
    LinearLayout lnUser;

    public UtilisateurViewHolder(View itemView) {
        super(itemView);
        lnUser = itemView.findViewById(R.id.lnUser);
        user_name = itemView.findViewById(R.id.user_name);
        user_prenom = itemView.findViewById(R.id.user_prenom);
      //  user_email = itemView.findViewById(R.id.user_email);
    }
}