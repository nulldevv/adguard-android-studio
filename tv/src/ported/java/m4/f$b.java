package m4;

/** View.kt */
public final class f$b implements Runnable {
    public final android.view.View e;
    public final boolean i;
    public final com.google.android.material.materialswitch.MaterialSwitch j;
    public final int[] k;
    public final int[] l;
    public final m4.f m;

    public f$b(android.view.View view, boolean flag, com.google.android.material.materialswitch.MaterialSwitch materialSwitch, int[] array, int[] array2, m4.f item) {
        this.e = view;
        this.i = flag;
        this.j = materialSwitch;
        this.k = array;
        this.l = array2;
        this.m = item;
    }

    public final void run() {
        boolean flag = this.i;
        if (!flag) {
            m4.f item = this.m;
            int value = m4.f.c(item);
            item.q(value);
            m4.f item2 = this.m;
            int value2 = m4.f.b(item2);
            item2.p(value2);
            return;
        }
        com.google.android.material.materialswitch.MaterialSwitch materialSwitch = this.j;
        android.content.res.ColorStateList colorStateList = materialSwitch.getThumbTintList();
        if (colorStateList == null) {
            materialSwitch.setThumbTintList((android.content.res.ColorStateList) null);
            com.google.android.material.materialswitch.MaterialSwitch materialSwitch2 = this.j;
            android.content.res.ColorStateList colorStateList2 = materialSwitch2.getTrackTintList();
            if (colorStateList2 == null) {
                materialSwitch2.setTrackTintList((android.content.res.ColorStateList) null);
                return;
            }
            kotlin.jvm.internal.p.c((Object) colorStateList2);
            int[] array = this.k;
            int[] array2 = this.l;
            android.content.res.ColorStateList colorStateList3 = com.adguard.mobile.multikit.common.ui.extension.i.a(colorStateList2, array, array2);
            materialSwitch2.setTrackTintList(colorStateList3);
            return;
        }
        kotlin.jvm.internal.p.c((Object) colorStateList);
        int[] array3 = this.k;
        int[] array4 = this.l;
        android.content.res.ColorStateList colorStateList4 = com.adguard.mobile.multikit.common.ui.extension.i.a(colorStateList, array3, array4);
        materialSwitch.setThumbTintList(colorStateList4);
        com.google.android.material.materialswitch.MaterialSwitch materialSwitch3 = this.j;
        android.content.res.ColorStateList colorStateList5 = materialSwitch3.getTrackTintList();
        if (colorStateList5 == null) {
            materialSwitch3.setTrackTintList((android.content.res.ColorStateList) null);
            return;
        }
        kotlin.jvm.internal.p.c((Object) colorStateList5);
        int[] array5 = this.k;
        int[] array6 = this.l;
        android.content.res.ColorStateList colorStateList6 = com.adguard.mobile.multikit.common.ui.extension.i.a(colorStateList5, array5, array6);
        materialSwitch3.setTrackTintList(colorStateList6);
    }
}
