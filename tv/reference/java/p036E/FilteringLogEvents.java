package p036E;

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
import p045F.AbstractC0338w;
import p197V7.StringNumberConversions;
import p197V7.StringsJVM;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p332i2.ResourceType;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Maps2;
import p386n6._Arrays;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E.h, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogEvents.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \t2\u00020\u0001:\u0013\n\u000b\f\r\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\t\u001c\u001d\u001e\u001f !\"#$¨\u0006%"}, m19802d2 = {"LE/h;", "La3/b;", "<init>", "()V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "LE/h$c;", "LE/h$d;", "LE/h$f;", "LE/h$h;", "LE/h$k;", "LE/h$n;", "LE/h$o;", "LE/h$r;", "LE/h$s;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class FilteringLogEvents implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E.h$A */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class A extends Lambda implements Function1<SerializedJsonView, Unit> {
        public A() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m854a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10236b("packageName", ((BlockedByFirewallRequest) FilteringLogEvents.this).getPackageName());
            FilteringLogEvents.INSTANCE.m928H(view, "destinationAddress", ((BlockedByFirewallRequest) FilteringLogEvents.this).getDestinationAddress());
            String domain = ((BlockedByFirewallRequest) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo10236b("domain", domain);
            }
            view.mo10237c("creationTime", Long.valueOf(((BlockedByFirewallRequest) FilteringLogEvents.this).getCreationTime()));
            view.mo10237c("elapsedTime", Long.valueOf(((BlockedByFirewallRequest) FilteringLogEvents.this).getElapsedTime()));
            String requestUrl = ((BlockedByFirewallRequest) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo10236b("requestUrl", requestUrl);
            }
            AbstractC0338w firewallBlockingStrategy = ((BlockedByFirewallRequest) FilteringLogEvents.this).getFirewallBlockingStrategy();
            if (firewallBlockingStrategy != null) {
                view.mo10248n("firewallBlockingStrategy", firewallBlockingStrategy);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m854a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$B */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class B extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: E.h$B$a */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", "E", "Lf3/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/Enum;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, RequestBlockedReason, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f680e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m856a(SerializedJsonView arrayView, RequestBlockedReason requestBlockedReason) {
                Intrinsics.m19859f(arrayView, "arrayView");
                arrayView.mo10238d(requestBlockedReason.name());
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, RequestBlockedReason requestBlockedReason) {
                m856a(serializedJsonView, requestBlockedReason);
                return Unit.f18551a;
            }
        }

        public B() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m855a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10236b("packageName", ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getPackageName());
            Companion companion = FilteringLogEvents.INSTANCE;
            companion.m928H(view, "destinationAddress", ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getDestinationAddress());
            String domain = ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo10236b("domain", domain);
            }
            String requestUrl = ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo10236b("requestUrl", requestUrl);
            }
            view.mo10237c("creationTime", Long.valueOf(((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getCreationTime()));
            view.mo10237c("elapsedTime", Long.valueOf(((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getElapsedTime()));
            companion.m926F(view, "appliedRule", ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).getAppliedRule());
            EnumSet<RequestBlockedReason> enumSetM881g = ((BlockedByNetworkRuleRequest) FilteringLogEvents.this).m881g();
            if (enumSetM881g == null) {
                return;
            }
            view.mo10239e("requestBlockedReason", _Collections.m21902Z0(enumSetM881g), a.f680e);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m855a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$C */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C extends Lambda implements Function1<SerializedJsonView, Unit> {
        public C() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m857a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10236b("packageName", ((BlockedGQuicRequest) FilteringLogEvents.this).getPackageName());
            FilteringLogEvents.INSTANCE.m928H(view, "destinationAddress", ((BlockedGQuicRequest) FilteringLogEvents.this).getDestinationAddress());
            String domain = ((BlockedGQuicRequest) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo10236b("domain", domain);
            }
            String requestUrl = ((BlockedGQuicRequest) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo10236b("requestUrl", requestUrl);
            }
            view.mo10237c("creationTime", Long.valueOf(((BlockedGQuicRequest) FilteringLogEvents.this).getCreationTime()));
            view.mo10237c("elapsedTime", Long.valueOf(((BlockedGQuicRequest) FilteringLogEvents.this).getElapsedTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m857a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$D */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class D extends Lambda implements Function1<SerializedJsonView, Unit> {
        public D() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m858a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10236b("packageName", ((BypassedRequest) FilteringLogEvents.this).getPackageName());
            view.mo10237c("creationTime", Long.valueOf(((BypassedRequest) FilteringLogEvents.this).getCreationTime()));
            view.mo10237c("elapsedTime", Long.valueOf(((BypassedRequest) FilteringLogEvents.this).getElapsedTime()));
            FilteringLogEvents.INSTANCE.m928H(view, "destinationAddress", ((BypassedRequest) FilteringLogEvents.this).getDestinationAddress());
            String domain = ((BypassedRequest) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo10236b("domain", domain);
            }
            String requestUrl = ((BypassedRequest) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo10236b("requestUrl", requestUrl);
            }
            view.mo10237c("sent", Long.valueOf(((BypassedRequest) FilteringLogEvents.this).getSent()));
            view.mo10237c("received", Long.valueOf(((BypassedRequest) FilteringLogEvents.this).getReceived()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m858a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$E */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class E extends Lambda implements Function1<SerializedJsonView, Unit> {
        public E() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m859a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10236b("packageName", ((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getPackageName());
            Companion companion = FilteringLogEvents.INSTANCE;
            companion.m928H(view, "destinationAddress", ((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getDestinationAddress());
            String domain = ((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo10236b("domain", domain);
            }
            String requestUrl = ((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo10236b("requestUrl", requestUrl);
            }
            view.mo10237c("creationTime", Long.valueOf(((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getCreationTime()));
            view.mo10237c("elapsedTime", Long.valueOf(((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getElapsedTime()));
            companion.m926F(view, "appliedRule", ((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getAppliedRule());
            view.mo10237c("sent", Long.valueOf(((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getSent()));
            view.mo10237c("received", Long.valueOf(((WhitelistedByNetworkRuleRequest) FilteringLogEvents.this).getReceived()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m859a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$F */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class F extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: E.h$F$a */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", "E", "Lf3/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/Enum;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, RequestBlockedReason, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f685e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m861a(SerializedJsonView arrayView, RequestBlockedReason requestBlockedReason) {
                Intrinsics.m19859f(arrayView, "arrayView");
                arrayView.mo10238d(requestBlockedReason.name());
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, RequestBlockedReason requestBlockedReason) {
                m861a(serializedJsonView, requestBlockedReason);
                return Unit.f18551a;
            }
        }

        public F() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m860a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            FilteringLogEvents.INSTANCE.m930J(view, ((BlockedProxyRequest) FilteringLogEvents.this).getRequest());
            EnumSet<RequestBlockedReason> enumSetM893b = ((BlockedProxyRequest) FilteringLogEvents.this).m893b();
            if (enumSetM893b != null) {
                view.mo10239e("requestBlockedReason", _Collections.m21902Z0(enumSetM893b), a.f685e);
            }
            view.mo10246l("requestBlockedByBrowsingSecurityModule", Boolean.valueOf(((BlockedProxyRequest) FilteringLogEvents.this).getBlockedByBrowsingSecurity()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m860a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$G */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class G extends Lambda implements Function1<SerializedJsonView, Unit> {
        public G() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m862a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            FilteringLogEvents.INSTANCE.m930J(view, ((AllowedProxyRequest) FilteringLogEvents.this).getRequest());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m862a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$H */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class H extends Lambda implements Function1<SerializedJsonView, Unit> {
        public H() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m863a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            FilteringLogEvents.INSTANCE.m930J(view, ((MetaModifiedProxyRequest) FilteringLogEvents.this).getRequest());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m863a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$I */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class I extends Lambda implements Function1<SerializedJsonView, Unit> {
        public I() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m864a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            FilteringLogEvents.INSTANCE.m930J(view, ((ContentModifiedProxyRequest) FilteringLogEvents.this).getRequest());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m864a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$a, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R.\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m19802d2 = {"LE/h$a;", "LE/h$k;", "LE/a;", "request", "", "", "", "", "rules", "<init>", "(LE/a;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LE/a;", "a", "()LE/a;", "j", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class AllowedDnsRequest extends k {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final DnsRequestInfo request;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final Map<Integer, List<String>> rules;

        /* JADX WARN: Multi-variable type inference failed */
        public AllowedDnsRequest() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public DnsRequestInfo getRequest() {
            return this.request;
        }

        /* JADX INFO: renamed from: b */
        public Map<Integer, List<String>> m866b() {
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
            return Intrinsics.m19854a(this.request, allowedDnsRequest.request) && Intrinsics.m19854a(this.rules, allowedDnsRequest.rules);
        }

        public int hashCode() {
            int iHashCode = this.request.hashCode() * 31;
            Map<Integer, List<String>> map = this.rules;
            return iHashCode + (map == null ? 0 : map.hashCode());
        }

        public String toString() {
            return "AllowedDnsRequest(request=" + this.request + ", rules=" + this.rules + ")";
        }

        public /* synthetic */ AllowedDnsRequest(DnsRequestInfo dnsRequestInfo, Map map, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? new DnsRequestInfo(null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 2047, null) : dnsRequestInfo, (i9 & 2) != 0 ? null : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AllowedDnsRequest(DnsRequestInfo request, Map<Integer, ? extends List<String>> map) {
            super(null);
            Intrinsics.m19859f(request, "request");
            this.request = request;
            this.rules = map;
        }
    }

    /* JADX INFO: renamed from: E.h$b, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"LE/h$b;", "LE/h$o;", "LE/n;", "request", "<init>", "(LE/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LE/n;", "a", "()LE/n;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class AllowedProxyRequest extends o {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX WARN: Multi-variable type inference failed */
        public AllowedProxyRequest() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AllowedProxyRequest) && Intrinsics.m19854a(this.request, ((AllowedProxyRequest) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "AllowedProxyRequest(request=" + this.request + ")";
        }

        public /* synthetic */ AllowedProxyRequest(ProxyRequestInfo proxyRequestInfo, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            ProxyRequestInfo proxyRequestInfo2;
            if ((i9 & 1) != 0) {
                proxyRequestInfo2 = new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null);
            } else {
                proxyRequestInfo2 = proxyRequestInfo;
            }
            this(proxyRequestInfo2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AllowedProxyRequest(ProxyRequestInfo request) {
            super(null);
            Intrinsics.m19859f(request, "request");
            this.request = request;
        }
    }

    /* JADX INFO: renamed from: E.h$c, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, m19802d2 = {"LE/h$c;", "LE/h;", "", "packageName", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "requestUrl", "", "creationTime", "elapsedTime", "LF/w;", "firewallBlockingStrategy", "<init>", "(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLF/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "f", "j", "Ljava/net/InetSocketAddress;", "b", "()Ljava/net/InetSocketAddress;", "k", "c", "l", "g", "m", "J", "a", "()J", "n", DateTokenConverter.CONVERTER_KEY, "o", "LF/w;", "e", "()LF/w;", "setFirewallBlockingStrategy", "(LF/w;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
        public AbstractC0338w firewallBlockingStrategy;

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
        public final AbstractC0338w getFirewallBlockingStrategy() {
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
            return Intrinsics.m19854a(this.packageName, blockedByFirewallRequest.packageName) && Intrinsics.m19854a(this.destinationAddress, blockedByFirewallRequest.destinationAddress) && Intrinsics.m19854a(this.domain, blockedByFirewallRequest.domain) && Intrinsics.m19854a(this.requestUrl, blockedByFirewallRequest.requestUrl) && this.creationTime == blockedByFirewallRequest.creationTime && this.elapsedTime == blockedByFirewallRequest.elapsedTime && Intrinsics.m19854a(this.firewallBlockingStrategy, blockedByFirewallRequest.firewallBlockingStrategy);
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
            AbstractC0338w abstractC0338w = this.firewallBlockingStrategy;
            return iHashCode4 + (abstractC0338w != null ? abstractC0338w.hashCode() : 0);
        }

        public String toString() {
            return "BlockedByFirewallRequest(packageName=" + this.packageName + ", destinationAddress=" + this.destinationAddress + ", domain=" + this.domain + ", requestUrl=" + this.requestUrl + ", creationTime=" + this.creationTime + ", elapsedTime=" + this.elapsedTime + ", firewallBlockingStrategy=" + this.firewallBlockingStrategy + ")";
        }

        public /* synthetic */ BlockedByFirewallRequest(String str, InetSocketAddress inetSocketAddress, String str2, String str3, long j9, long j10, AbstractC0338w abstractC0338w, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? null : inetSocketAddress, (i9 & 4) != 0 ? null : str2, (i9 & 8) != 0 ? null : str3, (i9 & 16) != 0 ? 0L : j9, (i9 & 32) == 0 ? j10 : 0L, (i9 & 64) == 0 ? abstractC0338w : null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlockedByFirewallRequest(String packageName, InetSocketAddress inetSocketAddress, String str, String str2, long j9, long j10, AbstractC0338w abstractC0338w) {
            super(null);
            Intrinsics.m19859f(packageName, "packageName");
            this.packageName = packageName;
            this.destinationAddress = inetSocketAddress;
            this.domain = str;
            this.requestUrl = str2;
            this.creationTime = j9;
            this.elapsedTime = j10;
            this.firewallBlockingStrategy = abstractC0338w;
        }
    }

    /* JADX INFO: renamed from: E.h$d, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00065"}, m19802d2 = {"LE/h$d;", "LE/h;", "", "packageName", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "requestUrl", "", "creationTime", "elapsedTime", "Lcom/adguard/filter/NativeFilterRule;", "appliedRule", "Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/RequestBlockedReason;", "requestBlockedReason", "<init>", "(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLcom/adguard/filter/NativeFilterRule;Ljava/util/EnumSet;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "f", "j", "Ljava/net/InetSocketAddress;", "c", "()Ljava/net/InetSocketAddress;", "k", DateTokenConverter.CONVERTER_KEY, "l", "h", "m", "J", "b", "()J", "n", "e", "o", "Lcom/adguard/filter/NativeFilterRule;", "a", "()Lcom/adguard/filter/NativeFilterRule;", "p", "Ljava/util/EnumSet;", "g", "()Ljava/util/EnumSet;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
            return Intrinsics.m19854a(this.packageName, blockedByNetworkRuleRequest.packageName) && Intrinsics.m19854a(this.destinationAddress, blockedByNetworkRuleRequest.destinationAddress) && Intrinsics.m19854a(this.domain, blockedByNetworkRuleRequest.domain) && Intrinsics.m19854a(this.requestUrl, blockedByNetworkRuleRequest.requestUrl) && this.creationTime == blockedByNetworkRuleRequest.creationTime && this.elapsedTime == blockedByNetworkRuleRequest.elapsedTime && Intrinsics.m19854a(this.appliedRule, blockedByNetworkRuleRequest.appliedRule) && Intrinsics.m19854a(this.requestBlockedReason, blockedByNetworkRuleRequest.requestBlockedReason);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: g */
        public final EnumSet<RequestBlockedReason> m881g() {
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

        public /* synthetic */ BlockedByNetworkRuleRequest(String str, InetSocketAddress inetSocketAddress, String str2, String str3, long j9, long j10, NativeFilterRule nativeFilterRule, EnumSet enumSet, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? null : inetSocketAddress, (i9 & 4) != 0 ? null : str2, (i9 & 8) != 0 ? null : str3, (i9 & 16) != 0 ? 0L : j9, (i9 & 32) == 0 ? j10 : 0L, (i9 & 64) != 0 ? null : nativeFilterRule, (i9 & 128) == 0 ? enumSet : null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlockedByNetworkRuleRequest(String packageName, InetSocketAddress inetSocketAddress, String str, String str2, long j9, long j10, NativeFilterRule nativeFilterRule, EnumSet<RequestBlockedReason> enumSet) {
            super(null);
            Intrinsics.m19859f(packageName, "packageName");
            this.packageName = packageName;
            this.destinationAddress = inetSocketAddress;
            this.domain = str;
            this.requestUrl = str2;
            this.creationTime = j9;
            this.elapsedTime = j10;
            this.appliedRule = nativeFilterRule;
            this.requestBlockedReason = enumSet;
        }
    }

    /* JADX INFO: renamed from: E.h$e, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R.\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m19802d2 = {"LE/h$e;", "LE/h$k;", "LE/a;", "request", "", "", "", "", "rules", "Lcom/adguard/dnslibs/proxy/DnsBlockingReason;", "blockingReason", "<init>", "(LE/a;Ljava/util/Map;Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LE/a;", "b", "()LE/a;", "j", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "k", "Lcom/adguard/dnslibs/proxy/DnsBlockingReason;", "a", "()Lcom/adguard/dnslibs/proxy/DnsBlockingReason;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DnsBlockingReason getBlockingReason() {
            return this.blockingReason;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public DnsRequestInfo getRequest() {
            return this.request;
        }

        /* JADX INFO: renamed from: c */
        public Map<Integer, List<String>> m885c() {
            return this.rules;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockedDnsRequest)) {
                return false;
            }
            BlockedDnsRequest blockedDnsRequest = (BlockedDnsRequest) other;
            return Intrinsics.m19854a(this.request, blockedDnsRequest.request) && Intrinsics.m19854a(this.rules, blockedDnsRequest.rules) && this.blockingReason == blockedDnsRequest.blockingReason;
        }

        public int hashCode() {
            int iHashCode = this.request.hashCode() * 31;
            Map<Integer, List<String>> map = this.rules;
            return ((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.blockingReason.hashCode();
        }

        public String toString() {
            return "BlockedDnsRequest(request=" + this.request + ", rules=" + this.rules + ", blockingReason=" + this.blockingReason + ")";
        }

        public /* synthetic */ BlockedDnsRequest(DnsRequestInfo dnsRequestInfo, Map map, DnsBlockingReason dnsBlockingReason, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? new DnsRequestInfo(null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 2047, null) : dnsRequestInfo, (i9 & 2) != 0 ? null : map, (i9 & 4) != 0 ? DnsBlockingReason.NONE : dnsBlockingReason);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BlockedDnsRequest(DnsRequestInfo request, Map<Integer, ? extends List<String>> map, DnsBlockingReason blockingReason) {
            super(null);
            Intrinsics.m19859f(request, "request");
            Intrinsics.m19859f(blockingReason, "blockingReason");
            this.request = request;
            this.rules = map;
            this.blockingReason = blockingReason;
        }
    }

    /* JADX INFO: renamed from: E.h$f, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u000eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%¨\u0006("}, m19802d2 = {"LE/h$f;", "LE/h;", "", "packageName", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "requestUrl", "", "creationTime", "elapsedTime", "<init>", "(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "e", "j", "Ljava/net/InetSocketAddress;", "b", "()Ljava/net/InetSocketAddress;", "k", "c", "l", "f", "m", "J", "a", "()J", "n", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
            return Intrinsics.m19854a(this.packageName, blockedGQuicRequest.packageName) && Intrinsics.m19854a(this.destinationAddress, blockedGQuicRequest.destinationAddress) && Intrinsics.m19854a(this.domain, blockedGQuicRequest.domain) && Intrinsics.m19854a(this.requestUrl, blockedGQuicRequest.requestUrl) && this.creationTime == blockedGQuicRequest.creationTime && this.elapsedTime == blockedGQuicRequest.elapsedTime;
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

        public /* synthetic */ BlockedGQuicRequest(String str, InetSocketAddress inetSocketAddress, String str2, String str3, long j9, long j10, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? null : inetSocketAddress, (i9 & 4) != 0 ? null : str2, (i9 & 8) == 0 ? str3 : null, (i9 & 16) != 0 ? 0L : j9, (i9 & 32) == 0 ? j10 : 0L);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlockedGQuicRequest(String packageName, InetSocketAddress inetSocketAddress, String str, String str2, long j9, long j10) {
            super(null);
            Intrinsics.m19859f(packageName, "packageName");
            this.packageName = packageName;
            this.destinationAddress = inetSocketAddress;
            this.domain = str;
            this.requestUrl = str2;
            this.creationTime = j9;
            this.elapsedTime = j10;
        }
    }

    /* JADX INFO: renamed from: E.h$g, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001\u001fB-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m19802d2 = {"LE/h$g;", "LE/h$o;", "LE/n;", "request", "Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/RequestBlockedReason;", "blockedReasons", "", "blockedByBrowsingSecurity", "<init>", "(LE/n;Ljava/util/EnumSet;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LE/n;", "c", "()LE/n;", "j", "Ljava/util/EnumSet;", "b", "()Ljava/util/EnumSet;", "k", "Z", "a", "()Z", "l", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class BlockedProxyRequest extends o {

        /* JADX INFO: renamed from: m */
        public static final EnumSet<RequestBlockedReason> f717m;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final EnumSet<RequestBlockedReason> blockedReasons;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final boolean blockedByBrowsingSecurity;

        static {
            EnumSet<RequestBlockedReason> enumSetOf = EnumSet.of(RequestBlockedReason.HTTP3_DISABLED, RequestBlockedReason.ESTABLISHED_QUIC, RequestBlockedReason.APP_REJECTED);
            Intrinsics.m19858e(enumSetOf, "of(...)");
            f717m = enumSetOf;
        }

        public BlockedProxyRequest() {
            this(null, null, false, 7, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getBlockedByBrowsingSecurity() {
            return this.blockedByBrowsingSecurity;
        }

        /* JADX INFO: renamed from: b */
        public final EnumSet<RequestBlockedReason> m893b() {
            return this.blockedReasons;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockedProxyRequest)) {
                return false;
            }
            BlockedProxyRequest blockedProxyRequest = (BlockedProxyRequest) other;
            return Intrinsics.m19854a(this.request, blockedProxyRequest.request) && Intrinsics.m19854a(this.blockedReasons, blockedProxyRequest.blockedReasons) && this.blockedByBrowsingSecurity == blockedProxyRequest.blockedByBrowsingSecurity;
        }

        public int hashCode() {
            int iHashCode = this.request.hashCode() * 31;
            EnumSet<RequestBlockedReason> enumSet = this.blockedReasons;
            return ((iHashCode + (enumSet == null ? 0 : enumSet.hashCode())) * 31) + Boolean.hashCode(this.blockedByBrowsingSecurity);
        }

        public String toString() {
            return "BlockedProxyRequest(request=" + this.request + ", blockedReasons=" + this.blockedReasons + ", blockedByBrowsingSecurity=" + this.blockedByBrowsingSecurity + ")";
        }

        public /* synthetic */ BlockedProxyRequest(ProxyRequestInfo proxyRequestInfo, EnumSet enumSet, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null) : proxyRequestInfo, (i9 & 2) != 0 ? null : enumSet, (i9 & 4) != 0 ? false : z9);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlockedProxyRequest(ProxyRequestInfo request, EnumSet<RequestBlockedReason> enumSet, boolean z9) {
            super(null);
            Intrinsics.m19859f(request, "request");
            this.request = request;
            this.blockedReasons = enumSet;
            this.blockedByBrowsingSecurity = z9;
        }
    }

    /* JADX INFO: renamed from: E.h$h, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b-\u0010\u001f¨\u0006."}, m19802d2 = {"LE/h$h;", "LE/h;", "", "packageName", "", "creationTime", "elapsedTime", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "requestUrl", "sent", "received", "<init>", "(Ljava/lang/String;JJLjava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "e", "j", "J", "a", "()J", "k", DateTokenConverter.CONVERTER_KEY, "l", "Ljava/net/InetSocketAddress;", "b", "()Ljava/net/InetSocketAddress;", "m", "c", "n", "g", "o", "h", "p", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
            return Intrinsics.m19854a(this.packageName, bypassedRequest.packageName) && this.creationTime == bypassedRequest.creationTime && this.elapsedTime == bypassedRequest.elapsedTime && Intrinsics.m19854a(this.destinationAddress, bypassedRequest.destinationAddress) && Intrinsics.m19854a(this.domain, bypassedRequest.domain) && Intrinsics.m19854a(this.requestUrl, bypassedRequest.requestUrl) && this.sent == bypassedRequest.sent && this.received == bypassedRequest.received;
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

        public /* synthetic */ BypassedRequest(String str, long j9, long j10, InetSocketAddress inetSocketAddress, String str2, String str3, long j11, long j12, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? 0L : j9, (i9 & 4) != 0 ? 0L : j10, (i9 & 8) != 0 ? null : inetSocketAddress, (i9 & 16) != 0 ? null : str2, (i9 & 32) == 0 ? str3 : null, (i9 & 64) != 0 ? 0L : j11, (i9 & 128) == 0 ? j12 : 0L);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BypassedRequest(String packageName, long j9, long j10, InetSocketAddress inetSocketAddress, String str, String str2, long j11, long j12) {
            super(null);
            Intrinsics.m19859f(packageName, "packageName");
            this.packageName = packageName;
            this.creationTime = j9;
            this.elapsedTime = j10;
            this.destinationAddress = inetSocketAddress;
            this.domain = str;
            this.requestUrl = str2;
            this.sent = j11;
            this.received = j12;
        }
    }

    /* JADX INFO: renamed from: E.h$i, reason: case insensitive filesystem and from kotlin metadata */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010!\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010/J;\u00105\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u001c2\u001a\u00104\u001a\u0016\u0012\u0004\u0012\u000202\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c03\u0018\u000101H\u0002¢\u0006\u0004\b5\u00106J3\u00107\u001a\u0016\u0012\u0004\u0012\u000202\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c03\u0018\u0001012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b7\u00108J)\u0010:\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u0004\u0018\u0001092\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b<\u0010=J)\u0010@\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ!\u0010B\u001a\u0004\u0018\u00010>2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bB\u0010CJ/\u0010F\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010DH\u0002¢\u0006\u0004\bF\u0010GJ'\u0010H\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010D2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bH\u0010IJ\u0019\u0010K\u001a\u0004\u0018\u00010>2\u0006\u0010J\u001a\u00020\u0005H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020M2\u0006\u0010J\u001a\u00020\u0005H\u0002¢\u0006\u0004\bN\u0010O¨\u0006P"}, m19802d2 = {"LE/h$i;", "La3/a;", "LE/h;", "<init>", "()V", "Lf3/a;", "view", "u", "(Lf3/a;)LE/h;", "LE/h$g;", "M", "(Lf3/a;)LE/h$g;", "LE/h$l;", "N", "(Lf3/a;)LE/h$l;", "LE/h$o;", "P", "(Lf3/a;)LE/h$o;", "LE/h$e;", "L", "(Lf3/a;)LE/h$e;", "LE/h$a;", "K", "(Lf3/a;)LE/h$a;", "LE/h$k;", "O", "(Lf3/a;)LE/h$k;", "Lf3/b;", "", Action.KEY_ATTRIBUTE, "Ljava/net/InetSocketAddress;", "value", "Lm6/E;", "H", "(Lf3/b;Ljava/lang/String;Ljava/net/InetSocketAddress;)V", "z", "(Lf3/a;Ljava/lang/String;)Ljava/net/InetSocketAddress;", "LE/n;", "info", "J", "(Lf3/b;LE/n;)V", "C", "(Lf3/a;)LE/n;", "LE/a;", "E", "(Lf3/b;LE/a;)V", "w", "(Lf3/a;)LE/a;", "stringKey", "", "", "", "map", "I", "(Lf3/b;Ljava/lang/String;Ljava/util/Map;)V", "A", "(Lf3/a;Ljava/lang/String;)Ljava/util/Map;", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "D", "(Lf3/b;Ljava/lang/String;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)V", "v", "(Lf3/a;Ljava/lang/String;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "Lcom/adguard/filter/NativeFilterRule;", "rule", "F", "(Lf3/b;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;)V", "x", "(Lf3/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;", "", "rules", "G", "(Lf3/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V", "y", "(Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;", "ruleView", "t", "(Lf3/a;)Lcom/adguard/filter/NativeFilterRule;", "Lcom/adguard/filter/NativeFilterRule$RuleType;", "B", "(Lf3/a;)Lcom/adguard/filter/NativeFilterRule$RuleType;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FilteringLogEvents> {

        /* JADX INFO: renamed from: E.h$i$A */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "Lcom/adguard/filter/NativeFilterRule;", "item", "Lm6/E;", "a", "(Lf3/b;Lcom/adguard/filter/NativeFilterRule;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class A extends Lambda implements Function2<SerializedJsonView, NativeFilterRule, Unit> {

            /* JADX INFO: renamed from: e */
            public static final A f729e = new A();

            /* JADX INFO: renamed from: E.h$i$A$a */
            /* JADX INFO: compiled from: FilteringLogEvents.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "ruleView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ NativeFilterRule f730e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(NativeFilterRule nativeFilterRule) {
                    super(1);
                    this.f730e = nativeFilterRule;
                }

                /* JADX INFO: renamed from: a */
                public final void m945a(SerializedJsonView ruleView) {
                    String strName;
                    Intrinsics.m19859f(ruleView, "ruleView");
                    NativeFilterRule.RuleType ruleType = this.f730e.type;
                    if (ruleType == null || (strName = ruleType.name()) == null) {
                        strName = "INVALID_RULE";
                    }
                    ruleView.mo10236b("type", strName);
                    ruleView.mo10241g("filterListId", Integer.valueOf(this.f730e.filterListId));
                    ruleView.mo10246l("isWhitelist", Boolean.valueOf(this.f730e.isWhitelist));
                    String str = this.f730e.ruleText;
                    if (str == null) {
                        str = "";
                    }
                    ruleView.mo10236b("ruleText", str);
                    ruleView.mo10246l("isPopup", Boolean.valueOf(this.f730e.isPopup));
                    ruleView.mo10246l("isReplace", Boolean.valueOf(this.f730e.isReplace));
                    ruleView.mo10246l("isUrlTransform", Boolean.valueOf(this.f730e.isUrlTransform));
                    ruleView.mo10246l("isElemhide", Boolean.valueOf(this.f730e.isElemhide));
                    ruleView.mo10246l("isContent", Boolean.valueOf(this.f730e.isContent));
                    ruleView.mo10246l("isGenericHide", Boolean.valueOf(this.f730e.isGenericHide));
                    ruleView.mo10246l("isGenericBlock", Boolean.valueOf(this.f730e.isGenericBlock));
                    ruleView.mo10246l("isUrlBlock", Boolean.valueOf(this.f730e.isUrlBlock));
                    ruleView.mo10246l("isJsInject", Boolean.valueOf(this.f730e.isJsInject));
                    ruleView.mo10246l("isConnectionRule", Boolean.valueOf(this.f730e.isConnectionRule));
                    ruleView.mo10246l("isStealth", Boolean.valueOf(this.f730e.isStealth));
                    ruleView.mo10246l("isCookie", Boolean.valueOf(this.f730e.isCookie));
                    ruleView.mo10246l("isRedirect", Boolean.valueOf(this.f730e.isRedirect));
                    ruleView.mo10246l("isRemoveParam", Boolean.valueOf(this.f730e.isRemoveParam));
                    ruleView.mo10246l("isSpecificHide", Boolean.valueOf(this.f730e.isSpecificHide));
                    ruleView.mo10246l("isRemoveHeader", Boolean.valueOf(this.f730e.isRemoveHeader));
                    ruleView.mo10246l("isHls", Boolean.valueOf(this.f730e.isHls));
                    ruleView.mo10246l("isJsonprune", Boolean.valueOf(this.f730e.isJsonprune));
                    ruleView.mo10246l("isPermissions", Boolean.valueOf(this.f730e.isPermissions));
                    ruleView.mo10246l("isCsp", Boolean.valueOf(this.f730e.isCsp));
                    ruleView.mo10246l("isReferrerPolicy", Boolean.valueOf(this.f730e.isReferrerPolicy));
                    ruleView.mo10246l("isExtension", Boolean.valueOf(this.f730e.isExtension));
                    ruleView.mo10246l("isXmlprune", Boolean.valueOf(this.f730e.isXmlprune));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                    m945a(serializedJsonView);
                    return Unit.f18551a;
                }
            }

            public A() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m944a(SerializedJsonView arrayView, NativeFilterRule item) {
                Intrinsics.m19859f(arrayView, "arrayView");
                Intrinsics.m19859f(item, "item");
                arrayView.mo10245k(new a(item));
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, NativeFilterRule nativeFilterRule) {
                m944a(serializedJsonView, nativeFilterRule);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: E.h$i$B */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "addressView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class B extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InetSocketAddress f731e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B(InetSocketAddress inetSocketAddress) {
                super(1);
                this.f731e = inetSocketAddress;
            }

            /* JADX INFO: renamed from: a */
            public final void m946a(SerializedJsonView addressView) {
                String hostAddress;
                Intrinsics.m19859f(addressView, "addressView");
                addressView.mo10236b("host", this.f731e.getHostString());
                InetAddress address = this.f731e.getAddress();
                if (address != null && (hostAddress = address.getHostAddress()) != null) {
                    addressView.mo10236b("address", hostAddress);
                }
                addressView.mo10241g("port", Integer.valueOf(this.f731e.getPort()));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m946a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: E.h$i$C */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Map<Integer, List<String>> f732e;

            /* JADX INFO: renamed from: E.h$i$C$a */
            /* JADX INFO: compiled from: FilteringLogEvents.kt */
            @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arr", "", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<SerializedJsonView, String, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f733e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m948a(SerializedJsonView arr, String item) {
                    Intrinsics.m19859f(arr, "arr");
                    Intrinsics.m19859f(item, "item");
                    arr.mo10238d(item);
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
                    m948a(serializedJsonView, str);
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C(Map<Integer, ? extends List<String>> map) {
                super(1);
                this.f732e = map;
            }

            /* JADX INFO: renamed from: a */
            public final void m947a(SerializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                for (Map.Entry<Integer, List<String>> entry : this.f732e.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    view.mo10239e(String.valueOf(iIntValue), entry.getValue(), a.f733e);
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m947a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: E.h$i$D */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", "E", "Lf3/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/Enum;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class D extends Lambda implements Function2<SerializedJsonView, ModifiedMetaReason, Unit> {

            /* JADX INFO: renamed from: e */
            public static final D f734e = new D();

            public D() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m949a(SerializedJsonView arrayView, ModifiedMetaReason modifiedMetaReason) {
                Intrinsics.m19859f(arrayView, "arrayView");
                arrayView.mo10238d(modifiedMetaReason.name());
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, ModifiedMetaReason modifiedMetaReason) {
                m949a(serializedJsonView, modifiedMetaReason);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: E.h$i$E */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", "E", "Lf3/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/Enum;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class E extends Lambda implements Function2<SerializedJsonView, ModifiedContentReason, Unit> {

            /* JADX INFO: renamed from: e */
            public static final E f735e = new E();

            public E() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m950a(SerializedJsonView arrayView, ModifiedContentReason modifiedContentReason) {
                Intrinsics.m19859f(arrayView, "arrayView");
                arrayView.mo10238d(modifiedContentReason.name());
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, ModifiedContentReason modifiedContentReason) {
                m950a(serializedJsonView, modifiedContentReason);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: E.h$i$F */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", "E", "Lf3/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/Enum;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class F extends Lambda implements Function2<SerializedJsonView, ResourceType, Unit> {

            /* JADX INFO: renamed from: e */
            public static final F f736e = new F();

            public F() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m951a(SerializedJsonView arrayView, ResourceType resourceType) {
                Intrinsics.m19859f(arrayView, "arrayView");
                arrayView.mo10238d(resourceType.name());
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, ResourceType resourceType) {
                m951a(serializedJsonView, resourceType);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: E.h$i$G */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", "E", "Lf3/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/Enum;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class G extends Lambda implements Function2<SerializedJsonView, RequestStatus, Unit> {

            /* JADX INFO: renamed from: e */
            public static final G f737e = new G();

            public G() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m952a(SerializedJsonView arrayView, RequestStatus requestStatus) {
                Intrinsics.m19859f(arrayView, "arrayView");
                arrayView.mo10238d(requestStatus.name());
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, RequestStatus requestStatus) {
                m952a(serializedJsonView, requestStatus);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: E.h$i$H */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", "E", "Lf3/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/Enum;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class H extends Lambda implements Function2<SerializedJsonView, AppliedStealthmodeOptions, Unit> {

            /* JADX INFO: renamed from: e */
            public static final H f738e = new H();

            public H() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m953a(SerializedJsonView arrayView, AppliedStealthmodeOptions appliedStealthmodeOptions) {
                Intrinsics.m19859f(arrayView, "arrayView");
                arrayView.mo10238d(appliedStealthmodeOptions.name());
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, AppliedStealthmodeOptions appliedStealthmodeOptions) {
                m953a(serializedJsonView, appliedStealthmodeOptions);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: E.h$i$a, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C7924a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f739a;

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
                f739a = iArr;
            }
        }

        /* JADX INFO: renamed from: E.h$i$b, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$q;", "a", "(Lf3/a;)LE/h$q;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7925b extends Lambda implements Function1<DeserializedJsonView, RegularProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final C7925b f740e = new C7925b();

            public C7925b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RegularProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return new RegularProxyRequest(FilteringLogEvents.INSTANCE.m923C(view));
            }
        }

        /* JADX INFO: renamed from: E.h$i$c, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$l;", "a", "(Lf3/a;)LE/h$l;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7926c extends Lambda implements Function1<DeserializedJsonView, FailedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final C7926c f741e = new C7926c();

            public C7926c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FailedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return FilteringLogEvents.INSTANCE.m934N(view);
            }
        }

        /* JADX INFO: renamed from: E.h$i$d, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$o;", "a", "(Lf3/a;)LE/h$o;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7927d extends Lambda implements Function1<DeserializedJsonView, o> {

            /* JADX INFO: renamed from: e */
            public static final C7927d f742e = new C7927d();

            public C7927d() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final o invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return FilteringLogEvents.INSTANCE.m936P(view);
            }
        }

        /* JADX INFO: renamed from: E.h$i$e, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$r;", "a", "(Lf3/a;)LE/h$r;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7928e extends Lambda implements Function1<DeserializedJsonView, RemovedHtmlElement> {

            /* JADX INFO: renamed from: e */
            public static final C7928e f743e = new C7928e();

            public C7928e() {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:26:0x0072  */
            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RemovedHtmlElement invoke(DeserializedJsonView view) {
                EnumSet enumSet;
                List listM21920j0;
                Intrinsics.m19859f(view, "view");
                String strMo10221o = view.mo10221o("packageName");
                String str = strMo10221o == null ? "" : strMo10221o;
                String strMo10221o2 = view.mo10221o("htmlElementName");
                String str2 = strMo10221o2 == null ? "" : strMo10221o2;
                String strMo10221o3 = view.mo10221o("htmlElement");
                String str3 = strMo10221o3 == null ? "" : strMo10221o3;
                NativeFilterRule nativeFilterRuleM941x = FilteringLogEvents.INSTANCE.m941x(view, "appliedRule");
                String strMo10221o4 = view.mo10221o("blockedUrl");
                String strMo10221o5 = view.mo10221o("requestUrl");
                String strMo10221o6 = view.mo10221o("referrerUrl");
                String strMo10221o7 = view.mo10221o("domain");
                Long lMo10207a = view.mo10207a("creationTime");
                long jLongValue = lMo10207a != null ? lMo10207a.longValue() : 0L;
                List listMo10219m = view.mo10219m("resourceTypes", FilteringLogEvents2.f812e);
                if (listMo10219m == null || (listM21920j0 = _Collections.m21920j0(listMo10219m)) == null || listM21920j0.isEmpty()) {
                    enumSet = null;
                } else {
                    EnumSet enumSetNoneOf = EnumSet.noneOf(ResourceType.class);
                    Intrinsics.m19858e(enumSetNoneOf, "noneOf(...)");
                    Iterator it = listM21920j0.iterator();
                    while (it.hasNext()) {
                        enumSetNoneOf.add(Enum.valueOf(ResourceType.class, (String) it.next()));
                    }
                    if (enumSetNoneOf.isEmpty()) {
                        enumSet = null;
                    } else {
                        enumSet = enumSetNoneOf;
                    }
                }
                return new RemovedHtmlElement(str, str2, str3, nativeFilterRuleM941x, strMo10221o4, strMo10221o5, strMo10221o6, strMo10221o7, jLongValue, enumSet);
            }
        }

        /* JADX INFO: renamed from: E.h$i$f, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$n;", "a", "(Lf3/a;)LE/h$n;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7929f extends Lambda implements Function1<DeserializedJsonView, ModifiedCookie> {

            /* JADX INFO: renamed from: e */
            public static final C7929f f744e = new C7929f();

            public C7929f() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ModifiedCookie invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                String strMo10221o = view.mo10221o("packageName");
                String str = strMo10221o == null ? "" : strMo10221o;
                String strMo10221o2 = view.mo10221o("source");
                CookieModifiedEvent.CookieModifySource cookieModifySourceValueOf = strMo10221o2 != null ? CookieModifiedEvent.CookieModifySource.valueOf(strMo10221o2) : null;
                String strMo10221o3 = view.mo10221o("originalCookieValue");
                String str2 = strMo10221o3 == null ? "" : strMo10221o3;
                String strMo10221o4 = view.mo10221o("originalCookieName");
                String str3 = strMo10221o4 == null ? "" : strMo10221o4;
                String strMo10221o5 = view.mo10221o("modifiedCookieValue");
                String str4 = strMo10221o5 == null ? "" : strMo10221o5;
                String strMo10221o6 = view.mo10221o("modifiedCookieName");
                String str5 = strMo10221o6 == null ? "" : strMo10221o6;
                NativeFilterRule[] nativeFilterRuleArrM942y = FilteringLogEvents.INSTANCE.m942y(view, "appliedRules");
                String strMo10221o7 = view.mo10221o("requestUrl");
                String strMo10221o8 = view.mo10221o("referrerUrl");
                String strMo10221o9 = view.mo10221o("domain");
                Long lMo10207a = view.mo10207a("creationTime");
                return new ModifiedCookie(str, cookieModifySourceValueOf, str2, str3, str4, str5, nativeFilterRuleArrM942y, strMo10221o7, strMo10221o8, strMo10221o9, lMo10207a != null ? lMo10207a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: E.h$i$g, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$e;", "a", "(Lf3/a;)LE/h$e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7930g extends Lambda implements Function1<DeserializedJsonView, BlockedDnsRequest> {

            /* JADX INFO: renamed from: e */
            public static final C7930g f745e = new C7930g();

            public C7930g() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedDnsRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return FilteringLogEvents.INSTANCE.m932L(view);
            }
        }

        /* JADX INFO: renamed from: E.h$i$h, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$a;", "a", "(Lf3/a;)LE/h$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7931h extends Lambda implements Function1<DeserializedJsonView, AllowedDnsRequest> {

            /* JADX INFO: renamed from: e */
            public static final C7931h f746e = new C7931h();

            public C7931h() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AllowedDnsRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return FilteringLogEvents.INSTANCE.m931K(view);
            }
        }

        /* JADX INFO: renamed from: E.h$i$i, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$p;", "a", "(Lf3/a;)LE/h$p;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7661i extends Lambda implements Function1<DeserializedJsonView, RegularDnsRequest> {

            /* JADX INFO: renamed from: e */
            public static final C7661i f747e = new C7661i();

            public C7661i() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RegularDnsRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return new RegularDnsRequest(FilteringLogEvents.INSTANCE.m940w(view));
            }
        }

        /* JADX INFO: renamed from: E.h$i$j */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$k;", "a", "(Lf3/a;)LE/h$k;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class j extends Lambda implements Function1<DeserializedJsonView, k> {

            /* JADX INFO: renamed from: e */
            public static final j f748e = new j();

            public j() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final k invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return FilteringLogEvents.INSTANCE.m935O(view);
            }
        }

        /* JADX INFO: renamed from: E.h$i$k */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$c;", "a", "(Lf3/a;)LE/h$c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class k extends Lambda implements Function1<DeserializedJsonView, BlockedByFirewallRequest> {

            /* JADX INFO: renamed from: e */
            public static final k f749e = new k();

            public k() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedByFirewallRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                String strMo10221o = view.mo10221o("packageName");
                if (strMo10221o == null) {
                    strMo10221o = "";
                }
                String str = strMo10221o;
                InetSocketAddress inetSocketAddressM943z = FilteringLogEvents.INSTANCE.m943z(view, "destinationAddress");
                String strMo10221o2 = view.mo10221o("domain");
                String strMo10221o3 = view.mo10221o("requestUrl");
                Long lMo10207a = view.mo10207a("creationTime");
                long jLongValue = lMo10207a != null ? lMo10207a.longValue() : 0L;
                Long lMo10207a2 = view.mo10207a("elapsedTime");
                return new BlockedByFirewallRequest(str, inetSocketAddressM943z, strMo10221o2, strMo10221o3, jLongValue, lMo10207a2 != null ? lMo10207a2.longValue() : 0L, (AbstractC0338w) view.mo10222p("firewallBlockingStrategy", AbstractC0338w.INSTANCE));
            }
        }

        /* JADX INFO: renamed from: E.h$i$l */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$d;", "a", "(Lf3/a;)LE/h$d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class l extends Lambda implements Function1<DeserializedJsonView, BlockedByNetworkRuleRequest> {

            /* JADX INFO: renamed from: e */
            public static final l f750e = new l();

            public l() {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0060  */
            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedByNetworkRuleRequest invoke(DeserializedJsonView view) {
                EnumSet enumSet;
                List listM21920j0;
                Intrinsics.m19859f(view, "view");
                String strMo10221o = view.mo10221o("packageName");
                if (strMo10221o == null) {
                    strMo10221o = "";
                }
                String str = strMo10221o;
                Companion companion = FilteringLogEvents.INSTANCE;
                InetSocketAddress inetSocketAddressM943z = companion.m943z(view, "destinationAddress");
                String strMo10221o2 = view.mo10221o("domain");
                String strMo10221o3 = view.mo10221o("requestUrl");
                Long lMo10207a = view.mo10207a("creationTime");
                long jLongValue = lMo10207a != null ? lMo10207a.longValue() : 0L;
                Long lMo10207a2 = view.mo10207a("elapsedTime");
                long jLongValue2 = lMo10207a2 != null ? lMo10207a2.longValue() : 0L;
                NativeFilterRule nativeFilterRuleM941x = companion.m941x(view, "appliedRule");
                List listMo10219m = view.mo10219m("requestBlockedReason", FilteringLogEvents2.f812e);
                if (listMo10219m == null || (listM21920j0 = _Collections.m21920j0(listMo10219m)) == null || listM21920j0.isEmpty()) {
                    enumSet = null;
                } else {
                    EnumSet enumSetNoneOf = EnumSet.noneOf(RequestBlockedReason.class);
                    Intrinsics.m19858e(enumSetNoneOf, "noneOf(...)");
                    Iterator it = listM21920j0.iterator();
                    while (it.hasNext()) {
                        enumSetNoneOf.add(Enum.valueOf(RequestBlockedReason.class, (String) it.next()));
                    }
                    if (enumSetNoneOf.isEmpty()) {
                        enumSet = null;
                    } else {
                        enumSet = enumSetNoneOf;
                    }
                }
                return new BlockedByNetworkRuleRequest(str, inetSocketAddressM943z, strMo10221o2, strMo10221o3, jLongValue, jLongValue2, nativeFilterRuleM941x, enumSet);
            }
        }

        /* JADX INFO: renamed from: E.h$i$m */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$f;", "a", "(Lf3/a;)LE/h$f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class m extends Lambda implements Function1<DeserializedJsonView, BlockedGQuicRequest> {

            /* JADX INFO: renamed from: e */
            public static final m f751e = new m();

            public m() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedGQuicRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                String strMo10221o = view.mo10221o("packageName");
                if (strMo10221o == null) {
                    strMo10221o = "";
                }
                String str = strMo10221o;
                InetSocketAddress inetSocketAddressM943z = FilteringLogEvents.INSTANCE.m943z(view, "destinationAddress");
                String strMo10221o2 = view.mo10221o("domain");
                String strMo10221o3 = view.mo10221o("requestUrl");
                Long lMo10207a = view.mo10207a("creationTime");
                long jLongValue = lMo10207a != null ? lMo10207a.longValue() : 0L;
                Long lMo10207a2 = view.mo10207a("elapsedTime");
                return new BlockedGQuicRequest(str, inetSocketAddressM943z, strMo10221o2, strMo10221o3, jLongValue, lMo10207a2 != null ? lMo10207a2.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: E.h$i$n */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$h;", "a", "(Lf3/a;)LE/h$h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class n extends Lambda implements Function1<DeserializedJsonView, BypassedRequest> {

            /* JADX INFO: renamed from: e */
            public static final n f752e = new n();

            public n() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BypassedRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                String strMo10221o = view.mo10221o("packageName");
                if (strMo10221o == null) {
                    strMo10221o = "";
                }
                String str = strMo10221o;
                Long lMo10207a = view.mo10207a("creationTime");
                long jLongValue = lMo10207a != null ? lMo10207a.longValue() : 0L;
                Long lMo10207a2 = view.mo10207a("elapsedTime");
                long jLongValue2 = lMo10207a2 != null ? lMo10207a2.longValue() : 0L;
                InetSocketAddress inetSocketAddressM943z = FilteringLogEvents.INSTANCE.m943z(view, "destinationAddress");
                String strMo10221o2 = view.mo10221o("domain");
                String strMo10221o3 = view.mo10221o("requestUrl");
                Long lMo10207a3 = view.mo10207a("sent");
                long jLongValue3 = lMo10207a3 != null ? lMo10207a3.longValue() : 0L;
                Long lMo10207a4 = view.mo10207a("received");
                return new BypassedRequest(str, jLongValue, jLongValue2, inetSocketAddressM943z, strMo10221o2, strMo10221o3, jLongValue3, lMo10207a4 != null ? lMo10207a4.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: E.h$i$o */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$s;", "a", "(Lf3/a;)LE/h$s;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class o extends Lambda implements Function1<DeserializedJsonView, WhitelistedByNetworkRuleRequest> {

            /* JADX INFO: renamed from: e */
            public static final o f753e = new o();

            public o() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WhitelistedByNetworkRuleRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                String strMo10221o = view.mo10221o("packageName");
                if (strMo10221o == null) {
                    strMo10221o = "";
                }
                String str = strMo10221o;
                Companion companion = FilteringLogEvents.INSTANCE;
                InetSocketAddress inetSocketAddressM943z = companion.m943z(view, "destinationAddress");
                String strMo10221o2 = view.mo10221o("domain");
                String strMo10221o3 = view.mo10221o("requestUrl");
                Long lMo10207a = view.mo10207a("creationTime");
                long jLongValue = lMo10207a != null ? lMo10207a.longValue() : 0L;
                Long lMo10207a2 = view.mo10207a("elapsedTime");
                long jLongValue2 = lMo10207a2 != null ? lMo10207a2.longValue() : 0L;
                NativeFilterRule nativeFilterRuleM941x = companion.m941x(view, "appliedRule");
                Long lMo10207a3 = view.mo10207a("sent");
                long jLongValue3 = lMo10207a3 != null ? lMo10207a3.longValue() : 0L;
                Long lMo10207a4 = view.mo10207a("received");
                return new WhitelistedByNetworkRuleRequest(str, inetSocketAddressM943z, strMo10221o2, strMo10221o3, jLongValue, jLongValue2, nativeFilterRuleM941x, jLongValue3, lMo10207a4 != null ? lMo10207a4.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: E.h$i$p */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$g;", "a", "(Lf3/a;)LE/h$g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class p extends Lambda implements Function1<DeserializedJsonView, BlockedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final p f754e = new p();

            public p() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return FilteringLogEvents.INSTANCE.m933M(view);
            }
        }

        /* JADX INFO: renamed from: E.h$i$q */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$b;", "a", "(Lf3/a;)LE/h$b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class q extends Lambda implements Function1<DeserializedJsonView, AllowedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final q f755e = new q();

            public q() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AllowedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return new AllowedProxyRequest(FilteringLogEvents.INSTANCE.m923C(view));
            }
        }

        /* JADX INFO: renamed from: E.h$i$r */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$m;", "a", "(Lf3/a;)LE/h$m;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class r extends Lambda implements Function1<DeserializedJsonView, MetaModifiedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final r f756e = new r();

            public r() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MetaModifiedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return new MetaModifiedProxyRequest(FilteringLogEvents.INSTANCE.m923C(view));
            }
        }

        /* JADX INFO: renamed from: E.h$i$s */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LE/h$j;", "a", "(Lf3/a;)LE/h$j;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class s extends Lambda implements Function1<DeserializedJsonView, ContentModifiedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final s f757e = new s();

            public s() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ContentModifiedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                return new ContentModifiedProxyRequest(FilteringLogEvents.INSTANCE.m923C(view));
            }
        }

        /* JADX INFO: renamed from: E.h$i$t */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "rulesView", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "a", "(Lf3/a;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class t extends Lambda implements Function1<DeserializedJsonView, RequestProcessedEvent.AppliedRules> {

            /* JADX INFO: renamed from: e */
            public static final t f758e = new t();

            public t() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RequestProcessedEvent.AppliedRules invoke(DeserializedJsonView rulesView) {
                Intrinsics.m19859f(rulesView, "rulesView");
                RequestProcessedEvent.AppliedRules appliedRules = new RequestProcessedEvent.AppliedRules();
                Companion companion = FilteringLogEvents.INSTANCE;
                appliedRules.url = companion.m941x(rulesView, "url");
                appliedRules.referrer = companion.m941x(rulesView, "referrer");
                appliedRules.basicContent = companion.m941x(rulesView, "basicContent");
                appliedRules.replace = companion.m942y(rulesView, Parser.REPLACE_CONVERTER_WORD);
                appliedRules.urltransform = companion.m942y(rulesView, "urltransform");
                appliedRules.csp = companion.m942y(rulesView, "csp");
                appliedRules.cookie = companion.m942y(rulesView, "cookie");
                appliedRules.stealth = companion.m942y(rulesView, "stealth");
                appliedRules.badfilter = companion.m942y(rulesView, "badfilter");
                appliedRules.removeparam = companion.m942y(rulesView, "removeparam");
                appliedRules.removeheader = companion.m942y(rulesView, "removeheader");
                appliedRules.hls = companion.m942y(rulesView, "hls");
                appliedRules.jsonprune = companion.m942y(rulesView, "jsonprune");
                appliedRules.permissions = companion.m942y(rulesView, "permissions");
                appliedRules.referrerpolicy = companion.m942y(rulesView, "referrerpolicy");
                appliedRules.extension = companion.m942y(rulesView, "extension");
                appliedRules.xmlprune = companion.m942y(rulesView, "xmlprune");
                return appliedRules;
            }
        }

        /* JADX INFO: renamed from: E.h$i$u */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "ruleView", "Lcom/adguard/filter/NativeFilterRule;", "a", "(Lf3/a;)Lcom/adguard/filter/NativeFilterRule;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class u extends Lambda implements Function1<DeserializedJsonView, NativeFilterRule> {

            /* JADX INFO: renamed from: e */
            public static final u f759e = new u();

            public u() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NativeFilterRule invoke(DeserializedJsonView ruleView) {
                Intrinsics.m19859f(ruleView, "ruleView");
                return FilteringLogEvents.INSTANCE.m937t(ruleView);
            }
        }

        /* JADX INFO: renamed from: E.h$i$v */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "Lcom/adguard/filter/NativeFilterRule;", "a", "(Lf3/a;)Lcom/adguard/filter/NativeFilterRule;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class v extends Lambda implements Function1<DeserializedJsonView, NativeFilterRule> {

            /* JADX INFO: renamed from: e */
            public static final v f760e = new v();

            /* JADX INFO: renamed from: E.h$i$v$a */
            /* JADX INFO: compiled from: FilteringLogEvents.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "ruleView", "Lcom/adguard/filter/NativeFilterRule;", "a", "(Lf3/a;)Lcom/adguard/filter/NativeFilterRule;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<DeserializedJsonView, NativeFilterRule> {

                /* JADX INFO: renamed from: e */
                public static final a f761e = new a();

                public a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final NativeFilterRule invoke(DeserializedJsonView ruleView) {
                    Intrinsics.m19859f(ruleView, "ruleView");
                    return FilteringLogEvents.INSTANCE.m937t(ruleView);
                }
            }

            public v() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NativeFilterRule invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return (NativeFilterRule) arrayView.mo10216j(a.f761e);
            }
        }

        /* JADX INFO: renamed from: E.h$i$w */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "addressView", "Ljava/net/InetSocketAddress;", "a", "(Lf3/a;)Ljava/net/InetSocketAddress;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class w extends Lambda implements Function1<DeserializedJsonView, InetSocketAddress> {

            /* JADX INFO: renamed from: e */
            public static final w f762e = new w();

            public w() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InetSocketAddress invoke(DeserializedJsonView addressView) {
                Intrinsics.m19859f(addressView, "addressView");
                String strMo10221o = addressView.mo10221o("host");
                String strMo10221o2 = addressView.mo10221o("address");
                Integer numMo10208b = addressView.mo10208b("port");
                if (numMo10208b == null) {
                    return null;
                }
                int iIntValue = numMo10208b.intValue();
                if (strMo10221o != null && !StringsJVM.m7143y(strMo10221o)) {
                    return new InetSocketAddress(strMo10221o, iIntValue);
                }
                if (strMo10221o2 == null || StringsJVM.m7143y(strMo10221o2)) {
                    return null;
                }
                try {
                    return new InetSocketAddress(InetAddress.getByName(strMo10221o2), iIntValue);
                } catch (Exception unused) {
                    return null;
                }
            }
        }

        /* JADX INFO: renamed from: E.h$i$x */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Lf3/a;", "view", "", "", "", "", "a", "(Lf3/a;)Ljava/util/Map;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class x extends Lambda implements Function1<DeserializedJsonView, Map<Integer, ? extends List<? extends String>>> {

            /* JADX INFO: renamed from: e */
            public static final x f763e = new x();

            /* JADX INFO: renamed from: E.h$i$x$a */
            /* JADX INFO: compiled from: FilteringLogEvents.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0001\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0003"}, m19802d2 = {"Lf3/a;", "a", "", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final a f764e = new a();

                public a() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView a9) {
                    Intrinsics.m19859f(a9, "a");
                    return a9.mo10211e();
                }
            }

            public x() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<Integer, List<String>> invoke(DeserializedJsonView view) {
                List listM22325m;
                Intrinsics.m19859f(view, "view");
                List<String> listMo10215i = view.mo10215i();
                if (listMo10215i == null) {
                    return Maps2.m21986h();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(listMo10215i.size());
                for (String str : listMo10215i) {
                    Integer numM7120m = StringNumberConversions.m7120m(str);
                    if (numM7120m != null) {
                        List listMo10219m = view.mo10219m(str, a.f764e);
                        if (listMo10219m == null || (listM22325m = _Collections.m21920j0(listMo10219m)) == null) {
                            listM22325m = Collections5.m22325m();
                        }
                        linkedHashMap.put(numM7120m, listM22325m);
                    }
                }
                return linkedHashMap;
            }
        }

        /* JADX INFO: renamed from: E.h$i$y */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "rulesView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class y extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RequestProcessedEvent.AppliedRules f765e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public y(RequestProcessedEvent.AppliedRules appliedRules) {
                super(1);
                this.f765e = appliedRules;
            }

            /* JADX INFO: renamed from: a */
            public final void m979a(SerializedJsonView rulesView) {
                Intrinsics.m19859f(rulesView, "rulesView");
                Companion companion = FilteringLogEvents.INSTANCE;
                companion.m926F(rulesView, "url", this.f765e.url);
                companion.m926F(rulesView, "referrer", this.f765e.referrer);
                companion.m926F(rulesView, "basicContent", this.f765e.basicContent);
                companion.m927G(rulesView, Parser.REPLACE_CONVERTER_WORD, this.f765e.replace);
                companion.m927G(rulesView, "urltransform", this.f765e.urltransform);
                companion.m927G(rulesView, "csp", this.f765e.csp);
                companion.m927G(rulesView, "cookie", this.f765e.cookie);
                companion.m927G(rulesView, "stealth", this.f765e.stealth);
                companion.m927G(rulesView, "badfilter", this.f765e.badfilter);
                companion.m927G(rulesView, "removeparam", this.f765e.removeparam);
                companion.m927G(rulesView, "removeheader", this.f765e.removeheader);
                companion.m927G(rulesView, "hls", this.f765e.hls);
                companion.m927G(rulesView, "jsonprune", this.f765e.jsonprune);
                companion.m927G(rulesView, "permissions", this.f765e.permissions);
                companion.m927G(rulesView, "referrerpolicy", this.f765e.referrerpolicy);
                companion.m927G(rulesView, "extension", this.f765e.extension);
                companion.m927G(rulesView, "xmlprune", this.f765e.xmlprune);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m979a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: E.h$i$z */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "ruleView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class z extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NativeFilterRule f766e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public z(NativeFilterRule nativeFilterRule) {
                super(1);
                this.f766e = nativeFilterRule;
            }

            /* JADX INFO: renamed from: a */
            public final void m980a(SerializedJsonView ruleView) {
                String strName;
                Intrinsics.m19859f(ruleView, "ruleView");
                NativeFilterRule.RuleType ruleType = this.f766e.type;
                if (ruleType == null || (strName = ruleType.name()) == null) {
                    strName = "INVALID_RULE";
                }
                ruleView.mo10236b("type", strName);
                ruleView.mo10241g("filterListId", Integer.valueOf(this.f766e.filterListId));
                ruleView.mo10246l("isWhitelist", Boolean.valueOf(this.f766e.isWhitelist));
                String str = this.f766e.ruleText;
                if (str == null) {
                    str = "";
                }
                ruleView.mo10236b("ruleText", str);
                ruleView.mo10246l("isPopup", Boolean.valueOf(this.f766e.isPopup));
                ruleView.mo10246l("isReplace", Boolean.valueOf(this.f766e.isReplace));
                ruleView.mo10246l("isUrlTransform", Boolean.valueOf(this.f766e.isUrlTransform));
                ruleView.mo10246l("isElemhide", Boolean.valueOf(this.f766e.isElemhide));
                ruleView.mo10246l("isContent", Boolean.valueOf(this.f766e.isContent));
                ruleView.mo10246l("isGenericHide", Boolean.valueOf(this.f766e.isGenericHide));
                ruleView.mo10246l("isGenericBlock", Boolean.valueOf(this.f766e.isGenericBlock));
                ruleView.mo10246l("isUrlBlock", Boolean.valueOf(this.f766e.isUrlBlock));
                ruleView.mo10246l("isJsInject", Boolean.valueOf(this.f766e.isJsInject));
                ruleView.mo10246l("isConnectionRule", Boolean.valueOf(this.f766e.isConnectionRule));
                ruleView.mo10246l("isStealth", Boolean.valueOf(this.f766e.isStealth));
                ruleView.mo10246l("isCookie", Boolean.valueOf(this.f766e.isCookie));
                ruleView.mo10246l("isRedirect", Boolean.valueOf(this.f766e.isRedirect));
                ruleView.mo10246l("isRemoveParam", Boolean.valueOf(this.f766e.isRemoveParam));
                ruleView.mo10246l("isSpecificHide", Boolean.valueOf(this.f766e.isSpecificHide));
                ruleView.mo10246l("isRemoveHeader", Boolean.valueOf(this.f766e.isRemoveHeader));
                ruleView.mo10246l("isHls", Boolean.valueOf(this.f766e.isHls));
                ruleView.mo10246l("isJsonprune", Boolean.valueOf(this.f766e.isJsonprune));
                ruleView.mo10246l("isPermissions", Boolean.valueOf(this.f766e.isPermissions));
                ruleView.mo10246l("isCsp", Boolean.valueOf(this.f766e.isCsp));
                ruleView.mo10246l("isReferrerPolicy", Boolean.valueOf(this.f766e.isReferrerPolicy));
                ruleView.mo10246l("isExtension", Boolean.valueOf(this.f766e.isExtension));
                ruleView.mo10246l("isXmlprune", Boolean.valueOf(this.f766e.isXmlprune));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m980a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: A */
        public final Map<Integer, List<String>> m921A(DeserializedJsonView view, String key) {
            return (Map) view.mo10217k(key, x.f763e);
        }

        /* JADX INFO: renamed from: B */
        public final NativeFilterRule.RuleType m922B(DeserializedJsonView ruleView) {
            Object objM21612a;
            String strMo10221o = ruleView.mo10221o("type");
            if (strMo10221o == null) {
                return NativeFilterRule.RuleType.INVALID_RULE;
            }
            try {
                Result2.Companion companion = Result2.INSTANCE;
                objM21612a = Result2.m21612a(NativeFilterRule.RuleType.valueOf(strMo10221o));
            } catch (Throwable th) {
                Result2.Companion companion2 = Result2.INSTANCE;
                objM21612a = Result2.m21612a(Result3.m21616a(th));
            }
            if (Result2.m21614c(objM21612a)) {
                objM21612a = null;
            }
            NativeFilterRule.RuleType ruleType = (NativeFilterRule.RuleType) objM21612a;
            return ruleType == null ? NativeFilterRule.RuleType.INVALID_RULE : ruleType;
        }

        /* JADX WARN: Code duplicated, block: B:103:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:114:0x0211  */
        /* JADX WARN: Code duplicated, block: B:119:0x021e  */
        /* JADX WARN: Code duplicated, block: B:19:0x003d  */
        /* JADX WARN: Code duplicated, block: B:21:0x0046  */
        /* JADX WARN: Code duplicated, block: B:22:0x004f  */
        /* JADX WARN: Code duplicated, block: B:54:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:66:0x0137  */
        /* JADX WARN: Code duplicated, block: B:67:0x013c  */
        /* JADX WARN: Code duplicated, block: B:70:0x0146  */
        /* JADX WARN: Code duplicated, block: B:71:0x014b  */
        /* JADX WARN: Code duplicated, block: B:74:0x0155  */
        /* JADX WARN: Code duplicated, block: B:75:0x015a  */
        /* JADX WARN: Code duplicated, block: B:78:0x0164  */
        /* JADX WARN: Code duplicated, block: B:79:0x016b  */
        /* JADX WARN: Code duplicated, block: B:82:0x0177  */
        /* JADX WARN: Code duplicated, block: B:87:0x0184  */
        /* JADX WARN: Code duplicated, block: B:98:0x01c1  */
        /* JADX INFO: renamed from: C */
        public final ProxyRequestInfo m923C(DeserializedJsonView view) {
            String strMo10221o;
            Protocol protocolM1032f;
            boolean z9;
            EnumSet enumSetNoneOf;
            List listMo10219m;
            EnumSet enumSet;
            EnumSet enumSet2;
            Long lMo10207a;
            long jLongValue;
            Long lMo10207a2;
            long jLongValue2;
            Long lMo10207a3;
            long jLongValue3;
            Long lMo10207a4;
            long jLongValue4;
            List listMo10219m2;
            EnumSet enumSet3;
            List listMo10219m3;
            EnumSet enumSet4;
            List listMo10219m4;
            EnumSet enumSet5;
            List listM21920j0;
            List listM21920j1;
            List listM21920j2;
            List listM21920j3;
            List listM21920j4;
            Object objM21612a;
            String strMo10221o2 = view.mo10221o("packageName");
            if (strMo10221o2 == null) {
                strMo10221o2 = "";
            }
            String str = strMo10221o2;
            String strMo10221o3 = view.mo10221o("protocol");
            if (strMo10221o3 != null) {
                Companion companion = FilteringLogEvents.INSTANCE;
                try {
                    Result2.Companion companion2 = Result2.INSTANCE;
                    objM21612a = Result2.m21612a(Protocol.valueOf(strMo10221o3));
                } catch (Throwable th) {
                    Result2.Companion companion3 = Result2.INSTANCE;
                    objM21612a = Result2.m21612a(Result3.m21616a(th));
                }
                if (Result2.m21614c(objM21612a)) {
                    objM21612a = null;
                }
                protocolM1032f = (Protocol) objM21612a;
                if (protocolM1032f == null) {
                    strMo10221o = view.mo10221o("type");
                    if (strMo10221o != null) {
                        protocolM1032f = FilteringLogEventMapping.m1032f(ProxyRequestType.valueOf(strMo10221o));
                    } else {
                        protocolM1032f = Protocol.UDP;
                    }
                }
            } else {
                strMo10221o = view.mo10221o("type");
                if (strMo10221o != null) {
                    protocolM1032f = FilteringLogEventMapping.m1032f(ProxyRequestType.valueOf(strMo10221o));
                } else {
                    protocolM1032f = Protocol.UDP;
                }
            }
            Protocol protocol = protocolM1032f;
            Long lMo10207a5 = view.mo10207a("sessionId");
            long jLongValue5 = lMo10207a5 != null ? lMo10207a5.longValue() : 0L;
            String strMo10221o4 = view.mo10221o("httpMethod");
            String strMo10221o5 = view.mo10221o("requestUrl");
            InetSocketAddress inetSocketAddressM943z = m943z(view, "destinationAddress");
            String strMo10221o6 = view.mo10221o("domain");
            String strMo10221o7 = view.mo10221o("referrerUrl");
            String strMo10221o8 = view.mo10221o("redirectUrl");
            Boolean boolMo10213g = view.mo10213g("thirdPartyRequest");
            boolean zBooleanValue = boolMo10213g != null ? boolMo10213g.booleanValue() : false;
            List listMo10219m5 = view.mo10219m("modifiedMetaReason", FilteringLogEvents2.f812e);
            if (listMo10219m5 != null && (listM21920j4 = _Collections.m21920j0(listMo10219m5)) != null && !listM21920j4.isEmpty()) {
                z9 = zBooleanValue;
                enumSetNoneOf = EnumSet.noneOf(ModifiedMetaReason.class);
                Intrinsics.m19858e(enumSetNoneOf, "noneOf(...)");
                for (Iterator it = listM21920j4.iterator(); it.hasNext(); it = it) {
                    enumSetNoneOf.add(Enum.valueOf(ModifiedMetaReason.class, (String) it.next()));
                }
                if (enumSetNoneOf.isEmpty()) {
                }
                listMo10219m = view.mo10219m("modifiedContentReasons", FilteringLogEvents2.f812e);
                if (listMo10219m == null && (listM21920j3 = _Collections.m21920j0(listMo10219m)) != null && !listM21920j3.isEmpty()) {
                    enumSet = enumSetNoneOf;
                    EnumSet enumSetNoneOf2 = EnumSet.noneOf(ModifiedContentReason.class);
                    Intrinsics.m19858e(enumSetNoneOf2, "noneOf(...)");
                    for (Iterator it2 = listM21920j3.iterator(); it2.hasNext(); it2 = it2) {
                        enumSetNoneOf2.add(Enum.valueOf(ModifiedContentReason.class, (String) it2.next()));
                    }
                    if (!enumSetNoneOf2.isEmpty()) {
                        enumSet2 = enumSetNoneOf2;
                    }
                    lMo10207a = view.mo10207a("creationTime");
                    if (lMo10207a != null) {
                        jLongValue = lMo10207a.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    lMo10207a2 = view.mo10207a("elapsedTime");
                    if (lMo10207a2 != null) {
                        jLongValue2 = lMo10207a2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    lMo10207a3 = view.mo10207a("sent");
                    if (lMo10207a3 != null) {
                        jLongValue3 = lMo10207a3.longValue();
                    } else {
                        jLongValue3 = 0;
                    }
                    lMo10207a4 = view.mo10207a("received");
                    if (lMo10207a4 != null) {
                        jLongValue4 = lMo10207a4.longValue();
                    } else {
                        jLongValue4 = 0;
                    }
                    listMo10219m2 = view.mo10219m("resourceTypes", FilteringLogEvents2.f812e);
                    if (listMo10219m2 != null || (listM21920j2 = _Collections.m21920j0(listMo10219m2)) == null || listM21920j2.isEmpty()) {
                        enumSet3 = null;
                    } else {
                        EnumSet enumSetNoneOf3 = EnumSet.noneOf(ResourceType.class);
                        Intrinsics.m19858e(enumSetNoneOf3, "noneOf(...)");
                        for (Iterator it3 = listM21920j2.iterator(); it3.hasNext(); it3 = it3) {
                            enumSetNoneOf3.add(Enum.valueOf(ResourceType.class, (String) it3.next()));
                        }
                        if (enumSetNoneOf3.isEmpty()) {
                            enumSet3 = null;
                        } else {
                            enumSet3 = enumSetNoneOf3;
                        }
                    }
                    listMo10219m3 = view.mo10219m("requestStatuses", FilteringLogEvents2.f812e);
                    if (listMo10219m3 != null || (listM21920j1 = _Collections.m21920j0(listMo10219m3)) == null || listM21920j1.isEmpty()) {
                        enumSet4 = null;
                    } else {
                        EnumSet enumSetNoneOf4 = EnumSet.noneOf(RequestStatus.class);
                        Intrinsics.m19858e(enumSetNoneOf4, "noneOf(...)");
                        for (Iterator it4 = listM21920j1.iterator(); it4.hasNext(); it4 = it4) {
                            enumSetNoneOf4.add(Enum.valueOf(RequestStatus.class, (String) it4.next()));
                        }
                        if (enumSetNoneOf4.isEmpty()) {
                            enumSet4 = null;
                        } else {
                            enumSet4 = enumSetNoneOf4;
                        }
                    }
                    RequestProcessedEvent.AppliedRules appliedRulesM939v = m939v(view, "appliedRules");
                    listMo10219m4 = view.mo10219m("appliedStealthModeOptions", FilteringLogEvents2.f812e);
                    if (listMo10219m4 != null || (listM21920j0 = _Collections.m21920j0(listMo10219m4)) == null || listM21920j0.isEmpty()) {
                        enumSet5 = null;
                    } else {
                        EnumSet enumSetNoneOf5 = EnumSet.noneOf(AppliedStealthmodeOptions.class);
                        Intrinsics.m19858e(enumSetNoneOf5, "noneOf(...)");
                        Iterator it5 = listM21920j0.iterator();
                        while (it5.hasNext()) {
                            enumSetNoneOf5.add(Enum.valueOf(AppliedStealthmodeOptions.class, (String) it5.next()));
                        }
                        if (enumSetNoneOf5.isEmpty()) {
                            enumSet5 = null;
                        } else {
                            enumSet5 = enumSetNoneOf5;
                        }
                    }
                    return new ProxyRequestInfo(str, protocol, jLongValue5, strMo10221o4, strMo10221o5, inetSocketAddressM943z, strMo10221o6, strMo10221o7, strMo10221o8, z9, enumSet, enumSet2, jLongValue, jLongValue2, jLongValue3, jLongValue4, enumSet3, enumSet4, appliedRulesM939v, enumSet5, m943z(view, "remoteAddress"), view.mo10221o("language"), (TlsInfo) view.mo10222p("tlsInfo", TlsInfo.INSTANCE));
                }
                enumSet = enumSetNoneOf;
                enumSet2 = null;
                lMo10207a = view.mo10207a("creationTime");
                if (lMo10207a != null) {
                    jLongValue = lMo10207a.longValue();
                } else {
                    jLongValue = 0;
                }
                lMo10207a2 = view.mo10207a("elapsedTime");
                if (lMo10207a2 != null) {
                    jLongValue2 = lMo10207a2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                lMo10207a3 = view.mo10207a("sent");
                if (lMo10207a3 != null) {
                    jLongValue3 = lMo10207a3.longValue();
                } else {
                    jLongValue3 = 0;
                }
                lMo10207a4 = view.mo10207a("received");
                if (lMo10207a4 != null) {
                    jLongValue4 = lMo10207a4.longValue();
                } else {
                    jLongValue4 = 0;
                }
                listMo10219m2 = view.mo10219m("resourceTypes", FilteringLogEvents2.f812e);
                if (listMo10219m2 != null) {
                    enumSet3 = null;
                } else {
                    enumSet3 = null;
                }
                listMo10219m3 = view.mo10219m("requestStatuses", FilteringLogEvents2.f812e);
                if (listMo10219m3 != null) {
                    enumSet4 = null;
                } else {
                    enumSet4 = null;
                }
                RequestProcessedEvent.AppliedRules appliedRulesM939v2 = m939v(view, "appliedRules");
                listMo10219m4 = view.mo10219m("appliedStealthModeOptions", FilteringLogEvents2.f812e);
                if (listMo10219m4 != null) {
                    enumSet5 = null;
                } else {
                    enumSet5 = null;
                }
                return new ProxyRequestInfo(str, protocol, jLongValue5, strMo10221o4, strMo10221o5, inetSocketAddressM943z, strMo10221o6, strMo10221o7, strMo10221o8, z9, enumSet, enumSet2, jLongValue, jLongValue2, jLongValue3, jLongValue4, enumSet3, enumSet4, appliedRulesM939v2, enumSet5, m943z(view, "remoteAddress"), view.mo10221o("language"), (TlsInfo) view.mo10222p("tlsInfo", TlsInfo.INSTANCE));
            }
            z9 = zBooleanValue;
            enumSetNoneOf = null;
            listMo10219m = view.mo10219m("modifiedContentReasons", FilteringLogEvents2.f812e);
            if (listMo10219m == null) {
                enumSet = enumSetNoneOf;
                enumSet2 = null;
            } else {
                enumSet = enumSetNoneOf;
                enumSet2 = null;
            }
            lMo10207a = view.mo10207a("creationTime");
            if (lMo10207a != null) {
                jLongValue = lMo10207a.longValue();
            } else {
                jLongValue = 0;
            }
            lMo10207a2 = view.mo10207a("elapsedTime");
            if (lMo10207a2 != null) {
                jLongValue2 = lMo10207a2.longValue();
            } else {
                jLongValue2 = 0;
            }
            lMo10207a3 = view.mo10207a("sent");
            if (lMo10207a3 != null) {
                jLongValue3 = lMo10207a3.longValue();
            } else {
                jLongValue3 = 0;
            }
            lMo10207a4 = view.mo10207a("received");
            if (lMo10207a4 != null) {
                jLongValue4 = lMo10207a4.longValue();
            } else {
                jLongValue4 = 0;
            }
            listMo10219m2 = view.mo10219m("resourceTypes", FilteringLogEvents2.f812e);
            if (listMo10219m2 != null) {
                enumSet3 = null;
            } else {
                enumSet3 = null;
            }
            listMo10219m3 = view.mo10219m("requestStatuses", FilteringLogEvents2.f812e);
            if (listMo10219m3 != null) {
                enumSet4 = null;
            } else {
                enumSet4 = null;
            }
            RequestProcessedEvent.AppliedRules appliedRulesM939v3 = m939v(view, "appliedRules");
            listMo10219m4 = view.mo10219m("appliedStealthModeOptions", FilteringLogEvents2.f812e);
            if (listMo10219m4 != null) {
                enumSet5 = null;
            } else {
                enumSet5 = null;
            }
            return new ProxyRequestInfo(str, protocol, jLongValue5, strMo10221o4, strMo10221o5, inetSocketAddressM943z, strMo10221o6, strMo10221o7, strMo10221o8, z9, enumSet, enumSet2, jLongValue, jLongValue2, jLongValue3, jLongValue4, enumSet3, enumSet4, appliedRulesM939v3, enumSet5, m943z(view, "remoteAddress"), view.mo10221o("language"), (TlsInfo) view.mo10222p("tlsInfo", TlsInfo.INSTANCE));
        }

        /* JADX INFO: renamed from: D */
        public final void m924D(SerializedJsonView view, String key, RequestProcessedEvent.AppliedRules value) {
            if (value == null) {
                return;
            }
            view.mo10235a(key, new y(value));
        }

        /* JADX INFO: renamed from: E */
        public final void m925E(SerializedJsonView view, DnsRequestInfo info) {
            view.mo10236b("packageName", info.getPackageName());
            String domain = info.getDomain();
            if (domain != null) {
                view.mo10236b("domain", domain);
            }
            String requestUrl = info.getRequestUrl();
            if (requestUrl != null) {
                view.mo10236b("requestUrl", requestUrl);
            }
            view.mo10236b("requestType", info.getRequestType());
            String answer = info.getAnswer();
            if (answer != null) {
                view.mo10236b("answer", answer);
            }
            String originalAnswer = info.getOriginalAnswer();
            if (originalAnswer != null) {
                view.mo10236b("originalAnswer", originalAnswer);
            }
            String upstream = info.getUpstream();
            if (upstream != null) {
                view.mo10236b("upstream", upstream);
            }
            view.mo10241g("elapsedTime", Integer.valueOf(info.getElapsedTime()));
            view.mo10237c("startTime", Long.valueOf(info.getStartTime()));
            view.mo10237c("sent", Long.valueOf(info.getSent()));
            view.mo10237c("received", Long.valueOf(info.getReceived()));
        }

        /* JADX INFO: renamed from: F */
        public final void m926F(SerializedJsonView view, String key, NativeFilterRule rule) {
            if (rule == null) {
                return;
            }
            view.mo10235a(key, new z(rule));
        }

        /* JADX INFO: renamed from: G */
        public final void m927G(SerializedJsonView view, String key, NativeFilterRule[] rules) {
            if (rules == null) {
                return;
            }
            view.mo10239e(key, _Arrays.m22214u0(rules), A.f729e);
        }

        /* JADX INFO: renamed from: H */
        public final void m928H(SerializedJsonView view, String key, InetSocketAddress value) {
            if (value == null) {
                return;
            }
            view.mo10235a(key, new B(value));
        }

        /* JADX INFO: renamed from: I */
        public final void m929I(SerializedJsonView view, String stringKey, Map<Integer, ? extends List<String>> map) {
            if (map == null) {
                return;
            }
            view.mo10235a(stringKey, new C(map));
        }

        /* JADX INFO: renamed from: J */
        public final void m930J(SerializedJsonView view, ProxyRequestInfo info) {
            view.mo10236b("packageName", info.getPackageName());
            view.mo10236b("type", info.m1097x().name());
            view.mo10236b("protocol", info.getProtocol().name());
            view.mo10237c("sessionId", Long.valueOf(info.getSessionId()));
            String strM1080g = info.getHttpMethod();
            if (strM1080g != null) {
                view.mo10236b("httpMethod", strM1080g);
            }
            String strM1090q = info.getRequestUrl();
            if (strM1090q != null) {
                view.mo10236b("requestUrl", strM1090q);
            }
            m928H(view, "destinationAddress", info.getDestinationAddress());
            String strM1078e = info.getDomain();
            if (strM1078e != null) {
                view.mo10236b("domain", strM1078e);
            }
            String strM1088o = info.getReferrerUrl();
            if (strM1088o != null) {
                view.mo10236b("referrerUrl", strM1088o);
            }
            String strM1087n = info.getRedirectUrl();
            if (strM1087n != null) {
                view.mo10236b("redirectUrl", strM1087n);
            }
            view.mo10246l("thirdPartyRequest", Boolean.valueOf(info.getThirdPartyRequest()));
            EnumSet<ModifiedMetaReason> enumSetM1083j = info.m1083j();
            if (enumSetM1083j != null) {
                view.mo10239e("modifiedMetaReason", _Collections.m21902Z0(enumSetM1083j), D.f734e);
            }
            EnumSet<ModifiedContentReason> enumSetM1082i = info.m1082i();
            if (enumSetM1082i != null) {
                view.mo10239e("modifiedContentReasons", _Collections.m21902Z0(enumSetM1082i), E.f735e);
            }
            view.mo10237c("creationTime", Long.valueOf(info.getCreationTime()));
            view.mo10237c("elapsedTime", Long.valueOf(info.getElapsedTime()));
            view.mo10237c("sent", Long.valueOf(info.getSent()));
            view.mo10237c("received", Long.valueOf(info.getReceived()));
            EnumSet<ResourceType> enumSetM1091r = info.m1091r();
            if (enumSetM1091r != null) {
                view.mo10239e("resourceTypes", _Collections.m21902Z0(enumSetM1091r), F.f736e);
            }
            EnumSet<RequestStatus> enumSetM1094u = info.m1094u();
            if (enumSetM1094u != null) {
                view.mo10239e("requestStatuses", _Collections.m21902Z0(enumSetM1094u), G.f737e);
            }
            m924D(view, "appliedRules", info.getAppliedRules());
            EnumSet<AppliedStealthmodeOptions> enumSetM1075b = info.m1075b();
            if (enumSetM1075b != null) {
                view.mo10239e("appliedStealthModeOptions", _Collections.m21902Z0(enumSetM1075b), H.f738e);
            }
            m928H(view, "remoteAddress", info.getRemoteAddress());
            String strM1081h = info.getLanguage();
            if (strM1081h != null) {
                view.mo10236b("language", strM1081h);
            }
            TlsInfo tlsInfoM1096w = info.m1096w();
            if (tlsInfoM1096w != null) {
                view.mo10248n("tlsInfo", tlsInfoM1096w);
            }
        }

        /* JADX INFO: renamed from: K */
        public final AllowedDnsRequest m931K(DeserializedJsonView view) {
            return new AllowedDnsRequest(m940w(view), m921A(view, "rules"));
        }

        /* JADX INFO: renamed from: L */
        public final BlockedDnsRequest m932L(DeserializedJsonView view) {
            DnsBlockingReason dnsBlockingReasonValueOf;
            DnsRequestInfo dnsRequestInfoM940w = m940w(view);
            Map<Integer, List<String>> mapM921A = m921A(view, "rules");
            String strMo10221o = view.mo10221o("blockingReason");
            if (strMo10221o == null || (dnsBlockingReasonValueOf = DnsBlockingReason.valueOf(strMo10221o)) == null) {
                dnsBlockingReasonValueOf = DnsBlockingReason.NONE;
            }
            return new BlockedDnsRequest(dnsRequestInfoM940w, mapM921A, dnsBlockingReasonValueOf);
        }

        /* JADX INFO: renamed from: M */
        public final BlockedProxyRequest m933M(DeserializedJsonView view) {
            List listM21920j0;
            ProxyRequestInfo proxyRequestInfoM923C = m923C(view);
            List listMo10219m = view.mo10219m("requestBlockedReason", FilteringLogEvents2.f812e);
            EnumSet enumSet = null;
            if (listMo10219m != null && (listM21920j0 = _Collections.m21920j0(listMo10219m)) != null && !listM21920j0.isEmpty()) {
                EnumSet enumSetNoneOf = EnumSet.noneOf(RequestBlockedReason.class);
                Intrinsics.m19858e(enumSetNoneOf, "noneOf(...)");
                Iterator it = listM21920j0.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(Enum.valueOf(RequestBlockedReason.class, (String) it.next()));
                }
                if (!enumSetNoneOf.isEmpty()) {
                    enumSet = enumSetNoneOf;
                }
            }
            Boolean boolMo10213g = view.mo10213g("requestBlockedByBrowsingSecurityModule");
            return new BlockedProxyRequest(proxyRequestInfoM923C, enumSet, boolMo10213g != null ? boolMo10213g.booleanValue() : false);
        }

        /* JADX INFO: renamed from: N */
        public final FailedProxyRequest m934N(DeserializedJsonView view) {
            List listM21920j0;
            ProxyRequestInfo proxyRequestInfoM923C = m923C(view);
            List listMo10219m = view.mo10219m("requestFailedReason", FilteringLogEvents2.f812e);
            EnumSet enumSet = null;
            if (listMo10219m != null && (listM21920j0 = _Collections.m21920j0(listMo10219m)) != null && !listM21920j0.isEmpty()) {
                EnumSet enumSetNoneOf = EnumSet.noneOf(RequestFailedReason.class);
                Intrinsics.m19858e(enumSetNoneOf, "noneOf(...)");
                Iterator it = listM21920j0.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(Enum.valueOf(RequestFailedReason.class, (String) it.next()));
                }
                if (!enumSetNoneOf.isEmpty()) {
                    enumSet = enumSetNoneOf;
                }
            }
            return new FailedProxyRequest(proxyRequestInfoM923C, enumSet);
        }

        /* JADX INFO: renamed from: O */
        public final k m935O(DeserializedJsonView view) {
            RequestStatus requestStatusValueOf;
            String strMo10221o = view.mo10221o("requestStatus");
            if (strMo10221o == null || (requestStatusValueOf = RequestStatus.valueOf(strMo10221o)) == null) {
                requestStatusValueOf = RequestStatus.NONE;
            }
            switch (C7924a.f739a[requestStatusValueOf.ordinal()]) {
                case 1:
                    return m932L(view);
                case 2:
                    return m931K(view);
                case 3:
                case 4:
                case 5:
                case 6:
                    return new RegularDnsRequest(m940w(view));
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: renamed from: P */
        public final o m936P(DeserializedJsonView view) {
            RequestStatus requestStatusValueOf;
            String strMo10221o = view.mo10221o("mainRequestStatus");
            if (strMo10221o == null || (requestStatusValueOf = RequestStatus.valueOf(strMo10221o)) == null) {
                requestStatusValueOf = RequestStatus.NONE;
            }
            switch (C7924a.f739a[requestStatusValueOf.ordinal()]) {
                case 1:
                    return m933M(view);
                case 2:
                    return new AllowedProxyRequest(m923C(view));
                case 3:
                    return new MetaModifiedProxyRequest(m923C(view));
                case 4:
                    return new ContentModifiedProxyRequest(m923C(view));
                case 5:
                    return m934N(view);
                case 6:
                    return new RegularProxyRequest(m923C(view));
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: renamed from: t */
        public final NativeFilterRule m937t(DeserializedJsonView ruleView) {
            String strMo10221o = ruleView.mo10221o("ruleText");
            NativeFilterRule nativeFilterRule = null;
            if (strMo10221o != null) {
                if (!(!StringsJVM.m7143y(strMo10221o))) {
                    strMo10221o = null;
                }
                if (strMo10221o != null) {
                    nativeFilterRule = new NativeFilterRule();
                    nativeFilterRule.ruleText = strMo10221o;
                    Integer numMo10208b = ruleView.mo10208b("filterListId");
                    nativeFilterRule.filterListId = numMo10208b != null ? numMo10208b.intValue() : 0;
                    Boolean boolMo10213g = ruleView.mo10213g("isWhitelist");
                    nativeFilterRule.isWhitelist = boolMo10213g != null ? boolMo10213g.booleanValue() : false;
                    nativeFilterRule.type = FilteringLogEvents.INSTANCE.m922B(ruleView);
                    Boolean boolMo10213g2 = ruleView.mo10213g("isPopup");
                    nativeFilterRule.isPopup = boolMo10213g2 != null ? boolMo10213g2.booleanValue() : false;
                    Boolean boolMo10213g3 = ruleView.mo10213g("isReplace");
                    nativeFilterRule.isReplace = boolMo10213g3 != null ? boolMo10213g3.booleanValue() : false;
                    Boolean boolMo10213g4 = ruleView.mo10213g("isUrlTransform");
                    nativeFilterRule.isUrlTransform = boolMo10213g4 != null ? boolMo10213g4.booleanValue() : false;
                    Boolean boolMo10213g5 = ruleView.mo10213g("isElemhide");
                    nativeFilterRule.isElemhide = boolMo10213g5 != null ? boolMo10213g5.booleanValue() : false;
                    Boolean boolMo10213g6 = ruleView.mo10213g("isContent");
                    nativeFilterRule.isContent = boolMo10213g6 != null ? boolMo10213g6.booleanValue() : false;
                    Boolean boolMo10213g7 = ruleView.mo10213g("isGenericHide");
                    nativeFilterRule.isGenericHide = boolMo10213g7 != null ? boolMo10213g7.booleanValue() : false;
                    Boolean boolMo10213g8 = ruleView.mo10213g("isGenericBlock");
                    nativeFilterRule.isGenericBlock = boolMo10213g8 != null ? boolMo10213g8.booleanValue() : false;
                    Boolean boolMo10213g9 = ruleView.mo10213g("isUrlBlock");
                    nativeFilterRule.isUrlBlock = boolMo10213g9 != null ? boolMo10213g9.booleanValue() : false;
                    Boolean boolMo10213g10 = ruleView.mo10213g("isJsInject");
                    nativeFilterRule.isJsInject = boolMo10213g10 != null ? boolMo10213g10.booleanValue() : false;
                    Boolean boolMo10213g11 = ruleView.mo10213g("isConnectionRule");
                    nativeFilterRule.isConnectionRule = boolMo10213g11 != null ? boolMo10213g11.booleanValue() : false;
                    Boolean boolMo10213g12 = ruleView.mo10213g("isStealth");
                    nativeFilterRule.isStealth = boolMo10213g12 != null ? boolMo10213g12.booleanValue() : false;
                    Boolean boolMo10213g13 = ruleView.mo10213g("isCookie");
                    nativeFilterRule.isCookie = boolMo10213g13 != null ? boolMo10213g13.booleanValue() : false;
                    Boolean boolMo10213g14 = ruleView.mo10213g("isRedirect");
                    nativeFilterRule.isRedirect = boolMo10213g14 != null ? boolMo10213g14.booleanValue() : false;
                    Boolean boolMo10213g15 = ruleView.mo10213g("isRemoveParam");
                    nativeFilterRule.isRemoveParam = boolMo10213g15 != null ? boolMo10213g15.booleanValue() : false;
                    Boolean boolMo10213g16 = ruleView.mo10213g("isSpecificHide");
                    nativeFilterRule.isSpecificHide = boolMo10213g16 != null ? boolMo10213g16.booleanValue() : false;
                    Boolean boolMo10213g17 = ruleView.mo10213g("isRemoveHeader");
                    nativeFilterRule.isRemoveHeader = boolMo10213g17 != null ? boolMo10213g17.booleanValue() : false;
                    Boolean boolMo10213g18 = ruleView.mo10213g("isHls");
                    nativeFilterRule.isHls = boolMo10213g18 != null ? boolMo10213g18.booleanValue() : false;
                    Boolean boolMo10213g19 = ruleView.mo10213g("isJsonprune");
                    nativeFilterRule.isJsonprune = boolMo10213g19 != null ? boolMo10213g19.booleanValue() : false;
                    Boolean boolMo10213g20 = ruleView.mo10213g("isPermissions");
                    nativeFilterRule.isPermissions = boolMo10213g20 != null ? boolMo10213g20.booleanValue() : false;
                    Boolean boolMo10213g21 = ruleView.mo10213g("isCsp");
                    nativeFilterRule.isCsp = boolMo10213g21 != null ? boolMo10213g21.booleanValue() : false;
                    Boolean boolMo10213g22 = ruleView.mo10213g("isReferrerPolicy");
                    nativeFilterRule.isReferrerPolicy = boolMo10213g22 != null ? boolMo10213g22.booleanValue() : false;
                    Boolean boolMo10213g23 = ruleView.mo10213g("isExtension");
                    nativeFilterRule.isExtension = boolMo10213g23 != null ? boolMo10213g23.booleanValue() : false;
                    Boolean boolMo10213g24 = ruleView.mo10213g("isXmlprune");
                    nativeFilterRule.isXmlprune = boolMo10213g24 != null ? boolMo10213g24.booleanValue() : false;
                }
            }
            return nativeFilterRule;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public FilteringLogEvents mo7a(DeserializedJsonView view) {
            String str;
            Intrinsics.m19859f(view, "view");
            List<String> listMo10215i = view.mo10215i();
            if (listMo10215i == null || (str = (String) _Collections.m21925o0(listMo10215i)) == null) {
                throw new IllegalArgumentException("A filtering log event names its class as its only key");
            }
            int i9 = 3;
            int i10 = 1;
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
                        o oVar = (o) view.mo10217k(str, C7927d.f742e);
                        return oVar == null ? new RegularProxyRequest(objArr2 == true ? 1 : 0, i10, objArr == true ? 1 : 0) : oVar;
                    }
                    break;
                case -1970372370:
                    if (str.equals("allowedDnsRequest")) {
                        AllowedDnsRequest allowedDnsRequest = (AllowedDnsRequest) view.mo10217k(str, C7931h.f746e);
                        return allowedDnsRequest == null ? new AllowedDnsRequest(objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, i9, objArr3 == true ? 1 : 0) : allowedDnsRequest;
                    }
                    break;
                case -1820951475:
                    if (str.equals("blockedProxyRequest")) {
                        BlockedProxyRequest blockedProxyRequest = (BlockedProxyRequest) view.mo10217k(str, p.f754e);
                        return blockedProxyRequest == null ? new BlockedProxyRequest(null, null, false, 7, null) : blockedProxyRequest;
                    }
                    break;
                case -1662131703:
                    if (str.equals("allowedProxyRequest")) {
                        AllowedProxyRequest allowedProxyRequest = (AllowedProxyRequest) view.mo10217k(str, q.f755e);
                        return allowedProxyRequest == null ? new AllowedProxyRequest(objArr7 == true ? 1 : 0, i10, objArr6 == true ? 1 : 0) : allowedProxyRequest;
                    }
                    break;
                case -1028885240:
                    if (str.equals("bypassedRequest")) {
                        BypassedRequest bypassedRequest = (BypassedRequest) view.mo10217k(str, n.f752e);
                        return bypassedRequest == null ? new BypassedRequest(null, 0L, 0L, null, null, null, 0L, 0L, 255, null) : bypassedRequest;
                    }
                    break;
                case -435663025:
                    if (str.equals("metaModifiedProxyRequest")) {
                        MetaModifiedProxyRequest metaModifiedProxyRequest = (MetaModifiedProxyRequest) view.mo10217k(str, r.f756e);
                        return metaModifiedProxyRequest == null ? new MetaModifiedProxyRequest(objArr9 == true ? 1 : 0, i10, objArr8 == true ? 1 : 0) : metaModifiedProxyRequest;
                    }
                    break;
                case -315621747:
                    if (str.equals("modifiedCookie")) {
                        ModifiedCookie modifiedCookie = (ModifiedCookie) view.mo10217k(str, C7929f.f744e);
                        return modifiedCookie == null ? new ModifiedCookie(null, null, null, null, null, null, null, null, null, null, 0L, 2047, null) : modifiedCookie;
                    }
                    break;
                case -39673374:
                    if (str.equals("whitelistedByNetworkRuleRequest")) {
                        WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest = (WhitelistedByNetworkRuleRequest) view.mo10217k(str, o.f753e);
                        return whitelistedByNetworkRuleRequest == null ? new WhitelistedByNetworkRuleRequest(null, null, null, null, 0L, 0L, null, 0L, 0L, FrameMetricsAggregator.EVERY_DURATION, null) : whitelistedByNetworkRuleRequest;
                    }
                    break;
                case 2297256:
                    if (str.equals("blockedByNetworkRuleRequest")) {
                        BlockedByNetworkRuleRequest blockedByNetworkRuleRequest = (BlockedByNetworkRuleRequest) view.mo10217k(str, l.f750e);
                        return blockedByNetworkRuleRequest == null ? new BlockedByNetworkRuleRequest(null, null, null, null, 0L, 0L, null, null, 255, null) : blockedByNetworkRuleRequest;
                    }
                    break;
                case 182238690:
                    if (str.equals("regularDnsRequest")) {
                        RegularDnsRequest regularDnsRequest = (RegularDnsRequest) view.mo10217k(str, C7661i.f747e);
                        return regularDnsRequest == null ? new RegularDnsRequest(objArr11 == true ? 1 : 0, i10, objArr10 == true ? 1 : 0) : regularDnsRequest;
                    }
                    break;
                case 442653777:
                    if (str.equals("removedHtmlElement")) {
                        RemovedHtmlElement removedHtmlElement = (RemovedHtmlElement) view.mo10217k(str, C7928e.f743e);
                        return removedHtmlElement == null ? new RemovedHtmlElement(null, null, null, null, null, null, null, null, 0L, null, 1023, null) : removedHtmlElement;
                    }
                    break;
                case 608230450:
                    if (str.equals("blockedDnsRequest")) {
                        BlockedDnsRequest blockedDnsRequest = (BlockedDnsRequest) view.mo10217k(str, C7930g.f745e);
                        return blockedDnsRequest == null ? new BlockedDnsRequest(null, null, null, 7, null) : blockedDnsRequest;
                    }
                    break;
                case 957934486:
                    if (str.equals("blockedGQuicRequest")) {
                        BlockedGQuicRequest blockedGQuicRequest = (BlockedGQuicRequest) view.mo10217k(str, m.f751e);
                        return blockedGQuicRequest == null ? new BlockedGQuicRequest(null, null, null, null, 0L, 0L, 63, null) : blockedGQuicRequest;
                    }
                    break;
                case 1117827581:
                    if (str.equals("regularProxyRequest")) {
                        RegularProxyRequest regularProxyRequest = (RegularProxyRequest) view.mo10217k(str, C7925b.f740e);
                        return regularProxyRequest == null ? new RegularProxyRequest(objArr13 == true ? 1 : 0, i10, objArr12 == true ? 1 : 0) : regularProxyRequest;
                    }
                    break;
                case 1453370307:
                    if (str.equals("contentModifiedProxyRequest")) {
                        ContentModifiedProxyRequest contentModifiedProxyRequest = (ContentModifiedProxyRequest) view.mo10217k(str, s.f757e);
                        return contentModifiedProxyRequest == null ? new ContentModifiedProxyRequest(objArr15 == true ? 1 : 0, i10, objArr14 == true ? 1 : 0) : contentModifiedProxyRequest;
                    }
                    break;
                case 1613558668:
                    if (str.equals("blockedByFirewallRequest")) {
                        BlockedByFirewallRequest blockedByFirewallRequest = (BlockedByFirewallRequest) view.mo10217k(str, k.f749e);
                        return blockedByFirewallRequest == null ? new BlockedByFirewallRequest(null, null, null, null, 0L, 0L, null, 127, null) : blockedByFirewallRequest;
                    }
                    break;
                case 1892062502:
                    if (str.equals("dnsRequest")) {
                        k kVar = (k) view.mo10217k(str, j.f748e);
                        return kVar == null ? new RegularDnsRequest(objArr17 == true ? 1 : 0, i10, objArr16 == true ? 1 : 0) : kVar;
                    }
                    break;
                case 1993227550:
                    if (str.equals("failedProxyRequest")) {
                        FailedProxyRequest failedProxyRequest = (FailedProxyRequest) view.mo10217k(str, C7926c.f741e);
                        return failedProxyRequest == null ? new FailedProxyRequest(proxyRequestInfo, objArr19 == true ? 1 : 0, i9, objArr18 == true ? 1 : 0) : failedProxyRequest;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown filtering log event: " + str);
        }

        /* JADX INFO: renamed from: v */
        public final RequestProcessedEvent.AppliedRules m939v(DeserializedJsonView view, String key) {
            return (RequestProcessedEvent.AppliedRules) view.mo10217k(key, t.f758e);
        }

        /* JADX INFO: renamed from: w */
        public final DnsRequestInfo m940w(DeserializedJsonView view) {
            String strMo10221o = view.mo10221o("packageName");
            if (strMo10221o == null) {
                strMo10221o = "";
            }
            String strMo10221o2 = view.mo10221o("domain");
            String strMo10221o3 = view.mo10221o("requestUrl");
            String strMo10221o4 = view.mo10221o("requestType");
            if (strMo10221o4 == null) {
                strMo10221o4 = "";
            }
            String strMo10221o5 = view.mo10221o("answer");
            String strMo10221o6 = view.mo10221o("originalAnswer");
            String strMo10221o7 = view.mo10221o("upstream");
            Integer numMo10208b = view.mo10208b("elapsedTime");
            int iIntValue = numMo10208b != null ? numMo10208b.intValue() : 0;
            Long lMo10207a = view.mo10207a("startTime");
            long jLongValue = lMo10207a != null ? lMo10207a.longValue() : 0L;
            Long lMo10207a2 = view.mo10207a("sent");
            long jLongValue2 = lMo10207a2 != null ? lMo10207a2.longValue() : 0L;
            Long lMo10207a3 = view.mo10207a("received");
            return new DnsRequestInfo(strMo10221o, strMo10221o2, strMo10221o3, strMo10221o4, strMo10221o5, strMo10221o6, strMo10221o7, iIntValue, jLongValue, jLongValue2, lMo10207a3 != null ? lMo10207a3.longValue() : 0L);
        }

        /* JADX INFO: renamed from: x */
        public final NativeFilterRule m941x(DeserializedJsonView view, String key) {
            return (NativeFilterRule) view.mo10217k(key, u.f759e);
        }

        /* JADX INFO: renamed from: y */
        public final NativeFilterRule[] m942y(DeserializedJsonView view, String key) {
            List listM21920j0;
            List listMo10219m = view.mo10219m(key, v.f760e);
            if (listMo10219m == null || (listM21920j0 = _Collections.m21920j0(listMo10219m)) == null || listM21920j0.isEmpty()) {
                return null;
            }
            return (NativeFilterRule[]) listM21920j0.toArray(new NativeFilterRule[0]);
        }

        /* JADX INFO: renamed from: z */
        public final InetSocketAddress m943z(DeserializedJsonView view, String key) {
            return (InetSocketAddress) view.mo10217k(key, w.f762e);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: E.h$j, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"LE/h$j;", "LE/h$o;", "LE/n;", "request", "<init>", "(LE/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LE/n;", "a", "()LE/n;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ContentModifiedProxyRequest extends o {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX WARN: Multi-variable type inference failed */
        public ContentModifiedProxyRequest() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContentModifiedProxyRequest) && Intrinsics.m19854a(this.request, ((ContentModifiedProxyRequest) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "ContentModifiedProxyRequest(request=" + this.request + ")";
        }

        public /* synthetic */ ContentModifiedProxyRequest(ProxyRequestInfo proxyRequestInfo, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            ProxyRequestInfo proxyRequestInfo2;
            if ((i9 & 1) != 0) {
                proxyRequestInfo2 = new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null);
            } else {
                proxyRequestInfo2 = proxyRequestInfo;
            }
            this(proxyRequestInfo2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentModifiedProxyRequest(ProxyRequestInfo request) {
            super(null);
            Intrinsics.m19859f(request, "request");
            this.request = request;
        }
    }

    /* JADX INFO: renamed from: E.h$k */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0004\u0005\u0006¨\u0006\u0007"}, m19802d2 = {"LE/h$k;", "LE/h;", "<init>", "()V", "LE/h$a;", "LE/h$e;", "LE/h$p;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class k extends FilteringLogEvents {
        public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public k() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: E.h$l, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m19802d2 = {"LE/h$l;", "LE/h$o;", "LE/n;", "request", "Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/RequestFailedReason;", "failedReasons", "<init>", "(LE/n;Ljava/util/EnumSet;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LE/n;", "b", "()LE/n;", "j", "Ljava/util/EnumSet;", "a", "()Ljava/util/EnumSet;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class FailedProxyRequest extends o {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final EnumSet<RequestFailedReason> failedReasons;

        /* JADX WARN: Multi-variable type inference failed */
        public FailedProxyRequest() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a */
        public final EnumSet<RequestFailedReason> m982a() {
            return this.failedReasons;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailedProxyRequest)) {
                return false;
            }
            FailedProxyRequest failedProxyRequest = (FailedProxyRequest) other;
            return Intrinsics.m19854a(this.request, failedProxyRequest.request) && Intrinsics.m19854a(this.failedReasons, failedProxyRequest.failedReasons);
        }

        public int hashCode() {
            int iHashCode = this.request.hashCode() * 31;
            EnumSet<RequestFailedReason> enumSet = this.failedReasons;
            return iHashCode + (enumSet == null ? 0 : enumSet.hashCode());
        }

        public String toString() {
            return "FailedProxyRequest(request=" + this.request + ", failedReasons=" + this.failedReasons + ")";
        }

        public /* synthetic */ FailedProxyRequest(ProxyRequestInfo proxyRequestInfo, EnumSet enumSet, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null) : proxyRequestInfo, (i9 & 2) != 0 ? null : enumSet);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedProxyRequest(ProxyRequestInfo request, EnumSet<RequestFailedReason> enumSet) {
            super(null);
            Intrinsics.m19859f(request, "request");
            this.request = request;
            this.failedReasons = enumSet;
        }
    }

    /* JADX INFO: renamed from: E.h$m, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"LE/h$m;", "LE/h$o;", "LE/n;", "request", "<init>", "(LE/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LE/n;", "a", "()LE/n;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class MetaModifiedProxyRequest extends o {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX WARN: Multi-variable type inference failed */
        public MetaModifiedProxyRequest() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MetaModifiedProxyRequest) && Intrinsics.m19854a(this.request, ((MetaModifiedProxyRequest) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "MetaModifiedProxyRequest(request=" + this.request + ")";
        }

        public /* synthetic */ MetaModifiedProxyRequest(ProxyRequestInfo proxyRequestInfo, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            ProxyRequestInfo proxyRequestInfo2;
            if ((i9 & 1) != 0) {
                proxyRequestInfo2 = new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null);
            } else {
                proxyRequestInfo2 = proxyRequestInfo;
            }
            this(proxyRequestInfo2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MetaModifiedProxyRequest(ProxyRequestInfo request) {
            super(null);
            Intrinsics.m19859f(request, "request");
            this.request = request;
        }
    }

    /* JADX INFO: renamed from: E.h$n, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b%\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010\u0015R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\u001f\u001a\u0004\b!\u0010\u0015R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010\u001f\u001a\u0004\b\u001e\u0010\u0015R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u001f\u001a\u0004\b3\u0010\u0015R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00068"}, m19802d2 = {"LE/h$n;", "LE/h;", "", "packageName", "Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;", "source", "originalCookieValue", "originalCookieName", "modifiedCookieValue", "modifiedCookieName", "", "Lcom/adguard/filter/NativeFilterRule;", "appliedRules", "requestUrl", "referrerUrl", "domain", "", "creationTime", "<init>", "(Ljava/lang/String;Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "h", "j", "Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;", "k", "()Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;", "g", "l", "f", "m", "e", "n", DateTokenConverter.CONVERTER_KEY, "o", "[Lcom/adguard/filter/NativeFilterRule;", "a", "()[Lcom/adguard/filter/NativeFilterRule;", "p", "q", "r", "c", "s", "J", "b", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

        /* JADX INFO: renamed from: a, reason: from getter */
        public final NativeFilterRule[] getAppliedRules() {
            return this.appliedRules;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getModifiedCookieName() {
            return this.modifiedCookieName;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getModifiedCookieValue() {
            return this.modifiedCookieValue;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModifiedCookie)) {
                return false;
            }
            ModifiedCookie modifiedCookie = (ModifiedCookie) other;
            return Intrinsics.m19854a(this.packageName, modifiedCookie.packageName) && this.source == modifiedCookie.source && Intrinsics.m19854a(this.originalCookieValue, modifiedCookie.originalCookieValue) && Intrinsics.m19854a(this.originalCookieName, modifiedCookie.originalCookieName) && Intrinsics.m19854a(this.modifiedCookieValue, modifiedCookie.modifiedCookieValue) && Intrinsics.m19854a(this.modifiedCookieName, modifiedCookie.modifiedCookieName) && Intrinsics.m19854a(this.appliedRules, modifiedCookie.appliedRules) && Intrinsics.m19854a(this.requestUrl, modifiedCookie.requestUrl) && Intrinsics.m19854a(this.referrerUrl, modifiedCookie.referrerUrl) && Intrinsics.m19854a(this.domain, modifiedCookie.domain) && this.creationTime == modifiedCookie.creationTime;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getOriginalCookieName() {
            return this.originalCookieName;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getOriginalCookieValue() {
            return this.originalCookieValue;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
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
        public final String getReferrerUrl() {
            return this.referrerUrl;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getRequestUrl() {
            return this.requestUrl;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final CookieModifiedEvent.CookieModifySource getSource() {
            return this.source;
        }

        public String toString() {
            return "ModifiedCookie(packageName=" + this.packageName + ", source=" + this.source + ", originalCookieValue=" + this.originalCookieValue + ", originalCookieName=" + this.originalCookieName + ", modifiedCookieValue=" + this.modifiedCookieValue + ", modifiedCookieName=" + this.modifiedCookieName + ", appliedRules=" + Arrays.toString(this.appliedRules) + ", requestUrl=" + this.requestUrl + ", referrerUrl=" + this.referrerUrl + ", domain=" + this.domain + ", creationTime=" + this.creationTime + ")";
        }

        public /* synthetic */ ModifiedCookie(String str, CookieModifiedEvent.CookieModifySource cookieModifySource, String str2, String str3, String str4, String str5, NativeFilterRule[] nativeFilterRuleArr, String str6, String str7, String str8, long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? null : cookieModifySource, (i9 & 4) != 0 ? "" : str2, (i9 & 8) != 0 ? "" : str3, (i9 & 16) != 0 ? "" : str4, (i9 & 32) == 0 ? str5 : "", (i9 & 64) != 0 ? null : nativeFilterRuleArr, (i9 & 128) != 0 ? null : str6, (i9 & 256) != 0 ? null : str7, (i9 & 512) == 0 ? str8 : null, (i9 & 1024) != 0 ? 0L : j9);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModifiedCookie(String packageName, CookieModifiedEvent.CookieModifySource cookieModifySource, String originalCookieValue, String originalCookieName, String modifiedCookieValue, String modifiedCookieName, NativeFilterRule[] nativeFilterRuleArr, String str, String str2, String str3, long j9) {
            super(null);
            Intrinsics.m19859f(packageName, "packageName");
            Intrinsics.m19859f(originalCookieValue, "originalCookieValue");
            Intrinsics.m19859f(originalCookieName, "originalCookieName");
            Intrinsics.m19859f(modifiedCookieValue, "modifiedCookieValue");
            Intrinsics.m19859f(modifiedCookieName, "modifiedCookieName");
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
            this.creationTime = j9;
        }
    }

    /* JADX INFO: renamed from: E.h$o */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\u0004\u0005\u0006\u0007\b\t¨\u0006\n"}, m19802d2 = {"LE/h$o;", "LE/h;", "<init>", "()V", "LE/h$b;", "LE/h$g;", "LE/h$j;", "LE/h$l;", "LE/h$m;", "LE/h$q;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class o extends FilteringLogEvents {
        public /* synthetic */ o(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public o() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: E.h$p, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"LE/h$p;", "LE/h$k;", "LE/a;", "request", "<init>", "(LE/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LE/a;", "a", "()LE/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class RegularDnsRequest extends k {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final DnsRequestInfo request;

        /* JADX WARN: Multi-variable type inference failed */
        public RegularDnsRequest() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public DnsRequestInfo getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RegularDnsRequest) && Intrinsics.m19854a(this.request, ((RegularDnsRequest) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "RegularDnsRequest(request=" + this.request + ")";
        }

        public /* synthetic */ RegularDnsRequest(DnsRequestInfo dnsRequestInfo, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? new DnsRequestInfo(null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 2047, null) : dnsRequestInfo);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegularDnsRequest(DnsRequestInfo request) {
            super(null);
            Intrinsics.m19859f(request, "request");
            this.request = request;
        }
    }

    /* JADX INFO: renamed from: E.h$q, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"LE/h$q;", "LE/h$o;", "LE/n;", "request", "<init>", "(LE/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "LE/n;", "a", "()LE/n;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class RegularProxyRequest extends o {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ProxyRequestInfo request;

        /* JADX WARN: Multi-variable type inference failed */
        public RegularProxyRequest() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public ProxyRequestInfo getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RegularProxyRequest) && Intrinsics.m19854a(this.request, ((RegularProxyRequest) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "RegularProxyRequest(request=" + this.request + ")";
        }

        public /* synthetic */ RegularProxyRequest(ProxyRequestInfo proxyRequestInfo, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            ProxyRequestInfo proxyRequestInfo2;
            if ((i9 & 1) != 0) {
                proxyRequestInfo2 = new ProxyRequestInfo(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null);
            } else {
                proxyRequestInfo2 = proxyRequestInfo;
            }
            this(proxyRequestInfo2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegularProxyRequest(ProxyRequestInfo request) {
            super(null);
            Intrinsics.m19859f(request, "request");
            this.request = request;
        }
    }

    /* JADX INFO: renamed from: E.h$r, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b\u001d\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010\u0014R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b \u00105¨\u00066"}, m19802d2 = {"LE/h$r;", "LE/h;", "", "packageName", "htmlElementName", "htmlElement", "Lcom/adguard/filter/NativeFilterRule;", "appliedRule", "blockedUrl", "requestUrl", "referrerUrl", "domain", "", "creationTime", "Ljava/util/EnumSet;", "Li2/a;", "resourceTypes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/EnumSet;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "g", "j", "f", "k", "e", "l", "Lcom/adguard/filter/NativeFilterRule;", "a", "()Lcom/adguard/filter/NativeFilterRule;", "m", "b", "n", "o", "h", "p", DateTokenConverter.CONVERTER_KEY, "q", "J", "c", "()J", "r", "Ljava/util/EnumSet;", "()Ljava/util/EnumSet;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
            return Intrinsics.m19854a(this.packageName, removedHtmlElement.packageName) && Intrinsics.m19854a(this.htmlElementName, removedHtmlElement.htmlElementName) && Intrinsics.m19854a(this.htmlElement, removedHtmlElement.htmlElement) && Intrinsics.m19854a(this.appliedRule, removedHtmlElement.appliedRule) && Intrinsics.m19854a(this.blockedUrl, removedHtmlElement.blockedUrl) && Intrinsics.m19854a(this.requestUrl, removedHtmlElement.requestUrl) && Intrinsics.m19854a(this.referrerUrl, removedHtmlElement.referrerUrl) && Intrinsics.m19854a(this.domain, removedHtmlElement.domain) && this.creationTime == removedHtmlElement.creationTime && Intrinsics.m19854a(this.resourceTypes, removedHtmlElement.resourceTypes);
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
        public final EnumSet<ResourceType> m1007j() {
            return this.resourceTypes;
        }

        public String toString() {
            return "RemovedHtmlElement(packageName=" + this.packageName + ", htmlElementName=" + this.htmlElementName + ", htmlElement=" + this.htmlElement + ", appliedRule=" + this.appliedRule + ", blockedUrl=" + this.blockedUrl + ", requestUrl=" + this.requestUrl + ", referrerUrl=" + this.referrerUrl + ", domain=" + this.domain + ", creationTime=" + this.creationTime + ", resourceTypes=" + this.resourceTypes + ")";
        }

        public /* synthetic */ RemovedHtmlElement(String str, String str2, String str3, NativeFilterRule nativeFilterRule, String str4, String str5, String str6, String str7, long j9, EnumSet enumSet, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? "" : str2, (i9 & 4) == 0 ? str3 : "", (i9 & 8) != 0 ? null : nativeFilterRule, (i9 & 16) != 0 ? null : str4, (i9 & 32) != 0 ? null : str5, (i9 & 64) != 0 ? null : str6, (i9 & 128) != 0 ? null : str7, (i9 & 256) != 0 ? 0L : j9, (i9 & 512) == 0 ? enumSet : null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemovedHtmlElement(String packageName, String htmlElementName, String htmlElement, NativeFilterRule nativeFilterRule, String str, String str2, String str3, String str4, long j9, EnumSet<ResourceType> enumSet) {
            super(null);
            Intrinsics.m19859f(packageName, "packageName");
            Intrinsics.m19859f(htmlElementName, "htmlElementName");
            Intrinsics.m19859f(htmlElement, "htmlElement");
            this.packageName = packageName;
            this.htmlElementName = htmlElementName;
            this.htmlElement = htmlElement;
            this.appliedRule = nativeFilterRule;
            this.blockedUrl = str;
            this.requestUrl = str2;
            this.referrerUrl = str3;
            this.domain = str4;
            this.creationTime = j9;
            this.resourceTypes = enumSet;
        }
    }

    /* JADX INFO: renamed from: E.h$s, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b\u001b\u0010)R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u0010)¨\u00063"}, m19802d2 = {"LE/h$s;", "LE/h;", "", "packageName", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "requestUrl", "", "creationTime", "elapsedTime", "Lcom/adguard/filter/NativeFilterRule;", "appliedRule", "sent", "received", "<init>", "(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLcom/adguard/filter/NativeFilterRule;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "f", "j", "Ljava/net/InetSocketAddress;", "c", "()Ljava/net/InetSocketAddress;", "k", DateTokenConverter.CONVERTER_KEY, "l", "h", "m", "J", "b", "()J", "n", "e", "o", "Lcom/adguard/filter/NativeFilterRule;", "a", "()Lcom/adguard/filter/NativeFilterRule;", "p", "q", "g", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
            return Intrinsics.m19854a(this.packageName, whitelistedByNetworkRuleRequest.packageName) && Intrinsics.m19854a(this.destinationAddress, whitelistedByNetworkRuleRequest.destinationAddress) && Intrinsics.m19854a(this.domain, whitelistedByNetworkRuleRequest.domain) && Intrinsics.m19854a(this.requestUrl, whitelistedByNetworkRuleRequest.requestUrl) && this.creationTime == whitelistedByNetworkRuleRequest.creationTime && this.elapsedTime == whitelistedByNetworkRuleRequest.elapsedTime && Intrinsics.m19854a(this.appliedRule, whitelistedByNetworkRuleRequest.appliedRule) && this.sent == whitelistedByNetworkRuleRequest.sent && this.received == whitelistedByNetworkRuleRequest.received;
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

        public /* synthetic */ WhitelistedByNetworkRuleRequest(String str, InetSocketAddress inetSocketAddress, String str2, String str3, long j9, long j10, NativeFilterRule nativeFilterRule, long j11, long j12, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? null : inetSocketAddress, (i9 & 4) != 0 ? null : str2, (i9 & 8) != 0 ? null : str3, (i9 & 16) != 0 ? 0L : j9, (i9 & 32) != 0 ? 0L : j10, (i9 & 64) == 0 ? nativeFilterRule : null, (i9 & 128) != 0 ? 0L : j11, (i9 & 256) == 0 ? j12 : 0L);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WhitelistedByNetworkRuleRequest(String packageName, InetSocketAddress inetSocketAddress, String str, String str2, long j9, long j10, NativeFilterRule nativeFilterRule, long j11, long j12) {
            super(null);
            Intrinsics.m19859f(packageName, "packageName");
            this.packageName = packageName;
            this.destinationAddress = inetSocketAddress;
            this.domain = str;
            this.requestUrl = str2;
            this.creationTime = j9;
            this.elapsedTime = j10;
            this.appliedRule = nativeFilterRule;
            this.sent = j11;
            this.received = j12;
        }
    }

    /* JADX INFO: renamed from: E.h$t */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<SerializedJsonView, Unit> {
        public t() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m1017a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            FilteringLogEvents.INSTANCE.m930J(view, ((RegularProxyRequest) FilteringLogEvents.this).getRequest());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m1017a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$u */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: E.h$u$a */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", "E", "Lf3/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/Enum;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, RequestFailedReason, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f805e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m1019a(SerializedJsonView arrayView, RequestFailedReason requestFailedReason) {
                Intrinsics.m19859f(arrayView, "arrayView");
                arrayView.mo10238d(requestFailedReason.name());
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, RequestFailedReason requestFailedReason) {
                m1019a(serializedJsonView, requestFailedReason);
                return Unit.f18551a;
            }
        }

        public u() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m1018a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            FilteringLogEvents.INSTANCE.m930J(view, ((FailedProxyRequest) FilteringLogEvents.this).getRequest());
            EnumSet<RequestFailedReason> enumSetM982a = ((FailedProxyRequest) FilteringLogEvents.this).m982a();
            if (enumSetM982a == null) {
                return;
            }
            view.mo10239e("requestFailedReason", _Collections.m21902Z0(enumSetM982a), a.f805e);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m1018a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$v */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class v extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: E.h$v$a */
        /* JADX INFO: compiled from: FilteringLogEvents.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", "E", "Lf3/b;", "arrayView", "kotlin.jvm.PlatformType", "item", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/Enum;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, ResourceType, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f807e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m1021a(SerializedJsonView arrayView, ResourceType resourceType) {
                Intrinsics.m19859f(arrayView, "arrayView");
                arrayView.mo10238d(resourceType.name());
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, ResourceType resourceType) {
                m1021a(serializedJsonView, resourceType);
                return Unit.f18551a;
            }
        }

        public v() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m1020a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10236b("packageName", ((RemovedHtmlElement) FilteringLogEvents.this).getPackageName());
            view.mo10236b("htmlElementName", ((RemovedHtmlElement) FilteringLogEvents.this).getHtmlElementName());
            view.mo10236b("htmlElement", ((RemovedHtmlElement) FilteringLogEvents.this).getHtmlElement());
            FilteringLogEvents.INSTANCE.m926F(view, "appliedRule", ((RemovedHtmlElement) FilteringLogEvents.this).getAppliedRule());
            String blockedUrl = ((RemovedHtmlElement) FilteringLogEvents.this).getBlockedUrl();
            if (blockedUrl != null) {
                view.mo10236b("blockedUrl", blockedUrl);
            }
            String requestUrl = ((RemovedHtmlElement) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo10236b("requestUrl", requestUrl);
            }
            String referrerUrl = ((RemovedHtmlElement) FilteringLogEvents.this).getReferrerUrl();
            if (referrerUrl != null) {
                view.mo10236b("referrerUrl", referrerUrl);
            }
            String domain = ((RemovedHtmlElement) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo10236b("domain", domain);
            }
            view.mo10237c("creationTime", Long.valueOf(((RemovedHtmlElement) FilteringLogEvents.this).getCreationTime()));
            EnumSet<ResourceType> enumSetM1007j = ((RemovedHtmlElement) FilteringLogEvents.this).m1007j();
            if (enumSetM1007j == null) {
                return;
            }
            view.mo10239e("resourceTypes", _Collections.m21902Z0(enumSetM1007j), a.f807e);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m1020a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$w */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class w extends Lambda implements Function1<SerializedJsonView, Unit> {
        public w() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m1022a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10236b("packageName", ((ModifiedCookie) FilteringLogEvents.this).getPackageName());
            CookieModifiedEvent.CookieModifySource source = ((ModifiedCookie) FilteringLogEvents.this).getSource();
            if (source != null) {
                view.mo10236b("source", source.name());
            }
            view.mo10236b("originalCookieValue", ((ModifiedCookie) FilteringLogEvents.this).getOriginalCookieValue());
            view.mo10236b("originalCookieName", ((ModifiedCookie) FilteringLogEvents.this).getOriginalCookieName());
            view.mo10236b("modifiedCookieValue", ((ModifiedCookie) FilteringLogEvents.this).getModifiedCookieValue());
            view.mo10236b("modifiedCookieName", ((ModifiedCookie) FilteringLogEvents.this).getModifiedCookieName());
            FilteringLogEvents.INSTANCE.m927G(view, "appliedRules", ((ModifiedCookie) FilteringLogEvents.this).getAppliedRules());
            String requestUrl = ((ModifiedCookie) FilteringLogEvents.this).getRequestUrl();
            if (requestUrl != null) {
                view.mo10236b("requestUrl", requestUrl);
            }
            String referrerUrl = ((ModifiedCookie) FilteringLogEvents.this).getReferrerUrl();
            if (referrerUrl != null) {
                view.mo10236b("referrerUrl", referrerUrl);
            }
            String domain = ((ModifiedCookie) FilteringLogEvents.this).getDomain();
            if (domain != null) {
                view.mo10236b("domain", domain);
            }
            view.mo10237c("creationTime", Long.valueOf(((ModifiedCookie) FilteringLogEvents.this).getCreationTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m1022a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$x */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class x extends Lambda implements Function1<SerializedJsonView, Unit> {
        public x() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m1023a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            Companion companion = FilteringLogEvents.INSTANCE;
            companion.m925E(view, ((BlockedDnsRequest) FilteringLogEvents.this).getRequest());
            companion.m929I(view, "rules", ((BlockedDnsRequest) FilteringLogEvents.this).m885c());
            view.mo10236b("blockingReason", ((BlockedDnsRequest) FilteringLogEvents.this).getBlockingReason().name());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m1023a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$y */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class y extends Lambda implements Function1<SerializedJsonView, Unit> {
        public y() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m1024a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            Companion companion = FilteringLogEvents.INSTANCE;
            companion.m925E(view, ((AllowedDnsRequest) FilteringLogEvents.this).getRequest());
            companion.m929I(view, "rules", ((AllowedDnsRequest) FilteringLogEvents.this).m866b());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m1024a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: E.h$z */
    /* JADX INFO: compiled from: FilteringLogEvents.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class z extends Lambda implements Function1<SerializedJsonView, Unit> {
        public z() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m1025a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            FilteringLogEvents.INSTANCE.m925E(view, ((RegularDnsRequest) FilteringLogEvents.this).getRequest());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m1025a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    public FilteringLogEvents() {
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        if (this instanceof BlockedByFirewallRequest) {
            view.mo10235a("blockedByFirewallRequest", new A());
            return;
        }
        if (this instanceof BlockedByNetworkRuleRequest) {
            view.mo10235a("blockedByNetworkRuleRequest", new B());
            return;
        }
        if (this instanceof BlockedGQuicRequest) {
            view.mo10235a("blockedGQuicRequest", new C());
            return;
        }
        if (this instanceof BypassedRequest) {
            view.mo10235a("bypassedRequest", new D());
            return;
        }
        if (this instanceof WhitelistedByNetworkRuleRequest) {
            view.mo10235a("whitelistedByNetworkRuleRequest", new E());
            return;
        }
        if (this instanceof BlockedProxyRequest) {
            view.mo10235a("blockedProxyRequest", new F());
            return;
        }
        if (this instanceof AllowedProxyRequest) {
            view.mo10235a("allowedProxyRequest", new G());
            return;
        }
        if (this instanceof MetaModifiedProxyRequest) {
            view.mo10235a("metaModifiedProxyRequest", new H());
            return;
        }
        if (this instanceof ContentModifiedProxyRequest) {
            view.mo10235a("contentModifiedProxyRequest", new I());
            return;
        }
        if (this instanceof RegularProxyRequest) {
            view.mo10235a("regularProxyRequest", new t());
            return;
        }
        if (this instanceof FailedProxyRequest) {
            view.mo10235a("failedProxyRequest", new u());
            return;
        }
        if (this instanceof RemovedHtmlElement) {
            view.mo10235a("removedHtmlElement", new v());
            return;
        }
        if (this instanceof ModifiedCookie) {
            view.mo10235a("modifiedCookie", new w());
            return;
        }
        if (this instanceof BlockedDnsRequest) {
            view.mo10235a("blockedDnsRequest", new x());
        } else if (this instanceof AllowedDnsRequest) {
            view.mo10235a("allowedDnsRequest", new y());
        } else if (this instanceof RegularDnsRequest) {
            view.mo10235a("regularDnsRequest", new z());
        }
    }

    public /* synthetic */ FilteringLogEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
