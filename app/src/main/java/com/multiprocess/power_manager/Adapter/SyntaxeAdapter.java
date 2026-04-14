package com.multiprocess.power_manager.Adapter;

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

import com.multiprocess.power_manager.Activity.Configuration.SyntaxeDetailActivity;
import com.multiprocess.power_manager.ModelData.Syntaxe;
import com.multiprocess.power_manager.ModelData.SyntaxeS;
import com.multiprocess.power_manager.R;
import com.google.gson.Gson;

public class SyntaxeAdapter extends RecyclerView.Adapter<SyntaxeViewHolder> {
    static Context context;
    static SyntaxeS colSyntaxe;
    ProgressDialog pDialog;

    public SyntaxeAdapter(Context act, SyntaxeS col) {
        context = act;
        colSyntaxe = col;
    }
    @NonNull
    @Override
    public SyntaxeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_item_user,
                parent, false);
        return new SyntaxeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SyntaxeViewHolder holder, int position) {
        Syntaxe entity = colSyntaxe.get(position);
        holder.tvLibelle.setText(entity.getIdSyntaxe());
        holder.tvNumero.setText(entity.getSynOn());
        holder.img.setVisibility(View.GONE);

        clickOpenDetailsSyntax(holder,entity);


    }
    private void clickOpenDetailsSyntax(SyntaxeViewHolder holder,Syntaxe o){
        holder.itemView.setOnClickListener(e-> {
            Gson gson = new Gson();
            // String jsonProfil = gson.toJson(colProfil);

            Intent intent = new Intent(context, SyntaxeDetailActivity.class);
            intent.putExtra("action", "MAJ");
            intent.putExtra("id_syntaxe", o.getIdSyntaxe());
            intent.putExtra("syn_on", o.getSynOn());
            intent.putExtra("syn_off", o.getSynOff());
            intent.putExtra("syn_check", o.getSynCheck());
            intent.putExtra("resp_on", o.getReponseOn());
            intent.putExtra("resp_off", o.getReponseOff());
             context.startActivity(intent);
        });
    }

    private void openDialog(Dialog dialog1,Syntaxe entity,int position){
        final Dialog dialog=new Dialog(context);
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
        return colSyntaxe.size();
    }

    @Override
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }


}

class SyntaxeViewHolder extends RecyclerView.ViewHolder {
    TextView tvLibelle, tvNumero;
    ImageView img;
    public SyntaxeViewHolder(View itemView) {
        super(itemView);
        tvLibelle = itemView.findViewById(R.id.user_name);
        tvNumero = itemView.findViewById(R.id.user_prenom);
        img = itemView.findViewById(R.id.email_image);

    }

}
