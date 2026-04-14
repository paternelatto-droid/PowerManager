package com.multiprocess.power_manager.Fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.Adapter.EquipementAdapter;
import com.multiprocess.power_manager.Adapter.MyAdapter;
import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.ModelData.ChambreReservS;
import com.multiprocess.power_manager.ModelData.SocieteS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionChambreReserv;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.GlobalFunction;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link HomeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class HomeFragment extends Fragment {


    private Handler sliderHandler = new Handler();
    EquipementAdapter equipementAdapter;
    RecyclerView mRecyclerView;
    TextView societe_name,societe_slogan,nombre_chambre,
            placeholder_chambre,placeholder_equip;
    ImageView societe_logo;
    Button refresh_all;
    ViewPager2  myViewPager2;
    ProgressBar progressbar_chambre,progressbar_equip;
    private Handler handler = new Handler();
TabLayout into_tab_layout;
    ChambreReservS colAllChambre = new ChambreReservS();
    ChambreReservS colChambreReserv = new ChambreReservS();
    ChambreReservS colEquip = new ChambreReservS();
    MyAdapter myAdapter;
    private int fakeSize;
    private int realSize;
    private int currentPosition;
    public HomeFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static HomeFragment newInstance(String param1, String param2) {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        /*args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);*/
        fragment.setArguments(args);
        return fragment;
    }

     @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            /*mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);*/
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_home, container, false);

        init(v);

        loadHeader();

       // chargerChambres();

        refreshButton();

    return v;
    }

    void init(View v){
        progressbar_chambre = v.findViewById(R.id.progressbar_chambre);
        placeholder_chambre = v.findViewById(R.id.placeholder_chambre);
        progressbar_equip = v.findViewById(R.id.progressbar_equip);
        placeholder_equip = v.findViewById(R.id.placeholder_equip);

        into_tab_layout = v.findViewById(R.id.into_tab_layout);
        myViewPager2 = v.findViewById(R.id.view_pager);
        societe_name = v.findViewById(R.id.societe_name);
        societe_slogan = v.findViewById(R.id.societe_slogan);
        societe_logo = v.findViewById(R.id.societe_logo);
        nombre_chambre = v.findViewById(R.id.nombre_chambre);
        refresh_all = v.findViewById(R.id.refresh_all);
        mRecyclerView = v.findViewById(R.id.rvEquipement);

    }
    void loadHeader(){
        String svgIconString = GlobalConstante.so.getImgLogo();
        societe_logo.setImageDrawable(GlobalFunction.convertStringToSvg(svgIconString));
        societe_name.setText(GlobalConstante.so.getNomSociete());
        societe_slogan.setText(GlobalConstante.so.getEmail());
    }

    private  void  chargerChambres(){
        colChambreReserv.clear();
        GlobalConstante.colChamb.clear();
        colAllChambre.clear();
        new ChambreReservS.getChambresReserv(getActivity(), new OnEventCollectionChambreReserv() {
           public void onSuccessResponse(ChambreReservS col) {
               GlobalConstante.colChamb = col;
               colAllChambre = col;
               if (col.isEmpty()){
                   placeholder_chambre.setVisibility(View.VISIBLE);
               }else{
                   int i=0;
                   for (ChambreReserv och:col){
                       if (och.getEstChambre().equals("O") ){
                           if (och.getIdChParent()==0){
                               i+=1;
                               colChambreReserv.add(och);
                           }
                       }
                   }
                   GlobalConstante._nbreChambre = colChambreReserv.size();
                   if (colChambreReserv.size()>1){
                       nombre_chambre.setText(colChambreReserv.size()+" appartements");
                   }else {
                       nombre_chambre.setText(colChambreReserv.size()+" appartement");
                   }

                    myAdapter = new MyAdapter(getActivity(),col);
                   myViewPager2.setAdapter(myAdapter);

                   load();

               }

               progressbar_chambre.setVisibility(View.GONE);
           }

            @Override
            public void onErrorResponse(VolleyError col) {
                placeholder_chambre.setVisibility(View.VISIBLE);
                placeholder_chambre.setText("Une erreur c'est produite lors du chargement. Recharger");

                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        progressbar_chambre.setVisibility(View.GONE);
                    }
                };
                handler.postDelayed(r, 500);
                serviceUtils.volleyError(getActivity(),col);
            }

            @Override
            public void onErrorResponse(Exception e) {
                placeholder_chambre.setVisibility(View.VISIBLE);
                placeholder_chambre.setText("Une exeption non gérée c'est produite !!!");

                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        progressbar_chambre.setVisibility(View.GONE);
                    }
                };
                handler.postDelayed(r, 500);

            }
        });

    }

    void chargerSociete(){
        new SocieteS.getSociete(requireActivity(), new OnEventListener() {

            @Override
            public void onSuccess(Object object) {
                loadHeader();
            }

            @Override
            public void onSuccessObject(JSONObject object) {
            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {
            }

            @Override
            public void onError(VolleyError error) {
                serviceUtils.volleyError(requireActivity(), error);
            }

        });
    }
    void load(){
       myViewPager2.setClipToPadding(false);
        myViewPager2.setClipChildren(false);
        myViewPager2.setOffscreenPageLimit(3);
        ((RecyclerView) myViewPager2.getChildAt(0)).setOverScrollMode(View.OVER_SCROLL_NEVER);
        CompositePageTransformer compositeTransformer = new CompositePageTransformer();
        compositeTransformer.addTransformer(new MarginPageTransformer(40));
        compositeTransformer.addTransformer(new ViewPager2.PageTransformer() {
            @Override
            public void transformPage(View page, float position) {
                float r = 1 - Math.abs(position);
                page.setScaleY(0.85f + r * 0.15f);
               // page.setScaleY(0.95f + r * 0.05f);
            }
        });
        myViewPager2.setPageTransformer(compositeTransformer);


        //indicator
        new TabLayoutMediator(into_tab_layout, myViewPager2,
                new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {}
                }).attach();

        if (!refresh_all.isEnabled())
            refresh_all.setEnabled(true);

    }


    private void refreshButton(){
         refresh_all.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                refresh_all.setEnabled(false);
                chargerSociete();
                chargerChambres();
            }
        });

    }


    @Override
    public void onPause() {
        super.onPause();
      //  LocalBroadcastManager.getInstance(requireActivity()).unregisterReceiver(new MySmsReceiver());
    }

    @Override
    public void onResume() {
        super.onResume();
        chargerChambres();
       // LocalBroadcastManager.getInstance(requireActivity()).registerReceiver(new MySmsReceiver(),new IntentFilter());
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
      //  LocalBroadcastManager.getInstance(requireActivity()).unregisterReceiver(new MySmsReceiver());
    }
}
