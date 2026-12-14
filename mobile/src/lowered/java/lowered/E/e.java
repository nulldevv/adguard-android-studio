package lowered.E;

/** E.e */
public final class e {

    /** a(JJ)Ljava/util/Date; */
    public static Object a(long arg1, long arg2) throws Throwable {
        Object oA2 = null;
        int i2 = 0, iA2 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = Long.compare(arg1, l0);
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = arg2;
                case 3:
                    iA2 = Long.compare(arg1, l0);
                    if (iA2 <= 0) { block = 5; continue; }
                case 4:
                    oA2 = api.java.util.Date.$allocate();
                    iA3 = 1000;
                    l0 = (long) iA3;
                    arg1 = arg1 * l0;
                    ((api.java.util.Date) oA2).$init(arg1);
                    block = 6; continue;
                case 5:
                    iA2 = 0;
                    oA2 = null;
                case 6:
                    return oA2;
            }
        }
    }

    /** b(Lcom/adguard/flm/protobuf/FullFilterList;)Lo1/a; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.o1.a.$allocate();
        i1 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getId();
        iA0 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).is_enabled();
        ((api.o1.a) o0).$init(i1, iA0);
        return o0;
    }

    /** c(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lo1/a; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.o1.a.$allocate();
        i1 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getId();
        iA0 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).is_enabled();
        ((api.o1.a) o0).$init(i1, iA0);
        return o0;
    }

    /** d(Lcom/adguard/flm/protobuf/FullFilterList;)Lo1/b; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.o1.b.$allocate();
        o1 = api.E.e.g(arg1);
        arg1 = api.E.e.b(arg1);
        ((api.o1.b) o0).$init(o1, arg1);
        return o0;
    }

    /** e(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lo1/b; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.o1.b.$allocate();
        o1 = api.E.e.h(arg1);
        arg1 = api.E.e.c(arg1);
        ((api.o1.b) o0).$init(o1, arg1);
        return o0;
    }

    /** f(Ljava/util/List;)Ljava/util/List; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                    o1 = api.E.e.e(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** g(Lcom/adguard/flm/protobuf/FullFilterList;)Lp1/a; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i12 = 0;
        long l0 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i2 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getId();
                    i3 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getDisplay_number();
                    o4 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getTitle();
                    o5 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getDescription();
                    o6 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getVersion();
                    i0 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getGroup_id();
                    o7 = api.E.e.i(i0);
                    o0 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getSubscription_url();
                    o0 = api.x3.v.e(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getDownload_url();
                    o0 = api.x3.v.e(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                case 2:
                    o8 = o0;
                    o9 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getHomepage();
                    o0 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getTags();
                    o10 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) o10).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.flm.protobuf.FilterTag.class);
                    o11 = api.p1.c.$allocate();
                    i12 = ((api.com.adguard.flm.protobuf.FilterTag) o1).getId();
                    o1 = ((api.com.adguard.flm.protobuf.FilterTag) o1).getKeyword();
                    ((api.p1.c) o11).$init(i12, o1);
                    ((api.java.util.Collection) o10).add(o11);
                    block = 3; continue;
                case 5:
                    l0 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getLast_download_time();
                    l11 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getTime_updated();
                    o11 = api.E.e.a(l0, l11);
                    arg1 = api.p1.a.$allocate();
                    o1 = arg1;
                    ((api.p1.a) o1).$init(i2, i3, o4, o5, o6, o7, o8, o9, o10, o11);
                    return arg1;
            }
        }
    }

    /** h(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lp1/a; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i12 = 0;
        long l0 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i2 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getId();
                    i3 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getDisplay_number();
                    o4 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getTitle();
                    o5 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getDescription();
                    o6 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getVersion();
                    i0 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getGroup_id();
                    o7 = api.E.e.i(i0);
                    o0 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getSubscription_url();
                    o0 = api.x3.v.e(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getDownload_url();
                    o0 = api.x3.v.e(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                case 2:
                    o8 = o0;
                    o9 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getHomepage();
                    o0 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getTags();
                    o10 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) o10).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.flm.protobuf.FilterTag.class);
                    o11 = api.p1.c.$allocate();
                    i12 = ((api.com.adguard.flm.protobuf.FilterTag) o1).getId();
                    o1 = ((api.com.adguard.flm.protobuf.FilterTag) o1).getKeyword();
                    ((api.p1.c) o11).$init(i12, o1);
                    ((api.java.util.Collection) o10).add(o11);
                    block = 3; continue;
                case 5:
                    l0 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getLast_download_time();
                    l11 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getTime_updated();
                    o11 = api.E.e.a(l0, l11);
                    arg1 = api.p1.a.$allocate();
                    o1 = arg1;
                    ((api.p1.a) o1).$init(i2, i3, o4, o5, o6, o7, o8, o9, o10, o11);
                    return arg1;
            }
        }
    }

    /** i(I)Lcom/adguard/android/model/filter/FilterGroup; */
    public static Object i(int arg1) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 1: block = 10; continue;
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 7; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                    }
                case 1:
                    if (arg1 >= 0) { block = 3; continue; }
                case 2:
                    oA0 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    block = 11; continue;
                case 3:
                    oA0 = api.com.adguard.android.model.filter.FilterGroup.Other;
                    block = 11; continue;
                case 4:
                    oA0 = api.com.adguard.android.model.filter.FilterGroup.Language;
                    block = 11; continue;
                case 5:
                    oA0 = api.com.adguard.android.model.filter.FilterGroup.Other;
                    block = 11; continue;
                case 6:
                    oA0 = api.com.adguard.android.model.filter.FilterGroup.Security;
                    block = 11; continue;
                case 7:
                    oA0 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    block = 11; continue;
                case 8:
                    oA0 = api.com.adguard.android.model.filter.FilterGroup.Social;
                    block = 11; continue;
                case 9:
                    oA0 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    block = 11; continue;
                case 10:
                    oA0 = api.com.adguard.android.model.filter.FilterGroup.Ads;
                case 11:
                    return oA0;
            }
        }
    }

    /** j(Lcom/adguard/flm/protobuf/FullFilterList;)Lp1/b; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.p1.b.$allocate();
        i1 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).getId();
        i2 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).is_enabled();
        iA0 = ((api.com.adguard.flm.protobuf.FullFilterList) arg1).is_trusted();
        ((api.p1.b) o0).$init(i1, i2, iA0);
        return o0;
    }

    /** k(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lp1/b; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.p1.b.$allocate();
        i1 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).getId();
        i2 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).is_enabled();
        iA0 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) arg1).is_trusted();
        ((api.p1.b) o0).$init(i1, i2, iA0);
        return o0;
    }

    /** l(Lcom/adguard/flm/protobuf/FullFilterList;)Lp1/d; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.p1.d.$allocate();
        o1 = api.E.e.g(arg1);
        arg1 = api.E.e.j(arg1);
        ((api.p1.d) o0).$init(o1, arg1);
        return o0;
    }

    /** m(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lp1/d; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.p1.d.$allocate();
        o1 = api.E.e.h(arg1);
        arg1 = api.E.e.k(arg1);
        ((api.p1.d) o0).$init(o1, arg1);
        return o0;
    }

    /** n(Ljava/util/List;)Ljava/util/List; */
    public static Object n(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                    o1 = api.E.e.m(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
