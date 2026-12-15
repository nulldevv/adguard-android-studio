package lowered.l1;

/** VpnSettingsManagerImpl.kt (l1.b) */
public final class VpnSettingsManagerImpl {
    /** LE1/Y; */
    public Object storage;
    /** Ll1/a$a; */
    public Object defaults;

    /** <init>(LE1/Y;)V */
    public static void initialize(Object self, Object storage) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        ((api.java.lang.Object) self).$init();
        ((api.l1.VpnSettingsManagerImpl) self).storage = storage;
        storage = api.l1.VpnSettingsManager$a.$allocate();
        o7 = "2001:db8:ad:0:ff::";
        i8 = 0;
        o8 = null;
        i2 = 9000;
        o3 = "172.18.11.218";
        i4 = 1;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = storage;
        ((api.l1.VpnSettingsManager$a) o1).$init(i2, o3, i4, i5, i6, o7, i8);
        ((api.l1.VpnSettingsManagerImpl) self).defaults = storage;
        return;
    }

    /** z(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z */
    public static int z(Object self, Object value, Object isValid, Object write) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) value).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    isValid = ((api.kotlin.jvm.functions.Function1) isValid).invoke(value);
                    isValid = bridge.Runtime.cast(isValid, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) isValid).booleanValue();
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    value = null;
                    return iA1;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) write).invoke(value);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** D(Li0/a;)V */
    public static void D(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.i0.VpnSettingsImpExData) params).getMtu();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.l1.VpnSettingsManagerImpl) self).getMtu();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.l1.VpnSettingsManagerImpl) self).e2(o0);
                case 3:
                    o0 = ((api.i0.VpnSettingsImpExData) params).getIpv4Address();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.l1.VpnSettingsManagerImpl) self).getIpv4Address();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.l1.VpnSettingsManagerImpl) self).setIpv4Address(o0);
                case 6:
                    o0 = ((api.i0.VpnSettingsImpExData) params).getIncludeGateway();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.l1.VpnSettingsManagerImpl) self).getIncludeGateway();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    ((api.l1.VpnSettingsManagerImpl) self).setIncludeGateway(i0);
                case 9:
                    o0 = ((api.i0.VpnSettingsImpExData) params).getForceIPv4DefaultRoute();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.l1.VpnSettingsManagerImpl) self).getForceIPv4DefaultRoute();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.l1.VpnSettingsManagerImpl) self).setForceIPv4DefaultRoute(i0);
                case 12:
                    o0 = ((api.i0.VpnSettingsImpExData) params).getForceIPv4ComplexRoute();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.l1.VpnSettingsManagerImpl) self).getForceIPv4ComplexRoute();
                    if (i1 == i0) { block = 15; continue; }
                case 14:
                    ((api.l1.VpnSettingsManagerImpl) self).setForceIPv4ComplexRoute(i0);
                case 15:
                    o0 = ((api.i0.VpnSettingsImpExData) params).getIpv6Address();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o1 = ((api.l1.VpnSettingsManagerImpl) self).getIpv6Address();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    ((api.l1.VpnSettingsManagerImpl) self).setIpv6Address(o0);
                case 18:
                    params = ((api.i0.VpnSettingsImpExData) params).getWritePcap();
                    if (params == null) { block = 21; continue; }
                case 19:
                    iA1 = ((api.java.lang.Boolean) params).booleanValue();
                    i0 = ((api.l1.VpnSettingsManagerImpl) self).getWritePcap();
                    if (i0 == iA1) { block = 21; continue; }
                case 20:
                    ((api.l1.VpnSettingsManagerImpl) self).setWritePcap(iA1);
                case 21:
                    return;
            }
        }
    }

    /** G4()V */
    public static void G4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.VpnServiceSettingsStorage) o0).A2(o1);
        return;
    }

    /** K1(Ljava/lang/String;)V */
    public static void setIpv4Address(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.l1.VpnSettingsManagerImpl) self).defaults;
                    arg1 = ((api.l1.VpnSettingsManager$a) arg1).d();
                case 2:
                    ((api.E1.VpnServiceSettingsStorage) o0).A2(arg1);
                    return;
            }
        }
    }

    /** M7(Ljava/lang/Integer;)Z */
    public static int M7(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.l1.VpnSettingsManagerImpl$e.$allocate();
        ((api.l1.VpnSettingsManagerImpl$e) o0).$init(self);
        iA1 = ((api.l1.VpnSettingsManagerImpl) self).U0(value, o0);
        return iA1;
    }

    /** Q()Z */
    public static int getIncludeGateway(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.VpnServiceSettingsStorage) o0).Q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).defaults;
                    i0 = ((api.l1.VpnSettingsManager$a) o0).c();
                case 3:
                    return i0;
            }
        }
    }

    /** R0()Li0/a; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        o8 = api.i0.VpnSettingsImpExData.$allocate();
        i0 = ((api.l1.VpnSettingsManagerImpl) self).getMtu();
        o1 = api.java.lang.Integer.valueOf(i0);
        o2 = ((api.l1.VpnSettingsManagerImpl) self).getIpv4Address();
        i0 = ((api.l1.VpnSettingsManagerImpl) self).getIncludeGateway();
        o3 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.l1.VpnSettingsManagerImpl) self).getForceIPv4DefaultRoute();
        o4 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.l1.VpnSettingsManagerImpl) self).getForceIPv4ComplexRoute();
        o5 = api.java.lang.Boolean.valueOf(i0);
        o6 = ((api.l1.VpnSettingsManagerImpl) self).getIpv6Address();
        i0 = ((api.l1.VpnSettingsManagerImpl) self).getWritePcap();
        o7 = api.java.lang.Boolean.valueOf(i0);
        o0 = o8;
        ((api.i0.VpnSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** U0(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Z */
    public static int U0(Object self, Object value, Object write) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) value).intValue();
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    value = null;
                    return iA1;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) write).invoke(value);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** W4()V */
    public static void W4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.VpnServiceSettingsStorage) o0).w2(o1);
        return;
    }

    /** W6()V */
    public static void W6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.VpnServiceSettingsStorage) o0).x2(o1);
        return;
    }

    /** c2(Ljava/lang/String;)V */
    public static void setIpv6Address(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.l1.VpnSettingsManagerImpl) self).defaults;
                    arg1 = ((api.l1.VpnSettingsManager$a) arg1).e();
                case 2:
                    ((api.E1.VpnServiceSettingsStorage) o0).z2(arg1);
                    return;
            }
        }
    }

    /** d9(Lcom/adguard/android/storage/RoutingMode;)Ll1/a$a; */
    public static Object d9(Object self, Object routingMode) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o7 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "routingMode";
                    api.kotlin.jvm.internal.Intrinsics.g(routingMode, o0);
                    o0 = api.l1.VpnSettingsManager$a.$allocate();
                    i2 = ((api.l1.VpnSettingsManagerImpl) self).getMtu();
                    o3 = ((api.l1.VpnSettingsManagerImpl) self).getIpv4Address();
                    i4 = ((api.l1.VpnSettingsManagerImpl) self).getIncludeGateway();
                    i5 = ((api.l1.VpnSettingsManagerImpl) self).getForceIPv4DefaultRoute();
                    i6 = ((api.l1.VpnSettingsManagerImpl) self).getForceIPv4ComplexRoute();
                    o7 = ((api.l1.VpnSettingsManagerImpl) self).getIpv6Address();
                    i8 = ((api.l1.VpnSettingsManagerImpl) self).getWritePcap();
                    o1 = o0;
                    ((api.l1.VpnSettingsManager$a) o1).$init(i2, o3, i4, i5, i6, o7, i8);
                    o1 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    if (routingMode != o1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** e2(Ljava/lang/Integer;)V */
    public static void e2(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.l1.VpnSettingsManagerImpl) self).defaults;
                    iA1 = ((api.l1.VpnSettingsManager$a) value).f();
                    value = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.VpnServiceSettingsStorage) o0).y2(value);
                    return;
            }
        }
    }

    /** ga()V */
    public static void ga(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.VpnServiceSettingsStorage) o0).z2(o1);
        return;
    }

    /** h4(Ljava/lang/String;)Z */
    public static int h4(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = api.l1.VpnSettingsManagerImpl$a.e;
        o1 = api.l1.VpnSettingsManagerImpl$b.$allocate();
        ((api.l1.VpnSettingsManagerImpl$b) o1).$init(self);
        iA1 = ((api.l1.VpnSettingsManagerImpl) self).z(value, o0, o1);
        return iA1;
    }

    /** l()Z */
    public static int getForceIPv4ComplexRoute(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.VpnServiceSettingsStorage) o0).l();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).defaults;
                    i0 = ((api.l1.VpnSettingsManager$a) o0).a();
                case 3:
                    return i0;
            }
        }
    }

    /** l2()Ljava/lang/String; */
    public static Object getIpv4Address(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.VpnServiceSettingsStorage) o0).l2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).defaults;
                    o0 = ((api.l1.VpnSettingsManager$a) o0).d();
                case 2:
                    return o0;
            }
        }
    }

    /** m0()I */
    public static int getMtu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.VpnServiceSettingsStorage) o0).m0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).defaults;
                    i0 = ((api.l1.VpnSettingsManager$a) o0).f();
                case 3:
                    return i0;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.i0.VpnSettingsImpExData.class);
        ((api.l1.VpnSettingsManagerImpl) self).D(arg1);
        return;
    }

    /** q6(Ljava/lang/String;)Z */
    public static int q6(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = api.l1.VpnSettingsManagerImpl$c.e;
        o1 = api.l1.VpnSettingsManagerImpl$d.$allocate();
        ((api.l1.VpnSettingsManagerImpl$d) o1).$init(self);
        iA1 = ((api.l1.VpnSettingsManagerImpl) self).z(value, o0, o1);
        return iA1;
    }

    /** q9()V */
    public static void q9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.VpnServiceSettingsStorage) o0).B2(o1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).R0();
        return o0;
    }

    /** t8()V */
    public static void t8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.VpnServiceSettingsStorage) o0).C2(o1);
        return;
    }

    /** u2()Z */
    public static int getWritePcap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.VpnServiceSettingsStorage) o0).u2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).defaults;
                    i0 = ((api.l1.VpnSettingsManager$a) o0).g();
                case 3:
                    return i0;
            }
        }
    }

    /** v2()Z */
    public static int getForceIPv4DefaultRoute(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.VpnServiceSettingsStorage) o0).v2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).defaults;
                    i0 = ((api.l1.VpnSettingsManager$a) o0).b();
                case 3:
                    return i0;
            }
        }
    }

    /** w8(Z)V */
    public static void setForceIPv4DefaultRoute(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.VpnServiceSettingsStorage) o0).B2(oA1);
        return;
    }

    /** xa(Z)V */
    public static void setIncludeGateway(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.VpnServiceSettingsStorage) o0).w2(oA1);
        return;
    }

    /** y4(Z)V */
    public static void setForceIPv4ComplexRoute(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.VpnServiceSettingsStorage) o0).x2(oA1);
        return;
    }

    /** ya()V */
    public static void ya(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.VpnServiceSettingsStorage) o0).y2(o1);
        return;
    }

    /** z0()Ljava/lang/String; */
    public static Object getIpv6Address(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.VpnServiceSettingsStorage) o0).z0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.l1.VpnSettingsManagerImpl) self).defaults;
                    o0 = ((api.l1.VpnSettingsManager$a) o0).e();
                case 2:
                    return o0;
            }
        }
    }

    /** z7(Z)V */
    public static void setWritePcap(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l1.VpnSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.VpnServiceSettingsStorage) o0).C2(oA1);
        return;
    }
}
