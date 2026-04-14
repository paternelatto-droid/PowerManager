package com.multiprocess.power_manager.Adapter;

import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.multiprocess.power_manager.Activity.Configuration.ModuleDetailActivity;
import com.multiprocess.power_manager.ModelData.ModuleGsm;
import com.multiprocess.power_manager.ModelData.ModuleGsmS;
import com.multiprocess.power_manager.R;
import com.google.gson.Gson;

public class ModuleAdapter extends RecyclerView.Adapter<ModuleViewHolder> {
    static Context activity;
    ModuleGsmS colModuleGSM;
    ProgressDialog pDialog;

    public ModuleAdapter(Context act, ModuleGsmS col) {
        activity = act;
        colModuleGSM = col;
    }

    @NonNull
    @Override
    public ModuleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_item_user,
                parent, false);
        return new ModuleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ModuleViewHolder holder, int position) {
        ModuleGsm entity = colModuleGSM.get(position);
        holder.tvLibelle.setText(entity.getNomMod());
        holder.tvNumero.setText(entity.getNumero());
        holder.img.setVisibility(View.GONE);

        if(operatorAccess("MODULE_MAJ")){
            clickOpenDetailsModul(holder,entity);
        }

    }
    private void clickOpenDetailsModul(ModuleViewHolder holder,ModuleGsm o){
        holder.itemView.setOnClickListener(e-> {
            Gson gson = new Gson();
            // String jsonProfil = gson.toJson(colProfil);

            Intent intent = new Intent(activity, ModuleDetailActivity.class);
            intent.putExtra("action", "MAJ");
            intent.putExtra("id_module", o.getIdMod());
            intent.putExtra("libelle_module", o.getNomMod());
            intent.putExtra("numero_module", o.getNumeroPuce());
            intent.putExtra("numeros_serie", o.getNumSerie());
            intent.putExtra("comm_max", o.getMaxCom());
            intent.putExtra("typeTraitement", o.getTypeTraitement());
             activity.startActivity(intent);
        });
    }

    private void openDialog(Dialog dialog1,ModuleGsm entity,int position){
        final Dialog dialog=new Dialog(activity);
        dialog.setCancelable(false);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.dialog_custom);
        TextView cancel_btn=dialog.findViewById(R.id.cancel_btn);
        cancel_btn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                dialog.dismiss();
            }
        });
        TextView ok_btn=dialog.findViewById(R.id.ok_btn);
        ok_btn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                //deleteModuleGSM(dialog1,position,entity.getIdMod());
                dialog.dismiss();
            }
        });
        dialog.show();

    }

    @Override
    public int getItemCount() {
        return colModuleGSM.size();
    }

    @Override
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }

    public void removeItem(int position) {
        colModuleGSM.remove(position);
        notifyDataSetChanged();
    }

    public ModuleGsm getEntity(int adapterPosition) {
        return colModuleGSM.get(adapterPosition);
    }

    public void undoDelete(ModuleGsm entity, int position) {
        colModuleGSM.add(position, entity);
        notifyDataSetChanged();
    }

}

class ModuleViewHolder extends RecyclerView.ViewHolder {
    TextView tvLibelle, tvNumero;
    ImageView img;
    public ModuleViewHolder(View itemView) {
        super(itemView);
        tvLibelle = itemView.findViewById(R.id.user_name);
        tvNumero = itemView.findViewById(R.id.user_prenom);
        img = itemView.findViewById(R.id.email_image);

    }

}
