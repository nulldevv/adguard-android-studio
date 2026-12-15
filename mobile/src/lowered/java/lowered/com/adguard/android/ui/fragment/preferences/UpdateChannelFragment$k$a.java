package lowered.com.adguard.android.ui.fragment.preferences;

/** UpdateChannelFragment.kt (com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k$a) */
public final class UpdateChannelFragment$k$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.UpdateChannelViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.adguard.android.storage.UpdateChannel.getEntries();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k$a) self).i;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.storage.UpdateChannel.class);
                    o4 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a.$allocate();
                    o5 = ((api.I2.UpdateChannelViewModel$a) o0).a();
                    if (o3 != o5) { block = 6; continue; }
                case 5:
                    i5 = 1;
                    block = 7; continue;
                case 6:
                    i5 = 0;
                    o5 = null;
                case 7:
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a) o4).$init(o2, o3, i5);
                    ((api.java.util.List) arg1).add(o4);
                    block = 3; continue;
                case 8:
                    return;
            }
        }
    }
}
