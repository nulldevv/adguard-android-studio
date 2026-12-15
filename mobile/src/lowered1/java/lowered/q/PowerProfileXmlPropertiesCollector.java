package lowered.q;

/** PowerProfileXmlPropertiesCollector.kt (q.c) */
public final class PowerProfileXmlPropertiesCollector {
    /** Lq/c$a; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    /** Landroid/content/Context; */
    public Object context;
    public int powerProfileId;
    public double parsedBatteryCapacity;
    public double parsedCpuActive;
    public double parsedRadioActive;
    public double parsedWifiActive;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q.PowerProfileXmlPropertiesCollector$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q.PowerProfileXmlPropertiesCollector$a) o0).$init(o1);
        api.q.PowerProfileXmlPropertiesCollector.g = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.q.PowerProfilePropertiesCollector.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.q.PowerProfileXmlPropertiesCollector.h = o0;
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize(Object self, Object context, int powerProfileId) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q.PowerProfileXmlPropertiesCollector) self).context = context;
        ((api.q.PowerProfileXmlPropertiesCollector) self).powerProfileId = powerProfileId;
        ((api.q.PowerProfileXmlPropertiesCollector) self).l();
        return;
    }

    /** a()D */
    public static double getBatteryCapacity(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).parsedBatteryCapacity);
        return Double.longBitsToDouble(l0);
    }

    /** b()D */
    public static double getCpuActive(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).parsedCpuActive);
        return Double.longBitsToDouble(l0);
    }

    /** c()D */
    public static double getWifiActive(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).parsedWifiActive);
        return Double.longBitsToDouble(l0);
    }

    /** d()D */
    public static double getRadioActive(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).parsedRadioActive);
        return Double.longBitsToDouble(l0);
    }

    /** e(I[Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lq/c$b; */
    public static Object e(Object self, int cluster, Object array, Object powerPrefix, Object speedPrefix) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int iA2 = 0;
        long l0 = 0L;
        array = ((Object[]) array)[cluster];
        l0 = Double.doubleToRawLongBits(((api.java.lang.Double) array).doubleValue());
        iA2 = api.v7.a.c(Double.longBitsToDouble(l0));
        o0 = api.q.PowerProfileXmlPropertiesCollector$b.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(speedPrefix);
        ((api.java.lang.StringBuilder) o1).append(cluster);
        speedPrefix = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(powerPrefix);
        ((api.java.lang.StringBuilder) o1).append(cluster);
        oA1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.q.PowerProfileXmlPropertiesCollector$b) o0).$init(speedPrefix, oA1, iA2);
        return o0;
    }

    /** f(Ljava/util/Map;Ljava/lang/String;D)D */
    public static double f(Object self, Object arg1, Object arg2, double arg3) throws Throwable {
        long bits3 = Double.doubleToRawLongBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        long l2 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.util.Map) arg1).get(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double[].class);
                        if (arg1 == null) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 1:
                    try {
                        i0 = java.lang.reflect.Array.getLength(arg1);
                        i1 = 0;
                        o1 = null;
                        if (i0 != 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        arg1 = o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        if (arg1 == null) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i0 = 0;
                        o0 = null;
                        arg1 = ((Object[]) arg1)[i0];
                        l2 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                        l4 = 4621819117588971520L;
                        i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4));
                        if (i0 > 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o0 = "wifi.active";
                        i4 = 1;
                        i0 = api.N8.o.x(arg2, o0, i4);
                        if (i0 != 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o0 = "cpu.active";
                        i0 = api.N8.o.x(arg2, o0, i4);
                        if (i0 != 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.q.PowerProfileXmlPropertiesCollector.h;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o4 = "Using default value for ";
                        ((api.java.lang.StringBuilder) o0).append(o4);
                        ((api.java.lang.StringBuilder) o0).append(arg2);
                        o4 = " instead of ";
                        ((api.java.lang.StringBuilder) o0).append(o4);
                        ((api.java.lang.StringBuilder) o0).append(Double.longBitsToDouble(l2));
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.Logger) arg1).info(o0);
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o1 = arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        if (o1 == null) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        bits3 = Double.doubleToRawLongBits(((api.java.lang.Double) o1).doubleValue());
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    o0 = api.q.PowerProfileXmlPropertiesCollector.h;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot execute getAveragePower(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ")\n";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).warn(arg2, arg1);
                case 14:
                    return Double.longBitsToDouble(bits3);
            }
        }
    }

    /** g(Ljava/util/Map;Ljava/lang/String;I)D */
    public static double g(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).get(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double[].class);
                    l0 = 0L;
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    if (arg3 >= 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 1;
                    if (iA2 != i0) { block = 7; continue; }
                case 6:
                    iA2 = 0;
                    arg2 = null;
                    arg1 = ((Object[]) arg1)[iA2];
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    block = 10; continue;
                case 7:
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    if (iA2 <= arg3) { block = 9; continue; }
                case 8:
                    arg1 = ((Object[]) arg1)[arg3];
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    block = 10; continue;
                case 9:
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    iA2 = iA2 - i0;
                    arg1 = ((Object[]) arg1)[iA2];
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                case 10:
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** h(Ljava/util/Map;[Lq/c$b;II)D */
    public static double h(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 < 0) { block = 3; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (arg3 >= i0) { block = 3; continue; }
                case 2:
                    arg2 = ((Object[]) arg2)[arg3];
                    arg2 = ((api.q.PowerProfileXmlPropertiesCollector$b) arg2).a();
                    lA1 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).g(arg1, arg2, arg4));
                    block = 4; continue;
                case 3:
                    lA1 = 0L;
                case 4:
                    return Double.longBitsToDouble(lA1);
            }
        }
    }

    /** i(Ljava/util/Map;[Lq/c$b;D)D */
    public static double i(Object self, Object arg1, Object arg2, double arg3) throws Throwable {
        long bits3 = Double.doubleToRawLongBits(arg3);
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        i1 = ((api.q.PowerProfileXmlPropertiesCollector) self).j(arg1, arg2, i0);
                        i2 = 1;
                        if (i1 != i2) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i1 = Float.floatToRawIntBits((float) i1);
                        i2 = 0x3f800000;
                        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                        i2 = 2;
                        i2 = Float.floatToRawIntBits((float) i2);
                        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                        i2 = api.v7.a.d(Float.intBitsToFloat(i1));
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        lA1 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).h(arg1, arg2, i0, i2));
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    l0 = 0L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(lA1), Double.longBitsToDouble(l0));
                    if (i0 > 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    bits3 = lA1;
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    arg2 = api.q.PowerProfileXmlPropertiesCollector.h;
                    o0 = "Cannot get cpu.active value\n";
                    ((api.C3.Logger) arg2).warn(o0, arg1);
                case 9:
                    return Double.longBitsToDouble(bits3);
            }
        }
    }

    /** j(Ljava/util/Map;[Lq/c$b;I)I */
    public static int j(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((Object[]) arg2)[arg3];
                    arg2 = ((api.q.PowerProfileXmlPropertiesCollector$b) arg2).b();
                    arg1 = ((api.java.util.Map) arg1).get(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double[].class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    arg2 = api.q.PowerProfileXmlPropertiesCollector.h;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "getNumSpeedStepsInCpuCluster: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(iA1);
                    oA3 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.Logger) arg2).debug(oA3);
                    block = 3; continue;
                case 2:
                    iA1 = 1;
                case 3:
                    return iA1;
            }
        }
    }

    /** k(Ljava/util/Map;)[Lq/c$b; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).keySet();
                    o1 = "cpu.speeds.cluster";
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.e7.Tuples$n.$allocate();
                    o2 = "cpu.active.cluster";
                    ((api.e7.Tuples$n) o0).$init(o2, o1);
                    block = 3; continue;
                case 2:
                    o0 = api.e7.Tuples$n.$allocate();
                    o1 = "cpu.core_power.cluster";
                    o2 = "cpu.core_speeds.cluster";
                    ((api.e7.Tuples$n) o0).$init(o1, o2);
                case 3:
                    o1 = ((api.e7.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = "cpu.clusters.cores";
                    arg1 = ((api.java.util.Map) arg1).get(o2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double[].class);
                    if (arg1 == null) { block = 10; continue; }
                case 4:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    if (arg1 == null) { block = 10; continue; }
                case 7:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    o3 = new api.q.PowerProfileXmlPropertiesCollector$b[i2];
                    i4 = 0;
                    o4 = null;
                case 8:
                    if (i4 >= i2) { block = 11; continue; }
                case 9:
                    o5 = ((api.q.PowerProfileXmlPropertiesCollector) self).e(i4, arg1, o1, o0);
                    ((Object[]) o3)[i4] = o5;
                    i4 = i4 + 1;
                    block = 8; continue;
                case 10:
                    arg1 = api.q.PowerProfileXmlPropertiesCollector$b.$allocate();
                    o0 = "cpu.speeds";
                    o1 = "cpu.active";
                    i2 = 1;
                    ((api.q.PowerProfileXmlPropertiesCollector$b) arg1).$init(o0, o1, i2);
                    o3 = new api.q.PowerProfileXmlPropertiesCollector$b[] {(api.q.PowerProfileXmlPropertiesCollector$b) arg1};
                case 11:
                    return o3;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i9 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q.PowerProfileXmlPropertiesCollector.h;
                    o1 = "Initializing PowerProfileXmlHandler";
                    ((api.C3.Logger) o0).info(o1);
                    o1 = ((api.q.PowerProfileXmlPropertiesCollector) self).context;
                    i2 = ((api.q.PowerProfileXmlPropertiesCollector) self).powerProfileId;
                    o1 = ((api.q.PowerProfileXmlPropertiesCollector) self).o(o1, i2);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    ((api.q.PowerProfileXmlPropertiesCollector) self).p();
                    return;
                case 2:
                    o2 = "battery.capacity";
                    i3 = ((api.java.util.Map) o1).containsKey(o2);
                    if (i3 == 0) { block = 15; continue; }
                case 3:
                    l3 = 4656510908468559872L;
                    l2 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).f(o1, o2, Double.longBitsToDouble(l3)));
                    ((api.q.PowerProfileXmlPropertiesCollector) self).parsedBatteryCapacity = Double.longBitsToDouble(l2);
                    o2 = "radio.active";
                    l3 = 4643985272004935680L;
                    l2 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).f(o1, o2, Double.longBitsToDouble(l3)));
                    ((api.q.PowerProfileXmlPropertiesCollector) self).parsedRadioActive = Double.longBitsToDouble(l2);
                    o2 = "wifi.active";
                    i3 = ((api.java.util.Map) o1).containsKey(o2);
                    l4 = 4629418941960159232L;
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    o2 = "wifi.controller.rx";
                    l2 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).f(o1, o2, Double.longBitsToDouble(l4)));
                    o6 = "wifi.controller.tx";
                    l4 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).f(o1, o6, Double.longBitsToDouble(l4)));
                    l6 = 4606281698874543309L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l6));
                    l6 = 4591870180066957722L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l6));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l4));
                    block = 6; continue;
                case 5:
                    l2 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).f(o1, o2, Double.longBitsToDouble(l4)));
                case 6:
                    ((api.q.PowerProfileXmlPropertiesCollector) self).parsedWifiActive = Double.longBitsToDouble(l2);
                    o2 = "cpu.suspend";
                    l3 = 0L;
                    l5 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).f(o1, o2, Double.longBitsToDouble(l3)));
                    o2 = "cpu.active";
                    l7 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).f(o1, o2, Double.longBitsToDouble(l3)));
                    o2 = "cpu.active.cluster0";
                    i9 = ((api.java.util.Map) o1).containsKey(o2);
                    if (i9 == 0) { block = 9; continue; }
                case 7:
                    l2 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).f(o1, o2, Double.longBitsToDouble(l3)));
                case 8:
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l5));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l7));
                    block = 14; continue;
                case 9:
                    o2 = "cpu.core_power.cluster0";
                    i9 = ((api.java.util.Map) o1).containsKey(o2);
                    if (i9 == 0) { block = 11; continue; }
                case 10:
                    l2 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).f(o1, o2, Double.longBitsToDouble(l3)));
                    block = 8; continue;
                case 11:
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) + Double.longBitsToDouble(l7));
                    l2 = 4607182418800017408L;
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(l5), Double.longBitsToDouble(l2));
                    if (i2 > 0) { block = 13; continue; }
                case 12:
                    l2 = 4636737291354636288L;
                    block = 14; continue;
                case 13:
                    l2 = l5;
                case 14:
                    o4 = ((api.q.PowerProfileXmlPropertiesCollector) self).k(o1);
                    l1 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).i(o1, o4, Double.longBitsToDouble(l2)));
                    ((api.q.PowerProfileXmlPropertiesCollector) self).parsedCpuActive = Double.longBitsToDouble(l1);
                    l3 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).parsedBatteryCapacity);
                    l5 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).parsedWifiActive);
                    l7 = Double.doubleToRawLongBits(((api.q.PowerProfileXmlPropertiesCollector) self).parsedRadioActive);
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o10 = "battery.capacity=";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    ((api.java.lang.StringBuilder) o9).append(Double.longBitsToDouble(l3));
                    o3 = " cpu.active=";
                    ((api.java.lang.StringBuilder) o9).append(o3);
                    ((api.java.lang.StringBuilder) o9).append(Double.longBitsToDouble(l1));
                    o1 = " wifi.active=";
                    ((api.java.lang.StringBuilder) o9).append(o1);
                    ((api.java.lang.StringBuilder) o9).append(Double.longBitsToDouble(l5));
                    o1 = " radio.active=";
                    ((api.java.lang.StringBuilder) o9).append(o1);
                    ((api.java.lang.StringBuilder) o9).append(Double.longBitsToDouble(l7));
                    o1 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    return;
                case 15:
                    ((api.q.PowerProfileXmlPropertiesCollector) self).p();
                    return;
            }
        }
    }

    /** m(Ljava/util/Map;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                    o2 = "name";
                    o1 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getAttributeValue(o1, o2);
                    ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                case 1:
                    o2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    o3 = "value";
                    i4 = 1;
                    i2 = api.N8.o.x(o2, o3, i4);
                    if (i2 == 0) { block = 10; continue; }
                case 2:
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getEventType();
                    i3 = 2;
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    block = 1; continue;
                case 4:
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    i3 = 4;
                    if (i2 != i3) { block = 9; continue; }
                case 5:
                    o2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getText();
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o3 = api.N8.o.j(o2);
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Double) o3).doubleValue());
                    block = 8; continue;
                case 7:
                    o3 = api.q.PowerProfileXmlPropertiesCollector.h;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Unexpected power profile value for ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o5 = ": ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o3).info(o2);
                    l2 = -4616189618054758400L;
                case 8:
                    o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                    ((api.java.util.List) o0).add(o2);
                case 9:
                    ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    block = 1; continue;
                case 10:
                    o2 = "";
                    o3 = "array";
                    i4 = 3;
                    ((api.org.xmlpull.v1.XmlPullParser) arg2).require(i4, o2, o3);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    iA2 = 0;
                    arg2 = null;
                    arg2 = new api.java.lang.Double[iA2];
                    arg2 = ((api.java.util.Collection) o0).toArray(arg2);
                    ((api.java.util.Map) arg1).put(o1, arg2);
                    return;
            }
        }
    }

    /** n(Ljava/util/Map;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = "name";
                    o0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getAttributeValue(o0, o1);
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    i2 = 4;
                    if (i1 != i2) { block = 5; continue; }
                case 1:
                    arg2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getText();
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    o1 = api.N8.o.j(arg2);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Double) o1).doubleValue());
                    block = 4; continue;
                case 3:
                    o1 = api.q.PowerProfileXmlPropertiesCollector.h;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Unexpected power profile value for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = ": ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).info(arg2);
                    l1 = -4616189618054758400L;
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    arg2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    arg2 = new api.java.lang.Double[] {(api.java.lang.Double) arg2};
                    ((api.java.util.Map) arg1).put(o0, arg2);
                case 5:
                    return;
            }
        }
    }

    /** o(Landroid/content/Context;I)Ljava/util/Map; */
    public static Object o(Object self, Object context, int powerProfileId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o1).$init();
                        context = ((api.android.content.Context) context).getResources();
                        context = ((api.android.content.res.Resources) context).getXml(powerProfileId);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (powerProfileId > 0) { block = 8; continue; }
                case 3:
                    try {
                        oA2 = api.q.PowerProfileXmlPropertiesCollector.h;
                        o2 = "Power profile resource was not found";
                        ((api.C3.Logger) oA2).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        api.r7.AutoCloseableJVM.a(context, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 18; continue;
                case 6:
                    context = caughtError;
                    block = 22; continue;
                case 7:
                    oA2 = caughtError;
                    block = 19; continue;
                case 8:
                    try {
                        powerProfileId = ((api.org.xmlpull.v1.XmlPullParser) context).next();
                        i2 = 1;
                        if (powerProfileId == i2) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        powerProfileId = ((api.org.xmlpull.v1.XmlPullParser) context).getEventType();
                        i2 = 2;
                        if (powerProfileId != i2) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        oA2 = ((api.org.xmlpull.v1.XmlPullParser) context).getName();
                        if (oA2 != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(oA2);
                        o2 = "item";
                        i2 = api.kotlin.jvm.internal.Intrinsics.b(oA2, o2);
                        if (i2 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(context);
                        ((api.q.PowerProfileXmlPropertiesCollector) self).n(o1, context);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        o2 = "array";
                        powerProfileId = api.kotlin.jvm.internal.Intrinsics.b(oA2, o2);
                        if (powerProfileId == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(context);
                        ((api.q.PowerProfileXmlPropertiesCollector) self).m(o1, context);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        oA2 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        api.r7.AutoCloseableJVM.a(context, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    return o1;
                case 19:
                    try {
                        throw (Throwable) oA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    o1 = caughtError;
                case 21:
                    try {
                        api.r7.AutoCloseableJVM.a(context, oA2);
                        throw (Throwable) o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 22:
                    oA2 = api.q.PowerProfileXmlPropertiesCollector.h;
                    o1 = "Exception while parsing xml \n";
                    ((api.C3.Logger) oA2).info(o1, context);
                    return o0;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 4656510908468559872L;
        ((api.q.PowerProfileXmlPropertiesCollector) self).parsedBatteryCapacity = Double.longBitsToDouble(l0);
        l0 = 4643985272004935680L;
        ((api.q.PowerProfileXmlPropertiesCollector) self).parsedRadioActive = Double.longBitsToDouble(l0);
        l0 = 4629418941960159232L;
        ((api.q.PowerProfileXmlPropertiesCollector) self).parsedWifiActive = Double.longBitsToDouble(l0);
        l0 = 4636737291354636288L;
        ((api.q.PowerProfileXmlPropertiesCollector) self).parsedCpuActive = Double.longBitsToDouble(l0);
        return;
    }
}
