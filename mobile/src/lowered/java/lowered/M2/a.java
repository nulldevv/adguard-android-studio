package lowered.M2;

/** M2.a */
public final class a {
    /** LM2/a$a; */
    public static Object a;
    /** Ljava/util/List; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.M2.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M2.a$a) o0).$init(o1);
        api.M2.a.a = o0;
        o0 = api.com.adguard.android.model.Card.BackgroundWork;
        o1 = api.com.adguard.android.model.Card.UnlockAdvancedFeatures;
        o2 = api.com.adguard.android.model.Card.MorePrivacyTools;
        o3 = api.com.adguard.android.model.Card.WatchVideosAdFree;
        o0 = new api.com.adguard.android.model.Card[] {(api.com.adguard.android.model.Card) o0, (api.com.adguard.android.model.Card) o1, (api.com.adguard.android.model.Card) o2, (api.com.adguard.android.model.Card) o3};
        o0 = api.f7.q.p(o0);
        api.M2.a.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/List;LM2/a$b;Ljava/util/Set;Ljava/util/Set;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.M2.a.b;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.android.model.Card.class);
                    i2 = ((api.java.util.Set) arg4).contains(o1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    i2 = ((api.java.util.Set) arg3).contains(o1);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o2 = api.M2.a$e.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 2;
                    if (i1 == i2) { block = 14; continue; }
                case 6:
                    i2 = 3;
                    if (i1 == i2) { block = 12; continue; }
                case 7:
                    i2 = 4;
                    if (i1 == i2) { block = 11; continue; }
                case 8:
                    i2 = 5;
                    if (i1 == i2) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    o1 = api.I2.G$g$h.$allocate();
                    ((api.I2.G$g$h) o1).$init();
                    ((api.java.util.List) arg1).add(o1);
                    block = 1; continue;
                case 11:
                    o1 = api.I2.G$g$c.$allocate();
                    ((api.I2.G$g$c) o1).$init();
                    ((api.java.util.List) arg1).add(o1);
                    block = 1; continue;
                case 12:
                    i1 = ((api.M2.a$b) arg2).h();
                    if (i1 == 0) { block = 1; continue; }
                case 13:
                    o1 = api.I2.G$g$g.$allocate();
                    o2 = ((api.M2.a$b) arg2).i();
                    ((api.I2.G$g$g) o1).$init(o2);
                    ((api.java.util.List) arg1).add(o1);
                    block = 1; continue;
                case 14:
                    i1 = ((api.M2.a$b) arg2).a();
                    if (i1 == 0) { block = 1; continue; }
                case 15:
                    o1 = api.I2.G$g$a.$allocate();
                    i2 = 1;
                    ((api.I2.G$g$a) o1).$init(i2);
                    ((api.java.util.List) arg1).add(o1);
                    block = 1; continue;
                case 16:
                    return;
            }
        }
    }

    /** b(Ljava/util/List;LM2/a$b;LJ/l;ZLjava/util/Set;Ljava/util/Set;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, oA4 = null;
        int i1 = 0, iA2 = 0, iA3 = 0;
        long lA4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M2.a$b) arg2).g();
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    if (arg4 == 0) { block = 4; continue; }
                case 2:
                    oA4 = api.com.adguard.android.model.Card.HttpsFiltering;
                    arg4 = ((api.java.util.Set) arg5).contains(oA4);
                    if (arg4 != 0) { block = 4; continue; }
                case 3:
                    oA4 = api.I2.G$g$b.$allocate();
                    ((api.I2.G$g$b) oA4).$init(arg3);
                    ((api.java.util.List) arg1).add(oA4);
                case 4:
                    iA3 = ((api.M2.a$b) arg2).a();
                    arg4 = 1;
                    if (iA3 == 0) { block = 8; continue; }
                case 5:
                    arg3 = api.com.adguard.android.model.Card.BackgroundWork;
                    i1 = ((api.java.util.Set) arg5).contains(arg3);
                    if (i1 != 0) { block = 8; continue; }
                case 6:
                    iA3 = ((api.java.util.Set) arg6).contains(arg3);
                    if (iA3 != 0) { block = 8; continue; }
                case 7:
                    arg3 = api.I2.G$g$a.$allocate();
                    ((api.I2.G$g$a) arg3).$init(arg4);
                    ((api.java.util.List) arg1).add(arg3);
                case 8:
                    iA3 = ((api.M2.a$b) arg2).h();
                    if (iA3 == 0) { block = 12; continue; }
                case 9:
                    arg3 = api.com.adguard.android.model.Card.UnlockAdvancedFeatures;
                    i1 = ((api.java.util.Set) arg5).contains(arg3);
                    if (i1 != 0) { block = 12; continue; }
                case 10:
                    iA3 = ((api.java.util.Set) arg6).contains(arg3);
                    if (iA3 != 0) { block = 12; continue; }
                case 11:
                    arg3 = api.I2.G$g$g.$allocate();
                    o1 = ((api.M2.a$b) arg2).i();
                    ((api.I2.G$g$g) arg3).$init(o1);
                    ((api.java.util.List) arg1).add(arg3);
                case 12:
                    arg3 = api.com.adguard.android.model.Card.MorePrivacyTools;
                    i1 = ((api.java.util.Set) arg5).contains(arg3);
                    if (i1 != 0) { block = 15; continue; }
                case 13:
                    iA3 = ((api.java.util.Set) arg6).contains(arg3);
                    if (iA3 != 0) { block = 15; continue; }
                case 14:
                    arg3 = api.I2.G$g$c.$allocate();
                    ((api.I2.G$g$c) arg3).$init();
                    ((api.java.util.List) arg1).add(arg3);
                case 15:
                    iA2 = ((api.M2.a$b) arg2).e();
                    if (iA2 == 0) { block = 18; continue; }
                case 16:
                    arg2 = api.com.adguard.android.model.Card.PrivateBrowser;
                    iA2 = ((api.java.util.Set) arg5).contains(arg2);
                    if (iA2 != 0) { block = 18; continue; }
                case 17:
                    arg2 = api.I2.G$g$d.$allocate();
                    ((api.I2.G$g$d) arg2).$init(arg4);
                    ((api.java.util.List) arg1).add(arg2);
                case 18:
                    arg2 = api.com.adguard.android.model.Card.WatchVideosAdFree;
                    iA3 = ((api.java.util.Set) arg5).contains(arg2);
                    if (iA3 != 0) { block = 21; continue; }
                case 19:
                    iA2 = ((api.java.util.Set) arg6).contains(arg2);
                    if (iA2 != 0) { block = 21; continue; }
                case 20:
                    arg2 = api.I2.G$g$h.$allocate();
                    ((api.I2.G$g$h) arg2).$init();
                    ((api.java.util.List) arg1).add(arg2);
                case 21:
                    arg2 = api.I2.G$g$f$a.$allocate();
                    arg3 = ((api.M2.a$d) o0).c();
                    lA4 = ((api.M2.a$d) o0).a();
                    ((api.I2.G$g$f$a) arg2).$init(arg3, lA4);
                    ((api.java.util.List) arg1).add(arg2);
                    arg2 = api.I2.G$g$f$c.$allocate();
                    arg3 = ((api.M2.a$d) o0).c();
                    lA4 = ((api.M2.a$d) o0).d();
                    ((api.I2.G$g$f$c) arg2).$init(arg3, lA4);
                    ((api.java.util.List) arg1).add(arg2);
                    arg2 = api.I2.G$g$f$b.$allocate();
                    arg3 = ((api.M2.a$d) o0).c();
                    lA4 = ((api.M2.a$d) o0).b();
                    ((api.I2.G$g$f$b) arg2).$init(arg3, lA4);
                    ((api.java.util.List) arg1).add(arg2);
                    return;
            }
        }
    }

    /** c(LM2/a$b;)LM2/a$c; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o4 = ((api.M2.a$b) arg1).c();
                    if (o4 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.J.l) o4).e();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = api.f7.V.b();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.com.adguard.android.model.Card.HttpsFiltering;
                    ((api.java.util.Set) o1).add(o2);
                case 6:
                    i2 = ((api.M2.a$b) arg1).a();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.com.adguard.android.model.Card.BackgroundWork;
                    ((api.java.util.Set) o1).add(o2);
                case 8:
                    i2 = ((api.M2.a$b) arg1).h();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.com.adguard.android.model.Card.UnlockAdvancedFeatures;
                    ((api.java.util.Set) o1).add(o2);
                case 10:
                    o2 = api.com.adguard.android.model.Card.MorePrivacyTools;
                    ((api.java.util.Set) o1).add(o2);
                    i2 = ((api.M2.a$b) arg1).e();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.com.adguard.android.model.Card.PrivateBrowser;
                    ((api.java.util.Set) o1).add(o2);
                case 12:
                    o2 = api.com.adguard.android.model.Card.WatchVideosAdFree;
                    ((api.java.util.Set) o1).add(o2);
                    o8 = api.f7.V.a(o1);
                    o1 = ((api.M2.a$b) arg1).b();
                    o9 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o9).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 13:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 16; continue; }
                case 14:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.model.Card.class);
                    o5 = ((api.M2.a$b) arg1).d();
                    i3 = ((api.M2.a) self).d(o3, o8, o5);
                    if (i3 != 0) { block = 13; continue; }
                case 15:
                    ((api.java.util.Collection) o9).add(o2);
                    block = 13; continue;
                case 16:
                    o10 = api.f7.q.d1(o9);
                    o11 = ((api.M2.a$b) arg1).f();
                    o12 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o12).$init();
                    o1 = self;
                    o2 = o12;
                    o3 = arg1;
                    i5 = i0;
                    o6 = o10;
                    o7 = o11;
                    ((api.M2.a) o1).b(o2, o3, o4, i5, o6, o7);
                    ((api.M2.a) self).a(o12, arg1, o10, o11);
                    i1 = (o10 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 19; continue; }
                case 17:
                    i1 = ((api.java.util.Collection) o10).isEmpty();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    block = 23; continue;
                case 19:
                    o1 = ((api.java.lang.Iterable) o10).iterator();
                case 20:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 23; continue; }
                case 21:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.model.Card.class);
                    i2 = ((api.M2.a) self).e(o2, arg1, i0);
                    if (i2 == 0) { block = 20; continue; }
                case 22:
                    arg1 = api.I2.G$g$e.$allocate();
                    ((api.I2.G$g$e) arg1).$init();
                    ((api.java.util.Collection) o12).add(arg1);
                case 23:
                    arg1 = api.M2.a$c.$allocate();
                    ((api.M2.a$c) arg1).$init(o12, o9, o8);
                    return arg1;
            }
        }
    }

    /** d(Lcom/adguard/android/model/Card;Ljava/util/Set;Ljava/util/Set;)Z */
    public static int d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.model.Card.HttpsFiltering;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == o0) { block = 3; continue; }
                case 1:
                    o0 = api.com.adguard.android.model.Card.BackgroundWork;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    iA2 = ((api.java.util.Set) arg2).contains(arg1);
                    if (iA2 == 0) { block = 8; continue; }
                case 6:
                    iA1 = ((api.java.util.Set) arg3).contains(arg1);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    i1 = 1;
                case 8:
                    return i1;
            }
        }
    }

    /** e(Lcom/adguard/android/model/Card;LM2/a$b;Z)Z */
    public static int e(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.M2.a$e.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                        case 8: block = 2; continue;
                        case 9: block = 2; continue;
                        case 10: block = 2; continue;
                        case 11: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    arg3 = 0;
                    oA3 = null;
                    block = 7; continue;
                case 3:
                    arg3 = ((api.M2.a$b) arg2).e();
                    block = 7; continue;
                case 4:
                    arg3 = 1;
                    block = 7; continue;
                case 5:
                    arg3 = ((api.M2.a$b) arg2).h();
                    block = 7; continue;
                case 6:
                    arg3 = ((api.M2.a$b) arg2).a();
                case 7:
                    return arg3;
            }
        }
    }
}
