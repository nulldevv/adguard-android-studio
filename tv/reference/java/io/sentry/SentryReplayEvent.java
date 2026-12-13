package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.r2, reason: use source file name */
/* JADX INFO: compiled from: SentryReplayEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryReplayEvent extends SentryBaseEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: A */
    public int f15836A;

    /* JADX INFO: renamed from: C */
    public Date f15838C;

    /* JADX INFO: renamed from: G */
    public Map<String, Object> f15842G;

    /* JADX INFO: renamed from: w */
    public File f15843w;

    /* JADX INFO: renamed from: z */
    public SentryId f15846z = new SentryId();

    /* JADX INFO: renamed from: x */
    public String f15844x = "replay_event";

    /* JADX INFO: renamed from: y */
    public b f15845y = b.SESSION;

    /* JADX INFO: renamed from: E */
    public List<String> f15840E = new ArrayList();

    /* JADX INFO: renamed from: F */
    public List<String> f15841F = new ArrayList();

    /* JADX INFO: renamed from: D */
    public List<String> f15839D = new ArrayList();

    /* JADX INFO: renamed from: B */
    public Date f15837B = DateUtils.m17631c();

    /* JADX INFO: renamed from: io.sentry.r2$a */
    /* JADX INFO: compiled from: SentryReplayEvent.java */
    public static final class a implements JsonDeserializer2<SentryReplayEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryReplayEvent mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryBaseEvent.a aVar = new SentryBaseEvent.a();
            SentryReplayEvent sentryReplayEvent = new SentryReplayEvent();
            objectReader2.mo16110l();
            String strMo16100P = null;
            b bVar = null;
            Integer numMo16117y = null;
            Date dateMo16105d0 = null;
            HashMap map = null;
            SentryId sentryId = null;
            Date dateMo16105d1 = null;
            List<String> list = null;
            List<String> list2 = null;
            List<String> list3 = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "replay_id":
                        sentryId = (SentryId) objectReader2.mo16112p0(iLogger, new SentryId.a());
                        break;
                    case "replay_start_timestamp":
                        dateMo16105d1 = objectReader2.mo16105d0(iLogger);
                        break;
                    case "type":
                        strMo16100P = objectReader2.mo16100P();
                        break;
                    case "urls":
                        list = (List) objectReader2.mo16115w0();
                        break;
                    case "timestamp":
                        dateMo16105d0 = objectReader2.mo16105d0(iLogger);
                        break;
                    case "error_ids":
                        list2 = (List) objectReader2.mo16115w0();
                        break;
                    case "trace_ids":
                        list3 = (List) objectReader2.mo16115w0();
                        break;
                    case "replay_type":
                        bVar = (b) objectReader2.mo16112p0(iLogger, new b.a());
                        break;
                    case "segment_id":
                        numMo16117y = objectReader2.mo16117y();
                        break;
                    default:
                        if (!aVar.m18520a(sentryReplayEvent, strMo16104Z, objectReader2, iLogger)) {
                            if (map == null) {
                                map = new HashMap();
                            }
                            objectReader2.mo16102V(iLogger, map, strMo16104Z);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            objectReader2.mo16109j();
            if (strMo16100P != null) {
                sentryReplayEvent.m18182p0(strMo16100P);
            }
            if (bVar != null) {
                sentryReplayEvent.m18178l0(bVar);
            }
            if (numMo16117y != null) {
                sentryReplayEvent.m18179m0(numMo16117y.intValue());
            }
            if (dateMo16105d0 != null) {
                sentryReplayEvent.m18180n0(dateMo16105d0);
            }
            sentryReplayEvent.m18176j0(sentryId);
            sentryReplayEvent.m18177k0(dateMo16105d1);
            sentryReplayEvent.m18184r0(list);
            sentryReplayEvent.m18175i0(list2);
            sentryReplayEvent.m18181o0(list3);
            sentryReplayEvent.m18183q0(map);
            return sentryReplayEvent;
        }
    }

    /* JADX INFO: renamed from: io.sentry.r2$b */
    /* JADX INFO: compiled from: SentryReplayEvent.java */
    public enum b implements JsonSerializable3 {
        SESSION,
        BUFFER;

        /* JADX INFO: renamed from: io.sentry.r2$b$a */
        /* JADX INFO: compiled from: SentryReplayEvent.java */
        public static final class a implements JsonDeserializer2<b> {
            @Override // io.sentry.JsonDeserializer2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
                return b.valueOf(objectReader2.mo16113q().toUpperCase(Locale.ROOT));
            }
        }

        @Override // io.sentry.JsonSerializable3
        public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo16122c(name().toLowerCase(Locale.ROOT));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SentryReplayEvent.class != obj.getClass()) {
            return false;
        }
        SentryReplayEvent sentryReplayEvent = (SentryReplayEvent) obj;
        return this.f15836A == sentryReplayEvent.f15836A && Objects.m18572a(this.f15844x, sentryReplayEvent.f15844x) && this.f15845y == sentryReplayEvent.f15845y && Objects.m18572a(this.f15846z, sentryReplayEvent.f15846z) && Objects.m18572a(this.f15839D, sentryReplayEvent.f15839D) && Objects.m18572a(this.f15840E, sentryReplayEvent.f15840E) && Objects.m18572a(this.f15841F, sentryReplayEvent.f15841F);
    }

    /* JADX INFO: renamed from: g0 */
    public Date m18173g0() {
        return this.f15837B;
    }

    /* JADX INFO: renamed from: h0 */
    public File m18174h0() {
        return this.f15843w;
    }

    public int hashCode() {
        return Objects.m18573b(this.f15844x, this.f15845y, this.f15846z, Integer.valueOf(this.f15836A), this.f15839D, this.f15840E, this.f15841F);
    }

    /* JADX INFO: renamed from: i0 */
    public void m18175i0(List<String> list) {
        this.f15840E = list;
    }

    /* JADX INFO: renamed from: j0 */
    public void m18176j0(SentryId sentryId) {
        this.f15846z = sentryId;
    }

    /* JADX INFO: renamed from: k0 */
    public void m18177k0(Date date) {
        this.f15838C = date;
    }

    /* JADX INFO: renamed from: l0 */
    public void m18178l0(b bVar) {
        this.f15845y = bVar;
    }

    /* JADX INFO: renamed from: m0 */
    public void m18179m0(int i9) {
        this.f15836A = i9;
    }

    /* JADX INFO: renamed from: n0 */
    public void m18180n0(Date date) {
        this.f15837B = date;
    }

    /* JADX INFO: renamed from: o0 */
    public void m18181o0(List<String> list) {
        this.f15841F = list;
    }

    /* JADX INFO: renamed from: p0 */
    public void m18182p0(String str) {
        this.f15844x = str;
    }

    /* JADX INFO: renamed from: q0 */
    public void m18183q0(Map<String, Object> map) {
        this.f15842G = map;
    }

    /* JADX INFO: renamed from: r0 */
    public void m18184r0(List<String> list) {
        this.f15839D = list;
    }

    /* JADX INFO: renamed from: s0 */
    public void m18185s0(File file) {
        this.f15843w = file;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("type").mo16122c(this.f15844x);
        objectWriter2.mo16133n("replay_type").mo16126g(iLogger, this.f15845y);
        objectWriter2.mo16133n("segment_id").mo16120a(this.f15836A);
        objectWriter2.mo16133n("timestamp").mo16126g(iLogger, this.f15837B);
        if (this.f15846z != null) {
            objectWriter2.mo16133n("replay_id").mo16126g(iLogger, this.f15846z);
        }
        if (this.f15838C != null) {
            objectWriter2.mo16133n("replay_start_timestamp").mo16126g(iLogger, this.f15838C);
        }
        if (this.f15839D != null) {
            objectWriter2.mo16133n("urls").mo16126g(iLogger, this.f15839D);
        }
        if (this.f15840E != null) {
            objectWriter2.mo16133n("error_ids").mo16126g(iLogger, this.f15840E);
        }
        if (this.f15841F != null) {
            objectWriter2.mo16133n("trace_ids").mo16126g(iLogger, this.f15841F);
        }
        new SentryBaseEvent.b().m18521a(this, objectWriter2, iLogger);
        Map<String, Object> map = this.f15842G;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15842G.get(str));
            }
        }
        objectWriter2.mo16129j();
    }
}
