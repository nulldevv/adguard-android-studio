package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$a$a) */
public final class AllowListFragment$i$b$a$a {
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$i$b$a$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$a$a) o0).$init();
        api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$a$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Ljava/util/List;)Ljava/util/List; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = (o1 instanceof api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$a$a) self).a(arg1);
        return arg1;
    }
}
