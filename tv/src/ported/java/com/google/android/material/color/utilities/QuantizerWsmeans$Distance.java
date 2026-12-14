package com.google.android.material.color.utilities;

/** QuantizerWsmeans.java */
final class QuantizerWsmeans$Distance implements Comparable {
    double distance;
    int index;

    public QuantizerWsmeans$Distance() {
        this.index = -1;
        this.distance = -1.0d;
    }

    public int compareTo(com.google.android.material.color.utilities.QuantizerWsmeans$Distance distance) {
        double value = this.distance;
        Double item = Double.valueOf(value);
        double value2 = distance.distance;
        Double item2 = Double.valueOf(value2);
        return item.compareTo(item2);
    }

    public int compareTo(Object object) {
        com.google.android.material.color.utilities.QuantizerWsmeans$Distance distance = (com.google.android.material.color.utilities.QuantizerWsmeans$Distance) object;
        return this.compareTo(distance);
    }
}
