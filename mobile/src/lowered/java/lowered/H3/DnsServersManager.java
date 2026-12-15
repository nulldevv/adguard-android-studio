package lowered.H3;

/** DnsServersManager.kt (H3.d) */
public final class DnsServersManager {
    /** LH3/d$a; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** LH3/f; */
    public Object storage;
    /** LH3/g; */
    public Object validator;
    /** Lu3/d; */
    public Object dataModel;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.H3.DnsServersManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H3.DnsServersManager$a) o0).$init(o1);
        api.H3.DnsServersManager.d = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.H3.DnsServersManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.H3.DnsServersManager.e = o0;
        return;
    }

    /** <init>(LH3/f;LH3/g;Lm3/N;)V */
    public static void initialize(Object self, Object storage, Object validator, Object threading) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "validator";
        api.kotlin.jvm.internal.Intrinsics.g(validator, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = api.u3.BaseDataModel.$allocate();
        o1 = "data-model-calculate-dns-servers-manager";
        threading = ((api.m3.Threading) threading).b(o1);
        o1 = "dns-servers-manager";
        ((api.u3.BaseDataModel) o0).$init(o1, threading);
        ((api.H3.DnsServersManager) self).$init(storage, validator, o0);
        return;
    }

    /** <init>(LH3/f;LH3/g;Lu3/a;)V */
    public static void initialize$2(Object self, Object storage, Object validator, Object baseDataModel) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.H3.DnsServersManager) self).storage = storage;
        ((api.H3.DnsServersManager) self).validator = validator;
        storage = api.H3.DnsServersManager$f.$allocate();
        ((api.H3.DnsServersManager$f) storage).$init(self);
        storage = api.x3.DataModelExtensions.b(baseDataModel, storage);
        ((api.H3.DnsServersManager) self).dataModel = storage;
        return;
    }

    /** a(LH3/d;LH3/d$c;)LH3/d$c; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.H3.DnsServersManager) arg1).h(arg2);
        return arg1;
    }

    /** b(LH3/d;)LH3/f; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.H3.DnsServersManager) arg1).storage;
        return arg1;
    }

    /** c(LH3/d;)Ljava/util/List; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.H3.DnsServersManager) arg1).getStorageCustomServersOrDefault();
        return arg1;
    }

    /** d(LH3/d;Lkotlin/jvm/functions/Function1;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.H3.DnsServersManager) arg1).t(arg2);
        return;
    }

    /** e(Ljava/lang/String;Ljava/util/List;LI3/c;)LI3/b; */
    public static Object e(Object self, Object name, Object upstreams, Object type) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "upstreams";
        api.kotlin.jvm.internal.Intrinsics.g(upstreams, o0);
        i0 = 1;
        name = ((api.H3.DnsServersManager) self).f(name, upstreams, i0, type);
        return name;
    }

    /** f(Ljava/lang/String;Ljava/util/List;ZLI3/c;)LI3/b; */
    public static Object f(Object self, Object name, Object upstreams, int selectServer, Object type) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(name, o0);
                    o0 = "upstreams";
                    api.kotlin.jvm.internal.Intrinsics.g(upstreams, o0);
                    name = ((api.H3.DnsServersManager) self).i(name, upstreams, type);
                    if (name != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    name = null;
                    return name;
                case 2:
                    upstreams = ((api.H3.DnsServersManager) self).dataModel;
                    type = api.H3.DnsServersManager$d.$allocate();
                    ((api.H3.DnsServersManager$d) type).$init(name, self, selectServer);
                    ((api.u3.DataModel) upstreams).a(type);
                    return name;
            }
        }
    }

    /** g(LI3/b;IZ)V */
    public static void g(Object self, Object server, int idx, int selected) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "server";
        api.kotlin.jvm.internal.Intrinsics.g(server, o0);
        o0 = ((api.H3.DnsServersManager) self).dataModel;
        o1 = api.H3.DnsServersManager$e.$allocate();
        ((api.H3.DnsServersManager$e) o1).$init(idx, server, self, selected);
        ((api.u3.DataModel) o0).a(o1);
        return;
    }

    /** h(LH3/d$c;)LH3/d$c; */
    public static Object h(Object self, Object existingData) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    if (existingData == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.H3.DnsServersManager$c) existingData).a();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o8 = o1;
                    block = 5; continue;
                case 4:
                    o1 = ((api.H3.DnsServersManager) o0).storage;
                    o1 = ((api.H3.DnsServersStorage) o1).z3();
                    block = 3; continue;
                case 5:
                    if (existingData == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.H3.DnsServersManager$c) existingData).f();
                    o1 = api.f7.q.q(o1);
                    o2 = ((api.H3.DnsServersManager$c) existingData).d();
                    o1 = api.f7.q.H0(o1, o2);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = ((api.H3.DnsServersManager) o0).storage;
                    o1 = ((api.H3.DnsServersStorage) o1).u3();
                case 8:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o9 = o3;
                    o9 = bridge.Runtime.cast(o9, api.I3.DnsProvider.class);
                    o3 = ((api.I3.DnsProvider) o9).getServers();
                    o12 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o12).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 11:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 12:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.I3.FeaturedDnsServer.class);
                    o5 = ((api.I3.DnsServer) o5).getType();
                    i5 = ((api.java.util.Set) o8).contains(o5);
                    if (i5 == 0) { block = 11; continue; }
                case 13:
                    ((api.java.util.Collection) o12).add(o4);
                    block = 11; continue;
                case 14:
                    i16 = 59;
                    i17 = 0;
                    o17 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    o3 = api.I3.DnsProvider.b(o9, o10, o11, o12, i13, o14, o15, i16, o17);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 9; continue;
                case 15:
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 16:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    i4 = 10000;
                    i5 = 0;
                    o5 = null;
                    if (i3 == 0) { block = 19; continue; }
                case 17:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o6 = o3;
                    o6 = bridge.Runtime.cast(o6, api.I3.DnsProvider.class);
                    i6 = ((api.I3.DnsProvider) o6).getId();
                    if (i6 != i4) { block = 16; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o3 = o5;
                case 20:
                    o1 = o3;
                    o1 = bridge.Runtime.cast(o1, api.I3.DnsProvider.class);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 21:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 24; continue; }
                case 22:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.I3.DnsProvider.class);
                    i7 = ((api.I3.DnsProvider) o7).getId();
                    if (i7 == i4) { block = 21; continue; }
                case 23:
                    ((api.java.util.Collection) o3).add(o6);
                    block = 21; continue;
                case 24:
                    if (existingData == null) { block = 28; continue; }
                case 25:
                    o2 = ((api.H3.DnsServersManager$c) existingData).b();
                    if (o2 != null) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o6 = o2;
                    block = 29; continue;
                case 28:
                    o2 = ((api.H3.DnsServersManager) self).getStorageCustomServersOrDefault();
                    o2 = api.f7.q.b1(o2);
                    block = 27; continue;
                case 29:
                    if (existingData == null) { block = 32; continue; }
                case 30:
                    o2 = ((api.H3.DnsServersManager$c) existingData).e();
                    if (o2 == null) { block = 32; continue; }
                case 31:
                    i2 = ((api.I3.DnsServer) o2).getId();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 33; continue;
                case 32:
                    o2 = ((api.H3.DnsServersManager) o0).storage;
                    o2 = ((api.H3.DnsServersStorage) o2).y3();
                case 33:
                    if (existingData == null) { block = 37; continue; }
                case 34:
                    o4 = ((api.H3.DnsServersManager$c) existingData).c();
                    if (o4 != null) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    o7 = o4;
                    block = 38; continue;
                case 37:
                    o4 = ((api.H3.DnsServersManager) self).getStoragePreferredServersByUserOrDefault();
                    block = 36; continue;
                case 38:
                    if (existingData == null) { block = 42; continue; }
                case 39:
                    o4 = ((api.H3.DnsServersManager$c) existingData).e();
                    if (o4 != null) { block = 41; continue; }
                case 40:
                    block = 42; continue;
                case 41:
                    o9 = o4;
                    block = 58; continue;
                case 42:
                    if (o2 == null) { block = 57; continue; }
                case 43:
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o4 = ((api.java.lang.Iterable) o6).iterator();
                case 44:
                    i9 = ((api.java.util.Iterator) o4).hasNext();
                    if (i9 == 0) { block = 47; continue; }
                case 45:
                    o9 = ((api.java.util.Iterator) o4).next();
                    o10 = o9;
                    o10 = bridge.Runtime.cast(o10, api.I3.DnsServer.class);
                    i10 = ((api.I3.DnsServer) o10).getId();
                    if (i10 != i2) { block = 44; continue; }
                case 46:
                    block = 48; continue;
                case 47:
                    o9 = o5;
                case 48:
                    o9 = bridge.Runtime.cast(o9, api.I3.DnsServer.class);
                    if (o9 != null) { block = 58; continue; }
                case 49:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o9 = ((api.java.lang.Iterable) o3).iterator();
                case 50:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 52; continue; }
                case 51:
                    o10 = ((api.java.util.Iterator) o9).next();
                    o10 = bridge.Runtime.cast(o10, api.I3.DnsProvider.class);
                    o10 = ((api.I3.DnsProvider) o10).getServers();
                    api.f7.q.C(o4, o10);
                    block = 50; continue;
                case 52:
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 53:
                    i9 = ((api.java.util.Iterator) o4).hasNext();
                    if (i9 == 0) { block = 56; continue; }
                case 54:
                    o9 = ((api.java.util.Iterator) o4).next();
                    o10 = o9;
                    o10 = bridge.Runtime.cast(o10, api.I3.FeaturedDnsServer.class);
                    i10 = ((api.I3.DnsServer) o10).getId();
                    if (i10 != i2) { block = 53; continue; }
                case 55:
                    o5 = o9;
                case 56:
                    o9 = o5;
                    o9 = bridge.Runtime.cast(o9, api.I3.DnsServer.class);
                    block = 58; continue;
                case 57:
                    o9 = o5;
                case 58:
                    o10 = api.H3.DnsServersManager$c.$allocate();
                    o2 = o10;
                    o4 = o1;
                    o5 = o6;
                    o6 = o9;
                    ((api.H3.DnsServersManager$c) o2).$init(o3, o4, o5, o6, o7, o8);
                    return o10;
            }
        }
    }

    /** i(Ljava/lang/String;Ljava/util/List;LI3/c;)LI3/b; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.N8.o.y(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    if (arg3 != null) { block = 6; continue; }
                case 4:
                    arg3 = ((api.H3.DnsServersManager) self).m(arg2);
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.H3.DnsServersManager.e;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Failed to find available proto type for upstreams ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = " - type not supported in current configuration";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.Logger) arg1).debug(arg2);
                    return o1;
                case 6:
                    o0 = api.x5.IdGenerator.a;
                    o1 = ((api.H3.DnsServersManager) self).getStorageCustomServersOrDefault();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.I3.DnsServer.class);
                    i3 = ((api.I3.DnsServer) o3).getId();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 7; continue;
                case 9:
                    i1 = 1000;
                    i0 = ((api.x5.IdGenerator) o0).a(o2, i1);
                    o1 = api.I3.DnsServer.$allocate();
                    ((api.I3.DnsServer) o1).$init(arg2, arg1, i0, arg3);
                    return o1;
                case 10:
                    arg3 = api.H3.DnsServersManager.e;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Failed to create DNS server with name ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " and upstreams ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) arg3).debug(arg1);
                    return o1;
            }
        }
    }

    /** j()LH3/d$c; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H3.DnsServersManager) self).dataModel;
        o1 = api.H3.DnsServersManager$g.$allocate();
        ((api.H3.DnsServersManager$g) o1).$init(self);
        o0 = ((api.u3.DataModel) o0).d(o1);
        o0 = bridge.Runtime.cast(o0, api.H3.DnsServersManager$c.class);
        return o0;
    }

    /** k()LH3/d$c; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H3.DnsServersManager) self).dataModel;
        o1 = api.H3.DnsServersManager$h.$allocate();
        ((api.H3.DnsServersManager$h) o1).$init(self);
        o0 = ((api.u3.DataModel) o0).c(o1);
        o0 = bridge.Runtime.cast(o0, api.H3.DnsServersManager$c.class);
        return o0;
    }

    /** l(LI3/a;LH3/d$c;)LI3/e; */
    public static Object l(Object self, Object provider, Object data) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "provider";
                    api.kotlin.jvm.internal.Intrinsics.g(provider, o0);
                    o0 = "data";
                    api.kotlin.jvm.internal.Intrinsics.g(data, o0);
                    o0 = ((api.H3.DnsServersManager$c) data).c();
                    i1 = ((api.I3.DnsProvider) provider).getId();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.I3.DnsServerType.class);
                    data = ((api.H3.DnsServersManager$c) data).a();
                    provider = ((api.I3.DnsProvider) provider).getServers();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    provider = ((api.java.lang.Iterable) provider).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) provider).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) provider).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.FeaturedDnsServer.class);
                    o3 = ((api.I3.DnsServer) o3).getType();
                    i3 = ((api.java.util.Set) data).contains(o3);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    iA1 = 0;
                    provider = null;
                    if (o0 == null) { block = 14; continue; }
                case 5:
                    iA2 = ((api.java.util.Set) data).contains(o0);
                    if (iA2 == 0) { block = 12; continue; }
                case 6:
                    data = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) data).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) data).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.FeaturedDnsServer.class);
                    o3 = ((api.I3.DnsServer) o3).getType();
                    if (o3 != o0) { block = 7; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o2 = provider;
                case 11:
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    block = 13; continue;
                case 12:
                    o2 = provider;
                case 13:
                    if (o2 != null) { block = 44; continue; }
                case 14:
                    data = ((api.java.lang.Iterable) o1).iterator();
                case 15:
                    i0 = ((api.java.util.Iterator) data).hasNext();
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    o0 = ((api.java.util.Iterator) data).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    o2 = ((api.I3.DnsServer) o2).getType();
                    o3 = api.I3.DnsServerType.DoH;
                    if (o2 != o3) { block = 15; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o0 = provider;
                case 19:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    if (o2 != null) { block = 44; continue; }
                case 20:
                    data = ((api.java.lang.Iterable) o1).iterator();
                case 21:
                    i0 = ((api.java.util.Iterator) data).hasNext();
                    if (i0 == 0) { block = 24; continue; }
                case 22:
                    o0 = ((api.java.util.Iterator) data).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    o2 = ((api.I3.DnsServer) o2).getType();
                    o3 = api.I3.DnsServerType.DoT;
                    if (o2 != o3) { block = 21; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o0 = provider;
                case 25:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    if (o2 != null) { block = 44; continue; }
                case 26:
                    data = ((api.java.lang.Iterable) o1).iterator();
                case 27:
                    i0 = ((api.java.util.Iterator) data).hasNext();
                    if (i0 == 0) { block = 30; continue; }
                case 28:
                    o0 = ((api.java.util.Iterator) data).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    o2 = ((api.I3.DnsServer) o2).getType();
                    o3 = api.I3.DnsServerType.DoQ;
                    if (o2 != o3) { block = 27; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    o0 = provider;
                case 31:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    if (o2 != null) { block = 44; continue; }
                case 32:
                    data = ((api.java.lang.Iterable) o1).iterator();
                case 33:
                    i0 = ((api.java.util.Iterator) data).hasNext();
                    if (i0 == 0) { block = 36; continue; }
                case 34:
                    o0 = ((api.java.util.Iterator) data).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    o2 = ((api.I3.DnsServer) o2).getType();
                    o3 = api.I3.DnsServerType.Encrypted;
                    if (o2 != o3) { block = 33; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    o0 = provider;
                case 37:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    if (o2 != null) { block = 44; continue; }
                case 38:
                    data = ((api.java.lang.Iterable) o1).iterator();
                case 39:
                    i0 = ((api.java.util.Iterator) data).hasNext();
                    if (i0 == 0) { block = 42; continue; }
                case 40:
                    o0 = ((api.java.util.Iterator) data).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    o2 = ((api.I3.DnsServer) o2).getType();
                    o3 = api.I3.DnsServerType.Regular;
                    if (o2 != o3) { block = 39; continue; }
                case 41:
                    provider = o0;
                case 42:
                    o2 = provider;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    if (o2 != null) { block = 44; continue; }
                case 43:
                    provider = api.f7.q.n0(o1);
                    o2 = provider;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                case 44:
                    return o2;
            }
        }
    }

    /** m(Ljava/util/List;)LI3/c; */
    public static Object m(Object self, Object upstreams) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "upstreams";
                    api.kotlin.jvm.internal.Intrinsics.g(upstreams, o0);
                    upstreams = ((api.java.lang.Iterable) upstreams).iterator();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                case 1:
                    i2 = ((api.java.util.Iterator) upstreams).hasNext();
                    if (i2 == 0) { block = 21; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) upstreams).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = "https://";
                    i4 = 1;
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.I3.DnsServerType.DoH;
                    block = 17; continue;
                case 4:
                    o3 = "h3://";
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.I3.DnsServerType.DoH;
                    block = 17; continue;
                case 6:
                    o3 = "tls://";
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.I3.DnsServerType.DoT;
                    block = 17; continue;
                case 8:
                    o3 = "sdns://";
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.I3.DnsServerType.Encrypted;
                    block = 17; continue;
                case 10:
                    o3 = "quic://";
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.I3.DnsServerType.DoQ;
                    block = 17; continue;
                case 12:
                    o3 = "udp://";
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o2 = api.I3.DnsServerType.Regular;
                    block = 17; continue;
                case 14:
                    o3 = api.G5.Networker.n;
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    i2 = api.G5.NetworkerCommonPart.d(o3, o2, i4, i5, o0);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    o2 = api.I3.DnsServerType.Regular;
                    block = 17; continue;
                case 16:
                    o2 = o0;
                case 17:
                    if (o1 == null) { block = 20; continue; }
                case 18:
                    if (o1 == o2) { block = 20; continue; }
                case 19:
                    upstreams = api.I3.DnsServerType.Multitypes;
                    return upstreams;
                case 20:
                    o1 = o2;
                    block = 1; continue;
                case 21:
                    return o1;
            }
        }
    }

    /** n()Ljava/util/List; */
    public static Object getStorageCustomServersOrDefault(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H3.DnsServersManager) self).storage;
                    o0 = ((api.H3.DnsServersStorage) o0).N1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.H3.DnsServersManager$b.a;
                    o0 = ((api.H3.DnsServersManager$b) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** o()Ljava/util/Map; */
    public static Object getStoragePreferredServersByUserOrDefault(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H3.DnsServersManager) self).storage;
                    o0 = ((api.H3.DnsServersStorage) o0).w3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.H3.DnsServersManager$b.a;
                    o0 = ((api.H3.DnsServersManager$b) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** p(I)V */
    public static void p(Object self, int serverId) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H3.DnsServersManager) self).dataModel;
        o1 = api.H3.DnsServersManager$i.$allocate();
        ((api.H3.DnsServersManager$i) o1).$init(self, serverId);
        ((api.u3.DataModel) o0).a(o1);
        return;
    }

    /** q(Ljava/util/List;)V */
    public static void q(Object self, Object newServers) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "newServers";
        api.kotlin.jvm.internal.Intrinsics.g(newServers, o0);
        o0 = ((api.H3.DnsServersManager) self).dataModel;
        o1 = api.H3.DnsServersManager$j.$allocate();
        ((api.H3.DnsServersManager$j) o1).$init(newServers, self);
        ((api.u3.DataModel) o0).a(o1);
        return;
    }

    /** r(LI3/b;)V */
    public static void r(Object self, Object server) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H3.DnsServersManager) self).dataModel;
        o1 = api.H3.DnsServersManager$k.$allocate();
        ((api.H3.DnsServersManager$k) o1).$init(self, server);
        ((api.u3.DataModel) o0).a(o1);
        return;
    }

    /** s(ILjava/lang/String;Ljava/util/List;)V */
    public static void s(Object self, int serverId, Object name, Object upstreams) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = ((api.H3.DnsServersManager) self).dataModel;
        o1 = api.H3.DnsServersManager$l.$allocate();
        ((api.H3.DnsServersManager$l) o1).$init(self, serverId, name, upstreams);
        ((api.u3.DataModel) o0).a(o1);
        return;
    }

    /** t(Lkotlin/jvm/functions/Function1;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H3.DnsServersManager) self).storage;
        o1 = ((api.H3.DnsServersManager) self).getStorageCustomServersOrDefault();
        o1 = api.f7.q.b1(o1);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o1);
        ((api.H3.DnsServersStorage) o0).x3(o1);
        return;
    }
}
