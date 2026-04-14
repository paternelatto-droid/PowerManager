package com.multiprocess.power_manager.Adapter;

import static com.multiprocess.power_manager.Utils.GlobalAction.completion;
import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.ModelData.ChambreReservS;
import com.multiprocess.power_manager.ModelData.ReservationS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalAction;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.GlobalFunction;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.OnEvent.OnRefreshViewListner;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.github.florent37.singledateandtimepicker.dialog.DoubleDateAndTimePickerDialog;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {
    SimpleDateFormat simpleDateLocaleFormat;
    DoubleDateAndTimePickerDialog.Builder doubleBuilder;
    private Activity context;
    ChambreReservS colChambreReserv = new ChambreReservS();
    ChambreReservS colEquipement = new ChambreReservS();
    DatePickerDialog picker;

    public String _dateEntree, _dateSortie,_heureEntree,_heureSortie;
    EditText reser_date_entree;
    EditText reser_date_sortie;
    ChambreReservS colEqipementParChambre;
    private OnRefreshViewListner mRefreshListner;

    public MyAdapter(Activity act, ChambreReservS col) {
        this.context = act;
        GlobalConstante.activityGeneral = act;
        mRefreshListner = (OnRefreshViewListner)act;
       // colChambreReserv = col;
        for (ChambreReserv och:col){
            if (och.getEstChambre().equals("O") ){
                if (och.getIdChParent()==0){
                    colChambreReserv.add(och);
                }
            }else {
                colEquipement.add(och);
            }
        }

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.adapter_item_chambre, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        switch (colChambreReserv.get(position).getDescription()) {
            case "0":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg1);
                break;
            case "1":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg2);
                break;
            case "2":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg3);
                break;
            case "3":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg4);
                break;
            case "4":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg5);
                break;
            case "5":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg6);
                break;
            case "6":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg7);
                break;
            case "7":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg8);
                break;
            case "8":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg9);
                break;
            case "9":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg10);
                break;
            /*case "10":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg11);
                break;
            case "11":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg12);
                break;
            case "12":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg13);
                break;
            case "13":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg14);
                break;
            case "14":
                holder.imageView_bg.setImageResource(R.drawable.asset_bg15);
                break;*/
        }

        holder.tvName.setText(colChambreReserv.get(position).getNomCh());

        loadReservationNext(holder,position);

        switch (colChambreReserv.get(position).getEtat()) {
            case "O":
                holder.chambreEtteint.setVisibility(View.GONE);
                holder.chambreIconEnCours.setVisibility(View.GONE);
                holder.chambreTextAllumer.setVisibility(View.VISIBLE);
                holder.cv_three_etat.setCardBackgroundColor(context.getColor(R.color.etat_allumer));
                break;
            case "N":
                holder.chambreAllumer.setVisibility(View.GONE);
                holder.chambreIconEnCours.setVisibility(View.GONE);
                holder.chambreTextEtteint.setVisibility(View.VISIBLE);
                holder.cv_three_etat.setCardBackgroundColor(context.getColor(R.color.etat_etteint));
                break;
            case "E":
                holder.chambreEtteint.setVisibility(View.GONE);
                holder.chambreAllumer.setVisibility(View.GONE);
                holder.cv_three_etat.setCardBackgroundColor(context.getColor(R.color.etat_intermediaire));
                break;
        }

        if (operatorAccess("ACT_CH")){
            holder.cv_three_etat.setClickable(false);
            Gson gson = new Gson();
            Log.v("colChambreReserv",gson.toJson(colChambreReserv));
            clickButton(holder,colChambreReserv.get(position));
        }else{
            holder.cv_three_etat.setClickable(false);
           // Toast.makeText(context, "Access Denied !", Toast.LENGTH_SHORT).show();
        }
        /*if (GlobalConstante.op.getIdProfil().equals(GlobalConstante._administrateur)){
            //administrateur
            holder.cv_three_etat.setClickable(false);
        }else if (GlobalConstante.op.getIdProfil().equals(GlobalConstante._superviseur)){
            holder.cv_three_etat.setClickable(false);
            clickButton(holder,colChambreReserv.get(position));
        }else{
            //utlisateur
            holder.cv_three_etat.setClickable(false);
        }*/


         loadEquipement(holder,position);
    }

    @Override
    public int getItemCount() {
        return colChambreReserv.size();
    }

    void loadReservationNext(MyViewHolder holder,int position){
        Date dateEntree,dateSortie ;
        if (colChambreReserv.get(position).getDateEntree() != null || colChambreReserv.get(position).getDateSortie() != null){
            try {
                dateEntree = GlobalConstante.df.parse(colChambreReserv.get(position).getDateEntree());
                dateSortie = GlobalConstante.df.parse(colChambreReserv.get(position).getDateSortie());
                assert dateEntree != null && dateSortie != null;
                holder.tv_periode_reserv.setText("Du "+ GlobalConstante.outputFormatter_date_hour.format(dateEntree)+" \nAu "+ GlobalConstante.outputFormatter_date_hour.format(dateSortie));
           } catch (ParseException e) {
                Log.v("ParseException",e.getMessage());
            }
        }
    }
    void loadEquipement(MyViewHolder holder0,int position){
        //*** Load equipement
        colEqipementParChambre = new ChambreReservS();
        for (ChambreReserv o: colEquipement){
            if (colChambreReserv.get(position).getIdCh().equals(o.getIdChParent())){
                colEqipementParChambre.add(o);
            }
        }

        holder0.rvEquipement.setLayoutManager(new LinearLayoutManager(context,LinearLayoutManager.HORIZONTAL,false));
        EquipementAdapter equipementAdapter = new EquipementAdapter(context,colEqipementParChambre,colChambreReserv.get(position));
        holder0.rvEquipement.setAdapter(equipementAdapter);


    }

    private void clickButton(MyViewHolder holder, ChambreReserv oChambre){
        holder.cv_three_etat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (oChambre.getEtat().equals("O")){
                    //etteindre
                    openDialogSendSMS(holder,oChambre,oChambre.getNomCh(),R.string.dialog_message_etteindre);
                }else if (oChambre.getEtat().equals("N")){
                    openDialogSendSMS(holder,oChambre,oChambre.getNomCh(),R.string.dialog_message_allumer);
                }else if (oChambre.getEtat().equals("E")){
                   // popup_menu(v,holder,oChambre);
                    popup(v,holder,oChambre);
                    //  openDialogSendSMS(holder,oChambre,oChambre.getNomCh(),R.string.dialog_message_intermediaire);
                }
            }
        });
    }

    private void openDialogSendSMS(MyViewHolder holder, ChambreReserv oChambre,String textDialogTitle,int textDialogContent){
        final Dialog dialog=new Dialog(context);
        dialog.setCancelable(false);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.dialog_custom);
        TextView dialogTitle=dialog.findViewById(R.id.dialogTitle);
        dialogTitle.setText(textDialogTitle);
        TextView dialogContent=dialog.findViewById(R.id.dialogContent);
        dialogContent.setText(context.getResources().getString(textDialogContent)+" appartement ?");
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
                functionSendSMS(oChambre);
                dialog.dismiss();

            }
        });
        dialog.show();

    }


    private void functionSendSMS(ChambreReserv oChambre) {
       if (oChambre.getEtat().equals("O")){
            // Etat est Allumer(ON) et on veux éteindre(OFF)
           Log.v("typeTraitement",String.valueOf(oChambre.getTypeTraitement()));
            GlobalAction.SendSMS(mRefreshListner,context,oChambre,(oChambre.getTypeTraitement() == 2) ? oChambre.getNumSerie()+ completion(oChambre.getSynOff(),oChambre.getMaxCom(),oChambre.getNomCh()) : oChambre.getCmdOFF(),oChambre.getNumeroPuce());
           etteindreEquipementAppart(oChambre);
       }else if (oChambre.getEtat().equals("N")){
            // Etat est éteindre(OFF) et on veux Allumer(ON)
            calandarToReservation(oChambre);
        }else if (oChambre.getEtat().equals("E")){
           // Etat intermediaire(E) et on veux chcker état sur le module(ON/OFF)
           //GlobalAction.SendSMS(mRefreshListner,context,oChambre,oChambre.getCmdCHECK(),oChambre.getNumeroPuce());
           //popup_menu(holder,oChambre);
       }
    }

    @SuppressLint("RestrictedApi")
    void popup_menu(MyViewHolder holder,ChambreReserv oChambre){
        //Creating the instance of PopupMenu
        PopupMenu popup = new PopupMenu(context,holder.cv_three_etat);
        //Inflating the Popup using xml file
        popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());

        //registering popup with OnMenuItemClickListener
        popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            public boolean onMenuItemClick(MenuItem item) {
                if(item.getItemId() == R.id.pAllumer)
                {
                    GlobalAction.SendSMS(mRefreshListner,context,oChambre,oChambre.getCmdON(),oChambre.getNumeroPuce());
                }else if(item.getItemId() == R.id.pCheck){
                    GlobalAction.SendSMS(mRefreshListner,context,oChambre,oChambre.getCmdCHECK(),oChambre.getNumeroPuce());
                }else if(item.getItemId() == R.id.pEtteindre){
                    GlobalAction.SendSMS(mRefreshListner,context,oChambre,oChambre.getCmdOFF(),oChambre.getNumeroPuce());
                    etteindreEquipementAppart(oChambre);
                }
                return true;
            }
        });
        popup.show();
    }
    @SuppressLint("RestrictedApi")
    void popup(View view,MyViewHolder holder,ChambreReserv oChambre){
        Context wrapper = new ContextThemeWrapper(context, R.style.popup);
        MenuBuilder menuBuilder =new MenuBuilder(context);
        MenuInflater inflater = new MenuInflater(context);
        inflater.inflate(R.menu.popup_menu, menuBuilder);
        MenuPopupHelper optionsMenu = new MenuPopupHelper(wrapper, menuBuilder, view);
        optionsMenu.setForceShowIcon(true);

        // Set Item Click Listener
        menuBuilder.setCallback(new MenuBuilder.Callback() {
            @Override
            public boolean onMenuItemSelected(@NonNull MenuBuilder menu, @NonNull MenuItem item) {
                if(item.getItemId() == R.id.pAllumer)
                {
                    GlobalAction.SendSMS(mRefreshListner,context,oChambre,oChambre.getCmdON(),oChambre.getNumeroPuce());
                }else if(item.getItemId() == R.id.pCheck){
                    GlobalAction.SendSMS(mRefreshListner,context,oChambre,oChambre.getCmdCHECK(),oChambre.getNumeroPuce());
                }else if(item.getItemId() == R.id.pEtteindre){
                    GlobalAction.SendSMS(mRefreshListner,context,oChambre,oChambre.getCmdOFF(),oChambre.getNumeroPuce());
                    etteindreEquipementAppart(oChambre);
                }
                return true;
            }

            @Override
            public void onMenuModeChange(MenuBuilder menu) {}
        });


        // Display the menu
        optionsMenu.show();
    }

    private void etteindreEquipementAppart(ChambreReserv oCh) {
        for (ChambreReserv o: colEquipement){
            if (oCh.getIdCh().equals(o.getIdChParent())){
                GlobalAction.SendSMS(mRefreshListner,context,o,(o.getTypeTraitement() == 2) ? o.getNumSerie()+ completion(o.getSynOff(),o.getMaxCom(),o.getNomCh()) : o.getCmdOFF(),o.getNumeroPuce());
            }
        }
 }

    public void calandarToReservation(ChambreReserv o) {
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.bottomsheet_reservation);
        dialog.setCancelable(false);

        reser_date_entree = dialog.findViewById(R.id.reser_date_entree);
        //  reser_time_entree = dialog.findViewById(R.id.reser_time_entree);
       reser_date_sortie = dialog.findViewById(R.id.reser_date_sortie);
       // reser_time_sortie = dialog.findViewById(R.id.reser_time_sortie);

        reser_date_entree.setText(GlobalFunction.now());

        reser_date_sortie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Calendar cldr = Calendar.getInstance();
                int day = cldr.get(Calendar.DAY_OF_MONTH);
                int month = cldr.get(Calendar.MONTH);
                int year = cldr.get(Calendar.YEAR);
                // date picker dialog
                picker = new DatePickerDialog(context,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                                _dateSortie = String.format("%d-%02d-%02d ", year,(monthOfYear + 1),dayOfMonth);
                                //_dateSortie = year+ "-" + (monthOfYear + 1) + "-" + dayOfMonth;
                                showTimePickerSortie();
                            }
                        }, year, month, day);
                picker.show();
            }

        });

        dialog.findViewById(R.id.btn_save_reserv).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!reser_date_entree.getText().toString().trim().isEmpty() &&
                        !reser_date_sortie.getText().toString().trim().isEmpty()){
                        saveReservation(dialog,o);
                }else{
                    Toast.makeText(context, "Champs obligatoire !", Toast.LENGTH_LONG).show();
                }
            }
        });

        dialog.findViewById(R.id.btn_annuler_reserv).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().getAttributes().windowAnimations = R.style.BottomSheetTheme;
        dialog.getWindow().setGravity(Gravity.BOTTOM);
    }

    void showTimePickerEntree(){
        Calendar currentTime = Calendar.getInstance();
        int heure = currentTime.get(Calendar.HOUR_OF_DAY);
        int min = currentTime.get(Calendar.MINUTE);
        TimePickerDialog timePickerDialog;
        timePickerDialog = new TimePickerDialog(context, new TimePickerDialog.OnTimeSetListener() {
            @Override
            public void onTimeSet(TimePicker view, int hour, int min) {
                currentTime.set(Calendar.HOUR_OF_DAY, hour);
                currentTime.set(Calendar.MINUTE, min);
                String myFormat = "HH:mm";
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(myFormat, Locale.FRANCE);
               // reser_time_entree.setText(simpleDateFormat.format(currentTime.getTime()));
                _heureEntree = simpleDateFormat.format(currentTime.getTime());
            }
        }, heure, min, true);
        timePickerDialog.show();
    }

    void showTimePickerSortie(){
        Calendar currentTime = Calendar.getInstance();
        int heure = currentTime.get(Calendar.HOUR_OF_DAY);
        int min = currentTime.get(Calendar.MINUTE);
        TimePickerDialog timePickerDialog;
        timePickerDialog = new TimePickerDialog(context, new TimePickerDialog.OnTimeSetListener() {
            @Override
            public void onTimeSet(TimePicker view, int hour, int min) {
                currentTime.set(Calendar.HOUR_OF_DAY, hour);
                currentTime.set(Calendar.MINUTE, min);
                String myFormat = "HH:mm";
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(myFormat, Locale.FRANCE);
                reser_date_sortie.setText(_dateSortie+" "+simpleDateFormat.format(currentTime.getTime()));
                //reser_time_sortie.setText(simpleDateFormat.format(currentTime.getTime()));
               // _heureSortie = simpleDateFormat.format(currentTime.getTime());
            }
        }, heure, min, true);
        timePickerDialog.show();
    }
    private void saveReservation(Dialog dialog,ChambreReserv oChambre) {
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(context,"Enregistrement en cours...");
        JSONObject params = new JSONObject();
        try {
            params.put("idReserv",0);
            params.put("idCh",oChambre.getIdCh());
            params.put("idClient",0);
            params.put("DateEntree",reser_date_entree.getText().toString());
            params.put("DateSortie",reser_date_sortie.getText().toString());
            params.put("etatReser","O");
            params.put("dateCreation", GlobalFunction.now());
            params.put("utilCrea", GlobalConstante.op.getIdUtil());
            params.put("observation","");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        new ReservationS.postReservation(context, params, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {

                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();

                if (dialog.isShowing())
                    dialog.dismiss();

                GlobalAction.SendSMS(mRefreshListner,context,oChambre,(oChambre.getTypeTraitement() == 2) ? oChambre.getNumSerie()+ completion(oChambre.getSynOn(),oChambre.getMaxCom(),oChambre.getNomCh()) : oChambre.getCmdON(),oChambre.getNumeroPuce());

                Toast.makeText(context,  "Enregistrement effectué avec succès ", Toast.LENGTH_LONG).show();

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
                serviceUtils.volleyError(context, error);

            }
        });
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView tvName,tv_periode_reserv,chambreTextAllumer,chambreTextEtteint;
        ImageView chambreAllumer,chambreEtteint,imageView_bg,chambreIconEnCours;
        RecyclerView rvEquipement;
        CardView cv_three_etat;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.tv_nomAppartement);
            tv_periode_reserv = itemView.findViewById(R.id.tv_periode_reserv);
            imageView_bg = itemView.findViewById(R.id.imageView_bg);
            rvEquipement = itemView.findViewById(R.id.rvEquipement_home);
            cv_three_etat = itemView.findViewById(R.id.cv_three_etat);
            chambreAllumer = itemView.findViewById(R.id.chambreAllumer);
            chambreIconEnCours = itemView.findViewById(R.id.chambreIconEnCours);
            chambreEtteint = itemView.findViewById(R.id.chambreEtteint);
            chambreTextAllumer = itemView.findViewById(R.id.chambreTextAllumer);
            chambreTextEtteint = itemView.findViewById(R.id.chambreTextEtteint);
        }
    }
}
