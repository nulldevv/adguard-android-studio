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
/* JADX INFO: loaded from: classes3.dex */
public final class ProfilingTraceData implements JsonSerializable3 {

    /* JADX INFO: renamed from: A */
    public String f34107A;

    /* JADX INFO: renamed from: B */
    public String f34108B;

    /* JADX INFO: renamed from: C */
    public String f34109C;

    /* JADX INFO: renamed from: D */
    public String f34110D;

    /* JADX INFO: renamed from: E */
    public String f34111E;

    /* JADX INFO: renamed from: F */
    public String f34112F;

    /* JADX INFO: renamed from: G */
    public Date f34113G;

    /* JADX INFO: renamed from: H */
    public final Map<String, ProfileMeasurement> f34114H;

    /* JADX INFO: renamed from: I */
    public String f34115I;

    /* JADX INFO: renamed from: J */
    public Map<String, Object> f34116J;

    /* JADX INFO: renamed from: e */
    public final File f34117e;

    /* JADX INFO: renamed from: i */
    public final Callable<List<Integer>> f34118i;

    /* JADX INFO: renamed from: j */
    public int f34119j;

    /* JADX INFO: renamed from: k */
    public String f34120k;

    /* JADX INFO: renamed from: l */
    public String f34121l;

    /* JADX INFO: renamed from: m */
    public String f34122m;

    /* JADX INFO: renamed from: n */
    public String f34123n;

    /* JADX INFO: renamed from: o */
    public String f34124o;

    /* JADX INFO: renamed from: p */
    public String f34125p;

    /* JADX INFO: renamed from: q */
    public boolean f34126q;

    /* JADX INFO: renamed from: r */
    public String f34127r;

    /* JADX INFO: renamed from: s */
    public List<Integer> f34128s;

    /* JADX INFO: renamed from: t */
    public String f34129t;

    /* JADX INFO: renamed from: u */
    public String f34130u;

    /* JADX INFO: renamed from: v */
    public String f34131v;

    /* JADX INFO: renamed from: w */
    public List<ProfilingTransactionData> f34132w;

    /* JADX INFO: renamed from: x */
    public String f34133x;

    /* JADX INFO: renamed from: y */
    public String f34134y;

    /* JADX INFO: renamed from: z */
    public String f34135z;

