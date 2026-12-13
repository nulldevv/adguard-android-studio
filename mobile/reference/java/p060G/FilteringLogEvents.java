package p060G;

import androidx.core.app.FrameMetricsAggregator;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.pattern.parser.Parser;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.AppliedStealthmodeOptions;
import com.adguard.corelibs.proxy.CookieModifiedEvent;
import com.adguard.corelibs.proxy.ModifiedContentReason;
import com.adguard.corelibs.proxy.ModifiedMetaReason;
import com.adguard.corelibs.proxy.RequestBlockedReason;
import com.adguard.corelibs.proxy.RequestFailedReason;
import com.adguard.corelibs.proxy.RequestProcessedEvent;
import com.adguard.corelibs.proxy.RequestStatus;
import com.adguard.dnslibs.proxy.DnsBlockingReason;
import com.adguard.filter.NativeFilterRule;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p070H.AbstractC0712w;
import p139N8.StringNumberConversions;
import p139N8.StringsJVM;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p308d3.ResourceType;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Maps2;
import p334f7._Arrays;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: G.h, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogEvents.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \t2\u00020\u0001:\u0013\n\u000b\f\r\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\t\u001c\u001d\u001e\u001f !\"#$¨\u0006%"}, m34209d2 = {"LG/h;", "LX3/b;", "<init>", "()V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "LG/h$c;", "LG/h$d;", "LG/h$f;", "LG/h$h;", "LG/h$k;", "LG/h$n;", "LG/h$o;", "LG/h$r;", "LG/h$s;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class FilteringLogEvents implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: G.h$A */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements Function1<SerializedJsonView, Unit> {
        public A() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3349a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e("packageName", ((BlockedByFirewallRequest) FilteringLogEvents.this).getPackageName());
            FilteringLogEvents.INSTANCE.m3428H(view, "destinationAddress", ((BlockedByFirewallRequest) FilteringLogEvents.this).getDestinationAddress());
            String domain = ((BlockedByFirewallRequest) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo13997e("domain", domain);
            }
            view.mo13998f("creationTime", Long.valueOf(((BlockedByFirewallRequest) FilteringLogEvents.this).getCreationTime()));
            view.mo13998f("elapsedTime", Long.valueOf(((BlockedByFirewallRequest) FilteringLogEvents.this).getElapsedTime()));
            String requestUrl = ((BlockedByFirewallRequest) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo13997e("requestUrl", requestUrl);
            }
            AbstractC0712w firewallBlockingStrategy = ((BlockedByFirewallRequest) FilteringLogEvents.this).getFirewallBlockingStrategy();
            if (firewallBlockingStrategy != null) {
                view.mo13995c("firewallBlockingStrategy", firewallBlockingStrategy);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3349a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$B */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: G.h$B$a */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "E", "Lc4/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/Enum;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, RequestBlockedReason, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f2175e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3351a(SerializedJsonView arrayView, RequestBlockedReason requestBlockedReason) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                arrayView.mo13999g(requestBlockedReason.name());
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, RequestBlockedReason requestBlockedReason) {
                m3351a(serializedJsonView, requestBlockedReason);
                return Unit.f31232a;
            }
        }

        public B() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3350a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e("packageName", ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getPackageName());
            Companion companion = FilteringLogEvents.INSTANCE;
            companion.m3428H(view, "destinationAddress", ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getDestinationAddress());
            String domain = ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo13997e("domain", domain);
            }
            String requestUrl = ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo13997e("requestUrl", requestUrl);
            }
            view.mo13998f("creationTime", Long.valueOf(((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getCreationTime()));
            view.mo13998f("elapsedTime", Long.valueOf(((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getElapsedTime()));
            companion.m3426F(view, "appliedRule", ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getAppliedRule());
            EnumSet<RequestBlockedReason> enumSetM3380g = ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).m3380g();
            if (enumSetM3380g == null) {
                return;
            }
            view.mo14000h("requestBlockedReason", _Collections.m28194Z0(enumSetM3380g), a.f2175e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3350a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$C */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C extends Lambda implements Function1<SerializedJsonView, Unit> {
        public C() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3352a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e("packageName", ((BlockedGQuicRequest) FilteringLogEvents.this).getPackageName());
            FilteringLogEvents.INSTANCE.m3428H(view, "destinationAddress", ((BlockedGQuicRequest) FilteringLogEvents.this).getDestinationAddress());
            String domain = ((BlockedGQuicRequest) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo13997e("domain", domain);
            }
            String requestUrl = ((BlockedGQuicRequest) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo13997e("requestUrl", requestUrl);
            }
            view.mo13998f("creationTime", Long.valueOf(((BlockedGQuicRequest) FilteringLogEvents.this).getCreationTime()));
            view.mo13998f("elapsedTime", Long.valueOf(((BlockedGQuicRequest) FilteringLogEvents.this).getElapsedTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3352a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$D */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D extends Lambda implements Function1<SerializedJsonView, Unit> {
        public D() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3353a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e("packageName", ((BypassedRequest) FilteringLogEvents.this).getPackageName());
            view.mo13998f("creationTime", Long.valueOf(((BypassedRequest) FilteringLogEvents.this).getCreationTime()));
            view.mo13998f("elapsedTime", Long.valueOf(((BypassedRequest) FilteringLogEvents.this).getElapsedTime()));
            FilteringLogEvents.INSTANCE.m3428H(view, "destinationAddress", ((BypassedRequest) FilteringLogEvents.this).getDestinationAddress());
            String domain = ((BypassedRequest) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo13997e("domain", domain);
            }
            String requestUrl = ((BypassedRequest) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo13997e("requestUrl", requestUrl);
            }
            view.mo13998f("sent", Long.valueOf(((BypassedRequest) FilteringLogEvents.this).getSent()));
            view.mo13998f("received", Long.valueOf(((BypassedRequest) FilteringLogEvents.this).getReceived()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3353a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$E */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E extends Lambda implements Function1<SerializedJsonView, Unit> {
        public E() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3354a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e("packageName", ((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getPackageName());
            Companion companion = FilteringLogEvents.INSTANCE;
            companion.m3428H(view, "destinationAddress", ((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getDestinationAddress());
            String domain = ((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo13997e("domain", domain);
            }
            String requestUrl = ((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo13997e("requestUrl", requestUrl);
            }
            view.mo13998f("creationTime", Long.valueOf(((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getCreationTime()));
            view.mo13998f("elapsedTime", Long.valueOf(((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getElapsedTime()));
            companion.m3426F(view, "appliedRule", ((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getAppliedRule());
            view.mo13998f("sent", Long.valueOf(((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getSent()));
            view.mo13998f("received", Long.valueOf(((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getReceived()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3354a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$F */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class F extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: G.h$F$a */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "E", "Lc4/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/Enum;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, RequestBlockedReason, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f2180e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3356a(SerializedJsonView arrayView, RequestBlockedReason requestBlockedReason) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                arrayView.mo13999g(requestBlockedReason.name());
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, RequestBlockedReason requestBlockedReason) {
                m3356a(serializedJsonView, requestBlockedReason);
                return Unit.f31232a;
            }
        }

        public F() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3355a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            FilteringLogEvents.INSTANCE.m3430J(view, ((BlockedProxyRequest) FilteringLogEvents.this).getRequest());
            EnumSet<RequestBlockedReason> enumSetM3393h = ((BlockedProxyRequest) FilteringLogEvents.this).m3393h();
            if (enumSetM3393h != null) {
                view.mo14000h("requestBlockedReason", _Collections.m28194Z0(enumSetM3393h), a.f2180e);
            }
            view.mo14007o("requestBlockedByBrowsingSecurityModule", Boolean.valueOf(((BlockedProxyRequest) FilteringLogEvents.this).getBlockedByBrowsingSecurity()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3355a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$G */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G extends Lambda implements Function1<SerializedJsonView, Unit> {
        public G() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3357a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            FilteringLogEvents.INSTANCE.m3430J(view, ((AllowedProxyRequest) FilteringLogEvents.this).getRequest());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3357a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$H */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class H extends Lambda implements Function1<SerializedJsonView, Unit> {
        public H() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3358a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            FilteringLogEvents.INSTANCE.m3430J(view, ((MetaModifiedProxyRequest) FilteringLogEvents.this).getRequest());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3358a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$I */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class I extends Lambda implements Function1<SerializedJsonView, Unit> {
        public I() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3359a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            FilteringLogEvents.INSTANCE.m3430J(view, ((ContentModifiedProxyRequest) FilteringLogEvents.this).getRequest());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3359a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$a, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R.\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m34209d2 = {"LG/h$a;", "LG/h$k;", "LG/a;", "request", "", "", "", "", "rules", "<init>", "(LG/a;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LG/a;", "b", "()LG/a;", "j", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "Lcom/adguard/corelibs/proxy/RequestStatus;", "a", "()Lcom/adguard/corelibs/proxy/RequestStatus;", "coreStatus", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AllowedDnsRequest extends k {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final DnsRequestInfo request;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final Map<Integer, List<String>> rules;

        /* JADX WARN: Multi-variable type inference failed */
        public AllowedDnsRequest() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @Override // p060G.FilteringLogEvents.k
        /* JADX INFO: renamed from: a */
        public RequestStatus mo3360a() {
            return RequestStatus.ALLOWED;
        }

        @Override // p060G.FilteringLogEvents.k
        /* JADX INFO: renamed from: b, reason: from getter */
        public DnsRequestInfo getRequest() {
            return this.request;
        }

        @Override // p060G.FilteringLogEvents.k
        /* JADX INFO: renamed from: c */
        public Map<Integer, List<String>> mo3362c() {
            return this.rules;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AllowedDnsRequest)) {
                return false;
            }
            AllowedDnsRequest allowedDnsRequest = (AllowedDnsRequest) other;
            return Intrinsics3.m34262b(this.request, allowedDnsRequest.request) && Intrinsics3.m34262b(this.rules, allowedDnsRequest.rules);
        }

        public int hashCode() {
            int iHashCode = this.request.hashCode() * 31;
            Map<Integer, List<String>> map = this.rules;
            return iHashCode + (map == null ? 0 : map.hashCode());
        }

        public String toString() {
            return "AllowedDnsRequest(request=" + this.request + ", rules=" + this.rules + ")";
        }

        public /* synthetic */ AllowedDnsRequest(DnsRequestInfo dnsRequestInfo, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new DnsRequestInfo(null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 2047, null) : dnsRequestInfo, (i10 & 2) != 0 ? null : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AllowedDnsRequest(DnsRequestInfo request, Map<Integer, ? extends List<String>> map) {
            super(null);
            Intrinsics3.m34267g(request, "request");
            this.request = request;
            this.rules = map;
        }
    }

    /* JADX INFO: renamed from: G.h$b, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LG/h$b;", "LG/h$o;", "LG/p;", "request", "<init>", "(LG/p;)V", "c", "(LG/p;)LG/h$o;", DateTokenConverter.CONVERTER_KEY, "(LG/p;)LG/h$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LG/p;", "b", "()LG/p;", "Lcom/adguard/corelibs/proxy/RequestStatus;", "a", "()Lcom/adguard/corelibs/proxy/RequestStatus;", "coreStatus", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AllowedProxyRequest extends o {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX WARN: Multi-variable type inference failed */
        public AllowedProxyRequest() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: a */
        public RequestStatus mo3363a() {
            return RequestStatus.ALLOWED;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: b, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: c */
        public o mo3365c(ProxyRequestInfo request) {
            Intrinsics3.m34267g(request, "request");
            return m3366d(request);
        }

        /* JADX INFO: renamed from: d */
        public final AllowedProxyRequest m3366d(ProxyRequestInfo request) {
            Intrinsics3.m34267g(request, "request");
            return new AllowedProxyRequest(request);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AllowedProxyRequest) && Intrinsics3.m34262b(this.request, ((AllowedProxyRequest) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "AllowedProxyRequest(request=" + this.request + ")";
        }

        public /* synthetic */ AllowedProxyRequest(ProxyRequestInfo proxyRequestInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            ProxyRequestInfo proxyRequestInfo2;
            if ((i10 & 1) != 0) {
                proxyRequestInfo2 = new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null);
            } else {
                proxyRequestInfo2 = proxyRequestInfo;
            }
            this(proxyRequestInfo2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AllowedProxyRequest(ProxyRequestInfo request) {
            super(null);
            Intrinsics3.m34267g(request, "request");
            this.request = request;
        }
    }

    /* JADX INFO: renamed from: G.h$c, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, m34209d2 = {"LG/h$c;", "LG/h;", "", "packageName", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "requestUrl", "", "creationTime", "elapsedTime", "LH/w;", "firewallBlockingStrategy", "<init>", "(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLH/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "f", "j", "Ljava/net/InetSocketAddress;", "b", "()Ljava/net/InetSocketAddress;", "k", "c", "l", "g", "m", "J", "a", "()J", "n", DateTokenConverter.CONVERTER_KEY, "o", "LH/w;", "e", "()LH/w;", "setFirewallBlockingStrategy", "(LH/w;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BlockedByFirewallRequest extends FilteringLogEvents {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final InetSocketAddress destinationAddress;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final String domain;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final String requestUrl;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final long creationTime;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final long elapsedTime;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public AbstractC0712w firewallBlockingStrategy;

        public BlockedByFirewallRequest() {
            this(null, null, null, null, 0L, 0L, null, 127, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final InetSocketAddress getDestinationAddress() {
            return this.destinationAddress;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getElapsedTime() {
            return this.elapsedTime;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final AbstractC0712w getFirewallBlockingStrategy() {
            return this.firewallBlockingStrategy;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockedByFirewallRequest)) {
                return false;
            }
            BlockedByFirewallRequest blockedByFirewallRequest = (BlockedByFirewallRequest) other;
            return Intrinsics3.m34262b(this.packageName, blockedByFirewallRequest.packageName) && Intrinsics3.m34262b(this.destinationAddress, blockedByFirewallRequest.destinationAddress) && Intrinsics3.m34262b(this.domain, blockedByFirewallRequest.domain) && Intrinsics3.m34262b(this.requestUrl, blockedByFirewallRequest.requestUrl) && this.creationTime == blockedByFirewallRequest.creationTime && this.elapsedTime == blockedByFirewallRequest.elapsedTime && Intrinsics3.m34262b(this.firewallBlockingStrategy, blockedByFirewallRequest.firewallBlockingStrategy);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getRequestUrl() {
            return this.requestUrl;
        }

        public int hashCode() {
            int iHashCode = this.packageName.hashCode() * 31;
            InetSocketAddress inetSocketAddress = this.destinationAddress;
            int iHashCode2 = (iHashCode + (inetSocketAddress == null ? 0 : inetSocketAddress.hashCode())) * 31;
            String str = this.domain;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.requestUrl;
            int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.creationTime)) * 31) + Long.hashCode(this.elapsedTime)) * 31;
            AbstractC0712w abstractC0712w = this.firewallBlockingStrategy;
            return iHashCode4 + (abstractC0712w != null ? abstractC0712w.hashCode() : 0);
        }

        public String toString() {
            return "BlockedByFirewallRequest(packageName=" + this.packageName + ", destinationAddress=" + this.destinationAddress + ", domain=" + this.domain + ", requestUrl=" + this.requestUrl + ", creationTime=" + this.creationTime + ", elapsedTime=" + this.elapsedTime + ", firewallBlockingStrategy=" + this.firewallBlockingStrategy + ")";
        }

        public /* synthetic */ BlockedByFirewallRequest(String str, InetSocketAddress inetSocketAddress, String str2, String str3, long j10, long j11, AbstractC0712w abstractC0712w, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : inetSocketAddress, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? 0L : j10, (i10 & 32) == 0 ? j11 : 0L, (i10 & 64) == 0 ? abstractC0712w : null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlockedByFirewallRequest(String packageName, InetSocketAddress inetSocketAddress, String str, String str2, long j10, long j11, AbstractC0712w abstractC0712w) {
            super(null);
            Intrinsics3.m34267g(packageName, "packageName");
            this.packageName = packageName;
            this.destinationAddress = inetSocketAddress;
            this.domain = str;
            this.requestUrl = str2;
            this.creationTime = j10;
            this.elapsedTime = j11;
            this.firewallBlockingStrategy = abstractC0712w;
        }
    }

    /* JADX INFO: renamed from: G.h$d, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00065"}, m34209d2 = {"LG/h$d;", "LG/h;", "", "packageName", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "requestUrl", "", "creationTime", "elapsedTime", "Lcom/adguard/filter/NativeFilterRule;", "appliedRule", "Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/RequestBlockedReason;", "requestBlockedReason", "<init>", "(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLcom/adguard/filter/NativeFilterRule;Ljava/util/EnumSet;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "f", "j", "Ljava/net/InetSocketAddress;", "c", "()Ljava/net/InetSocketAddress;", "k", DateTokenConverter.CONVERTER_KEY, "l", "h", "m", "J", "b", "()J", "n", "e", "o", "Lcom/adguard/filter/NativeFilterRule;", "a", "()Lcom/adguard/filter/NativeFilterRule;", "p", "Ljava/util/EnumSet;", "g", "()Ljava/util/EnumSet;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BlockedByNetworkRuleRequest extends FilteringLogEvents {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final InetSocketAddress destinationAddress;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final String domain;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final String requestUrl;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final long creationTime;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final long elapsedTime;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final NativeFilterRule appliedRule;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final EnumSet<RequestBlockedReason> requestBlockedReason;

        public BlockedByNetworkRuleRequest() {
            this(null, null, null, null, 0L, 0L, null, null, 255, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final NativeFilterRule getAppliedRule() {
            return this.appliedRule;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final InetSocketAddress getDestinationAddress() {
            return this.destinationAddress;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getElapsedTime() {
            return this.elapsedTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockedByNetworkRuleRequest)) {
                return false;
            }
            BlockedByNetworkRuleRequest blockedByNetworkRuleRequest = (BlockedByNetworkRuleRequest) other;
            return Intrinsics3.m34262b(this.packageName, blockedByNetworkRuleRequest.packageName) && Intrinsics3.m34262b(this.destinationAddress, blockedByNetworkRuleRequest.destinationAddress) && Intrinsics3.m34262b(this.domain, blockedByNetworkRuleRequest.domain) && Intrinsics3.m34262b(this.requestUrl, blockedByNetworkRuleRequest.requestUrl) && this.creationTime == blockedByNetworkRuleRequest.creationTime && this.elapsedTime == blockedByNetworkRuleRequest.elapsedTime && Intrinsics3.m34262b(this.appliedRule, blockedByNetworkRuleRequest.appliedRule) && Intrinsics3.m34262b(this.requestBlockedReason, blockedByNetworkRuleRequest.requestBlockedReason);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: g */
        public final EnumSet<RequestBlockedReason> m3380g() {
            return this.requestBlockedReason;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getRequestUrl() {
            return this.requestUrl;
        }

        public int hashCode() {
            int iHashCode = this.packageName.hashCode() * 31;
            InetSocketAddress inetSocketAddress = this.destinationAddress;
            int iHashCode2 = (iHashCode + (inetSocketAddress == null ? 0 : inetSocketAddress.hashCode())) * 31;
            String str = this.domain;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.requestUrl;
            int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.creationTime)) * 31) + Long.hashCode(this.elapsedTime)) * 31;
            NativeFilterRule nativeFilterRule = this.appliedRule;
            int iHashCode5 = (iHashCode4 + (nativeFilterRule == null ? 0 : nativeFilterRule.hashCode())) * 31;
            EnumSet<RequestBlockedReason> enumSet = this.requestBlockedReason;
            return iHashCode5 + (enumSet != null ? enumSet.hashCode() : 0);
        }

        public String toString() {
            return "BlockedByNetworkRuleRequest(packageName=" + this.packageName + ", destinationAddress=" + this.destinationAddress + ", domain=" + this.domain + ", requestUrl=" + this.requestUrl + ", creationTime=" + this.creationTime + ", elapsedTime=" + this.elapsedTime + ", appliedRule=" + this.appliedRule + ", requestBlockedReason=" + this.requestBlockedReason + ")";
        }

        public /* synthetic */ BlockedByNetworkRuleRequest(String str, InetSocketAddress inetSocketAddress, String str2, String str3, long j10, long j11, NativeFilterRule nativeFilterRule, EnumSet enumSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : inetSocketAddress, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? 0L : j10, (i10 & 32) == 0 ? j11 : 0L, (i10 & 64) != 0 ? null : nativeFilterRule, (i10 & 128) == 0 ? enumSet : null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlockedByNetworkRuleRequest(String packageName, InetSocketAddress inetSocketAddress, String str, String str2, long j10, long j11, NativeFilterRule nativeFilterRule, EnumSet<RequestBlockedReason> enumSet) {
            super(null);
            Intrinsics3.m34267g(packageName, "packageName");
            this.packageName = packageName;
            this.destinationAddress = inetSocketAddress;
            this.domain = str;
            this.requestUrl = str2;
            this.creationTime = j10;
            this.elapsedTime = j11;
            this.appliedRule = nativeFilterRule;
            this.requestBlockedReason = enumSet;
        }
    }

    /* JADX INFO: renamed from: G.h$e, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R.\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, m34209d2 = {"LG/h$e;", "LG/h$k;", "LG/a;", "request", "", "", "", "", "rules", "Lcom/adguard/dnslibs/proxy/DnsBlockingReason;", "blockingReason", "<init>", "(LG/a;Ljava/util/Map;Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LG/a;", "b", "()LG/a;", "j", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "k", "Lcom/adguard/dnslibs/proxy/DnsBlockingReason;", DateTokenConverter.CONVERTER_KEY, "()Lcom/adguard/dnslibs/proxy/DnsBlockingReason;", "Lcom/adguard/corelibs/proxy/RequestStatus;", "a", "()Lcom/adguard/corelibs/proxy/RequestStatus;", "coreStatus", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BlockedDnsRequest extends k {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final DnsRequestInfo request;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final Map<Integer, List<String>> rules;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final DnsBlockingReason blockingReason;

        public BlockedDnsRequest() {
            this(null, null, null, 7, null);
        }

        @Override // p060G.FilteringLogEvents.k
        /* JADX INFO: renamed from: a */
        public RequestStatus mo3360a() {
            return RequestStatus.BLOCKED;
        }

        @Override // p060G.FilteringLogEvents.k
        /* JADX INFO: renamed from: b, reason: from getter */
        public DnsRequestInfo getRequest() {
            return this.request;
        }

        @Override // p060G.FilteringLogEvents.k
        /* JADX INFO: renamed from: c */
        public Map<Integer, List<String>> mo3362c() {
            return this.rules;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final DnsBlockingReason getBlockingReason() {
            return this.blockingReason;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockedDnsRequest)) {
                return false;
            }
            BlockedDnsRequest blockedDnsRequest = (BlockedDnsRequest) other;
            return Intrinsics3.m34262b(this.request, blockedDnsRequest.request) && Intrinsics3.m34262b(this.rules, blockedDnsRequest.rules) && this.blockingReason == blockedDnsRequest.blockingReason;
        }

        public int hashCode() {
            int iHashCode = this.request.hashCode() * 31;
            Map<Integer, List<String>> map = this.rules;
            return ((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.blockingReason.hashCode();
        }

        public String toString() {
            return "BlockedDnsRequest(request=" + this.request + ", rules=" + this.rules + ", blockingReason=" + this.blockingReason + ")";
        }

        public /* synthetic */ BlockedDnsRequest(DnsRequestInfo dnsRequestInfo, Map map, DnsBlockingReason dnsBlockingReason, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new DnsRequestInfo(null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 2047, null) : dnsRequestInfo, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? DnsBlockingReason.NONE : dnsBlockingReason);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BlockedDnsRequest(DnsRequestInfo request, Map<Integer, ? extends List<String>> map, DnsBlockingReason blockingReason) {
            super(null);
            Intrinsics3.m34267g(request, "request");
            Intrinsics3.m34267g(blockingReason, "blockingReason");
            this.request = request;
            this.rules = map;
            this.blockingReason = blockingReason;
        }
    }

    /* JADX INFO: renamed from: G.h$f, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u000eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%¨\u0006("}, m34209d2 = {"LG/h$f;", "LG/h;", "", "packageName", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "requestUrl", "", "creationTime", "elapsedTime", "<init>", "(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "e", "j", "Ljava/net/InetSocketAddress;", "b", "()Ljava/net/InetSocketAddress;", "k", "c", "l", "f", "m", "J", "a", "()J", "n", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BlockedGQuicRequest extends FilteringLogEvents {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final InetSocketAddress destinationAddress;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final String domain;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final String requestUrl;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final long creationTime;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final long elapsedTime;

        public BlockedGQuicRequest() {
            this(null, null, null, null, 0L, 0L, 63, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final InetSocketAddress getDestinationAddress() {
            return this.destinationAddress;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getElapsedTime() {
            return this.elapsedTime;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockedGQuicRequest)) {
                return false;
            }
            BlockedGQuicRequest blockedGQuicRequest = (BlockedGQuicRequest) other;
            return Intrinsics3.m34262b(this.packageName, blockedGQuicRequest.packageName) && Intrinsics3.m34262b(this.destinationAddress, blockedGQuicRequest.destinationAddress) && Intrinsics3.m34262b(this.domain, blockedGQuicRequest.domain) && Intrinsics3.m34262b(this.requestUrl, blockedGQuicRequest.requestUrl) && this.creationTime == blockedGQuicRequest.creationTime && this.elapsedTime == blockedGQuicRequest.elapsedTime;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getRequestUrl() {
            return this.requestUrl;
        }

        public int hashCode() {
            int iHashCode = this.packageName.hashCode() * 31;
            InetSocketAddress inetSocketAddress = this.destinationAddress;
            int iHashCode2 = (iHashCode + (inetSocketAddress == null ? 0 : inetSocketAddress.hashCode())) * 31;
            String str = this.domain;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.requestUrl;
            return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.creationTime)) * 31) + Long.hashCode(this.elapsedTime);
        }

        public String toString() {
            return "BlockedGQuicRequest(packageName=" + this.packageName + ", destinationAddress=" + this.destinationAddress + ", domain=" + this.domain + ", requestUrl=" + this.requestUrl + ", creationTime=" + this.creationTime + ", elapsedTime=" + this.elapsedTime + ")";
        }

        public /* synthetic */ BlockedGQuicRequest(String str, InetSocketAddress inetSocketAddress, String str2, String str3, long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : inetSocketAddress, (i10 & 4) != 0 ? null : str2, (i10 & 8) == 0 ? str3 : null, (i10 & 16) != 0 ? 0L : j10, (i10 & 32) == 0 ? j11 : 0L);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlockedGQuicRequest(String packageName, InetSocketAddress inetSocketAddress, String str, String str2, long j10, long j11) {
            super(null);
            Intrinsics3.m34267g(packageName, "packageName");
            this.packageName = packageName;
            this.destinationAddress = inetSocketAddress;
            this.domain = str;
            this.requestUrl = str2;
            this.creationTime = j10;
            this.elapsedTime = j11;
        }
    }

    /* JADX INFO: renamed from: G.h$g, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001&B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ6\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0013\u0010+\u001a\u0004\u0018\u00010)8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010*R\u0011\u0010-\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b,\u0010$¨\u0006/"}, m34209d2 = {"LG/h$g;", "LG/h$o;", "LG/p;", "request", "Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/RequestBlockedReason;", "blockedReasons", "", "blockedByBrowsingSecurity", "<init>", "(LG/p;Ljava/util/EnumSet;Z)V", "c", "(LG/p;)LG/h$o;", DateTokenConverter.CONVERTER_KEY, "(LG/p;Ljava/util/EnumSet;Z)LG/h$g;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LG/p;", "b", "()LG/p;", "j", "Ljava/util/EnumSet;", "h", "()Ljava/util/EnumSet;", "k", "Z", "f", "()Z", "Lcom/adguard/corelibs/proxy/RequestStatus;", "a", "()Lcom/adguard/corelibs/proxy/RequestStatus;", "coreStatus", "Lcom/adguard/filter/NativeFilterRule;", "()Lcom/adguard/filter/NativeFilterRule;", "blockingRule", "g", "blockedBySystem", "l", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BlockedProxyRequest extends o {

        /* JADX INFO: renamed from: m */
        public static final EnumSet<RequestBlockedReason> f2212m;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final EnumSet<RequestBlockedReason> blockedReasons;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final boolean blockedByBrowsingSecurity;

        static {
            EnumSet<RequestBlockedReason> enumSetOf = EnumSet.of(RequestBlockedReason.HTTP3_DISABLED, RequestBlockedReason.ESTABLISHED_QUIC, RequestBlockedReason.APP_REJECTED);
            Intrinsics3.m34266f(enumSetOf, "of(...)");
            f2212m = enumSetOf;
        }

        public BlockedProxyRequest() {
            this(null, null, false, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: e */
        public static /* synthetic */ BlockedProxyRequest m3389e(BlockedProxyRequest blockedProxyRequest, ProxyRequestInfo proxyRequestInfo, EnumSet enumSet, boolean z9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                proxyRequestInfo = blockedProxyRequest.request;
            }
            if ((i10 & 2) != 0) {
                enumSet = blockedProxyRequest.blockedReasons;
            }
            if ((i10 & 4) != 0) {
                z9 = blockedProxyRequest.blockedByBrowsingSecurity;
            }
            return blockedProxyRequest.m3390d(proxyRequestInfo, enumSet, z9);
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: a */
        public RequestStatus mo3363a() {
            return RequestStatus.BLOCKED;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: b, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: c */
        public o mo3365c(ProxyRequestInfo request) {
            Intrinsics3.m34267g(request, "request");
            return m3389e(this, request, null, false, 6, null);
        }

        /* JADX INFO: renamed from: d */
        public final BlockedProxyRequest m3390d(ProxyRequestInfo request, EnumSet<RequestBlockedReason> blockedReasons, boolean blockedByBrowsingSecurity) {
            Intrinsics3.m34267g(request, "request");
            return new BlockedProxyRequest(request, blockedReasons, blockedByBrowsingSecurity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockedProxyRequest)) {
                return false;
            }
            BlockedProxyRequest blockedProxyRequest = (BlockedProxyRequest) other;
            return Intrinsics3.m34262b(this.request, blockedProxyRequest.request) && Intrinsics3.m34262b(this.blockedReasons, blockedProxyRequest.blockedReasons) && this.blockedByBrowsingSecurity == blockedProxyRequest.blockedByBrowsingSecurity;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getBlockedByBrowsingSecurity() {
            return this.blockedByBrowsingSecurity;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m3392g() {
            EnumSet<RequestBlockedReason> enumSet;
            if (m3394i() == null && (enumSet = this.blockedReasons) != null && !enumSet.isEmpty()) {
                Iterator<T> it = enumSet.iterator();
                while (it.hasNext()) {
                    if (f2212m.contains((RequestBlockedReason) it.next())) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: h */
        public final EnumSet<RequestBlockedReason> m3393h() {
            return this.blockedReasons;
        }

        public int hashCode() {
            int iHashCode = this.request.hashCode() * 31;
            EnumSet<RequestBlockedReason> enumSet = this.blockedReasons;
            return ((iHashCode + (enumSet == null ? 0 : enumSet.hashCode())) * 31) + Boolean.hashCode(this.blockedByBrowsingSecurity);
        }

        /* JADX INFO: renamed from: i */
        public final NativeFilterRule m3394i() {
            RequestProcessedEvent.AppliedRules appliedRulesM3624c = getRequest().getAppliedRules();
            if (appliedRulesM3624c != null) {
                return appliedRulesM3624c.url;
            }
            return null;
        }

        public String toString() {
            return "BlockedProxyRequest(request=" + this.request + ", blockedReasons=" + this.blockedReasons + ", blockedByBrowsingSecurity=" + this.blockedByBrowsingSecurity + ")";
        }

        public /* synthetic */ BlockedProxyRequest(ProxyRequestInfo proxyRequestInfo, EnumSet enumSet, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null) : proxyRequestInfo, (i10 & 2) != 0 ? null : enumSet, (i10 & 4) != 0 ? false : z9);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlockedProxyRequest(ProxyRequestInfo request, EnumSet<RequestBlockedReason> enumSet, boolean z9) {
            super(null);
            Intrinsics3.m34267g(request, "request");
            this.request = request;
            this.blockedReasons = enumSet;
            this.blockedByBrowsingSecurity = z9;
        }
    }

    /* JADX INFO: renamed from: G.h$h, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b-\u0010\u001f¨\u0006."}, m34209d2 = {"LG/h$h;", "LG/h;", "", "packageName", "", "creationTime", "elapsedTime", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "requestUrl", "sent", "received", "<init>", "(Ljava/lang/String;JJLjava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "e", "j", "J", "a", "()J", "k", DateTokenConverter.CONVERTER_KEY, "l", "Ljava/net/InetSocketAddress;", "b", "()Ljava/net/InetSocketAddress;", "m", "c", "n", "g", "o", "h", "p", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BypassedRequest extends FilteringLogEvents {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final long creationTime;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final long elapsedTime;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final InetSocketAddress destinationAddress;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final String domain;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final String requestUrl;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final long sent;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final long received;

        public BypassedRequest() {
            this(null, 0L, 0L, null, null, null, 0L, 0L, 255, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final InetSocketAddress getDestinationAddress() {
            return this.destinationAddress;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getElapsedTime() {
            return this.elapsedTime;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BypassedRequest)) {
                return false;
            }
            BypassedRequest bypassedRequest = (BypassedRequest) other;
            return Intrinsics3.m34262b(this.packageName, bypassedRequest.packageName) && this.creationTime == bypassedRequest.creationTime && this.elapsedTime == bypassedRequest.elapsedTime && Intrinsics3.m34262b(this.destinationAddress, bypassedRequest.destinationAddress) && Intrinsics3.m34262b(this.domain, bypassedRequest.domain) && Intrinsics3.m34262b(this.requestUrl, bypassedRequest.requestUrl) && this.sent == bypassedRequest.sent && this.received == bypassedRequest.received;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final long getReceived() {
            return this.received;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getRequestUrl() {
            return this.requestUrl;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final long getSent() {
            return this.sent;
        }

        public int hashCode() {
            int iHashCode = ((((this.packageName.hashCode() * 31) + Long.hashCode(this.creationTime)) * 31) + Long.hashCode(this.elapsedTime)) * 31;
            InetSocketAddress inetSocketAddress = this.destinationAddress;
            int iHashCode2 = (iHashCode + (inetSocketAddress == null ? 0 : inetSocketAddress.hashCode())) * 31;
            String str = this.domain;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.requestUrl;
            return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.sent)) * 31) + Long.hashCode(this.received);
        }

        public String toString() {
            return "BypassedRequest(packageName=" + this.packageName + ", creationTime=" + this.creationTime + ", elapsedTime=" + this.elapsedTime + ", destinationAddress=" + this.destinationAddress + ", domain=" + this.domain + ", requestUrl=" + this.requestUrl + ", sent=" + this.sent + ", received=" + this.received + ")";
        }

        public /* synthetic */ BypassedRequest(String str, long j10, long j11, InetSocketAddress inetSocketAddress, String str2, String str3, long j12, long j13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0L : j10, (i10 & 4) != 0 ? 0L : j11, (i10 & 8) != 0 ? null : inetSocketAddress, (i10 & 16) != 0 ? null : str2, (i10 & 32) == 0 ? str3 : null, (i10 & 64) != 0 ? 0L : j12, (i10 & 128) == 0 ? j13 : 0L);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BypassedRequest(String packageName, long j10, long j11, InetSocketAddress inetSocketAddress, String str, String str2, long j12, long j13) {
            super(null);
            Intrinsics3.m34267g(packageName, "packageName");
            this.packageName = packageName;
            this.creationTime = j10;
            this.elapsedTime = j11;
            this.destinationAddress = inetSocketAddress;
            this.domain = str;
            this.requestUrl = str2;
            this.sent = j12;
            this.received = j13;
        }
    }

    /* JADX INFO: renamed from: G.h$i, reason: case insensitive filesystem and from kotlin metadata */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010!\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010/J;\u00105\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u001c2\u001a\u00104\u001a\u0016\u0012\u0004\u0012\u000202\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c03\u0018\u000101H\u0002¢\u0006\u0004\b5\u00106J3\u00107\u001a\u0016\u0012\u0004\u0012\u000202\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c03\u0018\u0001012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b7\u00108J)\u0010:\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u0004\u0018\u0001092\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b<\u0010=J)\u0010@\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ!\u0010B\u001a\u0004\u0018\u00010>2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bB\u0010CJ/\u0010F\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010DH\u0002¢\u0006\u0004\bF\u0010GJ'\u0010H\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010D2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bH\u0010IJ\u0019\u0010K\u001a\u0004\u0018\u00010>2\u0006\u0010J\u001a\u00020\u0005H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020M2\u0006\u0010J\u001a\u00020\u0005H\u0002¢\u0006\u0004\bN\u0010O¨\u0006P"}, m34209d2 = {"LG/h$i;", "LX3/a;", "LG/h;", "<init>", "()V", "Lc4/a;", "view", "u", "(Lc4/a;)LG/h;", "LG/h$g;", "M", "(Lc4/a;)LG/h$g;", "LG/h$l;", "N", "(Lc4/a;)LG/h$l;", "LG/h$o;", "P", "(Lc4/a;)LG/h$o;", "LG/h$e;", "L", "(Lc4/a;)LG/h$e;", "LG/h$a;", "K", "(Lc4/a;)LG/h$a;", "LG/h$k;", "O", "(Lc4/a;)LG/h$k;", "Lc4/b;", "", Action.KEY_ATTRIBUTE, "Ljava/net/InetSocketAddress;", "value", "Le7/E;", "H", "(Lc4/b;Ljava/lang/String;Ljava/net/InetSocketAddress;)V", "z", "(Lc4/a;Ljava/lang/String;)Ljava/net/InetSocketAddress;", "LG/p;", "info", "J", "(Lc4/b;LG/p;)V", "C", "(Lc4/a;)LG/p;", "LG/a;", "E", "(Lc4/b;LG/a;)V", "w", "(Lc4/a;)LG/a;", "stringKey", "", "", "", "map", "I", "(Lc4/b;Ljava/lang/String;Ljava/util/Map;)V", "A", "(Lc4/a;Ljava/lang/String;)Ljava/util/Map;", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "D", "(Lc4/b;Ljava/lang/String;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)V", "v", "(Lc4/a;Ljava/lang/String;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "Lcom/adguard/filter/NativeFilterRule;", "rule", "F", "(Lc4/b;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;)V", "x", "(Lc4/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;", "", "rules", "G", "(Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V", "y", "(Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;", "ruleView", "t", "(Lc4/a;)Lcom/adguard/filter/NativeFilterRule;", "Lcom/adguard/filter/NativeFilterRule$RuleType;", "B", "(Lc4/a;)Lcom/adguard/filter/NativeFilterRule$RuleType;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FilteringLogEvents> {

        /* JADX INFO: renamed from: G.h$i$A */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "Lcom/adguard/filter/NativeFilterRule;", "item", "Le7/E;", "a", "(Lc4/b;Lcom/adguard/filter/NativeFilterRule;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class A extends Lambda implements Function2<SerializedJsonView, NativeFilterRule, Unit> {

            /* JADX INFO: renamed from: e */
            public static final A f2224e = new A();

            /* JADX INFO: renamed from: G.h$i$A$a */
            /* JADX INFO: compiled from: FilteringLogEvents.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "ruleView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ NativeFilterRule f2225e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(NativeFilterRule nativeFilterRule) {
                    super(1);
                    this.f2225e = nativeFilterRule;
                }

                /* JADX INFO: renamed from: a */
                public final void m3445a(SerializedJsonView ruleView) {
                    String strName;
                    Intrinsics3.m34267g(ruleView, "ruleView");
                    NativeFilterRule.RuleType ruleType = this.f2225e.type;
                    if (ruleType == null || (strName = ruleType.name()) == null) {
                        strName = "INVALID_RULE";
                    }
                    ruleView.mo13997e("type", strName);
                    ruleView.mo14002j("filterListId", Integer.valueOf(this.f2225e.filterListId));
                    ruleView.mo14007o("isWhitelist", Boolean.valueOf(this.f2225e.isWhitelist));
                    String str = this.f2225e.ruleText;
                    if (str == null) {
                        str = "";
                    }
                    ruleView.mo13997e("ruleText", str);
                    ruleView.mo14007o("isPopup", Boolean.valueOf(this.f2225e.isPopup));
                    ruleView.mo14007o("isReplace", Boolean.valueOf(this.f2225e.isReplace));
                    ruleView.mo14007o("isUrlTransform", Boolean.valueOf(this.f2225e.isUrlTransform));
                    ruleView.mo14007o("isElemhide", Boolean.valueOf(this.f2225e.isElemhide));
                    ruleView.mo14007o("isContent", Boolean.valueOf(this.f2225e.isContent));
                    ruleView.mo14007o("isGenericHide", Boolean.valueOf(this.f2225e.isGenericHide));
                    ruleView.mo14007o("isGenericBlock", Boolean.valueOf(this.f2225e.isGenericBlock));
                    ruleView.mo14007o("isUrlBlock", Boolean.valueOf(this.f2225e.isUrlBlock));
                    ruleView.mo14007o("isJsInject", Boolean.valueOf(this.f2225e.isJsInject));
                    ruleView.mo14007o("isConnectionRule", Boolean.valueOf(this.f2225e.isConnectionRule));
                    ruleView.mo14007o("isStealth", Boolean.valueOf(this.f2225e.isStealth));
                    ruleView.mo14007o("isCookie", Boolean.valueOf(this.f2225e.isCookie));
                    ruleView.mo14007o("isRedirect", Boolean.valueOf(this.f2225e.isRedirect));
                    ruleView.mo14007o("isRemoveParam", Boolean.valueOf(this.f2225e.isRemoveParam));
                    ruleView.mo14007o("isSpecificHide", Boolean.valueOf(this.f2225e.isSpecificHide));
                    ruleView.mo14007o("isRemoveHeader", Boolean.valueOf(this.f2225e.isRemoveHeader));
                    ruleView.mo14007o("isHls", Boolean.valueOf(this.f2225e.isHls));
                    ruleView.mo14007o("isJsonprune", Boolean.valueOf(this.f2225e.isJsonprune));
                    ruleView.mo14007o("isPermissions", Boolean.valueOf(this.f2225e.isPermissions));
                    ruleView.mo14007o("isCsp", Boolean.valueOf(this.f2225e.isCsp));
                    ruleView.mo14007o("isReferrerPolicy", Boolean.valueOf(this.f2225e.isReferrerPolicy));
                    ruleView.mo14007o("isExtension", Boolean.valueOf(this.f2225e.isExtension));
                    ruleView.mo14007o("isXmlprune", Boolean.valueOf(this.f2225e.isXmlprune));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                    m3445a(serializedJsonView);
                    return Unit.f31232a;
                }
            }

            public A() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3444a(SerializedJsonView arrayView, NativeFilterRule item) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                Intrinsics3.m34267g(item, "item");
                arrayView.mo14006n(new a(item));
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, NativeFilterRule nativeFilterRule) {
                m3444a(serializedJsonView, nativeFilterRule);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: G.h$i$B */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "addressView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class B extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InetSocketAddress f2226e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B(InetSocketAddress inetSocketAddress) {
                super(1);
                this.f2226e = inetSocketAddress;
            }

            /* JADX INFO: renamed from: a */
            public final void m3446a(SerializedJsonView addressView) {
                String hostAddress;
                Intrinsics3.m34267g(addressView, "addressView");
                addressView.mo13997e("host", this.f2226e.getHostString());
                InetAddress address = this.f2226e.getAddress();
                if (address != null && (hostAddress = address.getHostAddress()) != null) {
                    addressView.mo13997e("address", hostAddress);
                }
                addressView.mo14002j("port", Integer.valueOf(this.f2226e.getPort()));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m3446a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: G.h$i$C */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Map<Integer, List<String>> f2227e;

            /* JADX INFO: renamed from: G.h$i$C$a */
            /* JADX INFO: compiled from: FilteringLogEvents.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arr", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<SerializedJsonView, String, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f2228e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m3448a(SerializedJsonView arr, String item) {
                    Intrinsics3.m34267g(arr, "arr");
                    Intrinsics3.m34267g(item, "item");
                    arr.mo13999g(item);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
                    m3448a(serializedJsonView, str);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C(Map<Integer, ? extends List<String>> map) {
                super(1);
                this.f2227e = map;
            }

            /* JADX INFO: renamed from: a */
            public final void m3447a(SerializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                for (Map.Entry<Integer, List<String>> entry : this.f2227e.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    view.mo14000h(String.valueOf(iIntValue), entry.getValue(), a.f2228e);
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m3447a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: G.h$i$D */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "E", "Lc4/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/Enum;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class D extends Lambda implements Function2<SerializedJsonView, ModifiedMetaReason, Unit> {

            /* JADX INFO: renamed from: e */
            public static final D f2229e = new D();

            public D() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3449a(SerializedJsonView arrayView, ModifiedMetaReason modifiedMetaReason) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                arrayView.mo13999g(modifiedMetaReason.name());
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, ModifiedMetaReason modifiedMetaReason) {
                m3449a(serializedJsonView, modifiedMetaReason);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: G.h$i$E */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "E", "Lc4/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/Enum;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class E extends Lambda implements Function2<SerializedJsonView, ModifiedContentReason, Unit> {

            /* JADX INFO: renamed from: e */
            public static final E f2230e = new E();

            public E() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3450a(SerializedJsonView arrayView, ModifiedContentReason modifiedContentReason) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                arrayView.mo13999g(modifiedContentReason.name());
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, ModifiedContentReason modifiedContentReason) {
                m3450a(serializedJsonView, modifiedContentReason);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: G.h$i$F */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "E", "Lc4/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/Enum;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class F extends Lambda implements Function2<SerializedJsonView, ResourceType, Unit> {

            /* JADX INFO: renamed from: e */
            public static final F f2231e = new F();

            public F() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3451a(SerializedJsonView arrayView, ResourceType resourceType) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                arrayView.mo13999g(resourceType.name());
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, ResourceType resourceType) {
                m3451a(serializedJsonView, resourceType);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: G.h$i$G */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "E", "Lc4/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/Enum;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class G extends Lambda implements Function2<SerializedJsonView, RequestStatus, Unit> {

            /* JADX INFO: renamed from: e */
            public static final G f2232e = new G();

            public G() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3452a(SerializedJsonView arrayView, RequestStatus requestStatus) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                arrayView.mo13999g(requestStatus.name());
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, RequestStatus requestStatus) {
                m3452a(serializedJsonView, requestStatus);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: G.h$i$H */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "E", "Lc4/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/Enum;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class H extends Lambda implements Function2<SerializedJsonView, AppliedStealthmodeOptions, Unit> {

            /* JADX INFO: renamed from: e */
            public static final H f2233e = new H();

            public H() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3453a(SerializedJsonView arrayView, AppliedStealthmodeOptions appliedStealthmodeOptions) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                arrayView.mo13999g(appliedStealthmodeOptions.name());
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, AppliedStealthmodeOptions appliedStealthmodeOptions) {
                m3453a(serializedJsonView, appliedStealthmodeOptions);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: G.h$i$a, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C11756a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f2234a;

            static {
                int[] iArr = new int[RequestStatus.values().length];
                try {
                    iArr[RequestStatus.BLOCKED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RequestStatus.ALLOWED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RequestStatus.MODIFIED_META.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[RequestStatus.MODIFIED_CONTENT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[RequestStatus.FAILED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[RequestStatus.NONE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f2234a = iArr;
            }
        }

        /* JADX INFO: renamed from: G.h$i$b, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$q;", "a", "(Lc4/a;)LG/h$q;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11757b extends Lambda implements Function1<DeserializedJsonView, RegularProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final C11757b f2235e = new C11757b();

            public C11757b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RegularProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return new RegularProxyRequest(FilteringLogEvents.INSTANCE.m3423C(view));
            }
        }

        /* JADX INFO: renamed from: G.h$i$c, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$l;", "a", "(Lc4/a;)LG/h$l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11758c extends Lambda implements Function1<DeserializedJsonView, FailedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final C11758c f2236e = new C11758c();

            public C11758c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FailedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return FilteringLogEvents.INSTANCE.m3434N(view);
            }
        }

        /* JADX INFO: renamed from: G.h$i$d, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$o;", "a", "(Lc4/a;)LG/h$o;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11759d extends Lambda implements Function1<DeserializedJsonView, o> {

            /* JADX INFO: renamed from: e */
            public static final C11759d f2237e = new C11759d();

            public C11759d() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final o invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return FilteringLogEvents.INSTANCE.m3436P(view);
            }
        }

        /* JADX INFO: renamed from: G.h$i$e, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$r;", "a", "(Lc4/a;)LG/h$r;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11760e extends Lambda implements Function1<DeserializedJsonView, RemovedHtmlElement> {

            /* JADX INFO: renamed from: e */
            public static final C11760e f2238e = new C11760e();

            public C11760e() {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:26:0x0072  */
            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RemovedHtmlElement invoke(DeserializedJsonView view) {
                EnumSet enumSet;
                List listM28211i0;
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p("packageName");
                String str = strMo13978p == null ? "" : strMo13978p;
                String strMo13978p2 = view.mo13978p("htmlElementName");
                String str2 = strMo13978p2 == null ? "" : strMo13978p2;
                String strMo13978p3 = view.mo13978p("htmlElement");
                String str3 = strMo13978p3 == null ? "" : strMo13978p3;
                NativeFilterRule nativeFilterRuleM3441x = FilteringLogEvents.INSTANCE.m3441x(view, "appliedRule");
                String strMo13978p4 = view.mo13978p("blockedUrl");
                String strMo13978p5 = view.mo13978p("requestUrl");
                String strMo13978p6 = view.mo13978p("referrerUrl");
                String strMo13978p7 = view.mo13978p("domain");
                Long lMo13963a = view.mo13963a("creationTime");
                long jLongValue = lMo13963a != null ? lMo13963a.longValue() : 0L;
                List listMo13975m = view.mo13975m("resourceTypes", FilteringLogEvents2.f2307e);
                if (listMo13975m == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null || listM28211i0.isEmpty()) {
                    enumSet = null;
                } else {
                    EnumSet enumSetNoneOf = EnumSet.noneOf(ResourceType.class);
                    Intrinsics3.m34266f(enumSetNoneOf, "noneOf(...)");
                    Iterator it = listM28211i0.iterator();
                    while (it.hasNext()) {
                        enumSetNoneOf.add(Enum.valueOf(ResourceType.class, (String) it.next()));
                    }
                    if (enumSetNoneOf.isEmpty()) {
                        enumSet = null;
                    } else {
                        enumSet = enumSetNoneOf;
                    }
                }
                return new RemovedHtmlElement(str, str2, str3, nativeFilterRuleM3441x, strMo13978p4, strMo13978p5, strMo13978p6, strMo13978p7, jLongValue, enumSet);
            }
        }

        /* JADX INFO: renamed from: G.h$i$f, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$n;", "a", "(Lc4/a;)LG/h$n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11761f extends Lambda implements Function1<DeserializedJsonView, ModifiedCookie> {

            /* JADX INFO: renamed from: e */
            public static final C11761f f2239e = new C11761f();

            public C11761f() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ModifiedCookie invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p("packageName");
                String str = strMo13978p == null ? "" : strMo13978p;
                String strMo13978p2 = view.mo13978p("source");
                CookieModifiedEvent.CookieModifySource cookieModifySourceValueOf = strMo13978p2 != null ? CookieModifiedEvent.CookieModifySource.valueOf(strMo13978p2) : null;
                String strMo13978p3 = view.mo13978p("originalCookieValue");
                String str2 = strMo13978p3 == null ? "" : strMo13978p3;
                String strMo13978p4 = view.mo13978p("originalCookieName");
                String str3 = strMo13978p4 == null ? "" : strMo13978p4;
                String strMo13978p5 = view.mo13978p("modifiedCookieValue");
                String str4 = strMo13978p5 == null ? "" : strMo13978p5;
                String strMo13978p6 = view.mo13978p("modifiedCookieName");
                String str5 = strMo13978p6 == null ? "" : strMo13978p6;
                NativeFilterRule[] nativeFilterRuleArrM3442y = FilteringLogEvents.INSTANCE.m3442y(view, "appliedRules");
                String strMo13978p7 = view.mo13978p("requestUrl");
                String strMo13978p8 = view.mo13978p("referrerUrl");
                String strMo13978p9 = view.mo13978p("domain");
                Long lMo13963a = view.mo13963a("creationTime");
                return new ModifiedCookie(str, cookieModifySourceValueOf, str2, str3, str4, str5, nativeFilterRuleArrM3442y, strMo13978p7, strMo13978p8, strMo13978p9, lMo13963a != null ? lMo13963a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: G.h$i$g, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$e;", "a", "(Lc4/a;)LG/h$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11762g extends Lambda implements Function1<DeserializedJsonView, BlockedDnsRequest> {

            /* JADX INFO: renamed from: e */
            public static final C11762g f2240e = new C11762g();

            public C11762g() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedDnsRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return FilteringLogEvents.INSTANCE.m3432L(view);
            }
        }

        /* JADX INFO: renamed from: G.h$i$h, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$a;", "a", "(Lc4/a;)LG/h$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11763h extends Lambda implements Function1<DeserializedJsonView, AllowedDnsRequest> {

            /* JADX INFO: renamed from: e */
            public static final C11763h f2241e = new C11763h();

            public C11763h() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AllowedDnsRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return FilteringLogEvents.INSTANCE.m3431K(view);
            }
        }

        /* JADX INFO: renamed from: G.h$i$i, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$p;", "a", "(Lc4/a;)LG/h$p;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10882i extends Lambda implements Function1<DeserializedJsonView, RegularDnsRequest> {

            /* JADX INFO: renamed from: e */
            public static final C10882i f2242e = new C10882i();

            public C10882i() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RegularDnsRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return new RegularDnsRequest(FilteringLogEvents.INSTANCE.m3440w(view));
            }
        }

        /* JADX INFO: renamed from: G.h$i$j */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$k;", "a", "(Lc4/a;)LG/h$k;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements Function1<DeserializedJsonView, k> {

            /* JADX INFO: renamed from: e */
            public static final j f2243e = new j();

            public j() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final k invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return FilteringLogEvents.INSTANCE.m3435O(view);
            }
        }

        /* JADX INFO: renamed from: G.h$i$k */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$c;", "a", "(Lc4/a;)LG/h$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class k extends Lambda implements Function1<DeserializedJsonView, BlockedByFirewallRequest> {

            /* JADX INFO: renamed from: e */
            public static final k f2244e = new k();

            public k() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedByFirewallRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p("packageName");
                if (strMo13978p == null) {
                    strMo13978p = "";
                }
                String str = strMo13978p;
                InetSocketAddress inetSocketAddressM3443z = FilteringLogEvents.INSTANCE.m3443z(view, "destinationAddress");
                String strMo13978p2 = view.mo13978p("domain");
                String strMo13978p3 = view.mo13978p("requestUrl");
                Long lMo13963a = view.mo13963a("creationTime");
                long jLongValue = lMo13963a != null ? lMo13963a.longValue() : 0L;
                Long lMo13963a2 = view.mo13963a("elapsedTime");
                return new BlockedByFirewallRequest(str, inetSocketAddressM3443z, strMo13978p2, strMo13978p3, jLongValue, lMo13963a2 != null ? lMo13963a2.longValue() : 0L, (AbstractC0712w) view.mo13979q("firewallBlockingStrategy", AbstractC0712w.INSTANCE));
            }
        }

        /* JADX INFO: renamed from: G.h$i$l */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$d;", "a", "(Lc4/a;)LG/h$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class l extends Lambda implements Function1<DeserializedJsonView, BlockedByNetworkRuleRequest> {

            /* JADX INFO: renamed from: e */
            public static final l f2245e = new l();

            public l() {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0060  */
            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedByNetworkRuleRequest invoke(DeserializedJsonView view) {
                EnumSet enumSet;
                List listM28211i0;
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p("packageName");
                if (strMo13978p == null) {
                    strMo13978p = "";
                }
                String str = strMo13978p;
                Companion companion = FilteringLogEvents.INSTANCE;
                InetSocketAddress inetSocketAddressM3443z = companion.m3443z(view, "destinationAddress");
                String strMo13978p2 = view.mo13978p("domain");
                String strMo13978p3 = view.mo13978p("requestUrl");
                Long lMo13963a = view.mo13963a("creationTime");
                long jLongValue = lMo13963a != null ? lMo13963a.longValue() : 0L;
                Long lMo13963a2 = view.mo13963a("elapsedTime");
                long jLongValue2 = lMo13963a2 != null ? lMo13963a2.longValue() : 0L;
                NativeFilterRule nativeFilterRuleM3441x = companion.m3441x(view, "appliedRule");
                List listMo13975m = view.mo13975m("requestBlockedReason", FilteringLogEvents2.f2307e);
                if (listMo13975m == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null || listM28211i0.isEmpty()) {
                    enumSet = null;
                } else {
                    EnumSet enumSetNoneOf = EnumSet.noneOf(RequestBlockedReason.class);
                    Intrinsics3.m34266f(enumSetNoneOf, "noneOf(...)");
                    Iterator it = listM28211i0.iterator();
                    while (it.hasNext()) {
                        enumSetNoneOf.add(Enum.valueOf(RequestBlockedReason.class, (String) it.next()));
                    }
                    if (enumSetNoneOf.isEmpty()) {
                        enumSet = null;
                    } else {
                        enumSet = enumSetNoneOf;
                    }
                }
                return new BlockedByNetworkRuleRequest(str, inetSocketAddressM3443z, strMo13978p2, strMo13978p3, jLongValue, jLongValue2, nativeFilterRuleM3441x, enumSet);
            }
        }

        /* JADX INFO: renamed from: G.h$i$m */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$f;", "a", "(Lc4/a;)LG/h$f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class m extends Lambda implements Function1<DeserializedJsonView, BlockedGQuicRequest> {

            /* JADX INFO: renamed from: e */
            public static final m f2246e = new m();

            public m() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedGQuicRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p("packageName");
                if (strMo13978p == null) {
                    strMo13978p = "";
                }
                String str = strMo13978p;
                InetSocketAddress inetSocketAddressM3443z = FilteringLogEvents.INSTANCE.m3443z(view, "destinationAddress");
                String strMo13978p2 = view.mo13978p("domain");
                String strMo13978p3 = view.mo13978p("requestUrl");
                Long lMo13963a = view.mo13963a("creationTime");
                long jLongValue = lMo13963a != null ? lMo13963a.longValue() : 0L;
                Long lMo13963a2 = view.mo13963a("elapsedTime");
                return new BlockedGQuicRequest(str, inetSocketAddressM3443z, strMo13978p2, strMo13978p3, jLongValue, lMo13963a2 != null ? lMo13963a2.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: G.h$i$n */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$h;", "a", "(Lc4/a;)LG/h$h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class n extends Lambda implements Function1<DeserializedJsonView, BypassedRequest> {

            /* JADX INFO: renamed from: e */
            public static final n f2247e = new n();

            public n() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BypassedRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p("packageName");
                if (strMo13978p == null) {
                    strMo13978p = "";
                }
                String str = strMo13978p;
                Long lMo13963a = view.mo13963a("creationTime");
                long jLongValue = lMo13963a != null ? lMo13963a.longValue() : 0L;
                Long lMo13963a2 = view.mo13963a("elapsedTime");
                long jLongValue2 = lMo13963a2 != null ? lMo13963a2.longValue() : 0L;
                InetSocketAddress inetSocketAddressM3443z = FilteringLogEvents.INSTANCE.m3443z(view, "destinationAddress");
                String strMo13978p2 = view.mo13978p("domain");
                String strMo13978p3 = view.mo13978p("requestUrl");
                Long lMo13963a3 = view.mo13963a("sent");
                long jLongValue3 = lMo13963a3 != null ? lMo13963a3.longValue() : 0L;
                Long lMo13963a4 = view.mo13963a("received");
                return new BypassedRequest(str, jLongValue, jLongValue2, inetSocketAddressM3443z, strMo13978p2, strMo13978p3, jLongValue3, lMo13963a4 != null ? lMo13963a4.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: G.h$i$o */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$s;", "a", "(Lc4/a;)LG/h$s;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class o extends Lambda implements Function1<DeserializedJsonView, WhitelistedByNetworkRuleRequest> {

            /* JADX INFO: renamed from: e */
            public static final o f2248e = new o();

            public o() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WhitelistedByNetworkRuleRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p("packageName");
                if (strMo13978p == null) {
                    strMo13978p = "";
                }
                String str = strMo13978p;
                Companion companion = FilteringLogEvents.INSTANCE;
                InetSocketAddress inetSocketAddressM3443z = companion.m3443z(view, "destinationAddress");
                String strMo13978p2 = view.mo13978p("domain");
                String strMo13978p3 = view.mo13978p("requestUrl");
                Long lMo13963a = view.mo13963a("creationTime");
                long jLongValue = lMo13963a != null ? lMo13963a.longValue() : 0L;
                Long lMo13963a2 = view.mo13963a("elapsedTime");
                long jLongValue2 = lMo13963a2 != null ? lMo13963a2.longValue() : 0L;
                NativeFilterRule nativeFilterRuleM3441x = companion.m3441x(view, "appliedRule");
                Long lMo13963a3 = view.mo13963a("sent");
                long jLongValue3 = lMo13963a3 != null ? lMo13963a3.longValue() : 0L;
                Long lMo13963a4 = view.mo13963a("received");
                return new WhitelistedByNetworkRuleRequest(str, inetSocketAddressM3443z, strMo13978p2, strMo13978p3, jLongValue, jLongValue2, nativeFilterRuleM3441x, jLongValue3, lMo13963a4 != null ? lMo13963a4.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: G.h$i$p */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$g;", "a", "(Lc4/a;)LG/h$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class p extends Lambda implements Function1<DeserializedJsonView, BlockedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final p f2249e = new p();

            public p() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return FilteringLogEvents.INSTANCE.m3433M(view);
            }
        }

        /* JADX INFO: renamed from: G.h$i$q */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$b;", "a", "(Lc4/a;)LG/h$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class q extends Lambda implements Function1<DeserializedJsonView, AllowedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final q f2250e = new q();

            public q() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AllowedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return new AllowedProxyRequest(FilteringLogEvents.INSTANCE.m3423C(view));
            }
        }

        /* JADX INFO: renamed from: G.h$i$r */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$m;", "a", "(Lc4/a;)LG/h$m;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class r extends Lambda implements Function1<DeserializedJsonView, MetaModifiedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final r f2251e = new r();

            public r() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MetaModifiedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return new MetaModifiedProxyRequest(FilteringLogEvents.INSTANCE.m3423C(view));
            }
        }

        /* JADX INFO: renamed from: G.h$i$s */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LG/h$j;", "a", "(Lc4/a;)LG/h$j;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class s extends Lambda implements Function1<DeserializedJsonView, ContentModifiedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final s f2252e = new s();

            public s() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ContentModifiedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                return new ContentModifiedProxyRequest(FilteringLogEvents.INSTANCE.m3423C(view));
            }
        }

        /* JADX INFO: renamed from: G.h$i$t */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "rulesView", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "a", "(Lc4/a;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class t extends Lambda implements Function1<DeserializedJsonView, RequestProcessedEvent.AppliedRules> {

            /* JADX INFO: renamed from: e */
            public static final t f2253e = new t();

            public t() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RequestProcessedEvent.AppliedRules invoke(DeserializedJsonView rulesView) {
                Intrinsics3.m34267g(rulesView, "rulesView");
                RequestProcessedEvent.AppliedRules appliedRules = new RequestProcessedEvent.AppliedRules();
                Companion companion = FilteringLogEvents.INSTANCE;
                appliedRules.url = companion.m3441x(rulesView, "url");
                appliedRules.referrer = companion.m3441x(rulesView, "referrer");
                appliedRules.basicContent = companion.m3441x(rulesView, "basicContent");
                appliedRules.replace = companion.m3442y(rulesView, Parser.REPLACE_CONVERTER_WORD);
                appliedRules.urltransform = companion.m3442y(rulesView, "urltransform");
                appliedRules.csp = companion.m3442y(rulesView, "csp");
                appliedRules.cookie = companion.m3442y(rulesView, "cookie");
                appliedRules.stealth = companion.m3442y(rulesView, "stealth");
                appliedRules.badfilter = companion.m3442y(rulesView, "badfilter");
                appliedRules.removeparam = companion.m3442y(rulesView, "removeparam");
                appliedRules.removeheader = companion.m3442y(rulesView, "removeheader");
                appliedRules.hls = companion.m3442y(rulesView, "hls");
                appliedRules.jsonprune = companion.m3442y(rulesView, "jsonprune");
                appliedRules.permissions = companion.m3442y(rulesView, "permissions");
                appliedRules.referrerpolicy = companion.m3442y(rulesView, "referrerpolicy");
                appliedRules.extension = companion.m3442y(rulesView, "extension");
                appliedRules.xmlprune = companion.m3442y(rulesView, "xmlprune");
                return appliedRules;
            }
        }

        /* JADX INFO: renamed from: G.h$i$u */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "ruleView", "Lcom/adguard/filter/NativeFilterRule;", "a", "(Lc4/a;)Lcom/adguard/filter/NativeFilterRule;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class u extends Lambda implements Function1<DeserializedJsonView, NativeFilterRule> {

            /* JADX INFO: renamed from: e */
            public static final u f2254e = new u();

            public u() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NativeFilterRule invoke(DeserializedJsonView ruleView) {
                Intrinsics3.m34267g(ruleView, "ruleView");
                return FilteringLogEvents.INSTANCE.m3437t(ruleView);
            }
        }

        /* JADX INFO: renamed from: G.h$i$v */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "Lcom/adguard/filter/NativeFilterRule;", "a", "(Lc4/a;)Lcom/adguard/filter/NativeFilterRule;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class v extends Lambda implements Function1<DeserializedJsonView, NativeFilterRule> {

            /* JADX INFO: renamed from: e */
            public static final v f2255e = new v();

            /* JADX INFO: renamed from: G.h$i$v$a */
            /* JADX INFO: compiled from: FilteringLogEvents.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "ruleView", "Lcom/adguard/filter/NativeFilterRule;", "a", "(Lc4/a;)Lcom/adguard/filter/NativeFilterRule;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<DeserializedJsonView, NativeFilterRule> {

                /* JADX INFO: renamed from: e */
                public static final a f2256e = new a();

                public a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final NativeFilterRule invoke(DeserializedJsonView ruleView) {
                    Intrinsics3.m34267g(ruleView, "ruleView");
                    return FilteringLogEvents.INSTANCE.m3437t(ruleView);
                }
            }

            public v() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NativeFilterRule invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return (NativeFilterRule) arrayView.mo13972j(a.f2256e);
            }
        }

        /* JADX INFO: renamed from: G.h$i$w */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "addressView", "Ljava/net/InetSocketAddress;", "a", "(Lc4/a;)Ljava/net/InetSocketAddress;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class w extends Lambda implements Function1<DeserializedJsonView, InetSocketAddress> {

            /* JADX INFO: renamed from: e */
            public static final w f2257e = new w();

            public w() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InetSocketAddress invoke(DeserializedJsonView addressView) {
                Intrinsics3.m34267g(addressView, "addressView");
                String strMo13978p = addressView.mo13978p("host");
                String strMo13978p2 = addressView.mo13978p("address");
                Integer numMo13964b = addressView.mo13964b("port");
                if (numMo13964b == null) {
                    return null;
                }
                int iIntValue = numMo13964b.intValue();
                if (strMo13978p != null && !StringsJVM.m8997y(strMo13978p)) {
                    return new InetSocketAddress(strMo13978p, iIntValue);
                }
                if (strMo13978p2 == null || StringsJVM.m8997y(strMo13978p2)) {
                    return null;
                }
                try {
                    return new InetSocketAddress(InetAddress.getByName(strMo13978p2), iIntValue);
                } catch (Exception unused) {
                    return null;
                }
            }
        }

        /* JADX INFO: renamed from: G.h$i$x */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lc4/a;", "view", "", "", "", "", "a", "(Lc4/a;)Ljava/util/Map;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class x extends Lambda implements Function1<DeserializedJsonView, Map<Integer, ? extends List<? extends String>>> {

            /* JADX INFO: renamed from: e */
            public static final x f2258e = new x();

            /* JADX INFO: renamed from: G.h$i$x$a */
            /* JADX INFO: compiled from: FilteringLogEvents.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0001\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0003"}, m34209d2 = {"Lc4/a;", "a", "", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final a f2259e = new a();

                public a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView a10) {
                    Intrinsics3.m34267g(a10, "a");
                    return a10.mo13967e();
                }
            }

            public x() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<Integer, List<String>> invoke(DeserializedJsonView view) {
                List listM28624m;
                Intrinsics3.m34267g(view, "view");
                List<String> listMo13971i = view.mo13971i();
                if (listMo13971i == null) {
                    return Maps2.m28278h();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(listMo13971i.size());
                for (String str : listMo13971i) {
                    Integer numM8974m = StringNumberConversions.m8974m(str);
                    if (numM8974m != null) {
                        List listMo13975m = view.mo13975m(str, a.f2259e);
                        if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                            listM28624m = Collections4.m28624m();
                        }
                        linkedHashMap.put(numM8974m, listM28624m);
                    }
                }
                return linkedHashMap;
            }
        }

        /* JADX INFO: renamed from: G.h$i$y */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "rulesView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class y extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RequestProcessedEvent.AppliedRules f2260e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public y(RequestProcessedEvent.AppliedRules appliedRules) {
                super(1);
                this.f2260e = appliedRules;
            }

            /* JADX INFO: renamed from: a */
            public final void m3479a(SerializedJsonView rulesView) {
                Intrinsics3.m34267g(rulesView, "rulesView");
                Companion companion = FilteringLogEvents.INSTANCE;
                companion.m3426F(rulesView, "url", this.f2260e.url);
                companion.m3426F(rulesView, "referrer", this.f2260e.referrer);
                companion.m3426F(rulesView, "basicContent", this.f2260e.basicContent);
                companion.m3427G(rulesView, Parser.REPLACE_CONVERTER_WORD, this.f2260e.replace);
                companion.m3427G(rulesView, "urltransform", this.f2260e.urltransform);
                companion.m3427G(rulesView, "csp", this.f2260e.csp);
                companion.m3427G(rulesView, "cookie", this.f2260e.cookie);
                companion.m3427G(rulesView, "stealth", this.f2260e.stealth);
                companion.m3427G(rulesView, "badfilter", this.f2260e.badfilter);
                companion.m3427G(rulesView, "removeparam", this.f2260e.removeparam);
                companion.m3427G(rulesView, "removeheader", this.f2260e.removeheader);
                companion.m3427G(rulesView, "hls", this.f2260e.hls);
                companion.m3427G(rulesView, "jsonprune", this.f2260e.jsonprune);
                companion.m3427G(rulesView, "permissions", this.f2260e.permissions);
                companion.m3427G(rulesView, "referrerpolicy", this.f2260e.referrerpolicy);
                companion.m3427G(rulesView, "extension", this.f2260e.extension);
                companion.m3427G(rulesView, "xmlprune", this.f2260e.xmlprune);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m3479a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: G.h$i$z */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "ruleView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class z extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NativeFilterRule f2261e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public z(NativeFilterRule nativeFilterRule) {
                super(1);
                this.f2261e = nativeFilterRule;
            }

            /* JADX INFO: renamed from: a */
            public final void m3480a(SerializedJsonView ruleView) {
                String strName;
                Intrinsics3.m34267g(ruleView, "ruleView");
                NativeFilterRule.RuleType ruleType = this.f2261e.type;
                if (ruleType == null || (strName = ruleType.name()) == null) {
                    strName = "INVALID_RULE";
                }
                ruleView.mo13997e("type", strName);
                ruleView.mo14002j("filterListId", Integer.valueOf(this.f2261e.filterListId));
                ruleView.mo14007o("isWhitelist", Boolean.valueOf(this.f2261e.isWhitelist));
                String str = this.f2261e.ruleText;
                if (str == null) {
                    str = "";
                }
                ruleView.mo13997e("ruleText", str);
                ruleView.mo14007o("isPopup", Boolean.valueOf(this.f2261e.isPopup));
                ruleView.mo14007o("isReplace", Boolean.valueOf(this.f2261e.isReplace));
                ruleView.mo14007o("isUrlTransform", Boolean.valueOf(this.f2261e.isUrlTransform));
                ruleView.mo14007o("isElemhide", Boolean.valueOf(this.f2261e.isElemhide));
                ruleView.mo14007o("isContent", Boolean.valueOf(this.f2261e.isContent));
                ruleView.mo14007o("isGenericHide", Boolean.valueOf(this.f2261e.isGenericHide));
                ruleView.mo14007o("isGenericBlock", Boolean.valueOf(this.f2261e.isGenericBlock));
                ruleView.mo14007o("isUrlBlock", Boolean.valueOf(this.f2261e.isUrlBlock));
                ruleView.mo14007o("isJsInject", Boolean.valueOf(this.f2261e.isJsInject));
                ruleView.mo14007o("isConnectionRule", Boolean.valueOf(this.f2261e.isConnectionRule));
                ruleView.mo14007o("isStealth", Boolean.valueOf(this.f2261e.isStealth));
                ruleView.mo14007o("isCookie", Boolean.valueOf(this.f2261e.isCookie));
                ruleView.mo14007o("isRedirect", Boolean.valueOf(this.f2261e.isRedirect));
                ruleView.mo14007o("isRemoveParam", Boolean.valueOf(this.f2261e.isRemoveParam));
                ruleView.mo14007o("isSpecificHide", Boolean.valueOf(this.f2261e.isSpecificHide));
                ruleView.mo14007o("isRemoveHeader", Boolean.valueOf(this.f2261e.isRemoveHeader));
                ruleView.mo14007o("isHls", Boolean.valueOf(this.f2261e.isHls));
                ruleView.mo14007o("isJsonprune", Boolean.valueOf(this.f2261e.isJsonprune));
                ruleView.mo14007o("isPermissions", Boolean.valueOf(this.f2261e.isPermissions));
                ruleView.mo14007o("isCsp", Boolean.valueOf(this.f2261e.isCsp));
                ruleView.mo14007o("isReferrerPolicy", Boolean.valueOf(this.f2261e.isReferrerPolicy));
                ruleView.mo14007o("isExtension", Boolean.valueOf(this.f2261e.isExtension));
                ruleView.mo14007o("isXmlprune", Boolean.valueOf(this.f2261e.isXmlprune));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m3480a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: A */
        public final Map<Integer, List<String>> m3421A(DeserializedJsonView view, String key) {
            return (Map) view.mo13973k(key, x.f2258e);
        }

        /* JADX INFO: renamed from: B */
        public final NativeFilterRule.RuleType m3422B(DeserializedJsonView ruleView) {
            Object objM27668a;
            String strMo13978p = ruleView.mo13978p("type");
            if (strMo13978p == null) {
                return NativeFilterRule.RuleType.INVALID_RULE;
            }
            try {
                Result2.Companion companion = Result2.INSTANCE;
                objM27668a = Result2.m27668a(NativeFilterRule.RuleType.valueOf(strMo13978p));
            } catch (Throwable th) {
                Result2.Companion companion2 = Result2.INSTANCE;
                objM27668a = Result2.m27668a(Result3.m27672a(th));
            }
            if (Result2.m27670c(objM27668a)) {
                objM27668a = null;
            }
            NativeFilterRule.RuleType ruleType = (NativeFilterRule.RuleType) objM27668a;
            return ruleType == null ? NativeFilterRule.RuleType.INVALID_RULE : ruleType;
        }

        /* JADX WARN: Code duplicated, block: B:103:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:114:0x0210  */
        /* JADX WARN: Code duplicated, block: B:119:0x021d  */
        /* JADX WARN: Code duplicated, block: B:19:0x003d  */
        /* JADX WARN: Code duplicated, block: B:21:0x0046  */
        /* JADX WARN: Code duplicated, block: B:22:0x004f  */
        /* JADX WARN: Code duplicated, block: B:54:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:66:0x0136  */
        /* JADX WARN: Code duplicated, block: B:67:0x013b  */
        /* JADX WARN: Code duplicated, block: B:70:0x0145  */
        /* JADX WARN: Code duplicated, block: B:71:0x014a  */
        /* JADX WARN: Code duplicated, block: B:74:0x0154  */
        /* JADX WARN: Code duplicated, block: B:75:0x0159  */
        /* JADX WARN: Code duplicated, block: B:78:0x0163  */
        /* JADX WARN: Code duplicated, block: B:79:0x016a  */
        /* JADX WARN: Code duplicated, block: B:82:0x0176  */
        /* JADX WARN: Code duplicated, block: B:87:0x0183  */
        /* JADX WARN: Code duplicated, block: B:98:0x01c0  */
        /* JADX INFO: renamed from: C */
        public final ProxyRequestInfo m3423C(DeserializedJsonView view) {
            String strMo13978p;
            Protocol protocolM3542f;
            boolean z9;
            EnumSet enumSetNoneOf;
            List listMo13975m;
            EnumSet enumSet;
            EnumSet enumSet2;
            Long lMo13963a;
            long jLongValue;
            Long lMo13963a2;
            long jLongValue2;
            Long lMo13963a3;
            long jLongValue3;
            Long lMo13963a4;
            long jLongValue4;
            List listMo13975m2;
            EnumSet enumSet3;
            List listMo13975m3;
            EnumSet enumSet4;
            List listMo13975m4;
            EnumSet enumSet5;
            List listM28211i0;
            List listM28211i1;
            List listM28211i2;
            List listM28211i3;
            List listM28211i4;
            Object objM27668a;
            String strMo13978p2 = view.mo13978p("packageName");
            if (strMo13978p2 == null) {
                strMo13978p2 = "";
            }
            String str = strMo13978p2;
            String strMo13978p3 = view.mo13978p("protocol");
            if (strMo13978p3 != null) {
                Companion companion = FilteringLogEvents.INSTANCE;
                try {
                    Result2.Companion companion2 = Result2.INSTANCE;
                    objM27668a = Result2.m27668a(Protocol.valueOf(strMo13978p3));
                } catch (Throwable th) {
                    Result2.Companion companion3 = Result2.INSTANCE;
                    objM27668a = Result2.m27668a(Result3.m27672a(th));
                }
                if (Result2.m27670c(objM27668a)) {
                    objM27668a = null;
                }
                protocolM3542f = (Protocol) objM27668a;
                if (protocolM3542f == null) {
                    strMo13978p = view.mo13978p("type");
                    if (strMo13978p != null) {
                        protocolM3542f = FilteringLogEventMapping.m3542f(ProxyRequestType.valueOf(strMo13978p));
                    } else {
                        protocolM3542f = Protocol.UDP;
                    }
                }
            } else {
                strMo13978p = view.mo13978p("type");
                if (strMo13978p != null) {
                    protocolM3542f = FilteringLogEventMapping.m3542f(ProxyRequestType.valueOf(strMo13978p));
                } else {
                    protocolM3542f = Protocol.UDP;
                }
            }
            Protocol protocol = protocolM3542f;
            Long lMo13963a5 = view.mo13963a("sessionId");
            long jLongValue5 = lMo13963a5 != null ? lMo13963a5.longValue() : 0L;
            String strMo13978p4 = view.mo13978p("httpMethod");
            String strMo13978p5 = view.mo13978p("requestUrl");
            InetSocketAddress inetSocketAddressM3443z = m3443z(view, "destinationAddress");
            String strMo13978p6 = view.mo13978p("domain");
            String strMo13978p7 = view.mo13978p("referrerUrl");
            String strMo13978p8 = view.mo13978p("redirectUrl");
            Boolean boolMo13969g = view.mo13969g("thirdPartyRequest");
            boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : false;
            List listMo13975m5 = view.mo13975m("modifiedMetaReason", FilteringLogEvents2.f2307e);
            if (listMo13975m5 != null && (listM28211i4 = _Collections.m28211i0(listMo13975m5)) != null && !listM28211i4.isEmpty()) {
                z9 = zBooleanValue;
                enumSetNoneOf = EnumSet.noneOf(ModifiedMetaReason.class);
                Intrinsics3.m34266f(enumSetNoneOf, "noneOf(...)");
                for (Iterator it = listM28211i4.iterator(); it.hasNext(); it = it) {
                    enumSetNoneOf.add(Enum.valueOf(ModifiedMetaReason.class, (String) it.next()));
                }
                if (enumSetNoneOf.isEmpty()) {
                }
                listMo13975m = view.mo13975m("modifiedContentReasons", FilteringLogEvents2.f2307e);
                if (listMo13975m == null && (listM28211i3 = _Collections.m28211i0(listMo13975m)) != null && !listM28211i3.isEmpty()) {
                    enumSet = enumSetNoneOf;
                    EnumSet enumSetNoneOf2 = EnumSet.noneOf(ModifiedContentReason.class);
                    Intrinsics3.m34266f(enumSetNoneOf2, "noneOf(...)");
                    for (Iterator it2 = listM28211i3.iterator(); it2.hasNext(); it2 = it2) {
                        enumSetNoneOf2.add(Enum.valueOf(ModifiedContentReason.class, (String) it2.next()));
                    }
                    if (!enumSetNoneOf2.isEmpty()) {
                        enumSet2 = enumSetNoneOf2;
                    }
                    lMo13963a = view.mo13963a("creationTime");
                    if (lMo13963a != null) {
                        jLongValue = lMo13963a.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    lMo13963a2 = view.mo13963a("elapsedTime");
                    if (lMo13963a2 != null) {
                        jLongValue2 = lMo13963a2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    lMo13963a3 = view.mo13963a("sent");
                    if (lMo13963a3 != null) {
                        jLongValue3 = lMo13963a3.longValue();
                    } else {
                        jLongValue3 = 0;
                    }
                    lMo13963a4 = view.mo13963a("received");
                    if (lMo13963a4 != null) {
                        jLongValue4 = lMo13963a4.longValue();
                    } else {
                        jLongValue4 = 0;
                    }
                    listMo13975m2 = view.mo13975m("resourceTypes", FilteringLogEvents2.f2307e);
                    if (listMo13975m2 != null || (listM28211i2 = _Collections.m28211i0(listMo13975m2)) == null || listM28211i2.isEmpty()) {
                        enumSet3 = null;
                    } else {
                        EnumSet enumSetNoneOf3 = EnumSet.noneOf(ResourceType.class);
                        Intrinsics3.m34266f(enumSetNoneOf3, "noneOf(...)");
                        for (Iterator it3 = listM28211i2.iterator(); it3.hasNext(); it3 = it3) {
                            enumSetNoneOf3.add(Enum.valueOf(ResourceType.class, (String) it3.next()));
                        }
                        if (enumSetNoneOf3.isEmpty()) {
                            enumSet3 = null;
                        } else {
                            enumSet3 = enumSetNoneOf3;
                        }
                    }
                    listMo13975m3 = view.mo13975m("requestStatuses", FilteringLogEvents2.f2307e);
                    if (listMo13975m3 != null || (listM28211i1 = _Collections.m28211i0(listMo13975m3)) == null || listM28211i1.isEmpty()) {
                        enumSet4 = null;
                    } else {
                        EnumSet enumSetNoneOf4 = EnumSet.noneOf(RequestStatus.class);
                        Intrinsics3.m34266f(enumSetNoneOf4, "noneOf(...)");
                        for (Iterator it4 = listM28211i1.iterator(); it4.hasNext(); it4 = it4) {
                            enumSetNoneOf4.add(Enum.valueOf(RequestStatus.class, (String) it4.next()));
                        }
                        if (enumSetNoneOf4.isEmpty()) {
                            enumSet4 = null;
                        } else {
                            enumSet4 = enumSetNoneOf4;
                        }
                    }
                    RequestProcessedEvent.AppliedRules appliedRulesM3439v = m3439v(view, "appliedRules");
                    listMo13975m4 = view.mo13975m("appliedStealthModeOptions", FilteringLogEvents2.f2307e);
                    if (listMo13975m4 != null || (listM28211i0 = _Collections.m28211i0(listMo13975m4)) == null || listM28211i0.isEmpty()) {
                        enumSet5 = null;
                    } else {
                        EnumSet enumSetNoneOf5 = EnumSet.noneOf(AppliedStealthmodeOptions.class);
                        Intrinsics3.m34266f(enumSetNoneOf5, "noneOf(...)");
                        Iterator it5 = listM28211i0.iterator();
                        while (it5.hasNext()) {
                            enumSetNoneOf5.add(Enum.valueOf(AppliedStealthmodeOptions.class, (String) it5.next()));
                        }
                        if (enumSetNoneOf5.isEmpty()) {
                            enumSet5 = null;
                        } else {
                            enumSet5 = enumSetNoneOf5;
                        }
                    }
                    return new ProxyRequestInfo(str, protocol, jLongValue5, strMo13978p4, strMo13978p5, inetSocketAddressM3443z, strMo13978p6, strMo13978p7, strMo13978p8, z9, enumSet, enumSet2, jLongValue, jLongValue2, jLongValue3, jLongValue4, enumSet3, enumSet4, appliedRulesM3439v, enumSet5, m3443z(view, "remoteAddress"), view.mo13978p("language"), (TlsInfo) view.mo13979q("tlsInfo", TlsInfo.INSTANCE));
                }
                enumSet = enumSetNoneOf;
                enumSet2 = null;
                lMo13963a = view.mo13963a("creationTime");
                if (lMo13963a != null) {
                    jLongValue = lMo13963a.longValue();
                } else {
                    jLongValue = 0;
                }
                lMo13963a2 = view.mo13963a("elapsedTime");
                if (lMo13963a2 != null) {
                    jLongValue2 = lMo13963a2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                lMo13963a3 = view.mo13963a("sent");
                if (lMo13963a3 != null) {
                    jLongValue3 = lMo13963a3.longValue();
                } else {
                    jLongValue3 = 0;
                }
                lMo13963a4 = view.mo13963a("received");
                if (lMo13963a4 != null) {
                    jLongValue4 = lMo13963a4.longValue();
                } else {
                    jLongValue4 = 0;
                }
                listMo13975m2 = view.mo13975m("resourceTypes", FilteringLogEvents2.f2307e);
                if (listMo13975m2 != null) {
                    enumSet3 = null;
                } else {
                    enumSet3 = null;
                }
                listMo13975m3 = view.mo13975m("requestStatuses", FilteringLogEvents2.f2307e);
                if (listMo13975m3 != null) {
                    enumSet4 = null;
                } else {
                    enumSet4 = null;
                }
                RequestProcessedEvent.AppliedRules appliedRulesM3439v2 = m3439v(view, "appliedRules");
                listMo13975m4 = view.mo13975m("appliedStealthModeOptions", FilteringLogEvents2.f2307e);
                if (listMo13975m4 != null) {
                    enumSet5 = null;
                } else {
                    enumSet5 = null;
                }
                return new ProxyRequestInfo(str, protocol, jLongValue5, strMo13978p4, strMo13978p5, inetSocketAddressM3443z, strMo13978p6, strMo13978p7, strMo13978p8, z9, enumSet, enumSet2, jLongValue, jLongValue2, jLongValue3, jLongValue4, enumSet3, enumSet4, appliedRulesM3439v2, enumSet5, m3443z(view, "remoteAddress"), view.mo13978p("language"), (TlsInfo) view.mo13979q("tlsInfo", TlsInfo.INSTANCE));
            }
            z9 = zBooleanValue;
            enumSetNoneOf = null;
            listMo13975m = view.mo13975m("modifiedContentReasons", FilteringLogEvents2.f2307e);
            if (listMo13975m == null) {
                enumSet = enumSetNoneOf;
                enumSet2 = null;
            } else {
                enumSet = enumSetNoneOf;
                enumSet2 = null;
            }
            lMo13963a = view.mo13963a("creationTime");
            if (lMo13963a != null) {
                jLongValue = lMo13963a.longValue();
            } else {
                jLongValue = 0;
            }
            lMo13963a2 = view.mo13963a("elapsedTime");
            if (lMo13963a2 != null) {
                jLongValue2 = lMo13963a2.longValue();
            } else {
                jLongValue2 = 0;
            }
            lMo13963a3 = view.mo13963a("sent");
            if (lMo13963a3 != null) {
                jLongValue3 = lMo13963a3.longValue();
            } else {
                jLongValue3 = 0;
            }
            lMo13963a4 = view.mo13963a("received");
            if (lMo13963a4 != null) {
                jLongValue4 = lMo13963a4.longValue();
            } else {
                jLongValue4 = 0;
            }
            listMo13975m2 = view.mo13975m("resourceTypes", FilteringLogEvents2.f2307e);
            if (listMo13975m2 != null) {
                enumSet3 = null;
            } else {
                enumSet3 = null;
            }
            listMo13975m3 = view.mo13975m("requestStatuses", FilteringLogEvents2.f2307e);
            if (listMo13975m3 != null) {
                enumSet4 = null;
            } else {
                enumSet4 = null;
            }
            RequestProcessedEvent.AppliedRules appliedRulesM3439v3 = m3439v(view, "appliedRules");
            listMo13975m4 = view.mo13975m("appliedStealthModeOptions", FilteringLogEvents2.f2307e);
            if (listMo13975m4 != null) {
                enumSet5 = null;
            } else {
                enumSet5 = null;
            }
            return new ProxyRequestInfo(str, protocol, jLongValue5, strMo13978p4, strMo13978p5, inetSocketAddressM3443z, strMo13978p6, strMo13978p7, strMo13978p8, z9, enumSet, enumSet2, jLongValue, jLongValue2, jLongValue3, jLongValue4, enumSet3, enumSet4, appliedRulesM3439v3, enumSet5, m3443z(view, "remoteAddress"), view.mo13978p("language"), (TlsInfo) view.mo13979q("tlsInfo", TlsInfo.INSTANCE));
        }

        /* JADX INFO: renamed from: D */
        public final void m3424D(SerializedJsonView view, String key, RequestProcessedEvent.AppliedRules value) {
            if (value == null) {
                return;
            }
            view.mo13994b(key, new y(value));
        }

        /* JADX INFO: renamed from: E */
        public final void m3425E(SerializedJsonView view, DnsRequestInfo info) {
            view.mo13997e("packageName", info.getPackageName());
            String domain = info.getDomain();
            if (domain != null) {
                view.mo13997e("domain", domain);
            }
            String requestUrl = info.getRequestUrl();
            if (requestUrl != null) {
                view.mo13997e("requestUrl", requestUrl);
            }
            view.mo13997e("requestType", info.getRequestType());
            String answer = info.getAnswer();
            if (answer != null) {
                view.mo13997e("answer", answer);
            }
            String originalAnswer = info.getOriginalAnswer();
            if (originalAnswer != null) {
                view.mo13997e("originalAnswer", originalAnswer);
            }
            String upstream = info.getUpstream();
            if (upstream != null) {
                view.mo13997e("upstream", upstream);
            }
            view.mo14002j("elapsedTime", Integer.valueOf(info.getElapsedTime()));
            view.mo13998f("startTime", Long.valueOf(info.getStartTime()));
            view.mo13998f("sent", Long.valueOf(info.getSent()));
            view.mo13998f("received", Long.valueOf(info.getReceived()));
        }

        /* JADX INFO: renamed from: F */
        public final void m3426F(SerializedJsonView view, String key, NativeFilterRule rule) {
            if (rule == null) {
                return;
            }
            view.mo13994b(key, new z(rule));
        }

        /* JADX INFO: renamed from: G */
        public final void m3427G(SerializedJsonView view, String key, NativeFilterRule[] rules) {
            if (rules == null) {
                return;
            }
            view.mo14000h(key, _Arrays.m28519y0(rules), A.f2224e);
        }

        /* JADX INFO: renamed from: H */
        public final void m3428H(SerializedJsonView view, String key, InetSocketAddress value) {
            if (value == null) {
                return;
            }
            view.mo13994b(key, new B(value));
        }

        /* JADX INFO: renamed from: I */
        public final void m3429I(SerializedJsonView view, String stringKey, Map<Integer, ? extends List<String>> map) {
            if (map == null) {
                return;
            }
            view.mo13994b(stringKey, new C(map));
        }

        /* JADX INFO: renamed from: J */
        public final void m3430J(SerializedJsonView view, ProxyRequestInfo info) {
            view.mo13997e("packageName", info.getPackageName());
            view.mo13997e("type", info.m3647z().name());
            view.mo13997e("protocol", info.getProtocol().name());
            view.mo13998f("sessionId", Long.valueOf(info.getSessionId()));
            String strM3630i = info.getHttpMethod();
            if (strM3630i != null) {
                view.mo13997e("httpMethod", strM3630i);
            }
            String strM3640s = info.getRequestUrl();
            if (strM3640s != null) {
                view.mo13997e("requestUrl", strM3640s);
            }
            m3428H(view, "destinationAddress", info.getDestinationAddress());
            String strM3628g = info.getDomain();
            if (strM3628g != null) {
                view.mo13997e("domain", strM3628g);
            }
            String strM3638q = info.getReferrerUrl();
            if (strM3638q != null) {
                view.mo13997e("referrerUrl", strM3638q);
            }
            String strM3637p = info.getRedirectUrl();
            if (strM3637p != null) {
                view.mo13997e("redirectUrl", strM3637p);
            }
            view.mo14007o("thirdPartyRequest", Boolean.valueOf(info.getThirdPartyRequest()));
            EnumSet<ModifiedMetaReason> enumSetM3633l = info.m3633l();
            if (enumSetM3633l != null) {
                view.mo14000h("modifiedMetaReason", _Collections.m28194Z0(enumSetM3633l), D.f2229e);
            }
            EnumSet<ModifiedContentReason> enumSetM3632k = info.m3632k();
            if (enumSetM3632k != null) {
                view.mo14000h("modifiedContentReasons", _Collections.m28194Z0(enumSetM3632k), E.f2230e);
            }
            view.mo13998f("creationTime", Long.valueOf(info.getCreationTime()));
            view.mo13998f("elapsedTime", Long.valueOf(info.getElapsedTime()));
            view.mo13998f("sent", Long.valueOf(info.getSent()));
            view.mo13998f("received", Long.valueOf(info.getReceived()));
            EnumSet<ResourceType> enumSetM3641t = info.m3641t();
            if (enumSetM3641t != null) {
                view.mo14000h("resourceTypes", _Collections.m28194Z0(enumSetM3641t), F.f2231e);
            }
            EnumSet<RequestStatus> enumSetM3644w = info.m3644w();
            if (enumSetM3644w != null) {
                view.mo14000h("requestStatuses", _Collections.m28194Z0(enumSetM3644w), G.f2232e);
            }
            m3424D(view, "appliedRules", info.getAppliedRules());
            EnumSet<AppliedStealthmodeOptions> enumSetM3625d = info.m3625d();
            if (enumSetM3625d != null) {
                view.mo14000h("appliedStealthModeOptions", _Collections.m28194Z0(enumSetM3625d), H.f2233e);
            }
            m3428H(view, "remoteAddress", info.getRemoteAddress());
            String strM3631j = info.getLanguage();
            if (strM3631j != null) {
                view.mo13997e("language", strM3631j);
            }
            TlsInfo tlsInfoM3646y = info.m3646y();
            if (tlsInfoM3646y != null) {
                view.mo13995c("tlsInfo", tlsInfoM3646y);
            }
        }

        /* JADX INFO: renamed from: K */
        public final AllowedDnsRequest m3431K(DeserializedJsonView view) {
            return new AllowedDnsRequest(m3440w(view), m3421A(view, "rules"));
        }

        /* JADX INFO: renamed from: L */
        public final BlockedDnsRequest m3432L(DeserializedJsonView view) {
            DnsBlockingReason dnsBlockingReasonValueOf;
            DnsRequestInfo dnsRequestInfoM3440w = m3440w(view);
            Map<Integer, List<String>> mapM3421A = m3421A(view, "rules");
            String strMo13978p = view.mo13978p("blockingReason");
            if (strMo13978p == null || (dnsBlockingReasonValueOf = DnsBlockingReason.valueOf(strMo13978p)) == null) {
                dnsBlockingReasonValueOf = DnsBlockingReason.NONE;
            }
            return new BlockedDnsRequest(dnsRequestInfoM3440w, mapM3421A, dnsBlockingReasonValueOf);
        }

        /* JADX INFO: renamed from: M */
        public final BlockedProxyRequest m3433M(DeserializedJsonView view) {
            List listM28211i0;
            ProxyRequestInfo proxyRequestInfoM3423C = m3423C(view);
            List listMo13975m = view.mo13975m("requestBlockedReason", FilteringLogEvents2.f2307e);
            EnumSet enumSet = null;
            if (listMo13975m != null && (listM28211i0 = _Collections.m28211i0(listMo13975m)) != null && !listM28211i0.isEmpty()) {
                EnumSet enumSetNoneOf = EnumSet.noneOf(RequestBlockedReason.class);
                Intrinsics3.m34266f(enumSetNoneOf, "noneOf(...)");
                Iterator it = listM28211i0.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(Enum.valueOf(RequestBlockedReason.class, (String) it.next()));
                }
                if (!enumSetNoneOf.isEmpty()) {
                    enumSet = enumSetNoneOf;
                }
            }
            Boolean boolMo13969g = view.mo13969g("requestBlockedByBrowsingSecurityModule");
            return new BlockedProxyRequest(proxyRequestInfoM3423C, enumSet, boolMo13969g != null ? boolMo13969g.booleanValue() : false);
        }

        /* JADX INFO: renamed from: N */
        public final FailedProxyRequest m3434N(DeserializedJsonView view) {
            List listM28211i0;
            ProxyRequestInfo proxyRequestInfoM3423C = m3423C(view);
            List listMo13975m = view.mo13975m("requestFailedReason", FilteringLogEvents2.f2307e);
            EnumSet enumSet = null;
            if (listMo13975m != null && (listM28211i0 = _Collections.m28211i0(listMo13975m)) != null && !listM28211i0.isEmpty()) {
                EnumSet enumSetNoneOf = EnumSet.noneOf(RequestFailedReason.class);
                Intrinsics3.m34266f(enumSetNoneOf, "noneOf(...)");
                Iterator it = listM28211i0.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(Enum.valueOf(RequestFailedReason.class, (String) it.next()));
                }
                if (!enumSetNoneOf.isEmpty()) {
                    enumSet = enumSetNoneOf;
                }
            }
            return new FailedProxyRequest(proxyRequestInfoM3423C, enumSet);
        }

        /* JADX INFO: renamed from: O */
        public final k m3435O(DeserializedJsonView view) {
            RequestStatus requestStatusValueOf;
            String strMo13978p = view.mo13978p("requestStatus");
            if (strMo13978p == null || (requestStatusValueOf = RequestStatus.valueOf(strMo13978p)) == null) {
                requestStatusValueOf = RequestStatus.NONE;
            }
            switch (C11756a.f2234a[requestStatusValueOf.ordinal()]) {
                case 1:
                    return m3432L(view);
                case 2:
                    return m3431K(view);
                case 3:
                case 4:
                case 5:
                case 6:
                    return new RegularDnsRequest(m3440w(view));
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: renamed from: P */
        public final o m3436P(DeserializedJsonView view) {
            RequestStatus requestStatusValueOf;
            String strMo13978p = view.mo13978p("mainRequestStatus");
            if (strMo13978p == null || (requestStatusValueOf = RequestStatus.valueOf(strMo13978p)) == null) {
                requestStatusValueOf = RequestStatus.NONE;
            }
            switch (C11756a.f2234a[requestStatusValueOf.ordinal()]) {
                case 1:
                    return m3433M(view);
                case 2:
                    return new AllowedProxyRequest(m3423C(view));
                case 3:
                    return new MetaModifiedProxyRequest(m3423C(view));
                case 4:
                    return new ContentModifiedProxyRequest(m3423C(view));
                case 5:
                    return m3434N(view);
                case 6:
                    return new RegularProxyRequest(m3423C(view));
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: renamed from: t */
        public final NativeFilterRule m3437t(DeserializedJsonView ruleView) {
            String strMo13978p = ruleView.mo13978p("ruleText");
            NativeFilterRule nativeFilterRule = null;
            if (strMo13978p != null) {
                if (!(!StringsJVM.m8997y(strMo13978p))) {
                    strMo13978p = null;
                }
                if (strMo13978p != null) {
                    nativeFilterRule = new NativeFilterRule();
                    nativeFilterRule.ruleText = strMo13978p;
                    Integer numMo13964b = ruleView.mo13964b("filterListId");
                    nativeFilterRule.filterListId = numMo13964b != null ? numMo13964b.intValue() : 0;
                    Boolean boolMo13969g = ruleView.mo13969g("isWhitelist");
                    nativeFilterRule.isWhitelist = boolMo13969g != null ? boolMo13969g.booleanValue() : false;
                    nativeFilterRule.type = FilteringLogEvents.INSTANCE.m3422B(ruleView);
                    Boolean boolMo13969g2 = ruleView.mo13969g("isPopup");
                    nativeFilterRule.isPopup = boolMo13969g2 != null ? boolMo13969g2.booleanValue() : false;
                    Boolean boolMo13969g3 = ruleView.mo13969g("isReplace");
                    nativeFilterRule.isReplace = boolMo13969g3 != null ? boolMo13969g3.booleanValue() : false;
                    Boolean boolMo13969g4 = ruleView.mo13969g("isUrlTransform");
                    nativeFilterRule.isUrlTransform = boolMo13969g4 != null ? boolMo13969g4.booleanValue() : false;
                    Boolean boolMo13969g5 = ruleView.mo13969g("isElemhide");
                    nativeFilterRule.isElemhide = boolMo13969g5 != null ? boolMo13969g5.booleanValue() : false;
                    Boolean boolMo13969g6 = ruleView.mo13969g("isContent");
                    nativeFilterRule.isContent = boolMo13969g6 != null ? boolMo13969g6.booleanValue() : false;
                    Boolean boolMo13969g7 = ruleView.mo13969g("isGenericHide");
                    nativeFilterRule.isGenericHide = boolMo13969g7 != null ? boolMo13969g7.booleanValue() : false;
                    Boolean boolMo13969g8 = ruleView.mo13969g("isGenericBlock");
                    nativeFilterRule.isGenericBlock = boolMo13969g8 != null ? boolMo13969g8.booleanValue() : false;
                    Boolean boolMo13969g9 = ruleView.mo13969g("isUrlBlock");
                    nativeFilterRule.isUrlBlock = boolMo13969g9 != null ? boolMo13969g9.booleanValue() : false;
                    Boolean boolMo13969g10 = ruleView.mo13969g("isJsInject");
                    nativeFilterRule.isJsInject = boolMo13969g10 != null ? boolMo13969g10.booleanValue() : false;
                    Boolean boolMo13969g11 = ruleView.mo13969g("isConnectionRule");
                    nativeFilterRule.isConnectionRule = boolMo13969g11 != null ? boolMo13969g11.booleanValue() : false;
                    Boolean boolMo13969g12 = ruleView.mo13969g("isStealth");
                    nativeFilterRule.isStealth = boolMo13969g12 != null ? boolMo13969g12.booleanValue() : false;
                    Boolean boolMo13969g13 = ruleView.mo13969g("isCookie");
                    nativeFilterRule.isCookie = boolMo13969g13 != null ? boolMo13969g13.booleanValue() : false;
                    Boolean boolMo13969g14 = ruleView.mo13969g("isRedirect");
                    nativeFilterRule.isRedirect = boolMo13969g14 != null ? boolMo13969g14.booleanValue() : false;
                    Boolean boolMo13969g15 = ruleView.mo13969g("isRemoveParam");
                    nativeFilterRule.isRemoveParam = boolMo13969g15 != null ? boolMo13969g15.booleanValue() : false;
                    Boolean boolMo13969g16 = ruleView.mo13969g("isSpecificHide");
                    nativeFilterRule.isSpecificHide = boolMo13969g16 != null ? boolMo13969g16.booleanValue() : false;
                    Boolean boolMo13969g17 = ruleView.mo13969g("isRemoveHeader");
                    nativeFilterRule.isRemoveHeader = boolMo13969g17 != null ? boolMo13969g17.booleanValue() : false;
                    Boolean boolMo13969g18 = ruleView.mo13969g("isHls");
                    nativeFilterRule.isHls = boolMo13969g18 != null ? boolMo13969g18.booleanValue() : false;
                    Boolean boolMo13969g19 = ruleView.mo13969g("isJsonprune");
                    nativeFilterRule.isJsonprune = boolMo13969g19 != null ? boolMo13969g19.booleanValue() : false;
                    Boolean boolMo13969g20 = ruleView.mo13969g("isPermissions");
                    nativeFilterRule.isPermissions = boolMo13969g20 != null ? boolMo13969g20.booleanValue() : false;
                    Boolean boolMo13969g21 = ruleView.mo13969g("isCsp");
                    nativeFilterRule.isCsp = boolMo13969g21 != null ? boolMo13969g21.booleanValue() : false;
                    Boolean boolMo13969g22 = ruleView.mo13969g("isReferrerPolicy");
                    nativeFilterRule.isReferrerPolicy = boolMo13969g22 != null ? boolMo13969g22.booleanValue() : false;
                    Boolean boolMo13969g23 = ruleView.mo13969g("isExtension");
                    nativeFilterRule.isExtension = boolMo13969g23 != null ? boolMo13969g23.booleanValue() : false;
                    Boolean boolMo13969g24 = ruleView.mo13969g("isXmlprune");
                    nativeFilterRule.isXmlprune = boolMo13969g24 != null ? boolMo13969g24.booleanValue() : false;
                }
            }
            return nativeFilterRule;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public FilteringLogEvents mo0a(DeserializedJsonView view) {
            String str;
            Intrinsics3.m34267g(view, "view");
            List<String> listMo13971i = view.mo13971i();
            if (listMo13971i == null || (str = (String) _Collections.m28216n0(listMo13971i)) == null) {
                throw new IllegalArgumentException("A filtering log event names its class as its only key");
            }
            int i10 = 3;
            int i11 = 1;
            ProxyRequestInfo proxyRequestInfo = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            Object[] objArr9 = 0;
            Object[] objArr10 = 0;
            Object[] objArr11 = 0;
            Object[] objArr12 = 0;
            Object[] objArr13 = 0;
            Object[] objArr14 = 0;
            Object[] objArr15 = 0;
            Object[] objArr16 = 0;
            Object[] objArr17 = 0;
            Object[] objArr18 = 0;
            Object[] objArr19 = 0;
            switch (str.hashCode()) {
                case -2041584977:
                    if (str.equals("processedProxyRequest")) {
                        o oVar = (o) view.mo13973k(str, C11759d.f2237e);
                        return oVar == null ? new RegularProxyRequest(objArr2 == true ? 1 : 0, i11, objArr == true ? 1 : 0) : oVar;
                    }
                    break;
                case -1970372370:
                    if (str.equals("allowedDnsRequest")) {
                        AllowedDnsRequest allowedDnsRequest = (AllowedDnsRequest) view.mo13973k(str, C11763h.f2241e);
                        return allowedDnsRequest == null ? new AllowedDnsRequest(objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, i10, objArr3 == true ? 1 : 0) : allowedDnsRequest;
                    }
                    break;
                case -1820951475:
                    if (str.equals("blockedProxyRequest")) {
                        BlockedProxyRequest blockedProxyRequest = (BlockedProxyRequest) view.mo13973k(str, p.f2249e);
                        return blockedProxyRequest == null ? new BlockedProxyRequest(null, null, false, 7, null) : blockedProxyRequest;
                    }
                    break;
                case -1662131703:
                    if (str.equals("allowedProxyRequest")) {
                        AllowedProxyRequest allowedProxyRequest = (AllowedProxyRequest) view.mo13973k(str, q.f2250e);
                        return allowedProxyRequest == null ? new AllowedProxyRequest(objArr7 == true ? 1 : 0, i11, objArr6 == true ? 1 : 0) : allowedProxyRequest;
                    }
                    break;
                case -1028885240:
                    if (str.equals("bypassedRequest")) {
                        BypassedRequest bypassedRequest = (BypassedRequest) view.mo13973k(str, n.f2247e);
                        return bypassedRequest == null ? new BypassedRequest(null, 0L, 0L, null, null, null, 0L, 0L, 255, null) : bypassedRequest;
                    }
                    break;
                case -435663025:
                    if (str.equals("metaModifiedProxyRequest")) {
                        MetaModifiedProxyRequest metaModifiedProxyRequest = (MetaModifiedProxyRequest) view.mo13973k(str, r.f2251e);
                        return metaModifiedProxyRequest == null ? new MetaModifiedProxyRequest(objArr9 == true ? 1 : 0, i11, objArr8 == true ? 1 : 0) : metaModifiedProxyRequest;
                    }
                    break;
                case -315621747:
                    if (str.equals("modifiedCookie")) {
                        ModifiedCookie modifiedCookie = (ModifiedCookie) view.mo13973k(str, C11761f.f2239e);
                        return modifiedCookie == null ? new ModifiedCookie(null, null, null, null, null, null, null, null, null, null, 0L, 2047, null) : modifiedCookie;
                    }
                    break;
                case -39673374:
                    if (str.equals("whitelistedByNetworkRuleRequest")) {
                        WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest = (WhitelistedByNetworkRuleRequest) view.mo13973k(str, o.f2248e);
                        return whitelistedByNetworkRuleRequest == null ? new WhitelistedByNetworkRuleRequest(null, null, null, null, 0L, 0L, null, 0L, 0L, FrameMetricsAggregator.EVERY_DURATION, null) : whitelistedByNetworkRuleRequest;
                    }
                    break;
                case 2297256:
                    if (str.equals("blockedByNetworkRuleRequest")) {
                        BlockedByNetworkRuleRequest blockedByNetworkRuleRequest = (BlockedByNetworkRuleRequest) view.mo13973k(str, l.f2245e);
                        return blockedByNetworkRuleRequest == null ? new BlockedByNetworkRuleRequest(null, null, null, null, 0L, 0L, null, null, 255, null) : blockedByNetworkRuleRequest;
                    }
                    break;
                case 182238690:
                    if (str.equals("regularDnsRequest")) {
                        RegularDnsRequest regularDnsRequest = (RegularDnsRequest) view.mo13973k(str, C10882i.f2242e);
                        return regularDnsRequest == null ? new RegularDnsRequest(objArr11 == true ? 1 : 0, i11, objArr10 == true ? 1 : 0) : regularDnsRequest;
                    }
                    break;
                case 442653777:
                    if (str.equals("removedHtmlElement")) {
                        RemovedHtmlElement removedHtmlElement = (RemovedHtmlElement) view.mo13973k(str, C11760e.f2238e);
                        return removedHtmlElement == null ? new RemovedHtmlElement(null, null, null, null, null, null, null, null, 0L, null, 1023, null) : removedHtmlElement;
                    }
                    break;
                case 608230450:
                    if (str.equals("blockedDnsRequest")) {
                        BlockedDnsRequest blockedDnsRequest = (BlockedDnsRequest) view.mo13973k(str, C11762g.f2240e);
                        return blockedDnsRequest == null ? new BlockedDnsRequest(null, null, null, 7, null) : blockedDnsRequest;
                    }
                    break;
                case 957934486:
                    if (str.equals("blockedGQuicRequest")) {
                        BlockedGQuicRequest blockedGQuicRequest = (BlockedGQuicRequest) view.mo13973k(str, m.f2246e);
                        return blockedGQuicRequest == null ? new BlockedGQuicRequest(null, null, null, null, 0L, 0L, 63, null) : blockedGQuicRequest;
                    }
                    break;
                case 1117827581:
                    if (str.equals("regularProxyRequest")) {
                        RegularProxyRequest regularProxyRequest = (RegularProxyRequest) view.mo13973k(str, C11757b.f2235e);
                        return regularProxyRequest == null ? new RegularProxyRequest(objArr13 == true ? 1 : 0, i11, objArr12 == true ? 1 : 0) : regularProxyRequest;
                    }
                    break;
                case 1453370307:
                    if (str.equals("contentModifiedProxyRequest")) {
                        ContentModifiedProxyRequest contentModifiedProxyRequest = (ContentModifiedProxyRequest) view.mo13973k(str, s.f2252e);
                        return contentModifiedProxyRequest == null ? new ContentModifiedProxyRequest(objArr15 == true ? 1 : 0, i11, objArr14 == true ? 1 : 0) : contentModifiedProxyRequest;
                    }
                    break;
                case 1613558668:
                    if (str.equals("blockedByFirewallRequest")) {
                        BlockedByFirewallRequest blockedByFirewallRequest = (BlockedByFirewallRequest) view.mo13973k(str, k.f2244e);
                        return blockedByFirewallRequest == null ? new BlockedByFirewallRequest(null, null, null, null, 0L, 0L, null, 127, null) : blockedByFirewallRequest;
                    }
                    break;
                case 1892062502:
                    if (str.equals("dnsRequest")) {
                        k kVar = (k) view.mo13973k(str, j.f2243e);
                        return kVar == null ? new RegularDnsRequest(objArr17 == true ? 1 : 0, i11, objArr16 == true ? 1 : 0) : kVar;
                    }
                    break;
                case 1993227550:
                    if (str.equals("failedProxyRequest")) {
                        FailedProxyRequest failedProxyRequest = (FailedProxyRequest) view.mo13973k(str, C11758c.f2236e);
                        return failedProxyRequest == null ? new FailedProxyRequest(proxyRequestInfo, objArr19 == true ? 1 : 0, i10, objArr18 == true ? 1 : 0) : failedProxyRequest;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown filtering log event: " + str);
        }

        /* JADX INFO: renamed from: v */
        public final RequestProcessedEvent.AppliedRules m3439v(DeserializedJsonView view, String key) {
            return (RequestProcessedEvent.AppliedRules) view.mo13973k(key, t.f2253e);
        }

        /* JADX INFO: renamed from: w */
        public final DnsRequestInfo m3440w(DeserializedJsonView view) {
            String strMo13978p = view.mo13978p("packageName");
            if (strMo13978p == null) {
                strMo13978p = "";
            }
            String strMo13978p2 = view.mo13978p("domain");
            String strMo13978p3 = view.mo13978p("requestUrl");
            String strMo13978p4 = view.mo13978p("requestType");
            if (strMo13978p4 == null) {
                strMo13978p4 = "";
            }
            String strMo13978p5 = view.mo13978p("answer");
            String strMo13978p6 = view.mo13978p("originalAnswer");
            String strMo13978p7 = view.mo13978p("upstream");
            Integer numMo13964b = view.mo13964b("elapsedTime");
            int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
            Long lMo13963a = view.mo13963a("startTime");
            long jLongValue = lMo13963a != null ? lMo13963a.longValue() : 0L;
            Long lMo13963a2 = view.mo13963a("sent");
            long jLongValue2 = lMo13963a2 != null ? lMo13963a2.longValue() : 0L;
            Long lMo13963a3 = view.mo13963a("received");
            return new DnsRequestInfo(strMo13978p, strMo13978p2, strMo13978p3, strMo13978p4, strMo13978p5, strMo13978p6, strMo13978p7, iIntValue, jLongValue, jLongValue2, lMo13963a3 != null ? lMo13963a3.longValue() : 0L);
        }

        /* JADX INFO: renamed from: x */
        public final NativeFilterRule m3441x(DeserializedJsonView view, String key) {
            return (NativeFilterRule) view.mo13973k(key, u.f2254e);
        }

        /* JADX INFO: renamed from: y */
        public final NativeFilterRule[] m3442y(DeserializedJsonView view, String key) {
            List listM28211i0;
            List listMo13975m = view.mo13975m(key, v.f2255e);
            if (listMo13975m == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null || listM28211i0.isEmpty()) {
                return null;
            }
            return (NativeFilterRule[]) listM28211i0.toArray(new NativeFilterRule[0]);
        }

        /* JADX INFO: renamed from: z */
        public final InetSocketAddress m3443z(DeserializedJsonView view, String key) {
            return (InetSocketAddress) view.mo13973k(key, w.f2257e);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: G.h$j, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LG/h$j;", "LG/h$o;", "LG/p;", "request", "<init>", "(LG/p;)V", "c", "(LG/p;)LG/h$o;", DateTokenConverter.CONVERTER_KEY, "(LG/p;)LG/h$j;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LG/p;", "b", "()LG/p;", "Lcom/adguard/corelibs/proxy/RequestStatus;", "a", "()Lcom/adguard/corelibs/proxy/RequestStatus;", "coreStatus", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ContentModifiedProxyRequest extends o {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX WARN: Multi-variable type inference failed */
        public ContentModifiedProxyRequest() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: a */
        public RequestStatus mo3363a() {
            return RequestStatus.MODIFIED_CONTENT;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: b, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: c */
        public o mo3365c(ProxyRequestInfo request) {
            Intrinsics3.m34267g(request, "request");
            return m3481d(request);
        }

        /* JADX INFO: renamed from: d */
        public final ContentModifiedProxyRequest m3481d(ProxyRequestInfo request) {
            Intrinsics3.m34267g(request, "request");
            return new ContentModifiedProxyRequest(request);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContentModifiedProxyRequest) && Intrinsics3.m34262b(this.request, ((ContentModifiedProxyRequest) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "ContentModifiedProxyRequest(request=" + this.request + ")";
        }

        public /* synthetic */ ContentModifiedProxyRequest(ProxyRequestInfo proxyRequestInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            ProxyRequestInfo proxyRequestInfo2;
            if ((i10 & 1) != 0) {
                proxyRequestInfo2 = new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null);
            } else {
                proxyRequestInfo2 = proxyRequestInfo;
            }
            this(proxyRequestInfo2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentModifiedProxyRequest(ProxyRequestInfo request) {
            super(null);
            Intrinsics3.m34267g(request, "request");
            this.request = request;
        }
    }

    /* JADX INFO: renamed from: G.h$k */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR(\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0003\u0013\u0014\u0015¨\u0006\u0016"}, m34209d2 = {"LG/h$k;", "LG/h;", "<init>", "()V", "LG/a;", "b", "()LG/a;", "request", "Lcom/adguard/corelibs/proxy/RequestStatus;", "a", "()Lcom/adguard/corelibs/proxy/RequestStatus;", "coreStatus", "", "", "", "", "c", "()Ljava/util/Map;", "rules", "LG/h$a;", "LG/h$e;", "LG/h$p;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class k extends FilteringLogEvents {
        public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract RequestStatus mo3360a();

        /* JADX INFO: renamed from: b */
        public abstract DnsRequestInfo getRequest();

        /* JADX INFO: renamed from: c */
        public Map<Integer, List<String>> mo3362c() {
            return null;
        }

        public k() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: G.h$l, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ,\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m34209d2 = {"LG/h$l;", "LG/h$o;", "LG/p;", "request", "Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/RequestFailedReason;", "failedReasons", "<init>", "(LG/p;Ljava/util/EnumSet;)V", "c", "(LG/p;)LG/h$o;", DateTokenConverter.CONVERTER_KEY, "(LG/p;Ljava/util/EnumSet;)LG/h$l;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LG/p;", "b", "()LG/p;", "j", "Ljava/util/EnumSet;", "f", "()Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/RequestStatus;", "a", "()Lcom/adguard/corelibs/proxy/RequestStatus;", "coreStatus", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class FailedProxyRequest extends o {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final EnumSet<RequestFailedReason> failedReasons;

        /* JADX WARN: Multi-variable type inference failed */
        public FailedProxyRequest() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: e */
        public static /* synthetic */ FailedProxyRequest m3482e(FailedProxyRequest failedProxyRequest, ProxyRequestInfo proxyRequestInfo, EnumSet enumSet, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                proxyRequestInfo = failedProxyRequest.request;
            }
            if ((i10 & 2) != 0) {
                enumSet = failedProxyRequest.failedReasons;
            }
            return failedProxyRequest.m3483d(proxyRequestInfo, enumSet);
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: a */
        public RequestStatus mo3363a() {
            return RequestStatus.FAILED;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: b, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: c */
        public o mo3365c(ProxyRequestInfo request) {
            Intrinsics3.m34267g(request, "request");
            return m3482e(this, request, null, 2, null);
        }

        /* JADX INFO: renamed from: d */
        public final FailedProxyRequest m3483d(ProxyRequestInfo request, EnumSet<RequestFailedReason> failedReasons) {
            Intrinsics3.m34267g(request, "request");
            return new FailedProxyRequest(request, failedReasons);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailedProxyRequest)) {
                return false;
            }
            FailedProxyRequest failedProxyRequest = (FailedProxyRequest) other;
            return Intrinsics3.m34262b(this.request, failedProxyRequest.request) && Intrinsics3.m34262b(this.failedReasons, failedProxyRequest.failedReasons);
        }

        /* JADX INFO: renamed from: f */
        public final EnumSet<RequestFailedReason> m3484f() {
            return this.failedReasons;
        }

        public int hashCode() {
            int iHashCode = this.request.hashCode() * 31;
            EnumSet<RequestFailedReason> enumSet = this.failedReasons;
            return iHashCode + (enumSet == null ? 0 : enumSet.hashCode());
        }

        public String toString() {
            return "FailedProxyRequest(request=" + this.request + ", failedReasons=" + this.failedReasons + ")";
        }

        public /* synthetic */ FailedProxyRequest(ProxyRequestInfo proxyRequestInfo, EnumSet enumSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null) : proxyRequestInfo, (i10 & 2) != 0 ? null : enumSet);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedProxyRequest(ProxyRequestInfo request, EnumSet<RequestFailedReason> enumSet) {
            super(null);
            Intrinsics3.m34267g(request, "request");
            this.request = request;
            this.failedReasons = enumSet;
        }
    }

    /* JADX INFO: renamed from: G.h$m, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LG/h$m;", "LG/h$o;", "LG/p;", "request", "<init>", "(LG/p;)V", "c", "(LG/p;)LG/h$o;", DateTokenConverter.CONVERTER_KEY, "(LG/p;)LG/h$m;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LG/p;", "b", "()LG/p;", "Lcom/adguard/corelibs/proxy/RequestStatus;", "a", "()Lcom/adguard/corelibs/proxy/RequestStatus;", "coreStatus", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class MetaModifiedProxyRequest extends o {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX WARN: Multi-variable type inference failed */
        public MetaModifiedProxyRequest() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: a */
        public RequestStatus mo3363a() {
            return RequestStatus.MODIFIED_META;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: b, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: c */
        public o mo3365c(ProxyRequestInfo request) {
            Intrinsics3.m34267g(request, "request");
            return m3485d(request);
        }

        /* JADX INFO: renamed from: d */
        public final MetaModifiedProxyRequest m3485d(ProxyRequestInfo request) {
            Intrinsics3.m34267g(request, "request");
            return new MetaModifiedProxyRequest(request);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MetaModifiedProxyRequest) && Intrinsics3.m34262b(this.request, ((MetaModifiedProxyRequest) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "MetaModifiedProxyRequest(request=" + this.request + ")";
        }

        public /* synthetic */ MetaModifiedProxyRequest(ProxyRequestInfo proxyRequestInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            ProxyRequestInfo proxyRequestInfo2;
            if ((i10 & 1) != 0) {
                proxyRequestInfo2 = new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null);
            } else {
                proxyRequestInfo2 = proxyRequestInfo;
            }
            this(proxyRequestInfo2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MetaModifiedProxyRequest(ProxyRequestInfo request) {
            super(null);
            Intrinsics3.m34267g(request, "request");
            this.request = request;
        }
    }

    /* JADX INFO: renamed from: G.h$n, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u008e\u0001\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b)\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b+\u0010\u0017R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010!\u001a\u0004\b'\u0010\u0017R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010!\u001a\u0004\b&\u0010\u0017R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010!\u001a\u0004\b3\u0010\u0017R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00068"}, m34209d2 = {"LG/h$n;", "LG/h;", "", "packageName", "Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;", "source", "originalCookieValue", "originalCookieName", "modifiedCookieValue", "modifiedCookieName", "", "Lcom/adguard/filter/NativeFilterRule;", "appliedRules", "requestUrl", "referrerUrl", "domain", "", "creationTime", "<init>", "(Ljava/lang/String;Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "a", "(Ljava/lang/String;Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)LG/h$n;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "j", "Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;", "m", "()Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;", "k", "l", "h", "g", "n", "f", "o", "[Lcom/adguard/filter/NativeFilterRule;", "c", "()[Lcom/adguard/filter/NativeFilterRule;", "p", "q", "r", "e", "s", "J", DateTokenConverter.CONVERTER_KEY, "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ModifiedCookie extends FilteringLogEvents {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final CookieModifiedEvent.CookieModifySource source;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final String originalCookieValue;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final String originalCookieName;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final String modifiedCookieValue;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final String modifiedCookieName;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final NativeFilterRule[] appliedRules;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final String requestUrl;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        public final String referrerUrl;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final String domain;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
        public final long creationTime;

        public ModifiedCookie() {
            this(null, null, null, null, null, null, null, null, null, null, 0L, 2047, null);
        }

        /* JADX INFO: renamed from: a */
        public final ModifiedCookie m3487a(String packageName, CookieModifiedEvent.CookieModifySource source, String originalCookieValue, String originalCookieName, String modifiedCookieValue, String modifiedCookieName, NativeFilterRule[] appliedRules, String requestUrl, String referrerUrl, String domain, long creationTime) {
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(originalCookieValue, "originalCookieValue");
            Intrinsics3.m34267g(originalCookieName, "originalCookieName");
            Intrinsics3.m34267g(modifiedCookieValue, "modifiedCookieValue");
            Intrinsics3.m34267g(modifiedCookieName, "modifiedCookieName");
            return new ModifiedCookie(packageName, source, originalCookieValue, originalCookieName, modifiedCookieValue, modifiedCookieName, appliedRules, requestUrl, referrerUrl, domain, creationTime);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final NativeFilterRule[] getAppliedRules() {
            return this.appliedRules;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModifiedCookie)) {
                return false;
            }
            ModifiedCookie modifiedCookie = (ModifiedCookie) other;
            return Intrinsics3.m34262b(this.packageName, modifiedCookie.packageName) && this.source == modifiedCookie.source && Intrinsics3.m34262b(this.originalCookieValue, modifiedCookie.originalCookieValue) && Intrinsics3.m34262b(this.originalCookieName, modifiedCookie.originalCookieName) && Intrinsics3.m34262b(this.modifiedCookieValue, modifiedCookie.modifiedCookieValue) && Intrinsics3.m34262b(this.modifiedCookieName, modifiedCookie.modifiedCookieName) && Intrinsics3.m34262b(this.appliedRules, modifiedCookie.appliedRules) && Intrinsics3.m34262b(this.requestUrl, modifiedCookie.requestUrl) && Intrinsics3.m34262b(this.referrerUrl, modifiedCookie.referrerUrl) && Intrinsics3.m34262b(this.domain, modifiedCookie.domain) && this.creationTime == modifiedCookie.creationTime;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getModifiedCookieName() {
            return this.modifiedCookieName;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getModifiedCookieValue() {
            return this.modifiedCookieValue;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getOriginalCookieName() {
            return this.originalCookieName;
        }

        public int hashCode() {
            int iHashCode = this.packageName.hashCode() * 31;
            CookieModifiedEvent.CookieModifySource cookieModifySource = this.source;
            int iHashCode2 = (((((((((iHashCode + (cookieModifySource == null ? 0 : cookieModifySource.hashCode())) * 31) + this.originalCookieValue.hashCode()) * 31) + this.originalCookieName.hashCode()) * 31) + this.modifiedCookieValue.hashCode()) * 31) + this.modifiedCookieName.hashCode()) * 31;
            NativeFilterRule[] nativeFilterRuleArr = this.appliedRules;
            int iHashCode3 = (iHashCode2 + (nativeFilterRuleArr == null ? 0 : Arrays.hashCode(nativeFilterRuleArr))) * 31;
            String str = this.requestUrl;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.referrerUrl;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.domain;
            return ((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + Long.hashCode(this.creationTime);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getOriginalCookieValue() {
            return this.originalCookieValue;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getReferrerUrl() {
            return this.referrerUrl;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getRequestUrl() {
            return this.requestUrl;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final CookieModifiedEvent.CookieModifySource getSource() {
            return this.source;
        }

        public String toString() {
            return "ModifiedCookie(packageName=" + this.packageName + ", source=" + this.source + ", originalCookieValue=" + this.originalCookieValue + ", originalCookieName=" + this.originalCookieName + ", modifiedCookieValue=" + this.modifiedCookieValue + ", modifiedCookieName=" + this.modifiedCookieName + ", appliedRules=" + Arrays.toString(this.appliedRules) + ", requestUrl=" + this.requestUrl + ", referrerUrl=" + this.referrerUrl + ", domain=" + this.domain + ", creationTime=" + this.creationTime + ")";
        }

        public /* synthetic */ ModifiedCookie(String str, CookieModifiedEvent.CookieModifySource cookieModifySource, String str2, String str3, String str4, String str5, NativeFilterRule[] nativeFilterRuleArr, String str6, String str7, String str8, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : cookieModifySource, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) == 0 ? str5 : "", (i10 & 64) != 0 ? null : nativeFilterRuleArr, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & 512) == 0 ? str8 : null, (i10 & 1024) != 0 ? 0L : j10);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModifiedCookie(String packageName, CookieModifiedEvent.CookieModifySource cookieModifySource, String originalCookieValue, String originalCookieName, String modifiedCookieValue, String modifiedCookieName, NativeFilterRule[] nativeFilterRuleArr, String str, String str2, String str3, long j10) {
            super(null);
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(originalCookieValue, "originalCookieValue");
            Intrinsics3.m34267g(originalCookieName, "originalCookieName");
            Intrinsics3.m34267g(modifiedCookieValue, "modifiedCookieValue");
            Intrinsics3.m34267g(modifiedCookieName, "modifiedCookieName");
            this.packageName = packageName;
            this.source = cookieModifySource;
            this.originalCookieValue = originalCookieValue;
            this.originalCookieName = originalCookieName;
            this.modifiedCookieValue = modifiedCookieValue;
            this.modifiedCookieName = modifiedCookieName;
            this.appliedRules = nativeFilterRuleArr;
            this.requestUrl = str;
            this.referrerUrl = str2;
            this.domain = str3;
            this.creationTime = j10;
        }
    }

    /* JADX INFO: renamed from: G.h$o */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m34209d2 = {"LG/h$o;", "LG/h;", "<init>", "()V", "LG/p;", "request", "c", "(LG/p;)LG/h$o;", "b", "()LG/p;", "Lcom/adguard/corelibs/proxy/RequestStatus;", "a", "()Lcom/adguard/corelibs/proxy/RequestStatus;", "coreStatus", "LG/h$b;", "LG/h$g;", "LG/h$j;", "LG/h$l;", "LG/h$m;", "LG/h$q;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class o extends FilteringLogEvents {
        public /* synthetic */ o(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract RequestStatus mo3363a();

        /* JADX INFO: renamed from: b */
        public abstract ProxyRequestInfo getRequest();

        /* JADX INFO: renamed from: c */
        public abstract o mo3365c(ProxyRequestInfo request);

        public o() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: G.h$p, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"LG/h$p;", "LG/h$k;", "LG/a;", "request", "<init>", "(LG/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LG/a;", "b", "()LG/a;", "Lcom/adguard/corelibs/proxy/RequestStatus;", "a", "()Lcom/adguard/corelibs/proxy/RequestStatus;", "coreStatus", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class RegularDnsRequest extends k {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final DnsRequestInfo request;

        /* JADX WARN: Multi-variable type inference failed */
        public RegularDnsRequest() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // p060G.FilteringLogEvents.k
        /* JADX INFO: renamed from: a */
        public RequestStatus mo3360a() {
            return RequestStatus.NONE;
        }

        @Override // p060G.FilteringLogEvents.k
        /* JADX INFO: renamed from: b, reason: from getter */
        public DnsRequestInfo getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RegularDnsRequest) && Intrinsics3.m34262b(this.request, ((RegularDnsRequest) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "RegularDnsRequest(request=" + this.request + ")";
        }

        public /* synthetic */ RegularDnsRequest(DnsRequestInfo dnsRequestInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new DnsRequestInfo(null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 2047, null) : dnsRequestInfo);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegularDnsRequest(DnsRequestInfo request) {
            super(null);
            Intrinsics3.m34267g(request, "request");
            this.request = request;
        }
    }

    /* JADX INFO: renamed from: G.h$q, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LG/h$q;", "LG/h$o;", "LG/p;", "request", "<init>", "(LG/p;)V", "c", "(LG/p;)LG/h$o;", DateTokenConverter.CONVERTER_KEY, "(LG/p;)LG/h$q;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LG/p;", "b", "()LG/p;", "Lcom/adguard/corelibs/proxy/RequestStatus;", "a", "()Lcom/adguard/corelibs/proxy/RequestStatus;", "coreStatus", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class RegularProxyRequest extends o {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX WARN: Multi-variable type inference failed */
        public RegularProxyRequest() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: a */
        public RequestStatus mo3363a() {
            return RequestStatus.NONE;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: b, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        @Override // p060G.FilteringLogEvents.o
        /* JADX INFO: renamed from: c */
        public o mo3365c(ProxyRequestInfo request) {
            Intrinsics3.m34267g(request, "request");
            return m3499d(request);
        }

        /* JADX INFO: renamed from: d */
        public final RegularProxyRequest m3499d(ProxyRequestInfo request) {
            Intrinsics3.m34267g(request, "request");
            return new RegularProxyRequest(request);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RegularProxyRequest) && Intrinsics3.m34262b(this.request, ((RegularProxyRequest) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "RegularProxyRequest(request=" + this.request + ")";
        }

        public /* synthetic */ RegularProxyRequest(ProxyRequestInfo proxyRequestInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            ProxyRequestInfo proxyRequestInfo2;
            if ((i10 & 1) != 0) {
                proxyRequestInfo2 = new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null);
            } else {
                proxyRequestInfo2 = proxyRequestInfo;
            }
            this(proxyRequestInfo2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegularProxyRequest(ProxyRequestInfo request) {
            super(null);
            Intrinsics3.m34267g(request, "request");
            this.request = request;
        }
    }

    /* JADX INFO: renamed from: G.h$r, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b\u001d\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010\u0014R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b \u00105¨\u00066"}, m34209d2 = {"LG/h$r;", "LG/h;", "", "packageName", "htmlElementName", "htmlElement", "Lcom/adguard/filter/NativeFilterRule;", "appliedRule", "blockedUrl", "requestUrl", "referrerUrl", "domain", "", "creationTime", "Ljava/util/EnumSet;", "Ld3/a;", "resourceTypes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/EnumSet;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "g", "j", "f", "k", "e", "l", "Lcom/adguard/filter/NativeFilterRule;", "a", "()Lcom/adguard/filter/NativeFilterRule;", "m", "b", "n", "o", "h", "p", DateTokenConverter.CONVERTER_KEY, "q", "J", "c", "()J", "r", "Ljava/util/EnumSet;", "()Ljava/util/EnumSet;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class RemovedHtmlElement extends FilteringLogEvents {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final String htmlElementName;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final String htmlElement;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final NativeFilterRule appliedRule;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final String blockedUrl;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final String requestUrl;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final String referrerUrl;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final String domain;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        public final long creationTime;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final EnumSet<ResourceType> resourceTypes;

        public RemovedHtmlElement() {
            this(null, null, null, null, null, null, null, null, 0L, null, 1023, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final NativeFilterRule getAppliedRule() {
            return this.appliedRule;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getBlockedUrl() {
            return this.blockedUrl;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getHtmlElement() {
            return this.htmlElement;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemovedHtmlElement)) {
                return false;
            }
            RemovedHtmlElement removedHtmlElement = (RemovedHtmlElement) other;
            return Intrinsics3.m34262b(this.packageName, removedHtmlElement.packageName) && Intrinsics3.m34262b(this.htmlElementName, removedHtmlElement.htmlElementName) && Intrinsics3.m34262b(this.htmlElement, removedHtmlElement.htmlElement) && Intrinsics3.m34262b(this.appliedRule, removedHtmlElement.appliedRule) && Intrinsics3.m34262b(this.blockedUrl, removedHtmlElement.blockedUrl) && Intrinsics3.m34262b(this.requestUrl, removedHtmlElement.requestUrl) && Intrinsics3.m34262b(this.referrerUrl, removedHtmlElement.referrerUrl) && Intrinsics3.m34262b(this.domain, removedHtmlElement.domain) && this.creationTime == removedHtmlElement.creationTime && Intrinsics3.m34262b(this.resourceTypes, removedHtmlElement.resourceTypes);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getHtmlElementName() {
            return this.htmlElementName;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getReferrerUrl() {
            return this.referrerUrl;
        }

        public int hashCode() {
            int iHashCode = ((((this.packageName.hashCode() * 31) + this.htmlElementName.hashCode()) * 31) + this.htmlElement.hashCode()) * 31;
            NativeFilterRule nativeFilterRule = this.appliedRule;
            int iHashCode2 = (iHashCode + (nativeFilterRule == null ? 0 : nativeFilterRule.hashCode())) * 31;
            String str = this.blockedUrl;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.requestUrl;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.referrerUrl;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.domain;
            int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Long.hashCode(this.creationTime)) * 31;
            EnumSet<ResourceType> enumSet = this.resourceTypes;
            return iHashCode6 + (enumSet != null ? enumSet.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getRequestUrl() {
            return this.requestUrl;
        }

        /* JADX INFO: renamed from: j */
        public final EnumSet<ResourceType> m3509j() {
            return this.resourceTypes;
        }

        public String toString() {
            return "RemovedHtmlElement(packageName=" + this.packageName + ", htmlElementName=" + this.htmlElementName + ", htmlElement=" + this.htmlElement + ", appliedRule=" + this.appliedRule + ", blockedUrl=" + this.blockedUrl + ", requestUrl=" + this.requestUrl + ", referrerUrl=" + this.referrerUrl + ", domain=" + this.domain + ", creationTime=" + this.creationTime + ", resourceTypes=" + this.resourceTypes + ")";
        }

        public /* synthetic */ RemovedHtmlElement(String str, String str2, String str3, NativeFilterRule nativeFilterRule, String str4, String str5, String str6, String str7, long j10, EnumSet enumSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) == 0 ? str3 : "", (i10 & 8) != 0 ? null : nativeFilterRule, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? 0L : j10, (i10 & 512) == 0 ? enumSet : null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemovedHtmlElement(String packageName, String htmlElementName, String htmlElement, NativeFilterRule nativeFilterRule, String str, String str2, String str3, String str4, long j10, EnumSet<ResourceType> enumSet) {
            super(null);
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(htmlElementName, "htmlElementName");
            Intrinsics3.m34267g(htmlElement, "htmlElement");
            this.packageName = packageName;
            this.htmlElementName = htmlElementName;
            this.htmlElement = htmlElement;
            this.appliedRule = nativeFilterRule;
            this.blockedUrl = str;
            this.requestUrl = str2;
            this.referrerUrl = str3;
            this.domain = str4;
            this.creationTime = j10;
            this.resourceTypes = enumSet;
        }
    }

    /* JADX INFO: renamed from: G.h$s, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b\u001b\u0010)R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u0010)¨\u00063"}, m34209d2 = {"LG/h$s;", "LG/h;", "", "packageName", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "requestUrl", "", "creationTime", "elapsedTime", "Lcom/adguard/filter/NativeFilterRule;", "appliedRule", "sent", "received", "<init>", "(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLcom/adguard/filter/NativeFilterRule;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "f", "j", "Ljava/net/InetSocketAddress;", "c", "()Ljava/net/InetSocketAddress;", "k", DateTokenConverter.CONVERTER_KEY, "l", "h", "m", "J", "b", "()J", "n", "e", "o", "Lcom/adguard/filter/NativeFilterRule;", "a", "()Lcom/adguard/filter/NativeFilterRule;", "p", "q", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class WhitelistedByNetworkRuleRequest extends FilteringLogEvents {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final InetSocketAddress destinationAddress;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final String domain;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final String requestUrl;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final long creationTime;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final long elapsedTime;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final NativeFilterRule appliedRule;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final long sent;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        public final long received;

        public WhitelistedByNetworkRuleRequest() {
            this(null, null, null, null, 0L, 0L, null, 0L, 0L, FrameMetricsAggregator.EVERY_DURATION, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final NativeFilterRule getAppliedRule() {
            return this.appliedRule;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final InetSocketAddress getDestinationAddress() {
            return this.destinationAddress;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getElapsedTime() {
            return this.elapsedTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WhitelistedByNetworkRuleRequest)) {
                return false;
            }
            WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest = (WhitelistedByNetworkRuleRequest) other;
            return Intrinsics3.m34262b(this.packageName, whitelistedByNetworkRuleRequest.packageName) && Intrinsics3.m34262b(this.destinationAddress, whitelistedByNetworkRuleRequest.destinationAddress) && Intrinsics3.m34262b(this.domain, whitelistedByNetworkRuleRequest.domain) && Intrinsics3.m34262b(this.requestUrl, whitelistedByNetworkRuleRequest.requestUrl) && this.creationTime == whitelistedByNetworkRuleRequest.creationTime && this.elapsedTime == whitelistedByNetworkRuleRequest.elapsedTime && Intrinsics3.m34262b(this.appliedRule, whitelistedByNetworkRuleRequest.appliedRule) && this.sent == whitelistedByNetworkRuleRequest.sent && this.received == whitelistedByNetworkRuleRequest.received;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final long getReceived() {
            return this.received;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getRequestUrl() {
            return this.requestUrl;
        }

        public int hashCode() {
            int iHashCode = this.packageName.hashCode() * 31;
            InetSocketAddress inetSocketAddress = this.destinationAddress;
            int iHashCode2 = (iHashCode + (inetSocketAddress == null ? 0 : inetSocketAddress.hashCode())) * 31;
            String str = this.domain;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.requestUrl;
            int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.creationTime)) * 31) + Long.hashCode(this.elapsedTime)) * 31;
            NativeFilterRule nativeFilterRule = this.appliedRule;
            return ((((iHashCode4 + (nativeFilterRule != null ? nativeFilterRule.hashCode() : 0)) * 31) + Long.hashCode(this.sent)) * 31) + Long.hashCode(this.received);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final long getSent() {
            return this.sent;
        }

        public String toString() {
            return "WhitelistedByNetworkRuleRequest(packageName=" + this.packageName + ", destinationAddress=" + this.destinationAddress + ", domain=" + this.domain + ", requestUrl=" + this.requestUrl + ", creationTime=" + this.creationTime + ", elapsedTime=" + this.elapsedTime + ", appliedRule=" + this.appliedRule + ", sent=" + this.sent + ", received=" + this.received + ")";
        }

        public /* synthetic */ WhitelistedByNetworkRuleRequest(String str, InetSocketAddress inetSocketAddress, String str2, String str3, long j10, long j11, NativeFilterRule nativeFilterRule, long j12, long j13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : inetSocketAddress, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? 0L : j10, (i10 & 32) != 0 ? 0L : j11, (i10 & 64) == 0 ? nativeFilterRule : null, (i10 & 128) != 0 ? 0L : j12, (i10 & 256) == 0 ? j13 : 0L);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WhitelistedByNetworkRuleRequest(String packageName, InetSocketAddress inetSocketAddress, String str, String str2, long j10, long j11, NativeFilterRule nativeFilterRule, long j12, long j13) {
            super(null);
            Intrinsics3.m34267g(packageName, "packageName");
            this.packageName = packageName;
            this.destinationAddress = inetSocketAddress;
            this.domain = str;
            this.requestUrl = str2;
            this.creationTime = j10;
            this.elapsedTime = j11;
            this.appliedRule = nativeFilterRule;
            this.sent = j12;
            this.received = j13;
        }
    }

    /* JADX INFO: renamed from: G.h$t */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<SerializedJsonView, Unit> {
        public t() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3519a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            FilteringLogEvents.INSTANCE.m3430J(view, ((RegularProxyRequest) FilteringLogEvents.this).getRequest());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3519a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$u */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: G.h$u$a */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "E", "Lc4/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/Enum;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, RequestFailedReason, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f2300e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3521a(SerializedJsonView arrayView, RequestFailedReason requestFailedReason) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                arrayView.mo13999g(requestFailedReason.name());
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, RequestFailedReason requestFailedReason) {
                m3521a(serializedJsonView, requestFailedReason);
                return Unit.f31232a;
            }
        }

        public u() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3520a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            FilteringLogEvents.INSTANCE.m3430J(view, ((FailedProxyRequest) FilteringLogEvents.this).getRequest());
            EnumSet<RequestFailedReason> enumSetM3484f = ((FailedProxyRequest) FilteringLogEvents.this).m3484f();
            if (enumSetM3484f == null) {
                return;
            }
            view.mo14000h("requestFailedReason", _Collections.m28194Z0(enumSetM3484f), a.f2300e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3520a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$v */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: G.h$v$a */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "E", "Lc4/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/Enum;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, ResourceType, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f2302e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3523a(SerializedJsonView arrayView, ResourceType resourceType) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                arrayView.mo13999g(resourceType.name());
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, ResourceType resourceType) {
                m3523a(serializedJsonView, resourceType);
                return Unit.f31232a;
            }
        }

        public v() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3522a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e("packageName", ((RemovedHtmlElement) FilteringLogEvents.this).getPackageName());
            view.mo13997e("htmlElementName", ((RemovedHtmlElement) FilteringLogEvents.this).getHtmlElementName());
            view.mo13997e("htmlElement", ((RemovedHtmlElement) FilteringLogEvents.this).getHtmlElement());
            FilteringLogEvents.INSTANCE.m3426F(view, "appliedRule", ((RemovedHtmlElement) FilteringLogEvents.this).getAppliedRule());
            String blockedUrl = ((RemovedHtmlElement) FilteringLogEvents.this).getBlockedUrl();
            if (blockedUrl != null) {
                view.mo13997e("blockedUrl", blockedUrl);
            }
            String requestUrl = ((RemovedHtmlElement) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo13997e("requestUrl", requestUrl);
            }
            String referrerUrl = ((RemovedHtmlElement) FilteringLogEvents.this).getReferrerUrl();
            if (referrerUrl != null) {
                view.mo13997e("referrerUrl", referrerUrl);
            }
            String domain = ((RemovedHtmlElement) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo13997e("domain", domain);
            }
            view.mo13998f("creationTime", Long.valueOf(((RemovedHtmlElement) FilteringLogEvents.this).getCreationTime()));
            EnumSet<ResourceType> enumSetM3509j = ((RemovedHtmlElement) FilteringLogEvents.this).m3509j();
            if (enumSetM3509j == null) {
                return;
            }
            view.mo14000h("resourceTypes", _Collections.m28194Z0(enumSetM3509j), a.f2302e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3522a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$w */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements Function1<SerializedJsonView, Unit> {
        public w() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3524a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e("packageName", ((ModifiedCookie) FilteringLogEvents.this).getPackageName());
            CookieModifiedEvent.CookieModifySource source = ((ModifiedCookie) FilteringLogEvents.this).getSource();
            if (source != null) {
                view.mo13997e("source", source.name());
            }
            view.mo13997e("originalCookieValue", ((ModifiedCookie) FilteringLogEvents.this).getOriginalCookieValue());
            view.mo13997e("originalCookieName", ((ModifiedCookie) FilteringLogEvents.this).getOriginalCookieName());
            view.mo13997e("modifiedCookieValue", ((ModifiedCookie) FilteringLogEvents.this).getModifiedCookieValue());
            view.mo13997e("modifiedCookieName", ((ModifiedCookie) FilteringLogEvents.this).getModifiedCookieName());
            FilteringLogEvents.INSTANCE.m3427G(view, "appliedRules", ((ModifiedCookie) FilteringLogEvents.this).getAppliedRules());
            String requestUrl = ((ModifiedCookie) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo13997e("requestUrl", requestUrl);
            }
            String referrerUrl = ((ModifiedCookie) FilteringLogEvents.this).getReferrerUrl();
            if (referrerUrl != null) {
                view.mo13997e("referrerUrl", referrerUrl);
            }
            String domain = ((ModifiedCookie) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo13997e("domain", domain);
            }
            view.mo13998f("creationTime", Long.valueOf(((ModifiedCookie) FilteringLogEvents.this).getCreationTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3524a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$x */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements Function1<SerializedJsonView, Unit> {
        public x() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3525a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Companion companion = FilteringLogEvents.INSTANCE;
            companion.m3425E(view, ((BlockedDnsRequest) FilteringLogEvents.this).getRequest());
            companion.m3429I(view, "rules", ((BlockedDnsRequest) FilteringLogEvents.this).mo3362c());
            view.mo13997e("blockingReason", ((BlockedDnsRequest) FilteringLogEvents.this).getBlockingReason().name());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3525a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$y */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements Function1<SerializedJsonView, Unit> {
        public y() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3526a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Companion companion = FilteringLogEvents.INSTANCE;
            companion.m3425E(view, ((AllowedDnsRequest) FilteringLogEvents.this).getRequest());
            companion.m3429I(view, "rules", ((AllowedDnsRequest) FilteringLogEvents.this).mo3362c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3526a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.h$z */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements Function1<SerializedJsonView, Unit> {
        public z() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m3527a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            FilteringLogEvents.INSTANCE.m3425E(view, ((RegularDnsRequest) FilteringLogEvents.this).getRequest());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3527a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    public FilteringLogEvents() {
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        if (this instanceof BlockedByFirewallRequest) {
            view.mo13994b("blockedByFirewallRequest", new A());
            return;
        }
        if (this instanceof BlockedByNetworkRuleRequest) {
            view.mo13994b("blockedByNetworkRuleRequest", new B());
            return;
        }
        if (this instanceof BlockedGQuicRequest) {
            view.mo13994b("blockedGQuicRequest", new C());
            return;
        }
        if (this instanceof BypassedRequest) {
            view.mo13994b("bypassedRequest", new D());
            return;
        }
        if (this instanceof WhitelistedByNetworkRuleRequest) {
            view.mo13994b("whitelistedByNetworkRuleRequest", new E());
            return;
        }
        if (this instanceof BlockedProxyRequest) {
            view.mo13994b("blockedProxyRequest", new F());
            return;
        }
        if (this instanceof AllowedProxyRequest) {
            view.mo13994b("allowedProxyRequest", new G());
            return;
        }
        if (this instanceof MetaModifiedProxyRequest) {
            view.mo13994b("metaModifiedProxyRequest", new H());
            return;
        }
        if (this instanceof ContentModifiedProxyRequest) {
            view.mo13994b("contentModifiedProxyRequest", new I());
            return;
        }
        if (this instanceof RegularProxyRequest) {
            view.mo13994b("regularProxyRequest", new t());
            return;
        }
        if (this instanceof FailedProxyRequest) {
            view.mo13994b("failedProxyRequest", new u());
            return;
        }
        if (this instanceof RemovedHtmlElement) {
            view.mo13994b("removedHtmlElement", new v());
            return;
        }
        if (this instanceof ModifiedCookie) {
            view.mo13994b("modifiedCookie", new w());
            return;
        }
        if (this instanceof BlockedDnsRequest) {
            view.mo13994b("blockedDnsRequest", new x());
        } else if (this instanceof AllowedDnsRequest) {
            view.mo13994b("allowedDnsRequest", new y());
        } else if (this instanceof RegularDnsRequest) {
            view.mo13994b("regularDnsRequest", new z());
        }
    }

    public /* synthetic */ FilteringLogEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
