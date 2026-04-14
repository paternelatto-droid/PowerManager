package com.multiprocess.power_manager.ModelData;

import static com.multiprocess.power_manager.Utils.GlobalConstante.colTypeTraitement;

import android.content.Context;

import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionTypeTraitement;

import java.util.ArrayList;

public class TypeTraitementS extends ArrayList<TypeTraitement> {
    static Context context;
    static OnEventCollectionTypeTraitement mCallBack;

    public static class getTypeTraitement {
        public getTypeTraitement(Context cntx, OnEventCollectionTypeTraitement onEventCollection) {
            context = cntx;
            mCallBack = onEventCollection;
            chargerAllTypeTraitement();
        }
        private void chargerAllTypeTraitement() {
            colTypeTraitement.clear();
            colTypeTraitement.add(new TypeTraitement(1,"Type 1"));
            colTypeTraitement.add(new TypeTraitement(2,"Type 2"));


        }
    }
}
