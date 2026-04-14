package com.multiprocess.power_manager.Fragment;

import static com.multiprocess.power_manager.Utils.GlobalConstante.colOpAccess;
import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import com.multiprocess.power_manager.Activity.Account.LoginActivity;
import com.multiprocess.power_manager.Activity.Account.ResetPasswordActivity;
import com.multiprocess.power_manager.Activity.Configuration.SoicieteActivity;
import com.multiprocess.power_manager.Activity.Configuration.UpdateProfilActivity;
import com.multiprocess.power_manager.Activity.ConfigurationActivity;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.PreferenceManager;

public class SettingFragment extends Fragment {

    TextView openConfig;

    public SettingFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_setting, container, false);

        TextView  userName = v.findViewById(R.id.userName);
        TextView  userEmail = v.findViewById(R.id.userEmail);
        userName.setText(GlobalConstante.op.getNomUtil()+" "+ GlobalConstante.op.getPrenomUtil());
        userEmail.setText(GlobalConstante.op.getLogin());

        openConfig(v);

        v.findViewById(R.id.openUpdatePassword).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getContext(), ResetPasswordActivity.class));
            }
        });

        v.findViewById(R.id.openUpdateProfil).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getContext(), UpdateProfilActivity.class));
            }
        });

        v.findViewById(R.id.btDeconnexion).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openDialog();
            }
        });


    return v;
    }
    private void openDialog(){
        final Dialog dialog=new Dialog(requireContext());
        dialog.setCancelable(false);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.dialog_custom);
        TextView dialogTitle = dialog.findViewById(R.id.dialogTitle);
        dialogTitle.setVisibility(View.GONE);
        TextView dialogContent = dialog.findViewById(R.id.dialogContent);
        dialogContent.setText("Souhaitez vous vous déconnecter ?");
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

                SharedPreferences settings = getContext().getSharedPreferences(GlobalConstante.MyPREFERENCES, Context.MODE_PRIVATE);
                settings.edit().clear().commit();
                colOpAccess.clear();
                PreferenceManager loginPref = new PreferenceManager(getContext());
                loginPref.setIsLoggedIn(false);

                // starting mainactivity after
                // clearing values in shared preferences.
                Intent i = new Intent(getActivity(), LoginActivity.class);
                startActivity(i);
                getActivity().finish();

                dialog.dismiss();

            }
        });
        dialog.show();

    }


    void openConfig(View v){
        if (!operatorAccess("LT_CH") ||
                !operatorAccess("LT_MODULE") ||
                !operatorAccess("LT_SYNT") ||
                !operatorAccess("LT_UTIL")
        ){
            v.findViewById(R.id.openConfigHead).setVisibility(View.GONE);
            v.findViewById(R.id.openConfig).setVisibility(View.GONE);
        }
        if (!operatorAccess("SOT")){
            v.findViewById(R.id.openSocieteHead).setVisibility(View.GONE);
            v.findViewById(R.id.openSociete).setVisibility(View.GONE);
        }

        v.findViewById(R.id.openConfig).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), ConfigurationActivity.class);
                startActivity(intent);
            }
        });

        v.findViewById(R.id.openSociete).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getContext(), SoicieteActivity.class));
            }
        });

    }

}