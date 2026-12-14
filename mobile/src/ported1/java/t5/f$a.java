package t5;

/** View.kt */
public final class f$a implements Runnable {
    public final android.view.View e;
    public final android.widget.CompoundButton i;
    public final t5.f j;
    public final boolean k;
    public final int[] l;
    public final int[] m;

    public f$a(android.view.View view, android.widget.CompoundButton compoundButton, t5.f item, boolean flag, int[] array, int[] array2) {
        this.e = view;
        this.i = compoundButton;
        this.j = item;
        this.k = flag;
        this.l = array;
        this.m = array2;
    }

    public final void run() {
        android.widget.CompoundButton compoundButton = this.i;
        android.content.Context context = ((android.view.View) compoundButton).getContext();
        t5.f item = this.j;
        int value = t5.f.f(item);
        android.content.res.ColorStateList colorStateList = context.getColorStateList(value);
        kotlin.jvm.internal.p.f((Object) colorStateList, "getColorStateList(...)");
        android.widget.CompoundButton compoundButton2 = this.i;
        boolean flag = this.k;
        if (!flag) {
            compoundButton2.setButtonTintList(colorStateList);
            return;
        }
        int[] array = this.l;
        int[] array2 = this.m;
        android.content.res.ColorStateList colorStateList2 = com.adguard.mobile.multikit.common.ui.extension.n.a(colorStateList, array, array2);
        compoundButton2.setButtonTintList(colorStateList2);
    }
}
