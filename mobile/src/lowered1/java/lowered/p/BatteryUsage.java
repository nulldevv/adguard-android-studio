package lowered.p;

/** BatteryUsage.kt (p.b) */
public final class BatteryUsage {
    public long processBackgroundCpuTime;
    public long processBackgroundCpuTimeSeconds;
    public long childBackgroundCpuTime;
    public long childBackgroundCpuTimeSeconds;
    public long processForegroundCpuTime;
    public long processForegroundCpuTimeSeconds;
    public long childForegroundCpuTime;
    public long childForegroundCpuTimeSeconds;
    public long mobileBytesTransmitted;
    public long wifiBytesTransmitted;
    public double processBatteryUsage;
    public double childBatteryUsage;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o26 = null;
        int i25 = 0, i26 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L;
        o0 = self;
        i25 = 4095;
        i26 = 0;
        o26 = null;
        l1 = 0L;
        l3 = 0L;
        l5 = 0L;
        l7 = 0L;
        l9 = 0L;
        l11 = 0L;
        l13 = 0L;
        l15 = 0L;
        l17 = 0L;
        l19 = 0L;
        l21 = 0L;
        l23 = 0L;
        ((api.p.BatteryUsage) o0).$init(l1, l3, l5, l7, l9, l11, l13, l15, l17, l19, Double.longBitsToDouble(l21), Double.longBitsToDouble(l23), i25, o26);
        return;
    }

    /** <init>(JJJJJJJJJJDD)V */
    public static void initialize$2(Object self, long processBackgroundCpuTime, long processBackgroundCpuTimeSeconds, long childBackgroundCpuTime, long childBackgroundCpuTimeSeconds, long processForegroundCpuTime, long processForegroundCpuTimeSeconds, long childForegroundCpuTime, long childForegroundCpuTimeSeconds, long mobileBytesTransmitted, long wifiBytesTransmitted, double processBatteryUsage, double childBatteryUsage) throws Throwable {
        long bits11 = Double.doubleToRawLongBits(processBatteryUsage);
        long bits12 = Double.doubleToRawLongBits(childBatteryUsage);
        Object o0 = null;
        long l1 = 0L;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        l1 = processBackgroundCpuTime;
        ((api.p.BatteryUsage) o0).processBackgroundCpuTime = l1;
        l1 = processBackgroundCpuTimeSeconds;
        ((api.p.BatteryUsage) o0).processBackgroundCpuTimeSeconds = l1;
        l1 = childBackgroundCpuTime;
        ((api.p.BatteryUsage) o0).childBackgroundCpuTime = l1;
        l1 = childBackgroundCpuTimeSeconds;
        ((api.p.BatteryUsage) o0).childBackgroundCpuTimeSeconds = l1;
        l1 = processForegroundCpuTime;
        ((api.p.BatteryUsage) o0).processForegroundCpuTime = l1;
        l1 = processForegroundCpuTimeSeconds;
        ((api.p.BatteryUsage) o0).processForegroundCpuTimeSeconds = l1;
        l1 = childForegroundCpuTime;
        ((api.p.BatteryUsage) o0).childForegroundCpuTime = l1;
        l1 = childForegroundCpuTimeSeconds;
        ((api.p.BatteryUsage) o0).childForegroundCpuTimeSeconds = l1;
        l1 = mobileBytesTransmitted;
        ((api.p.BatteryUsage) o0).mobileBytesTransmitted = l1;
        l1 = wifiBytesTransmitted;
        ((api.p.BatteryUsage) o0).wifiBytesTransmitted = l1;
        l1 = bits11;
        ((api.p.BatteryUsage) o0).processBatteryUsage = Double.longBitsToDouble(l1);
        l1 = bits12;
        ((api.p.BatteryUsage) o0).childBatteryUsage = Double.longBitsToDouble(l1);
        return;
    }

    /** <init>(JJJJJJJJJJDDILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, double arg11, double arg12, int arg13, Object arg14) throws Throwable {
        long bits11 = Double.doubleToRawLongBits(arg11);
        long bits12 = Double.doubleToRawLongBits(arg12);
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, lA2 = 0L, lA4 = 0L, lA6 = 0L, lA8 = 0L, lA10 = 0L, lA12 = 0L, lA14 = 0L, lA16 = 0L, lA18 = 0L, lA20 = 0L, lA22 = 0L, lA24 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg13;
                    i1 = i0 & 1;
                    l2 = 0L;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    l4 = l2;
                    block = 3; continue;
                case 2:
                    l4 = arg1;
                case 3:
                    i1 = i0 & 2;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    l6 = l2;
                    block = 6; continue;
                case 5:
                    l6 = arg2;
                case 6:
                    i1 = i0 & 4;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    l8 = l2;
                    block = 9; continue;
                case 8:
                    l8 = arg3;
                case 9:
                    i1 = i0 & 8;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    l10 = l2;
                    block = 12; continue;
                case 11:
                    l10 = arg4;
                case 12:
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    l12 = l2;
                    block = 15; continue;
                case 14:
                    l12 = arg5;
                case 15:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    l14 = l2;
                    block = 18; continue;
                case 17:
                    l14 = arg6;
                case 18:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    l16 = l2;
                    block = 21; continue;
                case 20:
                    l16 = arg7;
                case 21:
                    i1 = i0 & 128;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    l18 = l2;
                    block = 24; continue;
                case 23:
                    l18 = arg8;
                case 24:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    l20 = l2;
                    block = 27; continue;
                case 26:
                    l20 = arg9;
                case 27:
                    i1 = i0 & 512;
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    l2 = arg10;
                case 30:
                    i1 = i0 & 1024;
                    l22 = 0L;
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    l24 = l22;
                    block = 33; continue;
                case 32:
                    l24 = bits11;
                case 33:
                    i0 = i0 & 2048;
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    l22 = bits12;
                case 36:
                    oA1 = self;
                    lA2 = l4;
                    lA4 = l6;
                    lA6 = l8;
                    lA8 = l10;
                    lA10 = l12;
                    lA12 = l14;
                    lA14 = l16;
                    lA16 = l18;
                    lA18 = l20;
                    lA20 = l2;
                    lA22 = l24;
                    lA24 = l22;
                    ((api.p.BatteryUsage) oA1).$init(lA2, lA4, lA6, lA8, lA10, lA12, lA14, lA16, lA18, lA20, Double.longBitsToDouble(lA22), Double.longBitsToDouble(lA24));
                    return;
            }
        }
    }

    /** a()J */
    public static long getChildBackgroundCpuTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.BatteryUsage) self).childBackgroundCpuTime;
        return l0;
    }

    /** b()J */
    public static long getChildBackgroundCpuTimeSeconds(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.BatteryUsage) self).childBackgroundCpuTimeSeconds;
        return l0;
    }

    /** c()D */
    public static double getChildBatteryUsage(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.p.BatteryUsage) self).childBatteryUsage);
        return Double.longBitsToDouble(l0);
    }

    /** d()J */
    public static long getChildForegroundCpuTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.BatteryUsage) self).childForegroundCpuTime;
        return l0;
    }

    /** e()J */
    public static long getChildForegroundCpuTimeSeconds(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.BatteryUsage) self).childForegroundCpuTimeSeconds;
        return l0;
    }

    /** f()J */
    public static long getMobileBytesTransmitted(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.BatteryUsage) self).mobileBytesTransmitted;
        return l0;
    }

    /** g()J */
    public static long getProcessBackgroundCpuTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.BatteryUsage) self).processBackgroundCpuTime;
        return l0;
    }

    /** h()J */
    public static long getProcessBackgroundCpuTimeSeconds(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.BatteryUsage) self).processBackgroundCpuTimeSeconds;
        return l0;
    }

    /** i()D */
    public static double getProcessBatteryUsage(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.p.BatteryUsage) self).processBatteryUsage);
        return Double.longBitsToDouble(l0);
    }

    /** j()J */
    public static long getProcessForegroundCpuTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.BatteryUsage) self).processForegroundCpuTime;
        return l0;
    }

    /** k()J */
    public static long getProcessForegroundCpuTimeSeconds(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.BatteryUsage) self).processForegroundCpuTimeSeconds;
        return l0;
    }

    /** l()J */
    public static long getWifiBytesTransmitted(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.BatteryUsage) self).wifiBytesTransmitted;
        return l0;
    }

    /** m(J)V */
    public static void setChildBackgroundCpuTime(Object self, long arg1) throws Throwable {
        ((api.p.BatteryUsage) self).childBackgroundCpuTime = arg1;
        return;
    }

    /** n(J)V */
    public static void setChildBackgroundCpuTimeSeconds(Object self, long arg1) throws Throwable {
        ((api.p.BatteryUsage) self).childBackgroundCpuTimeSeconds = arg1;
        return;
    }

    /** o(D)V */
    public static void setChildBatteryUsage(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        ((api.p.BatteryUsage) self).childBatteryUsage = Double.longBitsToDouble(bits1);
        return;
    }

    /** p(J)V */
    public static void setChildForegroundCpuTime(Object self, long arg1) throws Throwable {
        ((api.p.BatteryUsage) self).childForegroundCpuTime = arg1;
        return;
    }

    /** q(J)V */
    public static void setChildForegroundCpuTimeSeconds(Object self, long arg1) throws Throwable {
        ((api.p.BatteryUsage) self).childForegroundCpuTimeSeconds = arg1;
        return;
    }

    /** r(J)V */
    public static void setMobileBytesTransmitted(Object self, long arg1) throws Throwable {
        ((api.p.BatteryUsage) self).mobileBytesTransmitted = arg1;
        return;
    }

    /** s(J)V */
    public static void setProcessBackgroundCpuTime(Object self, long arg1) throws Throwable {
        ((api.p.BatteryUsage) self).processBackgroundCpuTime = arg1;
        return;
    }

    /** t(J)V */
    public static void setProcessBackgroundCpuTimeSeconds(Object self, long arg1) throws Throwable {
        ((api.p.BatteryUsage) self).processBackgroundCpuTimeSeconds = arg1;
        return;
    }

    /** u(D)V */
    public static void setProcessBatteryUsage(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        ((api.p.BatteryUsage) self).processBatteryUsage = Double.longBitsToDouble(bits1);
        return;
    }

    /** v(J)V */
    public static void setProcessForegroundCpuTime(Object self, long arg1) throws Throwable {
        ((api.p.BatteryUsage) self).processForegroundCpuTime = arg1;
        return;
    }

    /** w(J)V */
    public static void setProcessForegroundCpuTimeSeconds(Object self, long arg1) throws Throwable {
        ((api.p.BatteryUsage) self).processForegroundCpuTimeSeconds = arg1;
        return;
    }

    /** x(J)V */
    public static void setWifiBytesTransmitted(Object self, long arg1) throws Throwable {
        ((api.p.BatteryUsage) self).wifiBytesTransmitted = arg1;
        return;
    }
}
