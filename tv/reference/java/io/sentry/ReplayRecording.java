package io.sentry;

import io.sentry.rrweb.RRWebBreadcrumbEvent;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebEventType;
import io.sentry.rrweb.RRWebIncrementalSnapshotEvent;
import io.sentry.rrweb.RRWebInteractionEvent;
import io.sentry.rrweb.RRWebInteractionMoveEvent;
import io.sentry.rrweb.RRWebMetaEvent;
import io.sentry.rrweb.RRWebSpanEvent;
import io.sentry.rrweb.RRWebVideoEvent;
import io.sentry.util.MapObjectReader;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.a1, reason: use source file name */
/* JADX INFO: compiled from: ReplayRecording.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ReplayRecording implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public Integer f14344e;

    /* JADX INFO: renamed from: i */
    public List<? extends RRWebEvent> f14345i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f14346j;

    /* JADX INFO: renamed from: io.sentry.a1$a */
    /* JADX INFO: compiled from: ReplayRecording.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14347a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f14348b;

        static {
            int[] iArr = new int[RRWebEventType.values().length];
            f14348b = iArr;
            try {
                iArr[RRWebEventType.IncrementalSnapshot.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14348b[RRWebEventType.Meta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14348b[RRWebEventType.Custom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[RRWebIncrementalSnapshotEvent.b.values().length];
            f14347a = iArr2;
            try {
                iArr2[RRWebIncrementalSnapshotEvent.b.MouseInteraction.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14347a[RRWebIncrementalSnapshotEvent.b.TouchMove.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.a1$b */
    /* JADX INFO: compiled from: ReplayRecording.java */
    public static final class b implements JsonDeserializer2<ReplayRecording> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplayRecording mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            ReplayRecording replayRecording = new ReplayRecording();
            objectReader2.mo16110l();
            ArrayList arrayList = null;
            HashMap map = null;
            Integer numMo16117y = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("segment_id")) {
                    numMo16117y = objectReader2.mo16117y();
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            objectReader2.mo16109j();
            objectReader2.mo16107h(true);
            List list = (List) objectReader2.mo16115w0();
            objectReader2.mo16107h(false);
            if (list != null) {
                arrayList = new ArrayList(list.size());
                for (Object obj : list) {
                    if (obj instanceof Map) {
                        Map map2 = (Map) obj;
                        MapObjectReader mapObjectReader = new MapObjectReader(map2);
                        for (Map.Entry entry : map2.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (str.equals("type")) {
                                RRWebEventType rRWebEventType = RRWebEventType.values()[((Integer) value).intValue()];
                                int i9 = a.f14348b[rRWebEventType.ordinal()];
                                if (i9 == 1) {
                                    Map mapEmptyMap = (Map) map2.get("data");
                                    if (mapEmptyMap == null) {
                                        mapEmptyMap = Collections.emptyMap();
                                    }
                                    Integer num = (Integer) mapEmptyMap.get("source");
                                    if (num != null) {
                                        RRWebIncrementalSnapshotEvent.b bVar = RRWebIncrementalSnapshotEvent.b.values()[num.intValue()];
                                        int i10 = a.f14347a[bVar.ordinal()];
                                        if (i10 == 1) {
                                            arrayList.add(new RRWebInteractionEvent.a().mo15893a(mapObjectReader, iLogger));
                                        } else if (i10 != 2) {
                                            iLogger.mo15857c(SentryLevel.DEBUG, "Unsupported rrweb incremental snapshot type %s", bVar);
                                        } else {
                                            arrayList.add(new RRWebInteractionMoveEvent.a().mo15893a(mapObjectReader, iLogger));
                                        }
                                    }
                                } else if (i9 == 2) {
                                    arrayList.add(new RRWebMetaEvent.a().mo15893a(mapObjectReader, iLogger));
                                } else if (i9 != 3) {
                                    iLogger.mo15857c(SentryLevel.DEBUG, "Unsupported rrweb event type %s", rRWebEventType);
                                } else {
                                    Map mapEmptyMap2 = (Map) map2.get("data");
                                    if (mapEmptyMap2 == null) {
                                        mapEmptyMap2 = Collections.emptyMap();
                                    }
                                    String str2 = (String) mapEmptyMap2.get("tag");
                                    if (str2 != null) {
                                        switch (str2) {
                                            case "performanceSpan":
                                                arrayList.add(new RRWebSpanEvent.a().mo15893a(mapObjectReader, iLogger));
                                                break;
                                            case "video":
                                                arrayList.add(new RRWebVideoEvent.a().mo15893a(mapObjectReader, iLogger));
                                                break;
                                            case "breadcrumb":
                                                arrayList.add(new RRWebBreadcrumbEvent.a().mo15893a(mapObjectReader, iLogger));
                                                break;
                                            default:
                                                iLogger.mo15857c(SentryLevel.DEBUG, "Unsupported rrweb event type %s", rRWebEventType);
                                                break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            replayRecording.m16396c(numMo16117y);
            replayRecording.m16395b(arrayList);
            replayRecording.m16397d(map);
            return replayRecording;
        }
    }

    /* JADX INFO: renamed from: a */
    public List<? extends RRWebEvent> m16394a() {
        return this.f14345i;
    }

    /* JADX INFO: renamed from: b */
    public void m16395b(List<? extends RRWebEvent> list) {
        this.f14345i = list;
    }

    /* JADX INFO: renamed from: c */
    public void m16396c(Integer num) {
        this.f14344e = num;
    }

    /* JADX INFO: renamed from: d */
    public void m16397d(Map<String, Object> map) {
        this.f14346j = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ReplayRecording.class != obj.getClass()) {
            return false;
        }
        ReplayRecording replayRecording = (ReplayRecording) obj;
        return Objects.m18572a(this.f14344e, replayRecording.f14344e) && Objects.m18572a(this.f14345i, replayRecording.f14345i);
    }

    public int hashCode() {
        return Objects.m18573b(this.f14344e, this.f14345i);
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f14344e != null) {
            objectWriter2.mo16133n("segment_id").mo16125f(this.f14344e);
        }
        Map<String, Object> map = this.f14346j;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f14346j.get(str));
            }
        }
        objectWriter2.mo16129j();
        objectWriter2.mo16127h(true);
        if (this.f14344e != null) {
            objectWriter2.mo16124e("\n");
        }
        List<? extends RRWebEvent> list = this.f14345i;
        if (list != null) {
            objectWriter2.mo16126g(iLogger, list);
        }
        objectWriter2.mo16127h(false);
    }
}
