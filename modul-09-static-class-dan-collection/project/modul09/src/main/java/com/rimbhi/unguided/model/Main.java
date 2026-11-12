package com.rimbhi.unguided.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
       
        List<ModelResult> daftar = new ArrayList<>();
        daftar.add(new ModelResult("Logistic Regression", 0.82, 12));
        daftar.add(new ModelResult("Random Forest", 0.91, 45));
        daftar.add(new ModelResult("SVM", 0.87, 60));
        daftar.add(new ModelResult("KNN", 0.79, 5));
        daftar.add(new ModelResult("Decision Tree", 0.84, 8));

        System.out.println("Jumlah eksperimen: " + ModelResult.getJumlahEksperimen());
        System.out.println();

        System.out.println("Sorted by akurasi");
        Collections.sort(daftar);
        for (ModelResult m : daftar) {
            System.out.println(m);
        }
        System.out.println();

        System.out.println("Sorted by waktu training");
        daftar.sort(new WaktuComparator());
        for (ModelResult m : daftar) {
            System.out.println(m);
        }
        System.out.println();

        System.out.println("Model dengan akurasi minimal 0.85");
        daftar.stream().filter(m -> m.getAkurasi() >= 0.85).forEach(System.out::println);
        System.out.println();

        System.out.println("Pencarian model KNN");
        ModelResult knn = daftar.stream().filter(m -> m.getNamaModel().equals("KNN")).findFirst().orElse(null);
        System.out.println(knn);
    }
}
