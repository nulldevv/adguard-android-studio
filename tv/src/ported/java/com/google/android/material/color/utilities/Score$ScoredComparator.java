package com.google.android.material.color.utilities;

/** Score.java */
class Score$ScoredComparator implements java.util.Comparator {
    public Score$ScoredComparator() {}

    public int compare(Object object, Object object2) {
        java.util.Map.Entry entry = (java.util.Map.Entry) object;
        java.util.Map.Entry entry2 = (java.util.Map.Entry) object2;
        return this.compare(entry, entry2);
    }

    public int compare(java.util.Map.Entry entry, java.util.Map.Entry entry2) {
        Object object = entry.getValue();
        Double item = (Double) object;
        Object object2 = entry2.getValue();
        Double item2 = (Double) object2;
        int value = item.compareTo(item2);
        return -value;
    }
}
