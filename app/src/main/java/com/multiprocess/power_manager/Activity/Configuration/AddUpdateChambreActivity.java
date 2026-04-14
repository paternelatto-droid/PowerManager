package com.multiprocess.power_manager.Activity.Configuration;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalAction;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.GlobalFunction;

import java.util.Objects;

import co.ceryle.radiorealbutton.RadioRealButton;
import co.ceryle.radiorealbutton.RadioRealButtonGroup;


public class AddUpdateChambreActivity extends AppCompatActivity {

     EditText chambre_module;
     EditText chambre_syntaxe;
    EditText chambre_name;
     Spinner spinnerModule;
     Spinner spinnerSyntaxe;
    Button btSave;
    Toolbar toolbar;
    TextView header_titre;
    private  String position_bg = "0";
    ChambreReserv oChambre;
    ImageButton zoom_img_background;
    RecyclerView rvRadioRealButton;
    ImageView image_zoom;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        loadBunble();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_update_chambre);

        toolbar = findViewById(R.id.toolbar_add_update_ch);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        final RadioRealButton button1 = (RadioRealButton) findViewById(R.id.button1);
        final RadioRealButton button2 = (RadioRealButton) findViewById(R.id.button2);
        final RadioRealButton button3 = (RadioRealButton) findViewById(R.id.button3);
        final RadioRealButton button4 = (RadioRealButton) findViewById(R.id.button4);
        final RadioRealButton button5 = (RadioRealButton) findViewById(R.id.button5);
        final RadioRealButton button6 = (RadioRealButton) findViewById(R.id.button6);

        RadioRealButtonGroup group = (RadioRealButtonGroup) findViewById(R.id.group);

        image_zoom = findViewById(R.id.image_zoom);
        chambre_name = findViewById(R.id.chambre_name);
        chambre_syntaxe = findViewById(R.id.chambre_syntaxe);
        chambre_module = findViewById(R.id.chambre_module);
        //chambre_description = findViewById(R.id.chambre_description);
        spinnerModule = findViewById(R.id.spinnerModule);
        spinnerSyntaxe = findViewById(R.id.spinnerSyntaxe);
        header_titre = findViewById(R.id.header_titre);
        btSave = findViewById(R.id.btSave);
        zoom_img_background = findViewById(R.id.zoom_img_background);

        group.setOnClickedButtonListener(new RadioRealButtonGroup.OnClickedButtonListener() {
            @Override
            public void onClickedButton(RadioRealButton button, int position) {
                //Toast.makeText(AddUpdateChambreActivity.this, "Clicked! Position: " + position, Toast.LENGTH_SHORT).show();
                position_bg = String.valueOf(position);

                //load image
                switch (position_bg) {
                    case "0":
                        image_zoom.setImageResource(R.drawable.asset_bg1);
                        break;
                    case "1":
                        image_zoom.setImageResource(R.drawable.asset_bg2);
                        break;
                    case "2":
                        image_zoom.setImageResource(R.drawable.asset_bg3);
                        break;
                    case "3":
                        image_zoom.setImageResource(R.drawable.asset_bg4);
                        break;
                    case "4":
                        image_zoom.setImageResource(R.drawable.asset_bg5);
                        break;
                    case "5":
                        image_zoom.setImageResource(R.drawable.asset_bg6);
                        break;
                    case "6":
                        image_zoom.setImageResource(R.drawable.asset_bg7);
                        break;
                    case "7":
                        image_zoom.setImageResource(R.drawable.asset_bg8);
                        break;
                    case "8":
                        image_zoom.setImageResource(R.drawable.asset_bg9);
                        break;
                    case "9":
                        image_zoom.setImageResource(R.drawable.asset_bg10);
                        break;
            /*case "10":
                image_zoom.setImageResource(R.drawable.asset_bg11);
                break;
            case "11":
                image_zoom.setImageResource(R.drawable.asset_bg12);
                break;
            case "12":
                image_zoom.setImageResource(R.drawable.asset_bg13);
                break;
            case "13":
                image_zoom.setImageResource(R.drawable.asset_bg14);
                break;
            case "14":
                image_zoom.setImageResource(R.drawable.asset_bg15);
                break;*/
                }
            }
        });

      /*  rvRadioRealButton = findViewById(R.id.rvRadioRealButton);
        rvRadioRealButton.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,true));
        RadioRealButtonAdapter radioRealButtonAdapter = new RadioRealButtonAdapter(this);
        rvRadioRealButton.setAdapter(radioRealButtonAdapter);
*/
        if (Objects.equals(getIntent().getStringExtra("action"), "MAJ")){
             header_titre.setText(oChambre.getNomCh());
            chambre_name.setText(oChambre.getNomCh());
            GlobalAction.chargerModule_Syntaxe(AddUpdateChambreActivity.this,chambre_module,spinnerModule,chambre_syntaxe,spinnerSyntaxe,oChambre.getIdMod(),oChambre.getIdSyntaxe(),"MAJ");
            //GlobalAction.chargerModule(AddUpdateChambreActivity.this,chambre_module,spinnerModule,oChambre.getIdMod(),"MAJ");
            //GlobalAction.chargerSyntaxe(AddUpdateChambreActivity.this,chambre_syntaxe,spinnerSyntaxe,oChambre.getIdSyntaxe(),"MAJ");

            group.setPosition(Integer.valueOf(oChambre.getDescription()));
            switch (oChambre.getDescription()) {
                case "0":
                    image_zoom.setImageResource(R.drawable.asset_bg1);
                    break;
                case "1":
                    image_zoom.setImageResource(R.drawable.asset_bg2);
                    break;
                case "2":
                    image_zoom.setImageResource(R.drawable.asset_bg3);
                    break;
                case "3":
                    image_zoom.setImageResource(R.drawable.asset_bg4);
                    break;
                case "4":
                    image_zoom.setImageResource(R.drawable.asset_bg5);
                    break;
                case "5":
                    image_zoom.setImageResource(R.drawable.asset_bg6);
                    break;
                case "6":
                    image_zoom.setImageResource(R.drawable.asset_bg7);
                    break;
                case "7":
                    image_zoom.setImageResource(R.drawable.asset_bg8);
                    break;
                case "8":
                    image_zoom.setImageResource(R.drawable.asset_bg9);
                    break;
                case "9":
                    image_zoom.setImageResource(R.drawable.asset_bg10);
                    break;
            /*case "10":
                image_zoom.setImageResource(R.drawable.asset_bg11);
                break;
            case "11":
                image_zoom.setImageResource(R.drawable.asset_bg12);
                break;
            case "12":
                image_zoom.setImageResource(R.drawable.asset_bg13);
                break;
            case "13":
                image_zoom.setImageResource(R.drawable.asset_bg14);
                break;
            case "14":
                image_zoom.setImageResource(R.drawable.asset_bg15);
                break;*/
            }
        }else{
            GlobalAction.chargerModule_Syntaxe(AddUpdateChambreActivity.this,chambre_module,spinnerModule,chambre_syntaxe,spinnerSyntaxe,0,"","AJO");
            //GlobalAction.chargerModule(AddUpdateChambreActivity.this,chambre_module,spinnerModule,0,"AJO");
            //GlobalAction.chargerSyntaxe(AddUpdateChambreActivity.this,chambre_syntaxe,spinnerSyntaxe,"","AJO");
        }

        
        chambre_module.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spinnerModule.performClick();
            }
        });

       chambre_syntaxe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spinnerSyntaxe.performClick();
            }
        });
        btSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isValid()) {
                    openDialog();
                }else {
                    Toast.makeText(AddUpdateChambreActivity.this, "Champs obligatoire", Toast.LENGTH_SHORT).show();
                }
            }
        });

        zoom_img_background.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Dialog dialog=new Dialog(AddUpdateChambreActivity.this);
                dialog.setCancelable(false);
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                dialog.setContentView(R.layout.dialog_zoom_image);
                zoomImage(dialog);
                ImageButton close_btn = dialog.findViewById(R.id.close_btn);
                close_btn.setOnClickListener(new View.OnClickListener(){
                    @Override
                    public void onClick(View view){
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }
        });

    }

    void zoomImage(Dialog dialog) {
        ImageView image_zoom = dialog.findViewById(R.id.image_zoom);

        switch (position_bg) {
            case "0":
                image_zoom.setImageResource(R.drawable.asset_bg1);
                break;
            case "1":
                image_zoom.setImageResource(R.drawable.asset_bg2);
                break;
            case "2":
                image_zoom.setImageResource(R.drawable.asset_bg3);
                break;
            case "3":
                image_zoom.setImageResource(R.drawable.asset_bg4);
                break;
            case "4":
                image_zoom.setImageResource(R.drawable.asset_bg5);
                break;
            case "5":
                image_zoom.setImageResource(R.drawable.asset_bg6);
                break;
            case "6":
                image_zoom.setImageResource(R.drawable.asset_bg7);
                break;
            case "7":
                image_zoom.setImageResource(R.drawable.asset_bg8);
                break;
            case "8":
                image_zoom.setImageResource(R.drawable.asset_bg9);
                break;
            case "9":
                image_zoom.setImageResource(R.drawable.asset_bg10);
                break;
            /*case "10":
                image_zoom.setImageResource(R.drawable.asset_bg11);
                break;
            case "11":
                image_zoom.setImageResource(R.drawable.asset_bg12);
                break;
            case "12":
                image_zoom.setImageResource(R.drawable.asset_bg13);
                break;
            case "13":
                image_zoom.setImageResource(R.drawable.asset_bg14);
                break;
            case "14":
                image_zoom.setImageResource(R.drawable.asset_bg15);
                break;*/
        }
    }
    public boolean isValid(){
        return !chambre_name.getText().toString().isEmpty() && !chambre_syntaxe.getText().toString().isEmpty() && !chambre_module.getText().toString().trim().isEmpty();
    }

    private void openDialog(){
        final Dialog dialog=new Dialog(AddUpdateChambreActivity.this);
        dialog.setCancelable(false);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.dialog_custom);
        TextView dialogTitle=dialog.findViewById(R.id.dialogTitle);
        dialogTitle.setText("Enregistrer");
        TextView dialogContent=dialog.findViewById(R.id.dialogContent);
        dialogContent.setText("Voulez vous effectuer cet enregistrement ?");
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

                if (Objects.equals(getIntent().getStringExtra("action"), "MAJ")){
                    GlobalAction.updateChambre(AddUpdateChambreActivity.this,1,0,chambre_name,position_bg,oChambre.getIdCh(), GlobalFunction.now(), GlobalFunction.now());
                }else{
                    GlobalAction.saveChambre(AddUpdateChambreActivity.this,1,0,chambre_name,position_bg);
                }
                dialog.dismiss();

            }
        });
        dialog.show();

    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if(item.getItemId()==android.R.id.home)
        {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
    void loadBunble(){
        //chambre
        // receiving our object
        oChambre = (ChambreReserv) getIntent().getSerializableExtra(GlobalConstante.CHAMBRE_OBJECT_KEY);
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onDestroy() {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(this);
        SharedPreferences.Editor editor = preferences.edit();
        editor.clear();
        editor.commit();
        super.onDestroy();
    }

}