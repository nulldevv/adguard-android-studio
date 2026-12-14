package com.google.android.material.button;

/** MaterialButtonToggleGroup.java */
class MaterialButtonToggleGroup$1 implements java.util.Comparator {
    final com.google.android.material.button.MaterialButtonToggleGroup this$0;

    public MaterialButtonToggleGroup$1(com.google.android.material.button.MaterialButtonToggleGroup materialButtonToggleGroup) {
        this.this$0 = materialButtonToggleGroup;
    }

    public int compare(com.google.android.material.button.MaterialButton materialButton, com.google.android.material.button.MaterialButton materialButton2) {
        boolean flag = materialButton.isChecked();
        Boolean item = Boolean.valueOf(flag);
        boolean flag2 = materialButton2.isChecked();
        Boolean item2 = Boolean.valueOf(flag2);
        int value = item.compareTo(item2);
        if (value == 0) {
            boolean flag3 = ((android.view.View) materialButton).isPressed();
            Boolean item3 = Boolean.valueOf(flag3);
            boolean flag4 = ((android.view.View) materialButton2).isPressed();
            Boolean item4 = Boolean.valueOf(flag4);
            int value2 = item3.compareTo(item4);
            if (value2 == 0) {
                com.google.android.material.button.MaterialButtonToggleGroup materialButtonToggleGroup = this.this$0;
                int value3 = ((android.view.ViewGroup) materialButtonToggleGroup).indexOfChild((android.view.View) materialButton);
                Integer integer = Integer.valueOf(value3);
                com.google.android.material.button.MaterialButtonToggleGroup materialButtonToggleGroup2 = this.this$0;
                int value4 = ((android.view.ViewGroup) materialButtonToggleGroup2).indexOfChild((android.view.View) materialButton2);
                Integer integer2 = Integer.valueOf(value4);
                return integer.compareTo(integer2);
            }
            return value2;
        }
        return value;
    }

    public int compare(Object object, Object object2) {
        com.google.android.material.button.MaterialButton materialButton = (com.google.android.material.button.MaterialButton) object;
        com.google.android.material.button.MaterialButton materialButton2 = (com.google.android.material.button.MaterialButton) object2;
        return this.compare(materialButton, materialButton2);
    }
}
