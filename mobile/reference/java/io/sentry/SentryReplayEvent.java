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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryReplayEvent extends SentryBaseEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: A */
    public int f35688A;

    /* JADX INFO: renamed from: C */
    public Date f35690C;

    /* JADX INFO: renamed from: G */
    public Map<String, Object> f35694G;

    /* JADX INFO: renamed from: w */
    public File f35695w;

    /* JADX INFO: renamed from: z */
    public SentryId f35698z = new SentryId();

    /* JADX INFO: renamed from: x */
    public String f35696x = "replay_event";

    /* JADX INFO: renamed from: y */
    public b f35697y = b.SESSION;

    /* JADX INFO: renamed from: E */
    public List<String> f35692E = new ArrayList();

    /* JADX INFO: renamed from: F */
    public List<String> f35693F = new ArrayList();

    /* JADX INFO: renamed from: D */
    public List<String> f35691D = new ArrayList();

    /* JADX INFO: renamed from: B */
    public Date f35689B = DateUtils2.m31811c();

    /* JADX INFO: renamed from: io.sentry.r2$a */
    /* JADX INFO: compiled from: SentryReplayEvent.java */
    public static final class a implements JsonDeserializer2<SentryReplayEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryReplayEvent mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryBaseEvent.a aVar = new SentryBaseEvent.a();
            SentryReplayEvent sentryReplayEvent = new SentryReplayEvent();
            objectReader2.mo30292m();
            String strMo30282P = null;
            b bVar = null;
            Integer numMo30298z = null;
            Date dateMo30287d0 = null;
            HashMap map = null;
            SentryId sentryId = null;
            Date dateMo30287d1 = null;
            List<String> list = null;
            List<String> list2 = null;
            List<String> list3 = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "replay_id":
                        sentryId = (SentryId) objectReader2.mo30294q0(iLogger, new SentryId.a());
                        break;
                    case "replay_start_timestamp":
                        dateMo30287d1 = objectReader2.mo30287d0(iLogger);
                        break;
                    case "type":
                        strMo30282P = objectReader2.mo30282P();
                        break;
                    case "urls":
                        list = (List) objectReader2.mo30297y0();
                        break;
                    case "timestamp":
                        dateMo30287d0 = objectReader2.mo30287d0(iLogger);
                        break;
                    case "error_ids":
                        list2 = (List) objectReader2.mo30297y0();
                        break;
                    case "trace_ids":
                        list3 = (List) objectReader2.mo30297y0();
                        break;
                    case "replay_type":
                        bVar = (b) objectReader2.mo30294q0(iLogger, new b.a());
                        break;
                    case "segment_id":
                        numMo30298z = objectReader2.mo30298z();
                        break;
                    default:
                        if (!aVar.m32700a(sentryReplayEvent, strMo30286a0, objectReader2, iLogger)) {
                            if (map == null) {
                                map = new HashMap();
                            }
                            objectReader2.mo30284T(iLogger, map, strMo30286a0);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            objectReader2.mo30291k();
            if (strMo30282P != null) {
                sentryReplayEvent.m32362p0(strMo30282P);
            }
            if (bVar != null) {
                sentryReplayEvent.m32358l0(bVar);
            }
            if (numMo30298z != null) {
                sentryReplayEvent.m32359m0(numMo30298z.intValue());
            }
            if (dateMo30287d0 != null) {
                sentryReplayEvent.m32360n0(dateMo30287d0);
            }
            sentryReplayEvent.m32356j0(sentryId);
            sentryReplayEvent.m32357k0(dateMo30287d1);
            sentryReplayEvent.m32364r0(list);
            sentryReplayEvent.m32355i0(list2);
            sentryReplayEvent.m32361o0(list3);
            sentryReplayEvent.m32363q0(map);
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
            public b mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
                return b.valueOf(objectReader2.mo30295s().toUpperCase(Locale.ROOT));
            }
        }

        @Override // io.sentry.JsonSerializable3
        public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo30302c(name().toLowerCase(Locale.ROOT));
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
        return this.f35688A == sentryReplayEvent.f35688A && Objects.m32752a(this.f35696x, sentryReplayEvent.f35696x) && this.f35697y == sentryReplayEvent.f35697y && Objects.m32752a(this.f35698z, sentryReplayEvent.f35698z) && Objects.m32752a(this.f35691D, sentryReplayEvent.f35691D) && Objects.m32752a(this.f35692E, sentryReplayEvent.f35692E) && Objects.m32752a(this.f35693F, sentryReplayEvent.f35693F);
    }

    /* JADX INFO: renamed from: g0 */
    public Date m32353g0() {
        return this.f35689B;
    }

    /* JADX INFO: renamed from: h0 */
    public File m32354h0() {
        return this.f35695w;
    }

    public int hashCode() {
        return Objects.m32753b(this.f35696x, this.f35697y, this.f35698z, Integer.valueOf(this.f35688A), this.f35691D, this.f35692E, this.f35693F);
    }

    /* JADX INFO: renamed from: i0 */
    public void m32355i0(List<String> list) {
        this.f35692E = list;
    }

    /* JADX INFO: renamed from: j0 */
    public void m32356j0(SentryId sentryId) {
        this.f35698z = sentryId;
    }

    /* JADX INFO: renamed from: k0 */
    public void m32357k0(Date date) {
        this.f35690C = date;
    }

    /* JADX INFO: renamed from: l0 */
    public void m32358l0(b bVar) {
        this.f35697y = bVar;
    }

    /* JADX INFO: renamed from: m0 */
    public void m32359m0(int i10) {
        this.f35688A = i10;
    }

    /* JADX INFO: renamed from: n0 */
    public void m32360n0(Date date) {
        this.f35689B = date;
    }

    /* JADX INFO: renamed from: o0 */
    public void m32361o0(List<String> list) {
        this.f35693F = list;
    }

    /* JADX INFO: renamed from: p0 */
    public void m32362p0(String str) {
        this.f35696x = str;
    }

    /* JADX INFO: renamed from: q0 */
    public void m32363q0(Map<String, Object> map) {
        this.f35694G = map;
    }

    /* JADX INFO: renamed from: r0 */
    public void m32364r0(List<String> list) {
        this.f35691D = list;
    }

    /* JADX INFO: renamed from: s0 */
    public void m32365s0(File file) {
        this.f35695w = file;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("type").mo30302c(this.f35696x);
        objectWriter2.mo30313n("replay_type").mo30306g(iLogger, this.f35697y);
        objectWriter2.mo30313n("segment_id").mo30300a(this.f35688A);
        objectWriter2.mo30313n("timestamp").mo30306g(iLogger, this.f35689B);
        if (this.f35698z != null) {
            objectWriter2.mo30313n("replay_id").mo30306g(iLogger, this.f35698z);
        }
        if (this.f35690C != null) {
            objectWriter2.mo30313n("replay_start_timestamp").mo30306g(iLogger, this.f35690C);
        }
        if (this.f35691D != null) {
            objectWriter2.mo30313n("urls").mo30306g(iLogger, this.f35691D);
        }
        if (this.f35692E != null) {
            objectWriter2.mo30313n("error_ids").mo30306g(iLogger, this.f35692E);
        }
        if (this.f35693F != null) {
            objectWriter2.mo30313n("trace_ids").mo30306g(iLogger, this.f35693F);
        }
        new SentryBaseEvent.b().m32701a(this, objectWriter2, iLogger);
        Map<String, Object> map = this.f35694G;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35694G.get(str));
            }
        }
        objectWriter2.mo30310k();
    }
}
