package lowered.O2;

/** PendingImport.kt (O2.l$a) */
public final class PendingImport$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.O2.PendingImport$a) self).$init();
        return;
    }

    /** a(Landroid/os/Bundle;)LO2/l; */
    public static Object a(Object self, Object bundle) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bundle";
                    api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
                    o0 = "pending_import.pending_check";
                    o0 = ((api.android.os.BaseBundle) bundle).getString(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = "pending_import.skipped";
                    o2 = ((api.android.os.BaseBundle) bundle).getStringArray(o2);
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = new api.java.lang.String[i3];
                case 4:
                    o4 = "pending_import.uri";
                    o4 = ((api.android.os.BaseBundle) bundle).getString(o4);
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o5 = "pending_import.selected_categories";
                    bundle = ((api.android.os.BaseBundle) bundle).getStringArray(o5);
                    if (bundle != null) { block = 8; continue; }
                case 7:
                    bundle = new api.java.lang.String[i3];
                case 8:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    i6 = java.lang.reflect.Array.getLength(o2);
                    i7 = i3;
                case 9:
                    if (i7 >= i6) { block = 18; continue; }
                case 10:
                    o8 = ((Object[]) o2)[i7];
                    o9 = api.O2.ImportUiState$n.getEntries();
                    o9 = ((api.java.lang.Iterable) o9).iterator();
                case 11:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 14; continue; }
                case 12:
                    o10 = ((api.java.util.Iterator) o9).next();
                    o11 = o10;
                    o11 = bridge.Runtime.cast(o11, api.O2.ImportUiState$n.class);
                    o11 = ((api.java.lang.Enum) o11).name();
                    i11 = api.kotlin.jvm.internal.Intrinsics.b(o11, o8);
                    if (i11 == 0) { block = 11; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o10 = o1;
                case 15:
                    o10 = bridge.Runtime.cast(o10, api.O2.ImportUiState$n.class);
                    if (o10 == null) { block = 17; continue; }
                case 16:
                    ((api.java.util.Collection) o5).add(o10);
                case 17:
                    i7 = i7 + 1;
                    block = 9; continue;
                case 18:
                    o2 = api.f7.q.d1(o5);
                    o0 = api.O2.ImportUiState$m.valueOf(o0);
                    o4 = api.android.net.Uri.parse(o4);
                    o5 = "parse(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    i6 = java.lang.reflect.Array.getLength(bundle);
                case 19:
                    if (i3 >= i6) { block = 28; continue; }
                case 20:
                    o7 = ((Object[]) bundle)[i3];
                    o8 = api.L.Category.getEntries();
                    o8 = ((api.java.lang.Iterable) o8).iterator();
                case 21:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 24; continue; }
                case 22:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o10 = o9;
                    o10 = bridge.Runtime.cast(o10, api.L.Category.class);
                    o10 = ((api.java.lang.Enum) o10).name();
                    i10 = api.kotlin.jvm.internal.Intrinsics.b(o10, o7);
                    if (i10 == 0) { block = 21; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o9 = o1;
                case 25:
                    o9 = bridge.Runtime.cast(o9, api.L.Category.class);
                    if (o9 == null) { block = 27; continue; }
                case 26:
                    ((api.java.util.Collection) o5).add(o9);
                case 27:
                    i3 = i3 + 1;
                    block = 19; continue;
                case 28:
                    bundle = api.O2.PendingImport.$allocate();
                    ((api.O2.PendingImport) bundle).$init(o2, o0, o4, o5);
                    return bundle;
            }
        }
    }
}
