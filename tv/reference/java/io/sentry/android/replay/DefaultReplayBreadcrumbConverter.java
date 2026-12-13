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
import p016B6.InterfaceC0107a;
import p197V7.MatchResult2;
import p197V7.Regex4;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p197V7._Strings;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.a, reason: use source file name */
/* JADX INFO: compiled from: DefaultReplayBreadcrumbConverter.kt */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred(parameters = 0)
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0015"}, m19802d2 = {"Lio/sentry/android/replay/a;", "Lio/sentry/Y0;", "<init>", "()V", "Lio/sentry/e;", "breadcrumb", "Lio/sentry/rrweb/b;", "a", "(Lio/sentry/e;)Lio/sentry/rrweb/b;", "", "c", "(Lio/sentry/e;)Z", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "Lio/sentry/rrweb/h;", "e", "(Lio/sentry/e;)Lio/sentry/rrweb/h;", "Ljava/lang/String;", "lastConnectivityState", "b", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public class DefaultReplayBreadcrumbConverter implements ReplayBreadcrumbConverter {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final int f14926c = 8;

    /* JADX INFO: renamed from: d */
    public static final Lazy5<Regex4> f14927d = LazyJVM.m21606b(Lazy7.NONE, a.f14930e);

    /* JADX INFO: renamed from: e */
    public static final HashSet<String> f14928e;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String lastConnectivityState;

    /* JADX INFO: renamed from: io.sentry.android.replay.a$a */
    /* JADX INFO: compiled from: DefaultReplayBreadcrumbConverter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LV7/k;", "a", "()LV7/k;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Regex4> {

        /* JADX INFO: renamed from: e */
        public static final a f14930e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Regex4 invoke() {
            return new Regex4("_[a-z]");
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DefaultReplayBreadcrumbConverter.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lio/sentry/android/replay/a$b;", "", "<init>", "()V", "LV7/k;", "snakecasePattern$delegate", "Lm6/g;", "b", "()LV7/k;", "snakecasePattern", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "supportedNetworkData", "Ljava/util/HashSet;", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final Regex4 m17030b() {
            return (Regex4) DefaultReplayBreadcrumbConverter.f14927d.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.a$c */
    /* JADX INFO: compiled from: DefaultReplayBreadcrumbConverter.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LV7/i;", "it", "", "a", "(LV7/i;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class c extends Lambda implements Function1<MatchResult2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final c f14931e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(MatchResult2 it) {
            Intrinsics.m19859f(it, "it");
            String strValueOf = String.valueOf(_Strings.m6980j1(it.getValue()));
            Intrinsics.m19857d(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            Intrinsics.m19858e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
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
        f14928e = hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    @Override // io.sentry.ReplayBreadcrumbConverter
    /* JADX INFO: renamed from: a */
    public RRWebEvent mo15863a(Breadcrumb breadcrumb) {
        String strM17518j;
        SentryLevel sentryLevelM17517i;
        Object obj;
        String strM7173T0;
        Intrinsics.m19859f(breadcrumb, "breadcrumb");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (Intrinsics.m19854a(breadcrumb.m17515g(), "http")) {
            if (m17025c(breadcrumb)) {
                return m17027e(breadcrumb);
            }
            return null;
        }
        String strM17520l = breadcrumb.m17520l();
        String strM17515g = NotificationCompat.CATEGORY_NAVIGATION;
        if (Intrinsics.m19854a(strM17520l, NotificationCompat.CATEGORY_NAVIGATION) && Intrinsics.m19854a(breadcrumb.m17515g(), "app.lifecycle")) {
            strM17515g = "app." + breadcrumb.m17516h().get("state");
        } else if (Intrinsics.m19854a(breadcrumb.m17520l(), NotificationCompat.CATEGORY_NAVIGATION) && Intrinsics.m19854a(breadcrumb.m17515g(), "device.orientation")) {
            strM17515g = breadcrumb.m17515g();
            Intrinsics.m19856c(strM17515g);
            Object obj2 = breadcrumb.m17516h().get("position");
            if (!Intrinsics.m19854a(obj2, "landscape") && !Intrinsics.m19854a(obj2, "portrait")) {
                return null;
            }
            linkedHashMap.put("position", obj2);
        } else {
            if (!Intrinsics.m19854a(breadcrumb.m17520l(), NotificationCompat.CATEGORY_NAVIGATION)) {
                if (Intrinsics.m19854a(breadcrumb.m17515g(), "ui.click")) {
                    Object obj3 = breadcrumb.m17516h().get("view.id");
                    if (obj3 == null && (obj3 = breadcrumb.m17516h().get("view.tag")) == null) {
                        obj3 = breadcrumb.m17516h().get("view.class");
                    }
                    strM17518j = obj3 instanceof String ? (String) obj3 : null;
                    if (strM17518j == null) {
                        return null;
                    }
                    Map<String, Object> mapM17516h = breadcrumb.m17516h();
                    Intrinsics.m19858e(mapM17516h, "breadcrumb.data");
                    linkedHashMap.putAll(mapM17516h);
                    strM17515g = "ui.tap";
                    sentryLevelM17517i = null;
                } else if (Intrinsics.m19854a(breadcrumb.m17520l(), "system") && Intrinsics.m19854a(breadcrumb.m17515g(), "network.event")) {
                    if (!Intrinsics.m19854a(breadcrumb.m17516h().get("action"), "NETWORK_LOST")) {
                        Map<String, Object> mapM17516h2 = breadcrumb.m17516h();
                        Intrinsics.m19858e(mapM17516h2, "breadcrumb.data");
                        if (mapM17516h2.containsKey("network_type")) {
                            Object obj4 = breadcrumb.m17516h().get("network_type");
                            String str = obj4 instanceof String ? (String) obj4 : null;
                            obj = (str == null || str.length() == 0) ? "offline" : breadcrumb.m17516h().get("network_type");
                        }
                        return null;
                    }
                    linkedHashMap.put("state", obj);
                    if (Intrinsics.m19854a(this.lastConnectivityState, linkedHashMap.get("state"))) {
                        return null;
                    }
                    Object obj5 = linkedHashMap.get("state");
                    this.lastConnectivityState = obj5 instanceof String ? (String) obj5 : null;
                    strM17515g = "device.connectivity";
                } else if (Intrinsics.m19854a(breadcrumb.m17516h().get("action"), "BATTERY_CHANGED")) {
                    Map<String, Object> mapM17516h3 = breadcrumb.m17516h();
                    Intrinsics.m19858e(mapM17516h3, "breadcrumb.data");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<String, Object> entry : mapM17516h3.entrySet()) {
                        String key = entry.getKey();
                        if (Intrinsics.m19854a(key, "level") || Intrinsics.m19854a(key, "charging")) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    linkedHashMap.putAll(linkedHashMap2);
                    strM17515g = "device.battery";
                } else {
                    strM17515g = breadcrumb.m17515g();
                    strM17518j = breadcrumb.m17518j();
                    sentryLevelM17517i = breadcrumb.m17517i();
                    Map<String, Object> mapM17516h4 = breadcrumb.m17516h();
                    Intrinsics.m19858e(mapM17516h4, "breadcrumb.data");
                    linkedHashMap.putAll(mapM17516h4);
                }
                if (strM17515g == null && strM17515g.length() != 0) {
                    RRWebBreadcrumbEvent rRWebBreadcrumbEvent = new RRWebBreadcrumbEvent();
                    rRWebBreadcrumbEvent.m18216f(breadcrumb.m17519k().getTime());
                    rRWebBreadcrumbEvent.m18199r(breadcrumb.m17519k().getTime() / 1000.0d);
                    rRWebBreadcrumbEvent.m18200s("default");
                    rRWebBreadcrumbEvent.m18201t(strM17515g);
                    rRWebBreadcrumbEvent.m18205x(strM17518j);
                    rRWebBreadcrumbEvent.m18204w(sentryLevelM17517i);
                    rRWebBreadcrumbEvent.m18202u(linkedHashMap);
                    return rRWebBreadcrumbEvent;
                }
            }
            if (Intrinsics.m19854a(breadcrumb.m17516h().get("state"), "resumed")) {
                Object obj6 = breadcrumb.m17516h().get("screen");
                String str2 = obj6 instanceof String ? (String) obj6 : null;
                if (str2 != null) {
                    strM7173T0 = Strings2.m7173T0(str2, CoreConstants.DOT, null, 2, null);
                } else {
                    strM7173T0 = null;
                }
            } else {
                Map<String, Object> mapM17516h5 = breadcrumb.m17516h();
                Intrinsics.m19858e(mapM17516h5, "breadcrumb.data");
                if (mapM17516h5.containsKey("to")) {
                    Object obj7 = breadcrumb.m17516h().get("to");
                    if (obj7 instanceof String) {
                        strM7173T0 = (String) obj7;
                    } else {
                        strM7173T0 = null;
                    }
                } else {
                    strM7173T0 = null;
                }
            }
            if (strM7173T0 == null) {
                return null;
            }
            linkedHashMap.put("to", strM7173T0);
        }
        strM17518j = null;
        sentryLevelM17517i = null;
        return strM17515g == null ? null : null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m17025c(Breadcrumb breadcrumb) {
        Object obj = breadcrumb.m17516h().get("url");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null && str.length() != 0) {
            Map<String, Object> data = breadcrumb.m17516h();
            Intrinsics.m19858e(data, "data");
            if (data.containsKey("http.start_timestamp")) {
                Map<String, Object> data2 = breadcrumb.m17516h();
                Intrinsics.m19858e(data2, "data");
                if (data2.containsKey("http.end_timestamp")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final String m17026d(String str) {
        return INSTANCE.m17030b().m7023g(str, c.f14931e);
    }

    /* JADX INFO: renamed from: e */
    public final RRWebSpanEvent m17027e(Breadcrumb breadcrumb) {
        double dLongValue;
        double dLongValue2;
        Object obj = breadcrumb.m17516h().get("http.start_timestamp");
        Object obj2 = breadcrumb.m17516h().get("http.end_timestamp");
        RRWebSpanEvent rRWebSpanEvent = new RRWebSpanEvent();
        rRWebSpanEvent.m18216f(breadcrumb.m17519k().getTime());
        rRWebSpanEvent.m18284s("resource.http");
        Object obj3 = breadcrumb.m17516h().get("url");
        Intrinsics.m19857d(obj3, "null cannot be cast to non-null type kotlin.String");
        rRWebSpanEvent.m18282q((String) obj3);
        if (obj instanceof Double) {
            dLongValue = ((Number) obj).doubleValue();
        } else {
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlin.Long");
            dLongValue = ((Long) obj).longValue();
        }
        rRWebSpanEvent.m18286u(dLongValue / 1000.0d);
        if (obj2 instanceof Double) {
            dLongValue2 = ((Number) obj2).doubleValue();
        } else {
            Intrinsics.m19857d(obj2, "null cannot be cast to non-null type kotlin.Long");
            dLongValue2 = ((Long) obj2).longValue();
        }
        rRWebSpanEvent.m18283r(dLongValue2 / 1000.0d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> mapM17516h = breadcrumb.m17516h();
        Intrinsics.m19858e(mapM17516h, "breadcrumb.data");
        for (Map.Entry<String, Object> entry : mapM17516h.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (f14928e.contains(key)) {
                Intrinsics.m19858e(key, "key");
                linkedHashMap.put(m17026d(Strings2.m7167Q0(StringsJVM.m7128E(key, "content_length", "body_size", false, 4, null), ".", null, 2, null)), value);
            }
        }
        rRWebSpanEvent.m18280o(linkedHashMap);
        return rRWebSpanEvent;
    }
}
