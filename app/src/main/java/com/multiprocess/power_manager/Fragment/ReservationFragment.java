package com.multiprocess.power_manager.Fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.Adapter.ReservationAdapter;
import com.multiprocess.power_manager.ModelData.ChambreReservS;
import com.multiprocess.power_manager.ModelData.ReservationS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionReserv;
import com.multiprocess.power_manager.Utils.serviceUtils;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ReservationFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ReservationFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private Handler handler = new Handler();
    private String mParam1;
    private String mParam2;
    RecyclerView mRecyclerView;
    ChambreReservS colChambreReserv;
    ReservationAdapter reservationAdapter;
    TextView title_appart_reserv,date_entree,date_sortie;

    ProgressBar progressbar_list_reserv;
    TextView placeholder_list_reserv;

    public ReservationFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment ReservationFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static ReservationFragment newInstance(String param1, String param2) {
        ReservationFragment fragment = new ReservationFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_reservation, container, false);

        progressbar_list_reserv = v.findViewById(R.id.progressbar_list_reserv);
        placeholder_list_reserv = v.findViewById(R.id.placeholder_list_reserv);

        mRecyclerView = v.findViewById(R.id.recyclerView_reservation);
        mRecyclerView.setHasFixedSize(true);

        chargerReservation();
   return v;
    }

    private  void  chargerReservation(){
       // pDialog = serviceUtils.showProgressDialog(getActivity(),"Chargement en cour...");

        new ReservationS.getReservation(getActivity(), new OnEventCollectionReserv() {

            @Override
            public void onSuccessResponse(ReservationS col) {
                mRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity(),LinearLayoutManager.VERTICAL,true));
                reservationAdapter = new ReservationAdapter(getActivity(),col);
                mRecyclerView.setAdapter(reservationAdapter);


                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        progressbar_list_reserv.setVisibility(View.GONE);
                    }
                };
                handler.postDelayed(r, 500);
            }

            @Override
            public void onErrorResponse(VolleyError col) {
                placeholder_list_reserv.setVisibility(View.VISIBLE);
                placeholder_list_reserv.setText("Une erreur c'est produite lors du chargement");

                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        progressbar_list_reserv.setVisibility(View.GONE);
                    }
                };
                handler.postDelayed(r, 500);
                serviceUtils.volleyError(getActivity(),col);
            }

            @Override
            public void onErrorResponse(Exception e) {
                placeholder_list_reserv.setVisibility(View.VISIBLE);
                placeholder_list_reserv.setText("Une exeption non gérée c'est produite !!!");

                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        progressbar_list_reserv.setVisibility(View.GONE);
                    }
                };
                handler.postDelayed(r, 500);

            }
        });
    }


}