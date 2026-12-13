package io.sentry;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.joran.action.Action;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.W0, reason: use source file name */
/* JADX INFO: compiled from: ProfilingTransactionData.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ProfilingTransactionData implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f34151e;

    /* JADX INFO: renamed from: i */
    public String f34152i;

    /* JADX INFO: renamed from: j */
    public String f34153j;

    /* JADX INFO: renamed from: k */
    public Long f34154k;

    /* JADX INFO: renamed from: l */
    public Long f34155l;

    /* JADX INFO: renamed from: m */
    public Long f34156m;

    /* JADX INFO: renamed from: n */
    public Long f34157n;

    /* JADX INFO: renamed from: o */
    public Map<String, Object> f34158o;

    /* JADX INFO: renamed from: io.sentry.W0$a */
    /* JADX INFO: compiled from: ProfilingTransactionData.java */
    public static final class a implements JsonDeserializer2<ProfilingTransactionData> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProfilingTransactionData mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            ProfilingTransactionData profilingTransactionData = new ProfilingTransactionData();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "relative_start_ns":
                        Long lMo30277F = objectReader2.mo30277F();
                        if (lMo30277F == null) {
                            break;
                        } else {
                            profilingTransactionData.f34154k = lMo30277F;
                            break;
                        }
                        break;
                    case "relative_end_ns":
                        Long lMo30277F2 = objectReader2.mo30277F();
                        if (lMo30277F2 == null) {
                            break;
                        } else {
                            profilingTransactionData.f34155l = lMo30277F2;
                            break;
                        }
                        break;
                    case "id":
                        String strMo30282P = objectReader2.mo30282P();
                        if (strMo30282P == null) {
                            break;
                        } else {
                            profilingTransactionData.f34151e = strMo30282P;
                            break;
                        }
                        break;
                    case "name":
                        String strMo30282P2 = objectReader2.mo30282P();
                        if (strMo30282P2 == null) {
                            break;
                        } else {
                            profilingTransactionData.f34153j = strMo30282P2;
                            break;
                        }
                        break;
                    case "trace_id":
                        String strMo30282P3 = objectReader2.mo30282P();
                        if (strMo30282P3 == null) {
                            break;
                        } else {
                            profilingTransactionData.f34152i = strMo30282P3;
                            break;
                        }
                        break;
                    case "relative_cpu_end_ms":
                        Long lMo30277F3 = objectReader2.mo30277F();
                        if (lMo30277F3 == null) {
                            break;
                        } else {
                            profilingTransactionData.f34157n = lMo30277F3;
                            break;
                        }
                        break;
                    case "relative_cpu_start_ms":
                        Long lMo30277F4 = objectReader2.mo30277F();
                        if (lMo30277F4 == null) {
                            break;
                        } else {
                            profilingTransactionData.f34156m = lMo30277F4;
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
            profilingTransactionData.m30476l(concurrentHashMap);
            objectReader2.mo30291k();
            return profilingTransactionData;
        }
    }

    public ProfilingTransactionData() {
        this(NoOpTransaction.m30186y(), 0L, 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ProfilingTransactionData.class != obj.getClass()) {
            return false;
        }
        ProfilingTransactionData profilingTransactionData = (ProfilingTransactionData) obj;
        return this.f34151e.equals(profilingTransactionData.f34151e) && this.f34152i.equals(profilingTransactionData.f34152i) && this.f34153j.equals(profilingTransactionData.f34153j) && this.f34154k.equals(profilingTransactionData.f34154k) && this.f34156m.equals(profilingTransactionData.f34156m) && Objects.m32752a(this.f34157n, profilingTransactionData.f34157n) && Objects.m32752a(this.f34155l, profilingTransactionData.f34155l) && Objects.m32752a(this.f34158o, profilingTransactionData.f34158o);
    }

    /* JADX INFO: renamed from: h */
    public String m30472h() {
        return this.f34151e;
    }

    public int hashCode() {
        return Objects.m32753b(this.f34151e, this.f34152i, this.f34153j, this.f34154k, this.f34155l, this.f34156m, this.f34157n, this.f34158o);
    }

    /* JADX INFO: renamed from: i */
    public String m30473i() {
        return this.f34153j;
    }

    /* JADX INFO: renamed from: j */
    public String m30474j() {
        return this.f34152i;
    }

    /* JADX INFO: renamed from: k */
    public void m30475k(Long l10, Long l11, Long l12, Long l13) {
        if (this.f34155l == null) {
            this.f34155l = Long.valueOf(l10.longValue() - l11.longValue());
            this.f34154k = Long.valueOf(this.f34154k.longValue() - l11.longValue());
            this.f34157n = Long.valueOf(l12.longValue() - l13.longValue());
            this.f34156m = Long.valueOf(this.f34156m.longValue() - l13.longValue());
        }
    }

    /* JADX INFO: renamed from: l */
    public void m30476l(Map<String, Object> map) {
        this.f34158o = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("id").mo30306g(iLogger, this.f34151e);
        objectWriter2.mo30313n("trace_id").mo30306g(iLogger, this.f34152i);
        objectWriter2.mo30313n(Action.NAME_ATTRIBUTE).mo30306g(iLogger, this.f34153j);
        objectWriter2.mo30313n("relative_start_ns").mo30306g(iLogger, this.f34154k);
        objectWriter2.mo30313n("relative_end_ns").mo30306g(iLogger, this.f34155l);
        objectWriter2.mo30313n("relative_cpu_start_ms").mo30306g(iLogger, this.f34156m);
        objectWriter2.mo30313n("relative_cpu_end_ms").mo30306g(iLogger, this.f34157n);
        Map<String, Object> map = this.f34158o;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f34158o.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public ProfilingTransactionData(ITransaction iTransaction, Long l10, Long l11) {
        this.f34151e = iTransaction.mo30127n().toString();
        this.f34152i = iTransaction.mo30130q().m30266k().toString();
        this.f34153j = iTransaction.getName().isEmpty() ? EnvironmentCompat.MEDIA_UNKNOWN : iTransaction.getName();
        this.f34154k = l10;
        this.f34156m = l11;
    }
}
