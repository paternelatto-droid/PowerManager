package com.multiprocess.power_manager.Adapter;

import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.ModelData.ChambreReservS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnRefreshViewListner;
import com.google.android.material.card.MaterialCardView;
import com.multiprocess.power_manager.Utils.GlobalAction;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import java.text.ParseException;
import java.util.Date;


public class EquipementAdapter_Ex extends RecyclerView.Adapter<EquipementViewHolder_Ex> {
    Activity activity;
    ChambreReservS colChamEquip;

    private OnRefreshViewListner mRefreshListner;

    public EquipementAdapter_Ex(Activity act, ChambreReservS col) {
        mRefreshListner = (OnRefreshViewListner) act;
        activity = act;
        GlobalConstante.activityGeneral = act;
        colChamEquip = col;
    }

    @NonNull
    @Override
    public EquipementViewHolder_Ex onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_item_equipement,
                parent, false);
        return new EquipementViewHolder_Ex(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EquipementViewHolder_Ex holder, int position) {
        ChambreReserv entity = colChamEquip.get(position);

        int resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT.get(entity.getImgLogo()), "drawable", activity.getPackageName());
        if (resourceId != 0)
            resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT.get(entity.getImgLogo()), "drawable", activity.getPackageName());
        else
            resourceId = activity.getResources().getIdentifier(GlobalConstante.KEY_EQUIPEMENT.get("default"), "drawable", activity.getPackageName());
        holder.imgLogoEquip.setImageResource(resourceId);


        holder.equipName.setText(colChamEquip.get(position).getNomCh());
        if (entity.getEtat().equals("O")) {
            holder.cvLogoEquip.setCardBackgroundColor(Color.parseColor("#FFFAC235"));
        } else if (entity.getEtat().equals("N")) {
            holder.cvLogoEquip.setCardBackgroundColor(Color.parseColor("#fe104d"));
            // holder.imgLogoEquip.getBackground().setTint(Color.parseColor("#000000"));
        } else if (entity.getEtat().equals("E")) {
            holder.progressBarEquip.setVisibility(View.VISIBLE);
            holder.cvLogoEquip.setCardBackgroundColor(Color.parseColor("#adafb1"));
        }

        try {
            if (!colChamEquip.get(position).getDateStatusChange().equals("null")) {
                Date date2 = GlobalConstante.df.parse(colChamEquip.get(position).getDateStatusChange());
                String output2 = GlobalConstante.outputFormatter1.format(date2);
                if (colChamEquip.get(position).getEtat().equals("O")) {
                    holder.actifDateEquip.setText("Actif depuis\n" + output2);
                } else if (colChamEquip.get(position).getEtat().equals("N")) {
                    holder.actifDateEquip.setText("Désactivé depuis\n" + output2);
                } else if (colChamEquip.get(position).getEtat().equals("E")) {
                    holder.actifDateEquip.setText("");
                }
            } else {
                holder.actifDateEquip.setText("");
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

        if (!operatorAccess("SOT")){

        }

        if (GlobalConstante.op.getIdProfil().equals(GlobalConstante._superviseur)) {
            holder.cvLogoEquip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openDialog(holder, entity);
                }
            });
        } else {
            holder.cvLogoEquip.setClickable(false);
        }

    }

    private void openDialog(EquipementViewHolder_Ex holder, ChambreReserv entity) {
        final Dialog dialog = new Dialog(activity);
        dialog.setCancelable(false);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.dialog_custom);
        TextView dialogTitle = dialog.findViewById(R.id.dialogTitle);
        dialogTitle.setText("Confirmer vous l'envoi ?");
        TextView dialogContent = dialog.findViewById(R.id.dialogContent);
        dialogContent.setText("Confirmer vous l'envoi de requette à tous les modules ?");
        TextView cancel_btn = dialog.findViewById(R.id.cancel_btn);
        cancel_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        TextView ok_btn = dialog.findViewById(R.id.ok_btn);
        ok_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                functionSendSMS(holder, entity);
                dialog.dismiss();

            }
        });
        dialog.show();

    }

    private void functionSendSMS(EquipementViewHolder_Ex holder, ChambreReserv oChambre) {
        if (oChambre.getEtat().equals("O")) {
            // Etat est Allumer(ON) et on veux éteindre(OFF)
            GlobalAction.SendSMS(mRefreshListner, activity, oChambre, oChambre.getCmdOFF(), oChambre.getNumeroPuce());
        } else if (oChambre.getEtat().equals("N")) {
            // Etat est éteindre(OFF) et on veux Allumer(ON)
            GlobalAction.SendSMS(mRefreshListner, activity, oChambre, oChambre.getCmdON(), oChambre.getNumeroPuce());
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

class EquipementViewHolder_Ex extends RecyclerView.ViewHolder {
    //TextView libEquip;
    ImageView imgLogoEquip;
    MaterialCardView cvLogoEquip;
    TextView equipName, actifDateEquip;
    ProgressBar progressBarEquip;

    public EquipementViewHolder_Ex(View itemView) {
        super(itemView);
        imgLogoEquip = itemView.findViewById(R.id.imgLogoEquip);
        cvLogoEquip = itemView.findViewById(R.id.cvLogoEquip);
        equipName = itemView.findViewById(R.id.equipName);
        actifDateEquip = itemView.findViewById(R.id.actifDateEquip);
        progressBarEquip = itemView.findViewById(R.id.progressBarEquip);

    }

}
