package lowered.com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt (com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$b) */
public final class ExtensionsFragment$o$b$a$b {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment; */
    public Object i;
    /** Lkotlin/jvm/internal/E; */
    public Object j;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lkotlin/jvm/internal/E;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$b) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$action";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.o2.SettingRow ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.SettingRow.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 21; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$b) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$b) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$b) self).j;
                    arg1 = ((api.o2.SettingRow) arg1).b();
                    arg1 = ((api.o2.SettingDescriptor) arg1).getKey();
                    i4 = (arg1 instanceof api.o2.SettingKey$a ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.SettingKey$a.class);
                    block = 7; continue;
                case 6:
                    arg1 = o1;
                case 7:
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.o2.SettingKey$a) arg1).a();
                    block = 10; continue;
                case 9:
                    arg1 = o1;
                case 10:
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.ExtensionsViewModel$b.class);
                    if (o0 == null) { block = 17; continue; }
                case 11:
                    o0 = ((api.I2.ExtensionsViewModel$b) o0).c();
                    if (o0 == null) { block = 17; continue; }
                case 12:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 16; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.C.Extension.class);
                    o5 = ((api.C.Extension) o5).d();
                    o5 = ((api.C.ExtensionMeta) o5).getName();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, arg1);
                    if (i5 == 0) { block = 13; continue; }
                case 15:
                    o1 = o4;
                case 16:
                    o1 = bridge.Runtime.cast(o1, api.C.Extension.class);
                case 17:
                    if (o1 == null) { block = 21; continue; }
                case 18:
                    o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.J(o2);
                    if (arg1 != null) { block = 20; continue; }
                case 19:
                    arg1 = "";
                case 20:
                    ((api.java.util.Map) o0).put(arg1, o1);
                    arg1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(o2);
                    iA1 = ((api.I2.ExtensionsViewModel) arg1).r(o1);
                    ((api.kotlin.jvm.internal.Ref$E) o3).e = iA1;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(o2);
                    ((api.I2.CatalogViewModel) arg1).f();
                case 21:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S.class);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
