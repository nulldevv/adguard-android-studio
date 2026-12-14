package lowered.W4;

/** W4.h */
public final class h {

    /** a(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)Landroid/view/ViewGroup; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = api.androidx.core.view.ViewGroupKt.get(arg1, i2);
                    i4 = (o3 instanceof api.com.google.android.material.bottomnavigation.BottomNavigationMenuView ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup.class);
                    return o3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i0 <= 0) { block = 12; continue; }
                case 6:
                    o0 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = o0;
                case 12:
                    return arg1;
            }
        }
    }
}
