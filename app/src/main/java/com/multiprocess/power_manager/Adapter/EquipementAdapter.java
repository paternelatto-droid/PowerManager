package com.multiprocess.power_manager.Adapter;

import static com.multiprocess.power_manager.Utils.GlobalAction.completion;
import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.ModelData.ChambreReservS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnRefreshViewListner;
import com.multiprocess.power_manager.Utils.GlobalAction;
import com.multiprocess.power_manager.Utils.GlobalConstante;


public class EquipementAdapter extends RecyclerView.Adapter<EquipementViewHolder> {
    Activity activity;
    ChambreReservS colChamEquip;
    ChambreReserv oChambre;

    private OnRefreshViewListner mRefreshListner;
    public EquipementAdapter(Activity act, ChambreReservS col,ChambreReserv o) {
        mRefreshListner = (OnRefreshViewListner)act;
        this.activity = act;
        GlobalConstante.activityGeneral = act;
        colChamEquip = col;
        oChambre = o;
    }
    @NonNull
    @Override
    public EquipementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_item_equipement_home,
                parent, false);
        return new EquipementViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EquipementViewHolder holder, int position) {
        ChambreReserv entity = colChamEquip.get(position);

        holder.tvLogoEquip.setText(entity.getNomCh());
        int resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT.get(entity.getImgLogo()),"drawable",activity.getPackageName());
    if (oChambre.getEtat().equals("N")){
        if(resourceId != 0) {
            resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT_INACTIF.get(entity.getImgLogo()), "drawable", activity.getPackageName());
        }else {
            resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT_INACTIF.get("default"), "drawable", activity.getPackageName());
        }
        holder.imgLogoEquip.setImageResource(resourceId);
        holder.cvLogoEquip.setCardBackgroundColor(activity.getColor(R.color.etat_etteint));
    }else{
        switch (entity.getEtat()) {
            case "O":
                if(resourceId != 0) {
                    resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT.get(entity.getImgLogo()), "drawable", activity.getPackageName());
                }else {
                    resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT.get("default"), "drawable", activity.getPackageName());
                }
                holder.imgLogoEquip.setImageResource(resourceId);
                holder.cvLogoEquip.setCardBackgroundColor(activity.getColor(R.color.etat_allumer));
                break;
            case "N":
                if(resourceId != 0) {
                    resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT.get(entity.getImgLogo()), "drawable", activity.getPackageName());
                }else {
                    resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT.get("default"), "drawable", activity.getPackageName());
                }
                holder.imgLogoEquip.setImageResource(resourceId);
                holder.cvLogoEquip.setCardBackgroundColor(activity.getColor(R.color.etat_etteint));
                break;
            case "E":
                if(resourceId != 0) {
                    resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT_ATTENTE.get(entity.getImgLogo()), "drawable", activity.getPackageName());
                }else {
                    resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT_ATTENTE.get("default"), "drawable", activity.getPackageName());
                }
                holder.imgLogoEquip.setImageResource(resourceId);
                holder.cvLogoEquip.setCardBackgroundColor(activity.getColor(R.color.etat_intermediaire));
                break;
        }
    }

        if (operatorAccess("ACT_CH")){
            holder.cvLogoEquip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (oChambre.getEtat().equals("N")){
                        Toast.makeText(activity, "L'appartement est éteint !!!", Toast.LENGTH_LONG).show();
                    }else{
                        switch (entity.getEtat()) {
                            case "O":
                                //etteindre
                                openDialog(holder, entity, entity.getNomCh(), activity.getResources().getString(R.string.dialog_message_etteindre));
                                break;
                            case "N":
                                openDialog(holder, entity, entity.getNomCh(), activity.getResources().getString(R.string.dialog_message_allumer));
                                break;
                            case "E":
                                popup(v,entity);
                               // openDialog(holder, entity, entity.getNomCh(), activity.getResources().getString(R.string.dialog_message_intermediaire));
                                break;
                        }
                    }
                }
            });
        }else {
            holder.cvLogoEquip.setClickable(false);
        }

    }
    @SuppressLint("RestrictedApi")
    void popup(View view, ChambreReserv oEquipement){
        Context wrapper = new ContextThemeWrapper(activity, R.style.popup);
        MenuBuilder menuBuilder =new MenuBuilder(activity);
        MenuInflater inflater = new MenuInflater(activity);
        inflater.inflate(R.menu.popup_menu, menuBuilder);
        MenuPopupHelper optionsMenu = new MenuPopupHelper(wrapper, menuBuilder, view);
        optionsMenu.setForceShowIcon(true);

        // Set Item Click Listener
        menuBuilder.setCallback(new MenuBuilder.Callback() {
            @Override
            public boolean onMenuItemSelected(@NonNull MenuBuilder menu, @NonNull MenuItem item) {
                if(item.getItemId() == R.id.pAllumer)
                {
                    GlobalAction.SendSMS(mRefreshListner,activity,oEquipement,(oChambre.getTypeTraitement() == 2) ? oChambre.getNumSerie()+ completion(oChambre.getSynOn(),oChambre.getMaxCom(),oChambre.getNomCh()) : oEquipement.getCmdON(),oEquipement.getNumeroPuce());
                }else if(item.getItemId() == R.id.pCheck){
                    GlobalAction.SendSMS(mRefreshListner,activity,oEquipement,oEquipement.getCmdCHECK(),oEquipement.getNumeroPuce());
                }else if(item.getItemId() == R.id.pEtteindre){
                    GlobalAction.SendSMS(mRefreshListner,activity,oEquipement,(oChambre.getTypeTraitement() == 2) ? oChambre.getNumSerie()+ completion(oChambre.getSynOff(),oChambre.getMaxCom(),oChambre.getNomCh()) : oEquipement.getCmdOFF(),oEquipement.getNumeroPuce());
                }
                return true;
            }

            @Override
            public void onMenuModeChange(MenuBuilder menu) {}
        });


        // Display the menu
        optionsMenu.show();
    }

    private void openDialog(EquipementViewHolder holder,ChambreReserv entity,String textDialogTitle,String textDialogContent){
        final Dialog dialog=new Dialog(activity);
        dialog.setCancelable(false);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.dialog_custom);
        TextView dialogTitle=dialog.findViewById(R.id.dialogTitle);
        dialogTitle.setText(textDialogTitle);
        TextView dialogContent=dialog.findViewById(R.id.dialogContent);
        dialogContent.setText(textDialogContent+" équipement ?");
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
                functionSendSMS(entity);
                dialog.dismiss();

            }
        });
        dialog.show();

    }

    private void functionSendSMS( ChambreReserv oEquipement) {
        if (oEquipement.getEtat().equals("O")){
            // Etat est Allumer(ON) et on veux éteindre(OFF)
            GlobalAction.SendSMS(mRefreshListner,activity,oEquipement,oEquipement.getCmdOFF(),oEquipement.getNumeroPuce());
        }else if (oEquipement.getEtat().equals("N")){
            // Etat est éteindre(OFF) et on veux Allumer(ON)
            GlobalAction.SendSMS(mRefreshListner,activity,oEquipement,oEquipement.getCmdON(),oEquipement.getNumeroPuce());
        }else if (oEquipement.getEtat().equals("E")){
            // Etat intermediaire(E) et on veux chcker état sur le module(ON/OFF)
           // GlobalAction.SendSMS(mRefreshListner,activity,oEquipement,oEquipement.getCmdCHECK(),oEquipement.getNumeroPuce());
        }
    }

    @Override
    public int getItemCount() {
        return colChamEquip.size();
    }

    @Override
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }


    public ChambreReserv getEntity(int adapterPosition) {
        return colChamEquip.get(adapterPosition);
    }

}

class EquipementViewHolder extends RecyclerView.ViewHolder {
    TextView tvLogoEquip;
    ImageView imgLogoEquip;
    CardView cvLogoEquip;
    public EquipementViewHolder(View itemView) {
        super(itemView);
        tvLogoEquip = itemView.findViewById(R.id.tvLogoEquip);
        imgLogoEquip = itemView.findViewById(R.id.imgLogoEquip);
        cvLogoEquip = itemView.findViewById(R.id.cvLogoEquip);

    }

}