    /* JADX INFO: renamed from: io.sentry.V0$b */
    /* JADX INFO: compiled from: ProfilingTraceData.java */
    public static final class b implements JsonDeserializer2<ProfilingTraceData> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProfilingTraceData mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            ProfilingTraceData profilingTraceData = new ProfilingTraceData();
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "device_manufacturer":
                        String strMo30282P = objectReader2.mo30282P();
                        if (strMo30282P == null) {
                            break;
                        } else {
                            profilingTraceData.f34121l = strMo30282P;
                            break;
                        }
                        break;
                    case "android_api_level":
                        Integer numMo30298z = objectReader2.mo30298z();
                        if (numMo30298z == null) {
                            break;
                        } else {
                            profilingTraceData.f34119j = numMo30298z.intValue();
                            break;
                        }
                        break;
                    case "build_id":
                        String strMo30282P2 = objectReader2.mo30282P();
                        if (strMo30282P2 == null) {
                            break;
                        } else {
                            profilingTraceData.f34131v = strMo30282P2;
                            break;
                        }
                        break;
                    case "device_locale":
                        String strMo30282P3 = objectReader2.mo30282P();
                        if (strMo30282P3 == null) {
                            break;
                        } else {
                            profilingTraceData.f34120k = strMo30282P3;
                            break;
                        }
                        break;
                    case "profile_id":
                        String strMo30282P4 = objectReader2.mo30282P();
                        if (strMo30282P4 == null) {
                            break;
                        } else {
                            profilingTraceData.f34110D = strMo30282P4;
                            break;
                        }
                        break;
                    case "device_os_build_number":
                        String strMo30282P5 = objectReader2.mo30282P();
                        if (strMo30282P5 == null) {
                            break;
                        } else {
                            profilingTraceData.f34123n = strMo30282P5;
                            break;
                        }
                        break;
                    case "device_model":
                        String strMo30282P6 = objectReader2.mo30282P();
                        if (strMo30282P6 == null) {
                            break;
                        } else {
                            profilingTraceData.f34122m = strMo30282P6;
                            break;
                        }
                        break;
                    case "device_is_emulator":
                        Boolean boolMo30290h0 = objectReader2.mo30290h0();
                        if (boolMo30290h0 == null) {
                            break;
                        } else {
                            profilingTraceData.f34126q = boolMo30290h0.booleanValue();
                            break;
                        }
                        break;
                    case "duration_ns":
                        String strMo30282P7 = objectReader2.mo30282P();
                        if (strMo30282P7 == null) {
                            break;
                        } else {
                            profilingTraceData.f34134y = strMo30282P7;
                            break;
                        }
                        break;
                    case "measurements":
                        Map mapMo30283S = objectReader2.mo30283S(iLogger, new ProfileMeasurement.a());
                        if (mapMo30283S == null) {
                            break;
                        } else {
                            profilingTraceData.f34114H.putAll(mapMo30283S);
                            break;
                        }
                        break;
                    case "device_physical_memory_bytes":
                        String strMo30282P8 = objectReader2.mo30282P();
                        if (strMo30282P8 == null) {
                            break;
                        } else {
                            profilingTraceData.f34129t = strMo30282P8;
                            break;
                        }
                        break;
                    case "device_cpu_frequencies":
                        List list = (List) objectReader2.mo30297y0();
                        if (list == null) {
                            break;
                        } else {
                            profilingTraceData.f34128s = list;
                            break;
                        }
                        break;
                    case "version_code":
                        String strMo30282P9 = objectReader2.mo30282P();
                        if (strMo30282P9 == null) {
                            break;
                        } else {
                            profilingTraceData.f34135z = strMo30282P9;
                            break;
                        }
                        break;
                    case "version_name":
                        String strMo30282P10 = objectReader2.mo30282P();
                        if (strMo30282P10 == null) {
                            break;
                        } else {
                            profilingTraceData.f34107A = strMo30282P10;
                            break;
                        }
                        break;
                    case "environment":
                        String strMo30282P11 = objectReader2.mo30282P();
                        if (strMo30282P11 == null) {
                            break;
                        } else {
                            profilingTraceData.f34111E = strMo30282P11;
                            break;
                        }
                        break;
                    case "timestamp":
                        Date dateMo30287d0 = objectReader2.mo30287d0(iLogger);
                        if (dateMo30287d0 == null) {
                            break;
                        } else {
                            profilingTraceData.f34113G = dateMo30287d0;
                            break;
                        }
                        break;
                    case "transaction_name":
                        String strMo30282P12 = objectReader2.mo30282P();
                        if (strMo30282P12 == null) {
                            break;
                        } else {
                            profilingTraceData.f34133x = strMo30282P12;
                            break;
                        }
                        break;
                    case "device_os_name":
                        String strMo30282P13 = objectReader2.mo30282P();
                        if (strMo30282P13 == null) {
                            break;
                        } else {
                            profilingTraceData.f34124o = strMo30282P13;
                            break;
                        }
                        break;
                    case "architecture":
                        String strMo30282P14 = objectReader2.mo30282P();
                        if (strMo30282P14 == null) {
                            break;
                        } else {
                            profilingTraceData.f34127r = strMo30282P14;
                            break;
                        }
                        break;
                    case "transaction_id":
                        String strMo30282P15 = objectReader2.mo30282P();
                        if (strMo30282P15 == null) {
                            break;
                        } else {
                            profilingTraceData.f34108B = strMo30282P15;
                            break;
                        }
                        break;
                    case "device_os_version":
                        String strMo30282P16 = objectReader2.mo30282P();
                        if (strMo30282P16 == null) {
                            break;
                        } else {
                            profilingTraceData.f34125p = strMo30282P16;
                            break;
                        }
                        break;
                    case "truncation_reason":
                        String strMo30282P17 = objectReader2.mo30282P();
                        if (strMo30282P17 == null) {
                            break;
                        } else {
                            profilingTraceData.f34112F = strMo30282P17;
                            break;
                        }
                        break;
                    case "trace_id":
                        String strMo30282P18 = objectReader2.mo30282P();
                        if (strMo30282P18 == null) {
                            break;
                        } else {
                            profilingTraceData.f34109C = strMo30282P18;
                            break;
                        }
                        break;
                    case "platform":
                        String strMo30282P19 = objectReader2.mo30282P();
                        if (strMo30282P19 == null) {
                            break;
                        } else {
                            profilingTraceData.f34130u = strMo30282P19;
                            break;
                        }
                        break;
                    case "sampled_profile":
                        String strMo30282P20 = objectReader2.mo30282P();
                        if (strMo30282P20 == null) {
                            break;
                        } else {
                            profilingTraceData.f34115I = strMo30282P20;
                            break;
                        }
                        break;
                    case "transactions":
                        List listMo30278H0 = objectReader2.mo30278H0(iLogger, new ProfilingTransactionData.a());
                        if (listMo30278H0 == null) {
                            break;
                        } else {
                            profilingTraceData.f34132w.addAll(listMo30278H0);
                            break;
                        }
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            profilingTraceData.m30445H(concurrentHashMap);
            objectReader2.mo30291k();
            return profilingTraceData;
        }
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ List m30413E() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: B */
    public String m30440B() {
        return this.f34110D;
    }

    /* JADX INFO: renamed from: C */
    public File m30441C() {
        return this.f34117e;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m30442D() {
        return this.f34112F.equals("normal") || this.f34112F.equals("timeout") || this.f34112F.equals("backgrounded");
    }

    /* JADX INFO: renamed from: F */
    public void m30443F() {
        try {
            this.f34128s = this.f34118i.call();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: G */
    public void m30444G(String str) {
        this.f34115I = str;
    }

    /* JADX INFO: renamed from: H */
    public void m30445H(Map<String, Object> map) {
        this.f34116J = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("android_api_level").mo30306g(iLogger, Integer.valueOf(this.f34119j));
        objectWriter2.mo30313n("device_locale").mo30306g(iLogger, this.f34120k);
        objectWriter2.mo30313n("device_manufacturer").mo30302c(this.f34121l);
        objectWriter2.mo30313n("device_model").mo30302c(this.f34122m);
        objectWriter2.mo30313n("device_os_build_number").mo30302c(this.f34123n);
        objectWriter2.mo30313n("device_os_name").mo30302c(this.f34124o);
        objectWriter2.mo30313n("device_os_version").mo30302c(this.f34125p);
        objectWriter2.mo30313n("device_is_emulator").mo30303d(this.f34126q);
        objectWriter2.mo30313n("architecture").mo30306g(iLogger, this.f34127r);
        objectWriter2.mo30313n("device_cpu_frequencies").mo30306g(iLogger, this.f34128s);
        objectWriter2.mo30313n("device_physical_memory_bytes").mo30302c(this.f34129t);
        objectWriter2.mo30313n("platform").mo30302c(this.f34130u);
        objectWriter2.mo30313n("build_id").mo30302c(this.f34131v);
        objectWriter2.mo30313n("transaction_name").mo30302c(this.f34133x);
        objectWriter2.mo30313n("duration_ns").mo30302c(this.f34134y);
        objectWriter2.mo30313n("version_name").mo30302c(this.f34107A);
        objectWriter2.mo30313n("version_code").mo30302c(this.f34135z);
        if (!this.f34132w.isEmpty()) {
            objectWriter2.mo30313n("transactions").mo30306g(iLogger, this.f34132w);
        }
        objectWriter2.mo30313n("transaction_id").mo30302c(this.f34108B);
        objectWriter2.mo30313n("trace_id").mo30302c(this.f34109C);
        objectWriter2.mo30313n("profile_id").mo30302c(this.f34110D);
        objectWriter2.mo30313n("environment").mo30302c(this.f34111E);
        objectWriter2.mo30313n("truncation_reason").mo30302c(this.f34112F);
        if (this.f34115I != null) {
            objectWriter2.mo30313n("sampled_profile").mo30302c(this.f34115I);
        }
        objectWriter2.mo30313n("measurements").mo30306g(iLogger, this.f34114H);
        objectWriter2.mo30313n("timestamp").mo30306g(iLogger, this.f34113G);
        Map<String, Object> map = this.f34116J;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f34116J.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public ProfilingTraceData() {
        this(new File("dummy"), NoOpTransaction.m30186y());
    }

    public ProfilingTraceData(File file, ITransaction iTransaction) {
        this(file, DateUtils2.m31811c(), new ArrayList(), iTransaction.getName(), iTransaction.mo30127n().toString(), iTransaction.mo30130q().m30266k().toString(), "0", 0, "", new Callable() { // from class: io.sentry.U0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ProfilingTraceData.m30413E();
            }
        }, null, null, null, null, null, null, null, null, "normal", new HashMap());
    }

    public ProfilingTraceData(File file, Date date, List<ProfilingTransactionData> list, String str, String str2, String str3, String str4, int i10, String str5, Callable<List<Integer>> callable, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, String str13, Map<String, ProfileMeasurement> map) {
        this.f34128s = new ArrayList();
        this.f34115I = null;
        this.f34117e = file;
        this.f34113G = date;
        this.f34127r = str5;
        this.f34118i = callable;
        this.f34119j = i10;
        this.f34120k = Locale.getDefault().toString();
        this.f34121l = str6 != null ? str6 : "";
        this.f34122m = str7 != null ? str7 : "";
        this.f34125p = str8 != null ? str8 : "";
        this.f34126q = bool != null ? bool.booleanValue() : false;
        this.f34129t = str9 != null ? str9 : "0";
        this.f34123n = "";
        this.f34124o = "android";
        this.f34130u = "android";
        this.f34131v = str10 != null ? str10 : "";
        this.f34132w = list;
        this.f34133x = str.isEmpty() ? EnvironmentCompat.MEDIA_UNKNOWN : str;
        this.f34134y = str4;
        this.f34135z = "";
        this.f34107A = str11 != null ? str11 : "";
        this.f34108B = str2;
        this.f34109C = str3;
        this.f34110D = UUID.randomUUID().toString();
        this.f34111E = str12 != null ? str12 : "production";
        this.f34112F = str13;
        if (!m30442D()) {
            this.f34112F = "normal";
        }
        this.f34114H = map;
    }
}
