package lowered.L1;

/** DnsFilterMetaJsonDto_N93_3707ec4543.kt (L1.g$a) */
public final class DnsFilterMetaJsonDto_N93_3707ec4543$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LL1/g; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = view;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = "id";
                    o1 = ((api.c4.DeserializedJsonView) o0).b(o1);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i4 = i1;
                    block = 3; continue;
                case 2:
                    i4 = i2;
                case 3:
                    o1 = "displayOrder";
                    o1 = ((api.c4.DeserializedJsonView) o0).b(o1);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.lang.Integer) o1).intValue();
                case 5:
                    i5 = i2;
                    o1 = "name";
                    o6 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "description";
                    o7 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "version";
                    o1 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o2 = "";
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o8 = o2;
                    block = 8; continue;
                case 7:
                    o8 = o1;
                case 8:
                    o1 = api.L1.FilterGroup_N93_3707ec4543.Companion;
                    o3 = "group";
                    o3 = ((api.c4.DeserializedJsonView) o0).p(o3);
                    o9 = ((api.L1.FilterGroup_N93_3707ec4543$a) o1).a(o3);
                    o1 = "subscriptionUrl";
                    o10 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "homepage";
                    o1 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o11 = o2;
                    block = 11; continue;
                case 10:
                    o11 = o1;
                case 11:
                    o1 = "lastTimeDownloaded";
                    o1 = ((api.c4.DeserializedJsonView) o0).a(o1);
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    l1 = ((api.java.lang.Number) o1).longValue();
                    o3 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) o3).$init(l1);
                    o13 = o3;
                    block = 14; continue;
                case 13:
                    i1 = 0;
                    o1 = null;
                    o13 = o1;
                case 14:
                    o1 = "enabled";
                    o14 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = "rulesCount";
                    o15 = ((api.c4.DeserializedJsonView) o0).b(o1);
                    o1 = "tags";
                    o2 = api.L1.DnsFilterMetaJsonDto_N93_3707ec4543$a$a.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).m(o1, o2);
                    if (o0 == null) { block = 17; continue; }
                case 15:
                    o0 = api.f7.q.i0(o0);
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o12 = o0;
                    block = 18; continue;
                case 17:
                    o0 = api.f7.q.m();
                    block = 16; continue;
                case 18:
                    o0 = api.L1.DnsFilterMetaJsonDto_N93_3707ec4543.$allocate();
                    o3 = o0;
                    ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o3).$init(i4, i5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15);
                    return o0;
            }
        }
    }
}
