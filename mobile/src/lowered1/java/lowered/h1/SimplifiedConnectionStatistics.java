package lowered.h1;

/** SimplifiedConnectionStatistics.kt (h1.a) */
public final class SimplifiedConnectionStatistics {
    public long time;
    /** Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public Object networkType;
    public long blockedAds;
    public long blockedTrackers;
    public long blockedThreats;
    public long bytesSaved;
    public long bytesSent;
    public long bytesReceived;
    public long dnsDataUploaded;
    public long dnsDataDownloaded;
    public long dnsDataSaved;
    public long dnsTotalRequests;
    public long dnsBlockedRequests;
    public long dnsBlockedTrackers;
    public long totalRequests;

    /** <init>(JLcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJJJJJJJJJJJ)V */
    public static void initialize(Object self, long time, Object networkType, long blockedAds, long blockedTrackers, long blockedThreats, long bytesSaved, long bytesSent, long bytesReceived, long dnsDataUploaded, long dnsDataDownloaded, long dnsDataSaved, long dnsTotalRequests, long dnsBlockedRequests, long dnsBlockedTrackers, long totalRequests) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l1 = 0L, l2 = 0L;
        o0 = self;
        o1 = networkType;
        o2 = "networkType";
        api.kotlin.jvm.internal.Intrinsics.g(networkType, o2);
        ((api.java.lang.Object) self).$init();
        l2 = time;
        ((api.h1.SimplifiedConnectionStatistics) o0).time = l2;
        ((api.h1.SimplifiedConnectionStatistics) o0).networkType = o1;
        l1 = blockedAds;
        ((api.h1.SimplifiedConnectionStatistics) o0).blockedAds = l1;
        l1 = blockedTrackers;
        ((api.h1.SimplifiedConnectionStatistics) o0).blockedTrackers = l1;
        l1 = blockedThreats;
        ((api.h1.SimplifiedConnectionStatistics) o0).blockedThreats = l1;
        l1 = bytesSaved;
        ((api.h1.SimplifiedConnectionStatistics) o0).bytesSaved = l1;
        l1 = bytesSent;
        ((api.h1.SimplifiedConnectionStatistics) o0).bytesSent = l1;
        l1 = bytesReceived;
        ((api.h1.SimplifiedConnectionStatistics) o0).bytesReceived = l1;
        l1 = dnsDataUploaded;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataUploaded = l1;
        l1 = dnsDataDownloaded;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataDownloaded = l1;
        l1 = dnsDataSaved;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataSaved = l1;
        l1 = dnsTotalRequests;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsTotalRequests = l1;
        l1 = dnsBlockedRequests;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsBlockedRequests = l1;
        l1 = dnsBlockedTrackers;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsBlockedTrackers = l1;
        l1 = totalRequests;
        ((api.h1.SimplifiedConnectionStatistics) o0).totalRequests = l1;
        return;
    }

    /** <init>(JLcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJJJJJJJJJJJILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, long arg1, Object arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13, long arg14, long arg15, int arg16, Object arg17) throws Throwable {
        Object o4 = null, o7 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L, l5 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l28 = 0L, l30 = 0L, l32 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg16;
                    i1 = i0 & 4;
                    l2 = 0L;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    l8 = l2;
                    block = 3; continue;
                case 2:
                    l8 = arg3;
                case 3:
                    i1 = i0 & 8;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    l10 = l2;
                    block = 6; continue;
                case 5:
                    l10 = arg4;
                case 6:
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    l12 = l2;
                    block = 9; continue;
                case 8:
                    l12 = arg5;
                case 9:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    l14 = l2;
                    block = 12; continue;
                case 11:
                    l14 = arg6;
                case 12:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    l16 = l2;
                    block = 15; continue;
                case 14:
                    l16 = arg7;
                case 15:
                    i1 = i0 & 128;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    l18 = l2;
                    block = 18; continue;
                case 17:
                    l18 = arg8;
                case 18:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    l20 = l2;
                    block = 21; continue;
                case 20:
                    l20 = arg9;
                case 21:
                    i1 = i0 & 512;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    l22 = l2;
                    block = 24; continue;
                case 23:
                    l22 = arg10;
                case 24:
                    i1 = i0 & 1024;
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    l24 = l2;
                    block = 27; continue;
                case 26:
                    l24 = arg11;
                case 27:
                    i1 = i0 & 2048;
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    l26 = l2;
                    block = 30; continue;
                case 29:
                    l26 = arg12;
                case 30:
                    i1 = i0 & 4096;
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    l28 = l2;
                    block = 33; continue;
                case 32:
                    l28 = arg13;
                case 33:
                    i1 = i0 & 8192;
                    if (i1 == 0) { block = 35; continue; }
                case 34:
                    l30 = l2;
                    block = 36; continue;
                case 35:
                    l30 = arg14;
                case 36:
                    i0 = i0 & 16384;
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    l32 = l2;
                    block = 39; continue;
                case 38:
                    l32 = arg15;
                case 39:
                    o4 = self;
                    l5 = arg1;
                    o7 = arg2;
                    ((api.h1.SimplifiedConnectionStatistics) o4).$init(l5, o7, l8, l10, l12, l14, l16, l18, l20, l22, l24, l26, l28, l30, l32);
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        ((api.h1.SimplifiedConnectionStatistics) self).blockedAds = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).blockedTrackers = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).blockedThreats = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).bytesSaved = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).bytesSent = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).bytesReceived = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).dnsDataUploaded = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).dnsDataDownloaded = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).dnsDataSaved = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).dnsTotalRequests = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).dnsBlockedRequests = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).dnsBlockedTrackers = l0;
        ((api.h1.SimplifiedConnectionStatistics) self).totalRequests = l0;
        l0 = api.java.lang.System.currentTimeMillis();
        ((api.h1.SimplifiedConnectionStatistics) self).time = l0;
        return;
    }

    /** b()J */
    public static long getBlockedAds(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).blockedAds;
        return l0;
    }

    /** c()J */
    public static long getBlockedThreats(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).blockedThreats;
        return l0;
    }

    /** d()J */
    public static long getBlockedTrackers(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).blockedTrackers;
        return l0;
    }

    /** e()J */
    public static long getBytesReceived(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).bytesReceived;
        return l0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.h1.SimplifiedConnectionStatistics ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.h1.SimplifiedConnectionStatistics.class);
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).time;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).time;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.h1.SimplifiedConnectionStatistics) self).networkType;
                    o3 = ((api.h1.SimplifiedConnectionStatistics) other).networkType;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).blockedAds;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).blockedAds;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).blockedTrackers;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).blockedTrackers;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).blockedThreats;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).blockedThreats;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).bytesSaved;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).bytesSaved;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).bytesSent;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).bytesSent;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).bytesReceived;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).bytesReceived;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).dnsDataUploaded;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).dnsDataUploaded;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).dnsDataDownloaded;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).dnsDataDownloaded;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).dnsDataSaved;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).dnsDataSaved;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).dnsTotalRequests;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).dnsTotalRequests;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).dnsBlockedRequests;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).dnsBlockedRequests;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).dnsBlockedTrackers;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).dnsBlockedTrackers;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    l3 = ((api.h1.SimplifiedConnectionStatistics) self).totalRequests;
                    l5 = ((api.h1.SimplifiedConnectionStatistics) other).totalRequests;
                    iA1 = Long.compare(l3, l5);
                    if (iA1 == 0) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    return i0;
            }
        }
    }

    /** f()J */
    public static long getBytesSaved(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).bytesSaved;
        return l0;
    }

    /** g()J */
    public static long getBytesSent(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).bytesSent;
        return l0;
    }

    /** h()J */
    public static long getDnsBlockedRequests(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).dnsBlockedRequests;
        return l0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l1 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).time;
        i0 = api.java.lang.Long.$hashCode(l0);
        i0 = i0 * 31;
        o1 = ((api.h1.SimplifiedConnectionStatistics) self).networkType;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).blockedAds;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).blockedTrackers;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).blockedThreats;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).bytesSaved;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).bytesSent;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).bytesReceived;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).dnsDataUploaded;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).dnsDataDownloaded;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).dnsDataSaved;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).dnsTotalRequests;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).dnsBlockedRequests;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).dnsBlockedTrackers;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.SimplifiedConnectionStatistics) self).totalRequests;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        return i0;
    }

    /** i()J */
    public static long getDnsBlockedTrackers(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).dnsBlockedTrackers;
        return l0;
    }

    /** j()J */
    public static long getDnsDataDownloaded(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).dnsDataDownloaded;
        return l0;
    }

    /** k()J */
    public static long getDnsDataSaved(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).dnsDataSaved;
        return l0;
    }

    /** l()J */
    public static long getDnsDataUploaded(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).dnsDataUploaded;
        return l0;
    }

    /** m()J */
    public static long getDnsTotalRequests(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).dnsTotalRequests;
        return l0;
    }

    /** n()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public static Object getNetworkType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.SimplifiedConnectionStatistics) self).networkType;
        return o0;
    }

    /** o()J */
    public static long getTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).time;
        return l0;
    }

    /** p()J */
    public static long getTotalRequests(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.SimplifiedConnectionStatistics) self).totalRequests;
        return l0;
    }

    /** q(JJJJJJJJJJJJJ)V */
    public static void q(Object self, long blockedAds, long blockedTrackers, long blockedThreats, long bytesSaved, long bytesSent, long bytesReceived, long dnsDataUploaded, long dnsDataDownloaded, long dnsDataSaved, long dnsTotalRequests, long dnsBlockedRequests, long dnsBlockedTrackers, long totalRequests) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        o0 = self;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).blockedAds;
        l1 = l1 + blockedAds;
        ((api.h1.SimplifiedConnectionStatistics) o0).blockedAds = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).blockedTrackers;
        l1 = l1 + blockedTrackers;
        ((api.h1.SimplifiedConnectionStatistics) o0).blockedTrackers = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).blockedThreats;
        l1 = l1 + blockedThreats;
        ((api.h1.SimplifiedConnectionStatistics) o0).blockedThreats = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).bytesSaved;
        l1 = l1 + bytesSaved;
        ((api.h1.SimplifiedConnectionStatistics) o0).bytesSaved = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).bytesSent;
        l1 = l1 + bytesSent;
        ((api.h1.SimplifiedConnectionStatistics) o0).bytesSent = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).bytesReceived;
        l1 = l1 + bytesReceived;
        ((api.h1.SimplifiedConnectionStatistics) o0).bytesReceived = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataUploaded;
        l1 = l1 + dnsDataUploaded;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataUploaded = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataDownloaded;
        l1 = l1 + dnsDataDownloaded;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataDownloaded = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataSaved;
        l1 = l1 + dnsDataSaved;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataSaved = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsTotalRequests;
        l1 = l1 + dnsTotalRequests;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsTotalRequests = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsBlockedRequests;
        l1 = l1 + dnsBlockedRequests;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsBlockedRequests = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).totalRequests;
        l1 = l1 + totalRequests;
        ((api.h1.SimplifiedConnectionStatistics) o0).totalRequests = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsBlockedTrackers;
        l1 = l1 + dnsBlockedTrackers;
        ((api.h1.SimplifiedConnectionStatistics) o0).dnsBlockedTrackers = l1;
        return;
    }

    /** r(Lh1/a;)V */
    public static void r(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o28 = null;
        long l0 = 0L, l1 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l29 = 0L;
        o0 = other;
        o1 = self;
        o2 = "other";
        api.kotlin.jvm.internal.Intrinsics.g(o0, o2);
        l2 = ((api.h1.SimplifiedConnectionStatistics) o0).blockedAds;
        l4 = ((api.h1.SimplifiedConnectionStatistics) o0).blockedTrackers;
        l6 = ((api.h1.SimplifiedConnectionStatistics) o0).blockedThreats;
        l8 = ((api.h1.SimplifiedConnectionStatistics) o0).bytesSaved;
        l10 = ((api.h1.SimplifiedConnectionStatistics) o0).bytesSent;
        l12 = ((api.h1.SimplifiedConnectionStatistics) o0).bytesReceived;
        l14 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataUploaded;
        o28 = o1;
        l29 = l2;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataDownloaded;
        l16 = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataSaved;
        l18 = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsTotalRequests;
        l20 = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsBlockedRequests;
        l22 = l1;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsBlockedTrackers;
        l24 = l1;
        l0 = ((api.h1.SimplifiedConnectionStatistics) o0).totalRequests;
        l26 = l0;
        o1 = o28;
        l2 = l29;
        ((api.h1.SimplifiedConnectionStatistics) o1).q(l2, l4, l6, l8, l10, l12, l14, l16, l18, l20, l22, l24, l26);
        return;
    }

    /** s(J)V */
    public static void setTime(Object self, long arg1) throws Throwable {
        ((api.h1.SimplifiedConnectionStatistics) self).time = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o14 = null;
        long l1 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l28 = 0L, l30 = 0L;
        o0 = self;
        l1 = ((api.h1.SimplifiedConnectionStatistics) o0).time;
        o3 = ((api.h1.SimplifiedConnectionStatistics) o0).networkType;
        l4 = ((api.h1.SimplifiedConnectionStatistics) o0).blockedAds;
        l6 = ((api.h1.SimplifiedConnectionStatistics) o0).blockedTrackers;
        l8 = ((api.h1.SimplifiedConnectionStatistics) o0).blockedThreats;
        l10 = ((api.h1.SimplifiedConnectionStatistics) o0).bytesSaved;
        l12 = ((api.h1.SimplifiedConnectionStatistics) o0).bytesSent;
        l14 = ((api.h1.SimplifiedConnectionStatistics) o0).bytesReceived;
        l16 = l14;
        l14 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataUploaded;
        l18 = l14;
        l14 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataDownloaded;
        l20 = l14;
        l14 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsDataSaved;
        l22 = l14;
        l14 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsTotalRequests;
        l24 = l14;
        l14 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsBlockedRequests;
        l26 = l14;
        l14 = ((api.h1.SimplifiedConnectionStatistics) o0).dnsBlockedTrackers;
        l28 = l14;
        l14 = ((api.h1.SimplifiedConnectionStatistics) o0).totalRequests;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        l30 = l14;
        o14 = "SimplifiedConnectionStatistics(time=";
        ((api.java.lang.StringBuilder) o0).append(o14);
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", networkType=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o3);
        o1 = ", blockedAds=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l4);
        o1 = ", blockedTrackers=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l6);
        o1 = ", blockedThreats=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l8);
        o1 = ", bytesSaved=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l10);
        o1 = ", bytesSent=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l12);
        o1 = ", bytesReceived=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l16;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsDataUploaded=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l18;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsDataDownloaded=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l20;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsDataSaved=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l22;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsTotalRequests=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l24;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsBlockedRequests=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l26;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsBlockedTrackers=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l28;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", totalRequests=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l30;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
