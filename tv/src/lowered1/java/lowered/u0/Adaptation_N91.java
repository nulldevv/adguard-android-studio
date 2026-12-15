package lowered.u0;

/** Adaptation_N91.kt (u0.a) */
public final class Adaptation_N91 {
    /** Landroid/content/Context; */
    public Object context;
    /** La3/c; */
    public Object jsonSerializer;
    public String actualPrefFileName;

    /** <init>(Lq3/g;Landroid/content/Context;La3/c;)V */
    public static void initialize(Object self, Object adapterFactory, Object context, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.Intrinsics.f(adapterFactory, o0);
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(jsonSerializer, o0);
        ((api.q3.Adaptation) self).$init(adapterFactory);
        ((api.u0.Adaptation_N91) self).context = context;
        ((api.u0.Adaptation_N91) self).jsonSerializer = jsonSerializer;
        adapterFactory = "base";
        ((api.u0.Adaptation_N91) self).actualPrefFileName = adapterFactory;
        return;
    }

    /** d(Lu0/a;)La3/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.u0.Adaptation_N91) arg1).jsonSerializer;
        return arg1;
    }

    /** a()Lq3/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q3.Adaptation) self).getAdapterFactory();
                    o1 = api.r3.PreferencesInfo$a.$allocate();
                    o2 = ((api.u0.Adaptation_N91) self).actualPrefFileName;
                    o3 = ((api.u0.Adaptation_N91) self).context;
                    ((api.r3.PreferencesInfo$a) o1).$init(o2, o3);
                    o0 = ((api.q3.AdapterFactory) o0).a(o1);
                    o1 = api.h3.StorageKeyImpl.$allocate();
                    o2 = "dns_selected_server";
                    ((api.h3.StorageKeyImpl) o1).$init(o2);
                    o3 = api.u0.Adaptation_N91$c.$allocate();
                    ((api.u0.Adaptation_N91$c) o3).$init(self);
                    i4 = 0;
                    o4 = null;
                    o1 = ((api.r3.PreferencesAdapter) o0).o(o1, o4, o3);
                    o1 = bridge.Runtime.cast(o1, api.x1.OptionalHolder_N90_53d8b62d.class);
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.x1.OptionalHolder_N90_53d8b62d) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.x1.DnsServer_N90_53d8b62d.class);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i1 = ((api.x1.DnsServer_N90_53d8b62d) o1).getId();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    block = 4; continue;
                case 3:
                    o1 = o4;
                case 4:
                    if (o1 == null) { block = 7; continue; }
                case 5:
                    i3 = -2147483648;
                    i5 = ((api.java.lang.Integer) o1).intValue();
                    if (i5 == i3) { block = 7; continue; }
                case 6:
                    o3 = api.h3.StorageKeyImpl.$allocate();
                    o5 = "selected_dns_server_id";
                    ((api.h3.StorageKeyImpl) o3).$init(o5);
                    ((api.r3.PreferencesAdapter) o0).n(o3, o1);
                    o1 = api.h3.StorageKeyImpl.$allocate();
                    ((api.h3.StorageKeyImpl) o1).$init(o2);
                    ((api.r3.PreferencesAdapter) o0).r(o1, o4);
                case 7:
                    o1 = api.h3.StorageKeyImpl.$allocate();
                    o2 = "dns_custom_servers";
                    ((api.h3.StorageKeyImpl) o1).$init(o2);
                    o1 = ((api.r3.PreferencesAdapter) o0).c(o1, o4);
                    if (o1 == null) { block = 13; continue; }
                case 8:
                    o3 = ((api.u0.Adaptation_N91) self).jsonSerializer;
                    o5 = api.d3.ListDeserializer.$allocate();
                    o6 = api.x1.DnsServer_N90_53d8b62d.n;
                    ((api.d3.ListDeserializer) o5).$init(o6);
                    o1 = ((api.a3.JsonSerializer) o3).a(o1, o5);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 12; continue; }
                case 9:
                    o4 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o1, i3);
                    ((api.java.util.ArrayList) o4).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.x1.DnsServer_N90_53d8b62d.class);
                    o3 = ((api.u0.Adaptation_N91) self).e(o3);
                    ((api.java.util.Collection) o4).add(o3);
                    block = 10; continue;
                case 12:
                    o1 = api.h3.StorageKeyImpl.$allocate();
                    ((api.h3.StorageKeyImpl) o1).$init(o2);
                    o2 = api.A2.CollectionExtensions.b(o4);
                    o3 = api.u0.Adaptation_N91$b.$allocate();
                    ((api.u0.Adaptation_N91$b) o3).$init(self);
                    ((api.r3.PreferencesAdapter) o0).s(o1, o2, o3);
                case 13:
                    o0 = api.q3.AdaptationResult$a.a;
                    return o0;
            }
        }
    }

    /** e(Lx1/b;)Ly1/b; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.y1.DnsServer_N91_98309020.$allocate();
        i1 = ((api.x1.DnsServer_N90_53d8b62d) arg1).getId();
        o2 = ((api.x1.DnsServer_N90_53d8b62d) arg1).getName();
        o3 = ((api.x1.DnsServer_N90_53d8b62d) arg1).getType();
        o3 = ((api.u0.Adaptation_N91) self).f(o3);
        arg1 = ((api.x1.DnsServer_N90_53d8b62d) arg1).getUpstreams();
        ((api.y1.DnsServer_N91_98309020) o0).$init(i1, o2, o3, arg1);
        return o0;
    }

    /** f(Lx1/a;)Ly1/a; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u0.Adaptation_N91$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    arg1 = api.y1.DnsServerType_N91_98309020.Multitypes;
                    block = 8; continue;
                case 3:
                    arg1 = api.y1.DnsServerType_N91_98309020.DoQ;
                    block = 8; continue;
                case 4:
                    arg1 = api.y1.DnsServerType_N91_98309020.DoT;
                    block = 8; continue;
                case 5:
                    arg1 = api.y1.DnsServerType_N91_98309020.DoH;
                    block = 8; continue;
                case 6:
                    arg1 = api.y1.DnsServerType_N91_98309020.Encrypted;
                    block = 8; continue;
                case 7:
                    arg1 = api.y1.DnsServerType_N91_98309020.Regular;
                case 8:
                    return arg1;
            }
        }
    }
}
