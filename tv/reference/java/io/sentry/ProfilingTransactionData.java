package io.sentry;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.joran.action.Action;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.W0, reason: use source file name */
/* JADX INFO: compiled from: ProfilingTransactionData.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfilingTransactionData implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f14299e;

    /* JADX INFO: renamed from: i */
    public String f14300i;

    /* JADX INFO: renamed from: j */
    public String f14301j;

    /* JADX INFO: renamed from: k */
    public Long f14302k;

    /* JADX INFO: renamed from: l */
    public Long f14303l;

    /* JADX INFO: renamed from: m */
    public Long f14304m;

    /* JADX INFO: renamed from: n */
    public Long f14305n;

    /* JADX INFO: renamed from: o */
    public Map<String, Object> f14306o;

    /* JADX INFO: renamed from: io.sentry.W0$a */
    /* JADX INFO: compiled from: ProfilingTransactionData.java */
    public static final class a implements JsonDeserializer2<ProfilingTransactionData> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProfilingTransactionData mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            ProfilingTransactionData profilingTransactionData = new ProfilingTransactionData();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "relative_start_ns":
                        Long lMo16096D = objectReader2.mo16096D();
                        if (lMo16096D == null) {
                            break;
                        } else {
                            profilingTransactionData.f14302k = lMo16096D;
                            break;
                        }
                        break;
                    case "relative_end_ns":
                        Long lMo16096D2 = objectReader2.mo16096D();
                        if (lMo16096D2 == null) {
                            break;
                        } else {
                            profilingTransactionData.f14303l = lMo16096D2;
                            break;
                        }
                        break;
                    case "id":
                        String strMo16100P = objectReader2.mo16100P();
                        if (strMo16100P == null) {
                            break;
                        } else {
                            profilingTransactionData.f14299e = strMo16100P;
                            break;
                        }
                        break;
                    case "name":
                        String strMo16100P2 = objectReader2.mo16100P();
                        if (strMo16100P2 == null) {
                            break;
                        } else {
                            profilingTransactionData.f14301j = strMo16100P2;
                            break;
                        }
                        break;
                    case "trace_id":
                        String strMo16100P3 = objectReader2.mo16100P();
                        if (strMo16100P3 == null) {
                            break;
                        } else {
                            profilingTransactionData.f14300i = strMo16100P3;
                            break;
                        }
                        break;
                    case "relative_cpu_end_ms":
                        Long lMo16096D3 = objectReader2.mo16096D();
                        if (lMo16096D3 == null) {
                            break;
                        } else {
                            profilingTransactionData.f14305n = lMo16096D3;
                            break;
                        }
                        break;
                    case "relative_cpu_start_ms":
                        Long lMo16096D4 = objectReader2.mo16096D();
                        if (lMo16096D4 == null) {
                            break;
                        } else {
                            profilingTransactionData.f14304m = lMo16096D4;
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
            profilingTransactionData.m16296l(concurrentHashMap);
            objectReader2.mo16109j();
            return profilingTransactionData;
        }
    }

    public ProfilingTransactionData() {
        this(NoOpTransaction.m16006y(), 0L, 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ProfilingTransactionData.class != obj.getClass()) {
            return false;
        }
        ProfilingTransactionData profilingTransactionData = (ProfilingTransactionData) obj;
        return this.f14299e.equals(profilingTransactionData.f14299e) && this.f14300i.equals(profilingTransactionData.f14300i) && this.f14301j.equals(profilingTransactionData.f14301j) && this.f14302k.equals(profilingTransactionData.f14302k) && this.f14304m.equals(profilingTransactionData.f14304m) && Objects.m18572a(this.f14305n, profilingTransactionData.f14305n) && Objects.m18572a(this.f14303l, profilingTransactionData.f14303l) && Objects.m18572a(this.f14306o, profilingTransactionData.f14306o);
    }

    /* JADX INFO: renamed from: h */
    public String m16292h() {
        return this.f14299e;
    }

    public int hashCode() {
        return Objects.m18573b(this.f14299e, this.f14300i, this.f14301j, this.f14302k, this.f14303l, this.f14304m, this.f14305n, this.f14306o);
    }

    /* JADX INFO: renamed from: i */
    public String m16293i() {
        return this.f14301j;
    }

    /* JADX INFO: renamed from: j */
    public String m16294j() {
        return this.f14300i;
    }

    /* JADX INFO: renamed from: k */
    public void m16295k(Long l9, Long l10, Long l11, Long l12) {
        if (this.f14303l == null) {
            this.f14303l = Long.valueOf(l9.longValue() - l10.longValue());
            this.f14302k = Long.valueOf(this.f14302k.longValue() - l10.longValue());
            this.f14305n = Long.valueOf(l11.longValue() - l12.longValue());
            this.f14304m = Long.valueOf(this.f14304m.longValue() - l12.longValue());
        }
    }

    /* JADX INFO: renamed from: l */
    public void m16296l(Map<String, Object> map) {
        this.f14306o = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("id").mo16126g(iLogger, this.f14299e);
        objectWriter2.mo16133n("trace_id").mo16126g(iLogger, this.f14300i);
        objectWriter2.mo16133n(Action.NAME_ATTRIBUTE).mo16126g(iLogger, this.f14301j);
        objectWriter2.mo16133n("relative_start_ns").mo16126g(iLogger, this.f14302k);
        objectWriter2.mo16133n("relative_end_ns").mo16126g(iLogger, this.f14303l);
        objectWriter2.mo16133n("relative_cpu_start_ms").mo16126g(iLogger, this.f14304m);
        objectWriter2.mo16133n("relative_cpu_end_ms").mo16126g(iLogger, this.f14305n);
        Map<String, Object> map = this.f14306o;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f14306o.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public ProfilingTransactionData(ITransaction iTransaction, Long l9, Long l10) {
        this.f14299e = iTransaction.mo15947n().toString();
        this.f14300i = iTransaction.mo15950q().m16086k().toString();
        this.f14301j = iTransaction.getName().isEmpty() ? EnvironmentCompat.MEDIA_UNKNOWN : iTransaction.getName();
        this.f14302k = l9;
        this.f14304m = l10;
    }
}
