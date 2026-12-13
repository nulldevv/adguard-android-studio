package io.sentry;

import androidx.core.os.EnvironmentCompat;
import io.sentry.profilemeasurements.ProfileMeasurement;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.V0, reason: use source file name */
/* JADX INFO: compiled from: ProfilingTraceData.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfilingTraceData implements JsonSerializable3 {

    /* JADX INFO: renamed from: A */
    public String f14255A;

    /* JADX INFO: renamed from: B */
    public String f14256B;

    /* JADX INFO: renamed from: C */
    public String f14257C;

    /* JADX INFO: renamed from: D */
    public String f14258D;

    /* JADX INFO: renamed from: E */
    public String f14259E;

    /* JADX INFO: renamed from: F */
    public String f14260F;

    /* JADX INFO: renamed from: G */
    public Date f14261G;

    /* JADX INFO: renamed from: H */
    public final Map<String, ProfileMeasurement> f14262H;

    /* JADX INFO: renamed from: I */
    public String f14263I;

    /* JADX INFO: renamed from: J */
    public Map<String, Object> f14264J;

    /* JADX INFO: renamed from: e */
    public final File f14265e;

    /* JADX INFO: renamed from: i */
    public final Callable<List<Integer>> f14266i;

    /* JADX INFO: renamed from: j */
    public int f14267j;

    /* JADX INFO: renamed from: k */
    public String f14268k;

    /* JADX INFO: renamed from: l */
    public String f14269l;

    /* JADX INFO: renamed from: m */
    public String f14270m;

    /* JADX INFO: renamed from: n */
    public String f14271n;

    /* JADX INFO: renamed from: o */
    public String f14272o;

    /* JADX INFO: renamed from: p */
    public String f14273p;

    /* JADX INFO: renamed from: q */
    public boolean f14274q;

    /* JADX INFO: renamed from: r */
    public String f14275r;

    /* JADX INFO: renamed from: s */
    public List<Integer> f14276s;

    /* JADX INFO: renamed from: t */
    public String f14277t;

    /* JADX INFO: renamed from: u */
    public String f14278u;

    /* JADX INFO: renamed from: v */
    public String f14279v;

    /* JADX INFO: renamed from: w */
    public List<ProfilingTransactionData> f14280w;

    /* JADX INFO: renamed from: x */
    public String f14281x;

    /* JADX INFO: renamed from: y */
    public String f14282y;

    /* JADX INFO: renamed from: z */
    public String f14283z;

    /* JADX INFO: renamed from: io.sentry.V0$b */
    /* JADX INFO: compiled from: ProfilingTraceData.java */
    public static final class b implements JsonDeserializer2<ProfilingTraceData> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProfilingTraceData mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            ProfilingTraceData profilingTraceData = new ProfilingTraceData();
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "device_manufacturer":
                        String strMo16100P = objectReader2.mo16100P();
                        if (strMo16100P == null) {
                            break;
                        } else {
                            profilingTraceData.f14269l = strMo16100P;
                            break;
                        }
                        break;
                    case "android_api_level":
                        Integer numMo16117y = objectReader2.mo16117y();
                        if (numMo16117y == null) {
                            break;
                        } else {
                            profilingTraceData.f14267j = numMo16117y.intValue();
                            break;
                        }
                        break;
                    case "build_id":
                        String strMo16100P2 = objectReader2.mo16100P();
                        if (strMo16100P2 == null) {
                            break;
                        } else {
                            profilingTraceData.f14279v = strMo16100P2;
                            break;
                        }
                        break;
                    case "device_locale":
                        String strMo16100P3 = objectReader2.mo16100P();
                        if (strMo16100P3 == null) {
                            break;
                        } else {
                            profilingTraceData.f14268k = strMo16100P3;
                            break;
                        }
                        break;
                    case "profile_id":
                        String strMo16100P4 = objectReader2.mo16100P();
                        if (strMo16100P4 == null) {
                            break;
                        } else {
                            profilingTraceData.f14258D = strMo16100P4;
                            break;
                        }
                        break;
                    case "device_os_build_number":
                        String strMo16100P5 = objectReader2.mo16100P();
                        if (strMo16100P5 == null) {
                            break;
                        } else {
                            profilingTraceData.f14271n = strMo16100P5;
                            break;
                        }
                        break;
                    case "device_model":
                        String strMo16100P6 = objectReader2.mo16100P();
                        if (strMo16100P6 == null) {
                            break;
                        } else {
                            profilingTraceData.f14270m = strMo16100P6;
                            break;
                        }
                        break;
                    case "device_is_emulator":
                        Boolean boolMo16108i0 = objectReader2.mo16108i0();
                        if (boolMo16108i0 == null) {
                            break;
                        } else {
                            profilingTraceData.f14274q = boolMo16108i0.booleanValue();
                            break;
                        }
                        break;
                    case "duration_ns":
                        String strMo16100P7 = objectReader2.mo16100P();
                        if (strMo16100P7 == null) {
                            break;
                        } else {
                            profilingTraceData.f14282y = strMo16100P7;
                            break;
                        }
                        break;
                    case "measurements":
                        Map mapMo16101U = objectReader2.mo16101U(iLogger, new ProfileMeasurement.a());
                        if (mapMo16101U == null) {
                            break;
                        } else {
                            profilingTraceData.f14262H.putAll(mapMo16101U);
                            break;
                        }
                        break;
                    case "device_physical_memory_bytes":
                        String strMo16100P8 = objectReader2.mo16100P();
                        if (strMo16100P8 == null) {
                            break;
                        } else {
                            profilingTraceData.f14277t = strMo16100P8;
                            break;
                        }
                        break;
                    case "device_cpu_frequencies":
                        List list = (List) objectReader2.mo16115w0();
                        if (list == null) {
                            break;
                        } else {
                            profilingTraceData.f14276s = list;
                            break;
                        }
                        break;
                    case "version_code":
                        String strMo16100P9 = objectReader2.mo16100P();
                        if (strMo16100P9 == null) {
                            break;
                        } else {
                            profilingTraceData.f14283z = strMo16100P9;
                            break;
                        }
                        break;
                    case "version_name":
                        String strMo16100P10 = objectReader2.mo16100P();
                        if (strMo16100P10 == null) {
                            break;
                        } else {
                            profilingTraceData.f14255A = strMo16100P10;
                            break;
                        }
                        break;
                    case "environment":
                        String strMo16100P11 = objectReader2.mo16100P();
                        if (strMo16100P11 == null) {
                            break;
                        } else {
                            profilingTraceData.f14259E = strMo16100P11;
                            break;
                        }
                        break;
                    case "timestamp":
                        Date dateMo16105d0 = objectReader2.mo16105d0(iLogger);
                        if (dateMo16105d0 == null) {
                            break;
                        } else {
                            profilingTraceData.f14261G = dateMo16105d0;
                            break;
                        }
                        break;
                    case "transaction_name":
                        String strMo16100P12 = objectReader2.mo16100P();
                        if (strMo16100P12 == null) {
                            break;
                        } else {
                            profilingTraceData.f14281x = strMo16100P12;
                            break;
                        }
                        break;
                    case "device_os_name":
                        String strMo16100P13 = objectReader2.mo16100P();
                        if (strMo16100P13 == null) {
                            break;
                        } else {
                            profilingTraceData.f14272o = strMo16100P13;
                            break;
                        }
                        break;
                    case "architecture":
                        String strMo16100P14 = objectReader2.mo16100P();
                        if (strMo16100P14 == null) {
                            break;
                        } else {
                            profilingTraceData.f14275r = strMo16100P14;
                            break;
                        }
                        break;
                    case "transaction_id":
                        String strMo16100P15 = objectReader2.mo16100P();
                        if (strMo16100P15 == null) {
                            break;
                        } else {
                            profilingTraceData.f14256B = strMo16100P15;
                            break;
                        }
                        break;
                    case "device_os_version":
                        String strMo16100P16 = objectReader2.mo16100P();
                        if (strMo16100P16 == null) {
                            break;
                        } else {
                            profilingTraceData.f14273p = strMo16100P16;
                            break;
                        }
                        break;
                    case "truncation_reason":
                        String strMo16100P17 = objectReader2.mo16100P();
                        if (strMo16100P17 == null) {
                            break;
                        } else {
                            profilingTraceData.f14260F = strMo16100P17;
                            break;
                        }
                        break;
                    case "trace_id":
                        String strMo16100P18 = objectReader2.mo16100P();
                        if (strMo16100P18 == null) {
                            break;
                        } else {
                            profilingTraceData.f14257C = strMo16100P18;
                            break;
                        }
                        break;
                    case "platform":
                        String strMo16100P19 = objectReader2.mo16100P();
                        if (strMo16100P19 == null) {
                            break;
                        } else {
                            profilingTraceData.f14278u = strMo16100P19;
                            break;
                        }
                        break;
                    case "sampled_profile":
                        String strMo16100P20 = objectReader2.mo16100P();
                        if (strMo16100P20 == null) {
                            break;
                        } else {
                            profilingTraceData.f14263I = strMo16100P20;
                            break;
                        }
                        break;
                    case "transactions":
                        List listMo16095C0 = objectReader2.mo16095C0(iLogger, new ProfilingTransactionData.a());
                        if (listMo16095C0 == null) {
                            break;
                        } else {
                            profilingTraceData.f14280w.addAll(listMo16095C0);
                            break;
                        }
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            profilingTraceData.m16265H(concurrentHashMap);
            objectReader2.mo16109j();
            return profilingTraceData;
        }
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ List m16233E() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: B */
    public String m16260B() {
        return this.f14258D;
    }

    /* JADX INFO: renamed from: C */
    public File m16261C() {
        return this.f14265e;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m16262D() {
        return this.f14260F.equals("normal") || this.f14260F.equals("timeout") || this.f14260F.equals("backgrounded");
    }

    /* JADX INFO: renamed from: F */
    public void m16263F() {
        try {
            this.f14276s = this.f14266i.call();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: G */
    public void m16264G(String str) {
        this.f14263I = str;
    }

    /* JADX INFO: renamed from: H */
    public void m16265H(Map<String, Object> map) {
        this.f14264J = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("android_api_level").mo16126g(iLogger, Integer.valueOf(this.f14267j));
        objectWriter2.mo16133n("device_locale").mo16126g(iLogger, this.f14268k);
        objectWriter2.mo16133n("device_manufacturer").mo16122c(this.f14269l);
        objectWriter2.mo16133n("device_model").mo16122c(this.f14270m);
        objectWriter2.mo16133n("device_os_build_number").mo16122c(this.f14271n);
        objectWriter2.mo16133n("device_os_name").mo16122c(this.f14272o);
        objectWriter2.mo16133n("device_os_version").mo16122c(this.f14273p);
        objectWriter2.mo16133n("device_is_emulator").mo16123d(this.f14274q);
        objectWriter2.mo16133n("architecture").mo16126g(iLogger, this.f14275r);
        objectWriter2.mo16133n("device_cpu_frequencies").mo16126g(iLogger, this.f14276s);
        objectWriter2.mo16133n("device_physical_memory_bytes").mo16122c(this.f14277t);
        objectWriter2.mo16133n("platform").mo16122c(this.f14278u);
        objectWriter2.mo16133n("build_id").mo16122c(this.f14279v);
        objectWriter2.mo16133n("transaction_name").mo16122c(this.f14281x);
        objectWriter2.mo16133n("duration_ns").mo16122c(this.f14282y);
        objectWriter2.mo16133n("version_name").mo16122c(this.f14255A);
        objectWriter2.mo16133n("version_code").mo16122c(this.f14283z);
        if (!this.f14280w.isEmpty()) {
            objectWriter2.mo16133n("transactions").mo16126g(iLogger, this.f14280w);
        }
        objectWriter2.mo16133n("transaction_id").mo16122c(this.f14256B);
        objectWriter2.mo16133n("trace_id").mo16122c(this.f14257C);
        objectWriter2.mo16133n("profile_id").mo16122c(this.f14258D);
        objectWriter2.mo16133n("environment").mo16122c(this.f14259E);
        objectWriter2.mo16133n("truncation_reason").mo16122c(this.f14260F);
        if (this.f14263I != null) {
            objectWriter2.mo16133n("sampled_profile").mo16122c(this.f14263I);
        }
        objectWriter2.mo16133n("measurements").mo16126g(iLogger, this.f14262H);
        objectWriter2.mo16133n("timestamp").mo16126g(iLogger, this.f14261G);
        Map<String, Object> map = this.f14264J;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f14264J.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public ProfilingTraceData() {
        this(new File("dummy"), NoOpTransaction.m16006y());
    }

    public ProfilingTraceData(File file, ITransaction iTransaction) {
        this(file, DateUtils.m17631c(), new ArrayList(), iTransaction.getName(), iTransaction.mo15947n().toString(), iTransaction.mo15950q().m16086k().toString(), "0", 0, "", new Callable() { // from class: io.sentry.U0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ProfilingTraceData.m16233E();
            }
        }, null, null, null, null, null, null, null, null, "normal", new HashMap());
    }

    public ProfilingTraceData(File file, Date date, List<ProfilingTransactionData> list, String str, String str2, String str3, String str4, int i9, String str5, Callable<List<Integer>> callable, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, String str13, Map<String, ProfileMeasurement> map) {
        this.f14276s = new ArrayList();
        this.f14263I = null;
        this.f14265e = file;
        this.f14261G = date;
        this.f14275r = str5;
        this.f14266i = callable;
        this.f14267j = i9;
        this.f14268k = Locale.getDefault().toString();
        this.f14269l = str6 != null ? str6 : "";
        this.f14270m = str7 != null ? str7 : "";
        this.f14273p = str8 != null ? str8 : "";
        this.f14274q = bool != null ? bool.booleanValue() : false;
        this.f14277t = str9 != null ? str9 : "0";
        this.f14271n = "";
        this.f14272o = "android";
        this.f14278u = "android";
        this.f14279v = str10 != null ? str10 : "";
        this.f14280w = list;
        this.f14281x = str.isEmpty() ? EnvironmentCompat.MEDIA_UNKNOWN : str;
        this.f14282y = str4;
        this.f14283z = "";
        this.f14255A = str11 != null ? str11 : "";
        this.f14256B = str2;
        this.f14257C = str3;
        this.f14258D = UUID.randomUUID().toString();
        this.f14259E = str12 != null ? str12 : "production";
        this.f14260F = str13;
        if (!m16262D()) {
            this.f14260F = "normal";
        }
        this.f14262H = map;
    }
}
