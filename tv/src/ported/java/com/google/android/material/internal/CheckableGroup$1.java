package com.google.android.material.internal;

/** CheckableGroup.java */
class CheckableGroup$1 implements com.google.android.material.internal.MaterialCheckable$OnCheckedChangeListener {
    final com.google.android.material.internal.CheckableGroup this$0;

    public CheckableGroup$1(com.google.android.material.internal.CheckableGroup checkableGroup) {
        this.this$0 = checkableGroup;
    }

    public void onCheckedChanged(com.google.android.material.internal.MaterialCheckable materialCheckable, boolean flag) {
        if (!flag) {
            com.google.android.material.internal.CheckableGroup checkableGroup = this.this$0;
            boolean flag2 = com.google.android.material.internal.CheckableGroup.access$100(checkableGroup);
            boolean flag3 = com.google.android.material.internal.CheckableGroup.access$200(checkableGroup, materialCheckable, flag2);
            if (!flag3) {
                return;
            }
            com.google.android.material.internal.CheckableGroup checkableGroup2 = this.this$0;
            com.google.android.material.internal.CheckableGroup.access$300(checkableGroup2);
            return;
        }
        com.google.android.material.internal.CheckableGroup checkableGroup3 = this.this$0;
        boolean flag4 = com.google.android.material.internal.CheckableGroup.access$000(checkableGroup3, materialCheckable);
        if (!flag4) {
            return;
        }
        com.google.android.material.internal.CheckableGroup checkableGroup4 = this.this$0;
        com.google.android.material.internal.CheckableGroup.access$300(checkableGroup4);
    }

    public void onCheckedChanged(Object object, boolean flag) {
        com.google.android.material.internal.MaterialCheckable materialCheckable = (com.google.android.material.internal.MaterialCheckable) object;
        this.onCheckedChanged(materialCheckable, flag);
    }
}
