package lowered.io.sentry;

/** ReplayRecording.java (io.sentry.a1$b) */
public final class ReplayRecording$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.ReplayRecording$b) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/a1; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = api.io.sentry.ReplayRecording.$allocate();
                    ((api.io.sentry.ReplayRecording) o2).$init();
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i3 = 0;
                    o3 = null;
                    o4 = o3;
                    o5 = o4;
                case 1:
                    o6 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o7 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o6 != o7) { block = 7; continue; }
                case 2:
                    o6 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o6).$hashCode();
                    o7 = "segment_id";
                    i7 = ((api.java.lang.String) o6).$equals(o7);
                    if (i7 != 0) { block = 6; continue; }
                case 3:
                    if (o4 != null) { block = 5; continue; }
                case 4:
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                case 5:
                    ((api.io.sentry.ObjectReader) o0).T(o1, o4, o6);
                    block = 1; continue;
                case 6:
                    o5 = ((api.io.sentry.ObjectReader) arg1).z();
                    block = 1; continue;
                case 7:
                    ((api.io.sentry.ObjectReader) arg1).k();
                    i6 = 1;
                    ((api.io.sentry.ObjectReader) o0).h(i6);
                    o7 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i8 = 0;
                    o8 = null;
                    ((api.io.sentry.ObjectReader) o0).h(i8);
                    if (o7 == null) { block = 47; continue; }
                case 8:
                    o3 = api.java.util.ArrayList.$allocate();
                    i0 = ((api.java.util.List) o7).size();
                    ((api.java.util.ArrayList) o3).$init(i0);
                    o0 = ((api.java.util.List) o7).iterator();
                case 9:
                    i7 = ((api.java.util.Iterator) o0).hasNext();
                    if (i7 == 0) { block = 47; continue; }
                case 10:
                    o7 = ((api.java.util.Iterator) o0).next();
                    i9 = (o7 instanceof api.java.util.Map ? 1 : 0);
                    if (i9 == 0) { block = 46; continue; }
                case 11:
                    o7 = bridge.Runtime.cast(o7, api.java.util.Map.class);
                    o9 = api.io.sentry.util.MapObjectReader.$allocate();
                    ((api.io.sentry.util.MapObjectReader) o9).$init(o7);
                    o10 = ((api.java.util.Map) o7).entrySet();
                    o10 = ((api.java.util.Set) o10).iterator();
                case 12:
                    i11 = ((api.java.util.Iterator) o10).hasNext();
                    if (i11 == 0) { block = 46; continue; }
                case 13:
                    o11 = ((api.java.util.Iterator) o10).next();
                    o11 = bridge.Runtime.cast(o11, api.java.util.Map$Entry.class);
                    o12 = ((api.java.util.Map$Entry) o11).getKey();
                    o12 = bridge.Runtime.cast(o12, api.java.lang.String.class);
                    o11 = ((api.java.util.Map$Entry) o11).getValue();
                    o13 = "type";
                    i12 = ((api.java.lang.String) o12).$equals(o13);
                    if (i12 == 0) { block = 45; continue; }
                case 14:
                    o12 = api.io.sentry.rrweb.RRWebEventType.values();
                    o11 = bridge.Runtime.cast(o11, api.java.lang.Integer.class);
                    i11 = ((api.java.lang.Integer) o11).intValue();
                    o11 = ((Object[]) o12)[i11];
                    o12 = api.io.sentry.ReplayRecording$a.b;
                    i13 = ((api.java.lang.Enum) o11).ordinal();
                    i12 = ((int[]) o12)[i13];
                    o13 = "data";
                    i14 = 2;
                    if (i12 == i6) { block = 37; continue; }
                case 15:
                    if (i12 == i14) { block = 36; continue; }
                case 16:
                    i15 = 3;
                    o8 = "Unsupported rrweb event type %s";
                    if (i12 == i15) { block = 18; continue; }
                case 17:
                    o12 = api.io.sentry.SentryLevel.DEBUG;
                    o11 = new api.java.lang.Object[] {(api.java.lang.Object) o11};
                    ((api.io.sentry.ILogger) o1).c(o12, o8, o11);
                    block = 45; continue;
                case 18:
                    o12 = ((api.java.util.Map) o7).get(o13);
                    o12 = bridge.Runtime.cast(o12, api.java.util.Map.class);
                    if (o12 != null) { block = 20; continue; }
                case 19:
                    o12 = api.java.util.Collections.emptyMap();
                case 20:
                    o13 = "tag";
                    o12 = ((api.java.util.Map) o12).get(o13);
                    o12 = bridge.Runtime.cast(o12, api.java.lang.String.class);
                    if (o12 == null) { block = 45; continue; }
                case 21:
                    i13 = ((api.java.lang.String) o12).$hashCode();
                    i15 = -1;
                    switch (i13) {
                        case -226040934: block = 28; continue;
                        case 112202875: block = 25; continue;
                        case 1106718723: block = 23; continue;
                    }
                case 22:
                    i14 = i15;
                    block = 31; continue;
                case 23:
                    o13 = "breadcrumb";
                    i12 = ((api.java.lang.String) o12).$equals(o13);
                    if (i12 != 0) { block = 31; continue; }
                case 24:
                    block = 22; continue;
                case 25:
                    o13 = "video";
                    i12 = ((api.java.lang.String) o12).$equals(o13);
                    if (i12 != 0) { block = 27; continue; }
                case 26:
                    block = 22; continue;
                case 27:
                    i14 = i6;
                    block = 31; continue;
                case 28:
                    o13 = "performanceSpan";
                    i12 = ((api.java.lang.String) o12).$equals(o13);
                    if (i12 != 0) { block = 30; continue; }
                case 29:
                    block = 22; continue;
                case 30:
                    i14 = 0;
                    o14 = null;
                case 31:
                    switch (i14) {
                        case 0: block = 35; continue;
                        case 1: block = 34; continue;
                        case 2: block = 33; continue;
                    }
                case 32:
                    o12 = api.io.sentry.SentryLevel.DEBUG;
                    o11 = new api.java.lang.Object[] {(api.java.lang.Object) o11};
                    ((api.io.sentry.ILogger) o1).c(o12, o8, o11);
                    block = 45; continue;
                case 33:
                    o8 = api.io.sentry.rrweb.RRWebBreadcrumbEvent$a.$allocate();
                    ((api.io.sentry.rrweb.RRWebBreadcrumbEvent$a) o8).$init();
                    o8 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent$a) o8).b(o9, o1);
                    ((api.java.util.List) o3).add(o8);
                    block = 45; continue;
                case 34:
                    o8 = api.io.sentry.rrweb.RRWebVideoEvent$a.$allocate();
                    ((api.io.sentry.rrweb.RRWebVideoEvent$a) o8).$init();
                    o8 = ((api.io.sentry.rrweb.RRWebVideoEvent$a) o8).b(o9, o1);
                    ((api.java.util.List) o3).add(o8);
                    block = 45; continue;
                case 35:
                    o8 = api.io.sentry.rrweb.RRWebSpanEvent$a.$allocate();
                    ((api.io.sentry.rrweb.RRWebSpanEvent$a) o8).$init();
                    o8 = ((api.io.sentry.rrweb.RRWebSpanEvent$a) o8).b(o9, o1);
                    ((api.java.util.List) o3).add(o8);
                    block = 45; continue;
                case 36:
                    o8 = api.io.sentry.rrweb.RRWebMetaEvent$a.$allocate();
                    ((api.io.sentry.rrweb.RRWebMetaEvent$a) o8).$init();
                    o8 = ((api.io.sentry.rrweb.RRWebMetaEvent$a) o8).b(o9, o1);
                    ((api.java.util.List) o3).add(o8);
                    block = 45; continue;
                case 37:
                    o8 = ((api.java.util.Map) o7).get(o13);
                    o8 = bridge.Runtime.cast(o8, api.java.util.Map.class);
                    if (o8 != null) { block = 39; continue; }
                case 38:
                    o8 = api.java.util.Collections.emptyMap();
                case 39:
                    o11 = "source";
                    o8 = ((api.java.util.Map) o8).get(o11);
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Integer.class);
                    if (o8 == null) { block = 45; continue; }
                case 40:
                    o11 = api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$b.values();
                    i8 = ((api.java.lang.Integer) o8).intValue();
                    o8 = ((Object[]) o11)[i8];
                    o11 = api.io.sentry.ReplayRecording$a.a;
                    i12 = ((api.java.lang.Enum) o8).ordinal();
                    i11 = ((int[]) o11)[i12];
                    if (i11 == i6) { block = 44; continue; }
                case 41:
                    if (i11 == i14) { block = 43; continue; }
                case 42:
                    o11 = api.io.sentry.SentryLevel.DEBUG;
                    o12 = "Unsupported rrweb incremental snapshot type %s";
                    o8 = new api.java.lang.Object[] {(api.java.lang.Object) o8};
                    ((api.io.sentry.ILogger) o1).c(o11, o12, o8);
                    block = 45; continue;
                case 43:
                    o8 = api.io.sentry.rrweb.RRWebInteractionMoveEvent$a.$allocate();
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$a) o8).$init();
                    o8 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$a) o8).b(o9, o1);
                    ((api.java.util.List) o3).add(o8);
                    block = 45; continue;
                case 44:
                    o8 = api.io.sentry.rrweb.RRWebInteractionEvent$a.$allocate();
                    ((api.io.sentry.rrweb.RRWebInteractionEvent$a) o8).$init();
                    o8 = ((api.io.sentry.rrweb.RRWebInteractionEvent$a) o8).b(o9, o1);
                    ((api.java.util.List) o3).add(o8);
                case 45:
                    i8 = 0;
                    o8 = null;
                    block = 12; continue;
                case 46:
                    i8 = 0;
                    o8 = null;
                    block = 9; continue;
                case 47:
                    ((api.io.sentry.ReplayRecording) o2).c(o5);
                    ((api.io.sentry.ReplayRecording) o2).b(o3);
                    ((api.io.sentry.ReplayRecording) o2).d(o4);
                    return o2;
            }
        }
    }
}
