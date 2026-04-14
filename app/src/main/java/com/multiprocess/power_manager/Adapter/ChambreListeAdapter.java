package com.multiprocess.power_manager.Adapter;

import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.multiprocess.power_manager.Activity.Configuration.ChambreDetailActivity;
import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.ModelData.ChambreReservS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalConstante;

public class ChambreListeAdapter extends RecyclerView.Adapter<ChambreListeViewHolder> {
    static Context context;
    static ChambreReservS colChambreListe;
    ProgressDialog pDialog;

    public ChambreListeAdapter(Context act, ChambreReservS col) {
        context = act;
        colChambreListe = col;
    }
    @NonNull
    @Override
    public ChambreListeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cell_title_layout,
                parent, false);
        return new ChambreListeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChambreListeViewHolder holder, int position) {
        ChambreReserv entity = colChambreListe.get(position);
        holder.ch_item_name.setText(entity.getNomCh());
        holder.ch_item_module.setText(entity.getNomMod());
        switch (entity.getDescription()) {
            case "0":
                holder.framCh.setImageResource(R.drawable.asset_bg1);
                break;
            case "1":
                holder.framCh.setImageResource(R.drawable.asset_bg2);
                break;
            case "2":
                holder.framCh.setImageResource(R.drawable.asset_bg3);
                break;
            case "3":
                holder.framCh.setImageResource(R.drawable.asset_bg4);
                break;
            case "4":
                holder.framCh.setImageResource(R.drawable.asset_bg5);
                break;
            case "5":
                holder.framCh.setImageResource(R.drawable.asset_bg6);
                break;
            case "6":
                holder.framCh.setImageResource(R.drawable.asset_bg7);
                break;
            case "7":
                holder.framCh.setImageResource(R.drawable.asset_bg8);
                break;
            case "8":
                holder.framCh.setImageResource(R.drawable.asset_bg9);
                break;
            case "9":
                holder.framCh.setImageResource(R.drawable.asset_bg10);
                break;
            /*case "10":
                holder.framCh.setImageResource(R.drawable.asset_bg11);
                break;
            case "11":
                holder.framCh.setImageResource(R.drawable.asset_bg12);
                break;
            case "12":
                holder.framCh.setImageResource(R.drawable.asset_bg13);
                break;
            case "13":
                holder.framCh.setImageResource(R.drawable.asset_bg14);
                break;
            case "14":
                holder.framCh.setImageResource(R.drawable.asset_bg15);
                break;*/
        }

        if (operatorAccess("CH_MOD") ||
                operatorAccess("CH_SUP") ||
                operatorAccess("CH_EQUIP")){
            holder.cardView_ch.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, ChambreDetailActivity.class);
                    intent.putExtra(GlobalConstante.CHAMBRE_OBJECT_KEY, entity);
                    context.startActivity(intent);
                }
            });
        }

    }

    @Override
    public int getItemCount() {
        return colChambreListe.size();
    }

    @Override
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }


}

class ChambreListeViewHolder extends RecyclerView.ViewHolder {
    TextView ch_item_name, ch_item_module;
    ImageView framCh;
    CardView cardView_ch;
    public ChambreListeViewHolder(View itemView) {
        super(itemView);
        ch_item_name = itemView.findViewById(R.id.ch_item_name);
        ch_item_module = itemView.findViewById(R.id.ch_item_module);
        framCh = itemView.findViewById(R.id.framCh);
        cardView_ch = itemView.findViewById(R.id.cardView_ch);

    }

}
