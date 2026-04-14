package com.multiprocess.power_manager.Adapter;

import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.Reservation;
import com.multiprocess.power_manager.ModelData.ReservationS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.GlobalFunction;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class ReservationAdapter extends RecyclerView.Adapter<ReservationViewHolder>{
    Context context;
    DatePickerDialog picker;
    static Boolean isEtat = null;
    static SharedPreferences sharedpreferences ;
    public final ReservationS colReservation;
    EditText reser_date_entree;
    EditText reser_date_sortie;
    public String _date;

    Date date1,date2 = null;

    public ReservationAdapter(Context act, ReservationS col) {
        this.context = act;
        this.colReservation = col;
    }

    @NonNull
    @Override
    public ReservationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_item_reservation,
                parent, false);
        return new ReservationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReservationViewHolder holder, int position) {
        Random rnd = new Random();
        int currentColor = Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
        //int currentColor = Color.parseColor(GlobalConstante.mColorsFull[position]);
            holder.cvLogoEquip.setCardBackgroundColor(currentColor);

        holder.tvReservName.setText(String.valueOf(colReservation.get(position).getNomCh()));

        //********
        try {
            date1 = GlobalConstante.df.parse(colReservation.get(position).getDateEntree());
            assert date1 != null;
            //************
            date2 = GlobalConstante.df.parse(colReservation.get(position).getDateSortie());
            assert date2 != null;

            holder.tvReservPeriode.setText("Du "+ GlobalConstante.outputFormatter1.format(date1)+" Au "+ GlobalConstante.outputFormatter1.format(date2));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        if (operatorAccess("RES_MOD")){
            clickOpenUpdateReserv(holder,position, GlobalConstante.outputFormatter2.format(date1), GlobalConstante.outputFormatter2.format(date2));
        }
        if (operatorAccess("RES_SUP")){
            clickLongReservation(holder,colReservation.get(position),position);
        }
    }

    void clickLongReservation(ReservationViewHolder holder, Reservation o, int position){
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                openDialog(o.getIdReserv(),position);
                return false;
            }
        });
    }

    private void clickOpenUpdateReserv(ReservationViewHolder holder,int position,String dateEntree,String dateSortie){
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialogReservUpdate(colReservation.get(position),dateEntree,dateSortie);
            }
        });
    }

    public void showDialogReservUpdate(Reservation oReservation,String dateEntree,String dateSortie) {
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.bottomsheet_reservation);
        dialog.setCancelable(false);

       TextView title_reservation = dialog.findViewById(R.id.title_reservation);
        reser_date_entree = dialog.findViewById(R.id.reser_date_entree);
        reser_date_entree.setFocusable(true);
        reser_date_entree.setFocusableInTouchMode(true);
        reser_date_sortie = dialog.findViewById(R.id.reser_date_sortie);

        title_reservation.setText(oReservation.getNomCh());
        reser_date_entree.setText(dateEntree);
        reser_date_sortie.setText(dateSortie);

        reser_date_entree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showCalandar(reser_date_entree);
            }

        });

        reser_date_sortie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               showCalandar(reser_date_sortie);
            }

        });

        dialog.findViewById(R.id.btn_save_reserv).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!reser_date_entree.getText().toString().trim().isEmpty() &&
                        !reser_date_sortie.getText().toString().trim().isEmpty()){
                    updateReservation(dialog,oReservation);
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

    void showCalandar(EditText editText1){
        final Calendar cldr = Calendar.getInstance();
        int day = cldr.get(Calendar.DAY_OF_MONTH);
        int month = cldr.get(Calendar.MONTH);
        int year = cldr.get(Calendar.YEAR);
        // date picker dialog
        picker = new DatePickerDialog(context,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        _date = year+ "-" + (monthOfYear + 1) + "-" + dayOfMonth;
                        showTimePicker(editText1);
                    }
                }, year, month, day);
        picker.show();
    }
    void showTimePicker(EditText editText){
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
                editText.setText(_date+" "+simpleDateFormat.format(currentTime.getTime()));
            }
        }, heure, min, true);
        timePickerDialog.show();
    }

    void updateReservation(Dialog dialog,Reservation o){
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(context,"Mise à jour en cours...");
        new ReservationS.putReservation(context, o.getIdReserv(), o.getIdCh(), o.getIdClient(),reser_date_entree.getText().toString().trim(),reser_date_sortie.getText().toString().trim(), "O", GlobalFunction.now(), GlobalConstante.op.getIdUtil(),"", new OnEventListener() {
            @Override
            public void onSuccess(Object object) {
                //reponse
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        // after 2 seconds
                        if (GlobalFunction.pDialog.isShowing())
                            GlobalFunction.pDialog.dismiss();

                        if (dialog.isShowing())
                            dialog.dismiss();

                        Toast.makeText(context, "Mise à jour effectué avec succès", Toast.LENGTH_LONG).show();

                    }
                }, 2000); // 2 seconds
            }

            @Override
            public void onSuccessObject(JSONObject object) {

            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {

            }

            @Override
            public void onError(VolleyError error) {
                // after 2 seconds
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();
                serviceUtils.volleyError(context, error);
            }
        });

    }

    private void openDialog(int idReserv,int position){
        final Dialog dialog=new Dialog(context);
        dialog.setCancelable(false);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.dialog_custom);
        TextView dialogTitle=dialog.findViewById(R.id.dialogTitle);
        dialogTitle.setText(colReservation.get(position).getNomCh());
        TextView dialogContent=dialog.findViewById(R.id.dialogContent);
        dialogContent.setText("Voulez vous supprimer cette réservation ?");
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
                deleteReservation(idReserv,position);
                dialog.dismiss();

            }

        });
        dialog.show();

    }

    private void deleteReservation(int idReserv,int position) {
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(context,"Suppression en cours...");
        new ReservationS.deleteReservation(context, idReserv, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();

                removeItem(position);

                Toast.makeText(context, "Mise à jour effectué avec succès", Toast.LENGTH_LONG).show();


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

    @Override
    public int getItemCount() {
        return colReservation.size();
    }

    @Override
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }

    public void removeItem(int position) {
        colReservation.remove(position);
        notifyDataSetChanged();
    }
    public Reservation getEntity(int adapterPosition) {
        return colReservation.get(adapterPosition);
    }

}

class ReservationViewHolder extends RecyclerView.ViewHolder {
    public TextView tvReservPeriode,tvReservName;
    ImageView imgReservAppart;
    CardView cvReservation,cvLogoEquip;


    public ReservationViewHolder(View itemView) {
        super(itemView);

        cvReservation = itemView.findViewById(R.id.cvReservation);
        cvLogoEquip = itemView.findViewById(R.id.cvLogoEquip);
        imgReservAppart = itemView.findViewById(R.id.imgReservAppart);
        tvReservName = itemView.findViewById(R.id.tvReservName);
        tvReservPeriode = itemView.findViewById(R.id.tvReservPeriode);

    }

}
