package lowered.androidx.viewbinding;

/** androidx.viewbinding.ViewBindings */
public final class ViewBindings {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** findChildViewById(Landroid/view/View;I)Landroid/view/View; */
    public static Object findChildViewById(Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 7; continue; }
                case 4:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    o3 = ((api.android.view.View) o3).findViewById(arg2);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    return o3;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    return o1;
            }
        }
    }
}
