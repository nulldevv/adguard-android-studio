package lowered.io.sentry.android.replay;

/** DefaultReplayBreadcrumbConverter.kt (io.sentry.android.replay.a) */
public final class DefaultReplayBreadcrumbConverter {
    /** Lio/sentry/android/replay/a$b; */
    public static Object b;
    public static int c;
    /** Lm6/g; */
    public static Object d;
    /** Ljava/util/HashSet; */
    public static Object e;
    public String lastConnectivityState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter$b) o0).$init(o1);
        api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter.b = o0;
        i0 = 8;
        api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter.c = i0;
        o0 = api.m6.Lazy$k.NONE;
        o1 = api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter$a.e;
        o0 = api.m6.h.b(o0, o1);
        api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter.d = o0;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        o1 = "status_code";
        ((api.java.util.HashSet) o0).add(o1);
        o1 = "method";
        ((api.java.util.HashSet) o0).add(o1);
        o1 = "response_content_length";
        ((api.java.util.HashSet) o0).add(o1);
        o1 = "request_content_length";
        ((api.java.util.HashSet) o0).add(o1);
        o1 = "http.response_content_length";
        ((api.java.util.HashSet) o0).add(o1);
        o1 = "http.request_content_length";
        ((api.java.util.HashSet) o0).add(o1);
        api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b()Lm6/g; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter.d;
        return o0;
    }

    /** a(Lio/sentry/e;)Lio/sentry/rrweb/b; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "breadcrumb";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = ((api.io.sentry.Breadcrumb) arg1).g();
                    o2 = "http";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter) self).c(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter) self).e(arg1);
                case 3:
                    return o2;
                case 4:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).l();
                    o3 = "navigation";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    o4 = "state";
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).g();
                    o5 = "app.lifecycle";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o5);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "app.";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o3 = ((api.java.util.Map) o3).get(o4);
                    ((api.java.lang.StringBuilder) o1).append$2(o3);
                    o3 = ((api.java.lang.StringBuilder) o1).$toString();
                case 7:
                    o1 = o2;
                    o4 = o1;
                    block = 66; continue;
                case 8:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).l();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 == 0) { block = 15; continue; }
                case 9:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).g();
                    o5 = "device.orientation";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o5);
                    if (i1 == 0) { block = 15; continue; }
                case 10:
                    o3 = ((api.io.sentry.Breadcrumb) arg1).g();
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o4 = "position";
                    o1 = ((api.java.util.Map) o1).get(o4);
                    o5 = "landscape";
                    i5 = api.kotlin.jvm.internal.Intrinsics.a(o1, o5);
                    if (i5 != 0) { block = 14; continue; }
                case 11:
                    o5 = "portrait";
                    i5 = api.kotlin.jvm.internal.Intrinsics.a(o1, o5);
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    return o2;
                case 14:
                    ((api.java.util.Map) o0).put(o4, o1);
                    block = 7; continue;
                case 15:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).l();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    o5 = "breadcrumb.data";
                    if (i1 == 0) { block = 29; continue; }
                case 16:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o1 = ((api.java.util.Map) o1).get(o4);
                    o4 = "resumed";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o4);
                    o4 = "to";
                    if (i1 == 0) { block = 23; continue; }
                case 17:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o5 = "screen";
                    o1 = ((api.java.util.Map) o1).get(o5);
                    i5 = (o1 instanceof api.java.lang.String ? 1 : 0);
                    if (i5 == 0) { block = 19; continue; }
                case 18:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    block = 20; continue;
                case 19:
                    o1 = o2;
                case 20:
                    if (o1 == null) { block = 22; continue; }
                case 21:
                    i5 = 46;
                    i6 = 2;
                    o1 = api.V7.o.T0(o1, i5, o2, i6, o2);
                    block = 26; continue;
                case 22:
                    o1 = o2;
                    block = 26; continue;
                case 23:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o5);
                    i1 = ((api.java.util.Map) o1).containsKey(o4);
                    if (i1 == 0) { block = 22; continue; }
                case 24:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o1 = ((api.java.util.Map) o1).get(o4);
                    i5 = (o1 instanceof api.java.lang.String ? 1 : 0);
                    if (i5 == 0) { block = 22; continue; }
                case 25:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                case 26:
                    if (o1 != null) { block = 28; continue; }
                case 27:
                    return o2;
                case 28:
                    ((api.java.util.Map) o0).put(o4, o1);
                    block = 7; continue;
                case 29:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).g();
                    o3 = "ui.click";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 == 0) { block = 39; continue; }
                case 30:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o3 = "view.id";
                    o1 = ((api.java.util.Map) o1).get(o3);
                    if (o1 != null) { block = 33; continue; }
                case 31:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o3 = "view.tag";
                    o1 = ((api.java.util.Map) o1).get(o3);
                    if (o1 != null) { block = 33; continue; }
                case 32:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o3 = "view.class";
                    o1 = ((api.java.util.Map) o1).get(o3);
                case 33:
                    i3 = (o1 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 == 0) { block = 35; continue; }
                case 34:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    block = 36; continue;
                case 35:
                    o1 = o2;
                case 36:
                    if (o1 != null) { block = 38; continue; }
                case 37:
                    return o2;
                case 38:
                    o3 = ((api.io.sentry.Breadcrumb) arg1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o5);
                    ((api.java.util.Map) o0).putAll(o3);
                    o3 = "ui.tap";
                    o4 = o2;
                    block = 66; continue;
                case 39:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).l();
                    o3 = "system";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    o3 = "action";
                    if (i1 == 0) { block = 58; continue; }
                case 40:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).g();
                    o6 = "network.event";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o6);
                    if (i1 == 0) { block = 58; continue; }
                case 41:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o1 = ((api.java.util.Map) o1).get(o3);
                    o3 = "NETWORK_LOST";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 == 0) { block = 43; continue; }
                case 42:
                    o1 = "offline";
                    block = 51; continue;
                case 43:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o5);
                    o3 = "network_type";
                    i1 = ((api.java.util.Map) o1).containsKey(o3);
                    if (i1 == 0) { block = 57; continue; }
                case 44:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o1 = ((api.java.util.Map) o1).get(o3);
                    i5 = (o1 instanceof api.java.lang.String ? 1 : 0);
                    if (i5 == 0) { block = 46; continue; }
                case 45:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    block = 47; continue;
                case 46:
                    o1 = o2;
                case 47:
                    if (o1 == null) { block = 57; continue; }
                case 48:
                    i1 = ((api.java.lang.CharSequence) o1).length();
                    if (i1 != 0) { block = 50; continue; }
                case 49:
                    block = 57; continue;
                case 50:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o1 = ((api.java.util.Map) o1).get(o3);
                case 51:
                    ((api.java.util.Map) o0).put(o4, o1);
                    o1 = ((api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter) self).lastConnectivityState;
                    o3 = ((api.java.util.Map) o0).get(o4);
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 == 0) { block = 53; continue; }
                case 52:
                    return o2;
                case 53:
                    o1 = ((api.java.util.Map) o0).get(o4);
                    i3 = (o1 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 == 0) { block = 55; continue; }
                case 54:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    block = 56; continue;
                case 55:
                    o1 = o2;
                case 56:
                    ((api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter) self).lastConnectivityState = o1;
                    o3 = "device.connectivity";
                    block = 7; continue;
                case 57:
                    return o2;
                case 58:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o1 = ((api.java.util.Map) o1).get(o3);
                    o3 = "BATTERY_CHANGED";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 == 0) { block = 65; continue; }
                case 59:
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o5);
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init();
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 60:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 64; continue; }
                case 61:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = "level";
                    i6 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    if (i6 != 0) { block = 63; continue; }
                case 62:
                    o6 = "charging";
                    i5 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    if (i5 == 0) { block = 60; continue; }
                case 63:
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    ((api.java.util.AbstractMap) o3).put(o5, o4);
                    block = 60; continue;
                case 64:
                    ((api.java.util.Map) o0).putAll(o3);
                    o3 = "device.battery";
                    block = 7; continue;
                case 65:
                    o3 = ((api.io.sentry.Breadcrumb) arg1).g();
                    o1 = ((api.io.sentry.Breadcrumb) arg1).j();
                    o4 = ((api.io.sentry.Breadcrumb) arg1).i();
                    o6 = ((api.io.sentry.Breadcrumb) arg1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o5);
                    ((api.java.util.Map) o0).putAll(o6);
                case 66:
                    if (o3 == null) { block = 70; continue; }
                case 67:
                    i5 = ((api.java.lang.CharSequence) o3).length();
                    if (i5 != 0) { block = 69; continue; }
                case 68:
                    block = 70; continue;
                case 69:
                    o2 = api.io.sentry.rrweb.RRWebBreadcrumbEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) o2).$init();
                    o5 = ((api.io.sentry.Breadcrumb) arg1).k();
                    l5 = ((api.java.util.Date) o5).getTime();
                    ((api.io.sentry.rrweb.RRWebEvent) o2).f(l5);
                    arg1 = ((api.io.sentry.Breadcrumb) arg1).k();
                    l5 = ((api.java.util.Date) arg1).getTime();
                    l5 = Double.doubleToRawLongBits((double) l5);
                    l7 = 4652007308841189376L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) / Double.longBitsToDouble(l7));
                    ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) o2).r(Double.longBitsToDouble(l5));
                    arg1 = "default";
                    ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) o2).s(arg1);
                    ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) o2).t(o3);
                    ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) o2).x(o1);
                    ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) o2).w(o4);
                    ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) o2).u(o0);
                case 70:
                    return o2;
            }
        }
    }

    /** c(Lio/sentry/e;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o1 = "url";
                    o0 = ((api.java.util.Map) o0).get(o1);
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    o0 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o1 = "data";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o2 = "http.start_timestamp";
                    i0 = ((api.java.util.Map) o0).containsKey(o2);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    arg1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    o0 = "http.end_timestamp";
                    iA1 = ((api.java.util.Map) arg1).containsKey(o0);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    iA1 = 1;
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    return iA1;
            }
        }
    }

    /** d(Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter.b;
        o0 = api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter$b.a(o0);
        o1 = api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter$c.e;
        arg1 = ((api.V7.Regex$k) o0).g(arg1, o1);
        return arg1;
    }

    /** e(Lio/sentry/e;)Lio/sentry/rrweb/h; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o1 = "http.start_timestamp";
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o2 = "http.end_timestamp";
                    o1 = ((api.java.util.Map) o1).get(o2);
                    o2 = api.io.sentry.rrweb.RRWebSpanEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebSpanEvent) o2).$init();
                    o3 = ((api.io.sentry.Breadcrumb) arg1).k();
                    l3 = ((api.java.util.Date) o3).getTime();
                    ((api.io.sentry.rrweb.RRWebEvent) o2).f(l3);
                    o3 = "resource.http";
                    ((api.io.sentry.rrweb.RRWebSpanEvent) o2).s(o3);
                    o3 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o4 = "url";
                    o3 = ((api.java.util.Map) o3).get(o4);
                    o4 = "null cannot be cast to non-null type kotlin.String";
                    api.kotlin.jvm.internal.Intrinsics.d(o3, o4);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.io.sentry.rrweb.RRWebSpanEvent) o2).q(o3);
                    i3 = (o0 instanceof api.java.lang.Double ? 1 : 0);
                    o4 = "null cannot be cast to non-null type kotlin.Long";
                    l5 = 4652007308841189376L;
                    if (i3 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    l7 = Double.doubleToRawLongBits(((api.java.lang.Number) o0).doubleValue());
                case 2:
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) / Double.longBitsToDouble(l5));
                    block = 4; continue;
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o4);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                    l7 = ((api.java.lang.Long) o0).longValue();
                    l7 = Double.doubleToRawLongBits((double) l7);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.rrweb.RRWebSpanEvent) o2).u(Double.longBitsToDouble(l7));
                    i0 = (o1 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) o1).doubleValue());
                case 6:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l5));
                    block = 8; continue;
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o4);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l0 = ((api.java.lang.Long) o1).longValue();
                    l0 = Double.doubleToRawLongBits((double) l0);
                    block = 6; continue;
                case 8:
                    ((api.io.sentry.rrweb.RRWebSpanEvent) o2).r(Double.longBitsToDouble(l0));
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    arg1 = ((api.io.sentry.Breadcrumb) arg1).h();
                    o1 = "breadcrumb.data";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o3 = api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter.e;
                    i3 = ((api.java.util.HashSet) o3).contains(o4);
                    if (i3 == 0) { block = 9; continue; }
                case 11:
                    o3 = "key";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o3);
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    o5 = "content_length";
                    o6 = "body_size";
                    i7 = 0;
                    o7 = null;
                    o3 = api.V7.o.E(o4, o5, o6, i7, i8, o9);
                    o4 = ".";
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    o3 = api.V7.o.Q0(o3, o4, o6, i5, o6);
                    o3 = ((api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter) self).d(o3);
                    ((api.java.util.Map) o0).put(o3, o1);
                    block = 9; continue;
                case 12:
                    ((api.io.sentry.rrweb.RRWebSpanEvent) o2).o(o0);
                    return o2;
            }
        }
    }
}
