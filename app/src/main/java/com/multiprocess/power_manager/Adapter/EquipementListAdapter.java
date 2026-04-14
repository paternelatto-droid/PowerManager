package com.multiprocess.power_manager.Adapter;

import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.Activity.Configuration.AddUpdateEquipementActivity;
import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.ModelData.ChambreReservS;
import com.multiprocess.power_manager.ModelData.ChambreS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.GlobalFunction;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.OnEvent.OnRefreshViewListner;
import com.multiprocess.power_manager.Utils.serviceUtils;

import org.json.JSONArray;
import org.json.JSONObject;

public class EquipementListAdapter extends RecyclerView.Adapter<EquipementListAdapter.EquipementListAdapterHolder> {
    Context activity;
    ChambreReservS colChamEquip;
    private OnRefreshViewListner mRefreshListner;
    public EquipementListAdapter(Context act, ChambreReservS col) {
        //mRefreshListner = (OnRefreshViewListner)act;
        activity = act;
        colChamEquip = col;
        mRefreshListner = (OnRefreshViewListner)act;
    }

    @NonNull
    @Override
    public EquipementListAdapterHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_item_equipement_list,
                parent, false);
        return new EquipementListAdapterHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EquipementListAdapterHolder holder, int position) {
        ChambreReserv entity = colChamEquip.get(position);
        holder.tvName.setText(entity.getNomCh());
        int resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT.get(entity.getImgLogo()),"drawable",activity.getPackageName());
        if(resourceId != 0) {
            resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT.get(entity.getImgLogo()), "drawable", activity.getPackageName());
        }else {
            resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT.get("default"), "drawable", activity.getPackageName());
        }
        holder.imgLogoEquip.setImageResource(resourceId);

        if(!operatorAccess("CH_EQUIP")){
            holder.imgBtnUpdate.setVisibility(View.GONE);
            holder.imgBtnDeleted.setVisibility(View.GONE);
        }
        holder.imgBtnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity, AddUpdateEquipementActivity.class);
                intent.putExtra(GlobalConstante.EQUIPEMENT_OBJECT_KEY, entity);
                intent.putExtra("action", "MAJ");
                activity.startActivity(intent);
            }
        });
        holder.imgBtnDeleted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDialog(entity);
            }
        });

    }

    private void openDialog(ChambreReserv entity){
        final Dialog dialog=new Dialog(activity);
        dialog.setCancelable(false);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.dialog_custom);
        TextView dialogTitle=dialog.findViewById(R.id.dialogTitle);
        dialogTitle.setText("Suppression");
        TextView dialogContent=dialog.findViewById(R.id.dialogContent);
        dialogContent.setText("Confirmer vous la supression d'équipement ?");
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
                deleteChambre(entity.getIdCh());
                dialog.dismiss();

            }
        });
        dialog.show();

    }

    private void deleteChambre( int id){
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(activity,"Suppression en cours...");
        new ChambreS.deleteChambre(activity, id, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {

                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();

                Toast.makeText(activity, "Suppression effectuez avec succès" , Toast.LENGTH_LONG).show();

                mRefreshListner.refreshView();
            }

            @Override
            public void onSuccessObject(JSONObject object) {

            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {

            }

            @Override
            public void onError(VolleyError error) {
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();

                serviceUtils.volleyError(activity, error);

            }
        });
    }


    @Override
    public int getItemCount() {
        return colChamEquip.size();
    }

    class EquipementListAdapterHolder extends RecyclerView.ViewHolder {
        ImageView imgLogoEquip;
        CardView cvLogoEquip;
        TextView tvName;
        ImageButton imgBtnUpdate,imgBtnDeleted,add_equipement;
        public EquipementListAdapterHolder(View itemView) {
            super(itemView);
            imgLogoEquip = itemView.findViewById(R.id.imgLogoEquip);
            //imgLogoEquipEnCours = itemView.findViewById(R.id.imgLogoEquipEnCours);
            add_equipement = itemView.findViewById(R.id.add_equipement);
            //actifDateEquip = itemView.findViewById(R.id.actifDateEquip);
            tvName = itemView.findViewById(R.id.equipName);
            cvLogoEquip = itemView.findViewById(R.id.cvLogoEquip);
            //tvLogoEquipEttein = itemView.findViewById(R.id.tvLogoEquipEttein);
            //imgLogoEquipEttein = itemView.findViewById(R.id.imgLogoEquipEttein);
            imgBtnUpdate = itemView.findViewById(R.id.imgBtnUpdate);
            imgBtnDeleted = itemView.findViewById(R.id.imgBtnDeleted);
            //tvLogoEquipAllum = itemView.findViewById(R.id.tvLogoEquipAllum);
            //imgLogoEquipAllum = itemView.findViewById(R.id.imgLogoEquipAllum);
        }

    }
}
