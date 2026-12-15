package lowered.com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt (com.adguard.android.management.filtering.b$h) */
public final class FilteringManagerImpl$h {
    /** Ljava/util/List; */
    public Object e;
    /** Lcom/adguard/android/management/filtering/b; */
    public Object i;
    public boolean j;

    /** <init>(Ljava/util/List;Lcom/adguard/android/management/filtering/b;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$h) self).e = arg1;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$h) self).i = arg2;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$h) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$h) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl.X1();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) o0).a();
                    o8 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$h) self).e;
                    o9 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$h) self).i;
                    i10 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$h) self).j;
                case 1:
                    try {
                        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl.X1();
                        o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) o1).a();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Updating missing filters with ids ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(o8);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) o1).debug(o2);
                        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl.a2(o9);
                        i6 = 12;
                        i7 = 0;
                        o7 = null;
                        i3 = 1;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        o2 = o8;
                        o1 = api.C.FlmUpdateDelegate.h(o1, o2, i3, i4, i5, i6, o7);
                        if (o1 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.com.adguard.flm.protobuf.UpdateResult) o1).getUpdated_list();
                        i2 = ((api.java.util.Collection) o2).isEmpty();
                        i3 = 1;
                        i2 = i2 ^ i3;
                        if (i2 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.com.adguard.flm.protobuf.UpdateResult) o1).getUpdated_list();
                        o2 = api.java.util.ArrayList.$allocate();
                        i4 = 10;
                        i4 = api.n6.q.x(o1, i4);
                        ((api.java.util.ArrayList) o2).$init(i4);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i4 = ((api.java.util.Iterator) o1).hasNext();
                        if (i4 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        o4 = bridge.Runtime.cast(o4, api.com.adguard.flm.protobuf.FullFilterList.class);
                        i4 = ((api.com.adguard.flm.protobuf.FullFilterList) o4).getId();
                        o4 = api.java.lang.Integer.valueOf(i4);
                        ((api.java.util.Collection) o2).add(o4);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl.X1();
                        o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) o1).a();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "The following filters were updated: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$2(o2);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.F2.Logger) o1).debug(o4);
                        if (i10 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl.Z1(o9);
                        o1 = ((api.C.FlmFilterCrudDelegate) o1).c(o2);
                        if (o1 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        i4 = ((api.java.util.Collection) o1).isEmpty();
                        if (i4 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        i4 = ((api.java.util.Iterator) o1).hasNext();
                        if (i4 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        o4 = bridge.Runtime.cast(o4, api.com.adguard.flm.protobuf.ActiveRulesInfoRaw.class);
                        o4 = ((api.com.adguard.flm.protobuf.ActiveRulesInfoRaw) o4).getRules();
                        i4 = ((api.java.lang.CharSequence) o4).length();
                        if (i4 <= 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    try {
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    try {
                        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl.X1();
                        o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) o1).a();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Notify about the updated filters ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$2(o2);
                        o2 = ": ";
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        ((api.java.lang.StringBuilder) o4).append$3(i3);
                        o2 = ", initial read succeeded: ";
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        ((api.java.lang.StringBuilder) o4).append$3(i10);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.F2.Logger) o1).debug(o2);
                        if (i3 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    try {
                        api.com.adguard.android.management.filtering.FilteringManagerImpl.f2(o9);
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 19:
                    try {
                        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl.X1();
                        o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) o1).a();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Failed to update filters with ids ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(o8);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) o1).warn(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 20:
                    block = 22; continue;
                case 21:
                    o2 = "Error occurred while method running safe";
                    ((api.F2.Logger) o0).error(o2, o1);
                case 22:
                    return;
            }
        }
    }
}
