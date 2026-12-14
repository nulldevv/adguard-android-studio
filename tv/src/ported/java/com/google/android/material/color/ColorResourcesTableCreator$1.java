package com.google.android.material.color;

/** ColorResourcesTableCreator.java */
class ColorResourcesTableCreator$1 implements java.util.Comparator {
    public ColorResourcesTableCreator$1() {}

    public int compare(com.google.android.material.color.ColorResourcesTableCreator$ColorResource colorResource, com.google.android.material.color.ColorResourcesTableCreator$ColorResource colorResource2) {
        short value = com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$000(colorResource);
        short value2 = com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$000(colorResource2);
        return ((int) value - (int) value2);
    }

    public int compare(Object object, Object object2) {
        com.google.android.material.color.ColorResourcesTableCreator$ColorResource colorResource = (com.google.android.material.color.ColorResourcesTableCreator$ColorResource) object;
        com.google.android.material.color.ColorResourcesTableCreator$ColorResource colorResource2 = (com.google.android.material.color.ColorResourcesTableCreator$ColorResource) object2;
        return this.compare(colorResource, colorResource2);
    }
}
