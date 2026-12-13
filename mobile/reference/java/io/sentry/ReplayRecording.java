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
/* JADX INFO: loaded from: classes3.dex */
public final class ReplayRecording implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public Integer f34196e;

    /* JADX INFO: renamed from: i */
    public List<? extends RRWebEvent> f34197i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f34198j;

    /* JADX INFO: renamed from: io.sentry.a1$a */
    /* JADX INFO: compiled from: ReplayRecording.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34199a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f34200b;

        static {
            int[] iArr = new int[RRWebEventType.values().length];
            f34200b = iArr;
            try {
                iArr[RRWebEventType.IncrementalSnapshot.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34200b[RRWebEventType.Meta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34200b[RRWebEventType.Custom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[RRWebIncrementalSnapshotEvent.b.values().length];
            f34199a = iArr2;
            try {
                iArr2[RRWebIncrementalSnapshotEvent.b.MouseInteraction.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34199a[RRWebIncrementalSnapshotEvent.b.TouchMove.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.a1$b */
    /* JADX INFO: compiled from: ReplayRecording.java */
    public static final class b implements JsonDeserializer2<ReplayRecording> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplayRecording mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            ReplayRecording replayRecording = new ReplayRecording();
            objectReader2.mo30292m();
            ArrayList arrayList = null;
            HashMap map = null;
            Integer numMo30298z = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("segment_id")) {
                    numMo30298z = objectReader2.mo30298z();
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            objectReader2.mo30291k();
            objectReader2.mo30289h(true);
            List list = (List) objectReader2.mo30297y0();
            objectReader2.mo30289h(false);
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
                                int i10 = a.f34200b[rRWebEventType.ordinal()];
                                if (i10 == 1) {
                                    Map mapEmptyMap = (Map) map2.get("data");
                                    if (mapEmptyMap == null) {
                                        mapEmptyMap = Collections.emptyMap();
                                    }
                                    Integer num = (Integer) mapEmptyMap.get("source");
                                    if (num != null) {
                                        RRWebIncrementalSnapshotEvent.b bVar = RRWebIncrementalSnapshotEvent.b.values()[num.intValue()];
                                        int i11 = a.f34199a[bVar.ordinal()];
                                        if (i11 == 1) {
                                            arrayList.add(new RRWebInteractionEvent.a().mo30073a(mapObjectReader, iLogger));
                                        } else if (i11 != 2) {
                                            iLogger.mo30037c(SentryLevel.DEBUG, "Unsupported rrweb incremental snapshot type %s", bVar);
                                        } else {
                                            arrayList.add(new RRWebInteractionMoveEvent.a().mo30073a(mapObjectReader, iLogger));
                                        }
                                    }
                                } else if (i10 == 2) {
                                    arrayList.add(new RRWebMetaEvent.a().mo30073a(mapObjectReader, iLogger));
                                } else if (i10 != 3) {
                                    iLogger.mo30037c(SentryLevel.DEBUG, "Unsupported rrweb event type %s", rRWebEventType);
                                } else {
                                    Map mapEmptyMap2 = (Map) map2.get("data");
                                    if (mapEmptyMap2 == null) {
                                        mapEmptyMap2 = Collections.emptyMap();
                                    }
                                    String str2 = (String) mapEmptyMap2.get("tag");
                                    if (str2 != null) {
                                        switch (str2) {
                                            case "performanceSpan":
                                                arrayList.add(new RRWebSpanEvent.a().mo30073a(mapObjectReader, iLogger));
                                                break;
                                            case "video":
                                                arrayList.add(new RRWebVideoEvent.a().mo30073a(mapObjectReader, iLogger));
                                                break;
                                            case "breadcrumb":
                                                arrayList.add(new RRWebBreadcrumbEvent.a().mo30073a(mapObjectReader, iLogger));
                                                break;
                                            default:
                                                iLogger.mo30037c(SentryLevel.DEBUG, "Unsupported rrweb event type %s", rRWebEventType);
                                                break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            replayRecording.m30576c(numMo30298z);
            replayRecording.m30575b(arrayList);
            replayRecording.m30577d(map);
            return replayRecording;
        }
    }

    /* JADX INFO: renamed from: a */
    public List<? extends RRWebEvent> m30574a() {
        return this.f34197i;
    }

    /* JADX INFO: renamed from: b */
    public void m30575b(List<? extends RRWebEvent> list) {
        this.f34197i = list;
    }

    /* JADX INFO: renamed from: c */
    public void m30576c(Integer num) {
        this.f34196e = num;
    }

    /* JADX INFO: renamed from: d */
    public void m30577d(Map<String, Object> map) {
        this.f34198j = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ReplayRecording.class != obj.getClass()) {
            return false;
        }
        ReplayRecording replayRecording = (ReplayRecording) obj;
        return Objects.m32752a(this.f34196e, replayRecording.f34196e) && Objects.m32752a(this.f34197i, replayRecording.f34197i);
    }

    public int hashCode() {
        return Objects.m32753b(this.f34196e, this.f34197i);
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f34196e != null) {
            objectWriter2.mo30313n("segment_id").mo30305f(this.f34196e);
        }
        Map<String, Object> map = this.f34198j;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f34198j.get(str));
            }
        }
        objectWriter2.mo30310k();
        objectWriter2.mo30307h(true);
        if (this.f34196e != null) {
            objectWriter2.mo30304e("\n");
        }
        List<? extends RRWebEvent> list = this.f34197i;
        if (list != null) {
            objectWriter2.mo30306g(iLogger, list);
        }
        objectWriter2.mo30307h(false);
    }
}
