package com.multiprocess.power_manager.Adapter;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.ModelData.ChambreReservS;
import com.multiprocess.power_manager.R;

public class ChambreAccueilAdapter extends RecyclerView.Adapter<ChambreAccueilViewHolder>{
    //Context cnt;
    Activity mActivity;
    static Boolean isEtat = null;
    static SharedPreferences sharedpreferences ;
    ChambreReservS colChambres = new ChambreReservS();
    public static ChambreReservS colSousChambres = new ChambreReservS();
    public static ChambreReservS colEquip = new ChambreReservS();
    ChambreReservS colEquipement = new ChambreReservS();

    private BroadcastReceiver sentStatusReceiver, deliveredStatusReceiver;

    public ChambreAccueilAdapter(Context cnt,Activity act, ChambreReservS col) {

        colSousChambres.clear();
        colEquip.clear();
        this.mActivity = act;
       // mRefreshListner = (OnRefreshViewListner)act;
        for (ChambreReserv och:col){
            if (och.getEstChambre().equals("O") ){
                if (och.getIdChParent()==0){
                    colChambres.add(och);
                }else {
                    colSousChambres.add(och);
                }
            }else {
                colEquip.add(och);
            }
        }
    }

    @NonNull
    @Override
    public ChambreAccueilViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_item_chambre,
                parent, false);
        return new ChambreAccueilViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChambreAccueilViewHolder holder, int position) {
        ChambreReserv entity = colChambres.get(position);

        holder.tv_nomAppartement.setText(String.valueOf(colChambres.get(position).getNomCh()));

    }


    @Override
    public int getItemCount() {
        return colChambres.size();
    }

    @Override
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }

    public ChambreReserv getEntity(int adapterPosition) {
        return colChambres.get(adapterPosition);
    }

}

class ChambreAccueilViewHolder extends RecyclerView.ViewHolder {
    public TextView tv_nomAppartement,tv_date_on_or_off,
            tv_periode_reservation;


    public ChambreAccueilViewHolder(View itemView) {
        super(itemView);
       tv_nomAppartement = itemView.findViewById(R.id.tv_nomAppartement);
       /* tv_date_on_or_off = itemView.findViewById(R.id.tv_date_on_or_off);
        tv_periode_reservation = itemView.findViewById(R.id.tv_periode_reservation);*/

    }

}

