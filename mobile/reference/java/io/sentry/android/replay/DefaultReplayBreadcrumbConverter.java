package io.sentry.android.replay;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.sentry.Breadcrumb;
import io.sentry.ReplayBreadcrumbConverter;
import io.sentry.SentryLevel;
import io.sentry.rrweb.RRWebBreadcrumbEvent;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebSpanEvent;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p139N8.MatchResult2;
import p139N8.Regex4;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p139N8._Strings;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.a, reason: use source file name */
/* JADX INFO: compiled from: DefaultReplayBreadcrumbConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0015"}, m34209d2 = {"Lio/sentry/android/replay/a;", "Lio/sentry/Y0;", "<init>", "()V", "Lio/sentry/e;", "breadcrumb", "Lio/sentry/rrweb/b;", "a", "(Lio/sentry/e;)Lio/sentry/rrweb/b;", "", "c", "(Lio/sentry/e;)Z", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "Lio/sentry/rrweb/h;", "e", "(Lio/sentry/e;)Lio/sentry/rrweb/h;", "Ljava/lang/String;", "lastConnectivityState", "b", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public class DefaultReplayBreadcrumbConverter implements ReplayBreadcrumbConverter {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final int f34778c = 8;

    /* JADX INFO: renamed from: d */
    public static final Lazy5<Regex4> f34779d = LazyJVM.m27661a(Lazy7.NONE, a.f34782e);

    /* JADX INFO: renamed from: e */
    public static final HashSet<String> f34780e;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String lastConnectivityState;

    /* JADX INFO: renamed from: io.sentry.android.replay.a$a */
    /* JADX INFO: compiled from: DefaultReplayBreadcrumbConverter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN8/k;", "a", "()LN8/k;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Regex4> {

        /* JADX INFO: renamed from: e */
        public static final a f34782e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Regex4 invoke() {
            return new Regex4("_[a-z]");
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DefaultReplayBreadcrumbConverter.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lio/sentry/android/replay/a$b;", "", "<init>", "()V", "LN8/k;", "snakecasePattern$delegate", "Le7/g;", "b", "()LN8/k;", "snakecasePattern", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "supportedNetworkData", "Ljava/util/HashSet;", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final Regex4 m31209b() {
            return (Regex4) DefaultReplayBreadcrumbConverter.f34779d.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.a$c */
    /* JADX INFO: compiled from: DefaultReplayBreadcrumbConverter.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LN8/i;", "it", "", "a", "(LN8/i;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class c extends Lambda implements Function1<MatchResult2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final c f34783e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(MatchResult2 it) {
            Intrinsics3.m34267g(it, "it");
            String strValueOf = String.valueOf(_Strings.m8828k1(it.getValue()));
            Intrinsics3.m34265e(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return upperCase;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("status_code");
        hashSet.add("method");
        hashSet.add("response_content_length");
        hashSet.add("request_content_length");
        hashSet.add("http.response_content_length");
        hashSet.add("http.request_content_length");
        f34780e = hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    @Override // io.sentry.ReplayBreadcrumbConverter
    /* JADX INFO: renamed from: a */
    public RRWebEvent mo30043a(Breadcrumb breadcrumb) {
        String strM31698j;
        SentryLevel sentryLevelM31697i;
        Object obj;
        String strM9027T0;
        Intrinsics3.m34267g(breadcrumb, "breadcrumb");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (Intrinsics3.m34262b(breadcrumb.m31695g(), "http")) {
            if (m31204c(breadcrumb)) {
                return m31206e(breadcrumb);
            }
            return null;
        }
        String strM31700l = breadcrumb.m31700l();
        String strM31695g = NotificationCompat.CATEGORY_NAVIGATION;
        if (Intrinsics3.m34262b(strM31700l, NotificationCompat.CATEGORY_NAVIGATION) && Intrinsics3.m34262b(breadcrumb.m31695g(), "app.lifecycle")) {
            strM31695g = "app." + breadcrumb.m31696h().get("state");
        } else if (Intrinsics3.m34262b(breadcrumb.m31700l(), NotificationCompat.CATEGORY_NAVIGATION) && Intrinsics3.m34262b(breadcrumb.m31695g(), "device.orientation")) {
            strM31695g = breadcrumb.m31695g();
            Intrinsics3.m34264d(strM31695g);
            Object obj2 = breadcrumb.m31696h().get("position");
            if (!Intrinsics3.m34262b(obj2, "landscape") && !Intrinsics3.m34262b(obj2, "portrait")) {
                return null;
            }
            linkedHashMap.put("position", obj2);
        } else {
            if (!Intrinsics3.m34262b(breadcrumb.m31700l(), NotificationCompat.CATEGORY_NAVIGATION)) {
                if (Intrinsics3.m34262b(breadcrumb.m31695g(), "ui.click")) {
                    Object obj3 = breadcrumb.m31696h().get("view.id");
                    if (obj3 == null && (obj3 = breadcrumb.m31696h().get("view.tag")) == null) {
                        obj3 = breadcrumb.m31696h().get("view.class");
                    }
                    strM31698j = obj3 instanceof String ? (String) obj3 : null;
                    if (strM31698j == null) {
                        return null;
                    }
                    Map<String, Object> mapM31696h = breadcrumb.m31696h();
                    Intrinsics3.m34266f(mapM31696h, "breadcrumb.data");
                    linkedHashMap.putAll(mapM31696h);
                    strM31695g = "ui.tap";
                    sentryLevelM31697i = null;
                } else if (Intrinsics3.m34262b(breadcrumb.m31700l(), "system") && Intrinsics3.m34262b(breadcrumb.m31695g(), "network.event")) {
                    if (!Intrinsics3.m34262b(breadcrumb.m31696h().get("action"), "NETWORK_LOST")) {
                        Map<String, Object> mapM31696h2 = breadcrumb.m31696h();
                        Intrinsics3.m34266f(mapM31696h2, "breadcrumb.data");
                        if (mapM31696h2.containsKey("network_type")) {
                            Object obj4 = breadcrumb.m31696h().get("network_type");
                            String str = obj4 instanceof String ? (String) obj4 : null;
                            obj = (str == null || str.length() == 0) ? "offline" : breadcrumb.m31696h().get("network_type");
                        }
                        return null;
                    }
                    linkedHashMap.put("state", obj);
                    if (Intrinsics3.m34262b(this.lastConnectivityState, linkedHashMap.get("state"))) {
                        return null;
                    }
                    Object obj5 = linkedHashMap.get("state");
                    this.lastConnectivityState = obj5 instanceof String ? (String) obj5 : null;
                    strM31695g = "device.connectivity";
                } else if (Intrinsics3.m34262b(breadcrumb.m31696h().get("action"), "BATTERY_CHANGED")) {
                    Map<String, Object> mapM31696h3 = breadcrumb.m31696h();
                    Intrinsics3.m34266f(mapM31696h3, "breadcrumb.data");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<String, Object> entry : mapM31696h3.entrySet()) {
                        String key = entry.getKey();
                        if (Intrinsics3.m34262b(key, "level") || Intrinsics3.m34262b(key, "charging")) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    linkedHashMap.putAll(linkedHashMap2);
                    strM31695g = "device.battery";
                } else {
                    strM31695g = breadcrumb.m31695g();
                    strM31698j = breadcrumb.m31698j();
                    sentryLevelM31697i = breadcrumb.m31697i();
                    Map<String, Object> mapM31696h4 = breadcrumb.m31696h();
                    Intrinsics3.m34266f(mapM31696h4, "breadcrumb.data");
                    linkedHashMap.putAll(mapM31696h4);
                }
                if (strM31695g == null && strM31695g.length() != 0) {
                    RRWebBreadcrumbEvent rRWebBreadcrumbEvent = new RRWebBreadcrumbEvent();
                    rRWebBreadcrumbEvent.m32396f(breadcrumb.m31699k().getTime());
                    rRWebBreadcrumbEvent.m32379r(breadcrumb.m31699k().getTime() / 1000.0d);
                    rRWebBreadcrumbEvent.m32380s("default");
                    rRWebBreadcrumbEvent.m32381t(strM31695g);
                    rRWebBreadcrumbEvent.m32385x(strM31698j);
                    rRWebBreadcrumbEvent.m32384w(sentryLevelM31697i);
                    rRWebBreadcrumbEvent.m32382u(linkedHashMap);
                    return rRWebBreadcrumbEvent;
                }
            }
            if (Intrinsics3.m34262b(breadcrumb.m31696h().get("state"), "resumed")) {
                Object obj6 = breadcrumb.m31696h().get("screen");
                String str2 = obj6 instanceof String ? (String) obj6 : null;
                if (str2 != null) {
                    strM9027T0 = Strings2.m9027T0(str2, CoreConstants.DOT, null, 2, null);
                } else {
                    strM9027T0 = null;
                }
            } else {
                Map<String, Object> mapM31696h5 = breadcrumb.m31696h();
                Intrinsics3.m34266f(mapM31696h5, "breadcrumb.data");
                if (mapM31696h5.containsKey("to")) {
                    Object obj7 = breadcrumb.m31696h().get("to");
                    if (obj7 instanceof String) {
                        strM9027T0 = (String) obj7;
                    } else {
                        strM9027T0 = null;
                    }
                } else {
                    strM9027T0 = null;
                }
            }
            if (strM9027T0 == null) {
                return null;
            }
            linkedHashMap.put("to", strM9027T0);
        }
        strM31698j = null;
        sentryLevelM31697i = null;
        return strM31695g == null ? null : null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m31204c(Breadcrumb breadcrumb) {
        Object obj = breadcrumb.m31696h().get("url");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null && str.length() != 0) {
            Map<String, Object> data = breadcrumb.m31696h();
            Intrinsics3.m34266f(data, "data");
            if (data.containsKey("http.start_timestamp")) {
                Map<String, Object> data2 = breadcrumb.m31696h();
                Intrinsics3.m34266f(data2, "data");
                if (data2.containsKey("http.end_timestamp")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final String m31205d(String str) {
        return INSTANCE.m31209b().m8873g(str, c.f34783e);
    }

    /* JADX INFO: renamed from: e */
    public final RRWebSpanEvent m31206e(Breadcrumb breadcrumb) {
        double dLongValue;
        double dLongValue2;
        Object obj = breadcrumb.m31696h().get("http.start_timestamp");
        Object obj2 = breadcrumb.m31696h().get("http.end_timestamp");
        RRWebSpanEvent rRWebSpanEvent = new RRWebSpanEvent();
        rRWebSpanEvent.m32396f(breadcrumb.m31699k().getTime());
        rRWebSpanEvent.m32464s("resource.http");
        Object obj3 = breadcrumb.m31696h().get("url");
        Intrinsics3.m34265e(obj3, "null cannot be cast to non-null type kotlin.String");
        rRWebSpanEvent.m32462q((String) obj3);
        if (obj instanceof Double) {
            dLongValue = ((Number) obj).doubleValue();
        } else {
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlin.Long");
            dLongValue = ((Long) obj).longValue();
        }
        rRWebSpanEvent.m32466u(dLongValue / 1000.0d);
        if (obj2 instanceof Double) {
            dLongValue2 = ((Number) obj2).doubleValue();
        } else {
            Intrinsics3.m34265e(obj2, "null cannot be cast to non-null type kotlin.Long");
            dLongValue2 = ((Long) obj2).longValue();
        }
        rRWebSpanEvent.m32463r(dLongValue2 / 1000.0d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> mapM31696h = breadcrumb.m31696h();
        Intrinsics3.m34266f(mapM31696h, "breadcrumb.data");
        for (Map.Entry<String, Object> entry : mapM31696h.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (f34780e.contains(key)) {
                Intrinsics3.m34266f(key, "key");
                linkedHashMap.put(m31205d(Strings2.m9021Q0(StringsJVM.m8982E(key, "content_length", "body_size", false, 4, null), ".", null, 2, null)), value);
            }
        }
        rRWebSpanEvent.m32460o(linkedHashMap);
        return rRWebSpanEvent;
    }
}
