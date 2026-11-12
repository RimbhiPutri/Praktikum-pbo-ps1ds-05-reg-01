package com.rimbhi.unguided.model;

import java.util.Comparator; 

class WaktuComparator implements Comparator<ModelResult> { 
    @Override
    public int compare(ModelResult a, ModelResult b) {
        return Integer.compare(a.getWaktuTraining(), b.getWaktuTraining());
    }
}