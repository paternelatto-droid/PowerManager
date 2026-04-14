package com.multiprocess.power_manager.BottomSheet;

import static com.multiprocess.power_manager.Utils.GlobalConstante.outputFormatter_date_hour;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.multiprocess.power_manager.R;
import com.github.florent37.singledateandtimepicker.SingleDateAndTimePicker;
import com.github.florent37.singledateandtimepicker.dialog.SingleDateAndTimePickerDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.util.Date;

public class Home_Reservation_Sheet extends BottomSheetDialogFragment {

    public String _entree, _sortie,_action;
    public EditText reser_date_sortie, reser_date_entree;
    Context _context;


    public Home_Reservation_Sheet(Context cnt) {
        _context = cnt;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        final View v = inflater.inflate(R.layout.bottomsheet_reservation, container, false);
/**/

        reser_date_entree = v.findViewById(R.id.reser_date_entree);
        reser_date_sortie = v.findViewById(R.id.reser_date_sortie);

        reser_date_entree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new SingleDateAndTimePickerDialog.Builder(_context)
                        //.bottomSheet()
                        //.curved()
                        //.stepSizeMinutes(15)
                        //.displayHours(false)
                        //.displayMinutes(false)
                        //.todayText("aujourd'hui")
                        .displayListener(new SingleDateAndTimePickerDialog.DisplayListener() {
                            @Override
                            public void onDisplayed(SingleDateAndTimePicker picker) {
                                // Retrieve the SingleDateAndTimePicker
                            }
                        })
                        .title("Date entrée")
                        .listener(new SingleDateAndTimePickerDialog.Listener() {
                            @Override
                            public void onDateSelected(Date date) {
                                final StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append(outputFormatter_date_hour.format(date)).append("\n");

                                reser_date_entree.setText(stringBuilder.toString());
                            }
                        }).display();
            }
        });

        /*if (_action.equals("MOD")){
            reser_date_entree.setText(_entree);
            reser_date_sortie.setText(_sortie);
        }*/

        return v;
    }
}
