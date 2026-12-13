package p060G;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;
import p308d3.ResourceType;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G.k, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilteringLogEventFilter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001!BM\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010!\u001a\u00020\u0011*\u00020\u001f2\u0006\u0010 \u001a\u00020\u0003H\u0002¢\u0006\u0004\b!\u0010\"R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010#\u001a\u0004\b&\u0010%R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b'\u0010%R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%¨\u0006-"}, m34209d2 = {"LG/k;", "", "", "LG/g;", "requestTypes", "LG/f;", "requestOrigins", "LG/e;", "eventTypes", "Ld3/a;", "resourceTypes", "", "apps", "<init>", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "LG/h;", NotificationCompat.CATEGORY_EVENT, "", "b", "(LG/h;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "thirdPartyRequest", "c", "(Z)Z", "LG/h$o;", "type", "a", "(LG/h$o;LG/g;)Z", "Ljava/util/Set;", "getRequestTypes", "()Ljava/util/Set;", "getRequestOrigins", "getEventTypes", DateTokenConverter.CONVERTER_KEY, "getResourceTypes", "e", "getApps", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class FilteringLogEventFilter {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Set<FilterRequestType> requestTypes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Set<FilterRequestOrigin> requestOrigins;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Set<FilterEventType> eventTypes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Set<ResourceType> resourceTypes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Set<String> apps;

    /* JADX INFO: renamed from: G.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilteringLogEventFilter.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LG/k$a;", "", "<init>", "()V", "LG/h;", NotificationCompat.CATEGORY_EVENT, "LG/e;", "a", "(LG/h;)LG/e;", "", "b", "(LG/h;)Ljava/lang/String;", "c", "", "Ld3/a;", DateTokenConverter.CONVERTER_KEY, "(LG/h;)Ljava/util/Set;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: G.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FilteringLogEventFilter.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C10883a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f2314a;

            static {
                int[] iArr = new int[ProxyRequestType.values().length];
                try {
                    iArr[ProxyRequestType.WebRequest.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProxyRequestType.TunnelRequest.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ProxyRequestType.Connection.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f2314a = iArr;
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final FilterEventType m3533a(FilteringLogEvents event) {
            Intrinsics3.m34267g(event, "event");
            if (event instanceof FilteringLogEvents.k) {
                return FilterEventType.DNS;
            }
            if (event instanceof FilteringLogEvents.o) {
                int i10 = C10883a.f2314a[((FilteringLogEvents.o) event).getRequest().m3647z().ordinal()];
                if (i10 == 1) {
                    return FilterEventType.WebRequest;
                }
                if (i10 == 2) {
                    return FilterEventType.HttpsTunnel;
                }
                if (i10 == 3) {
                    return FilterEventType.Connection;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (event instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
                return FilterEventType.WebRequest;
            }
            if (event instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
                return FilterEventType.WebRequest;
            }
            if (event instanceof FilteringLogEvents.BlockedGQuicRequest) {
                return FilterEventType.Connection;
            }
            if (event instanceof FilteringLogEvents.BlockedByFirewallRequest) {
                return FilterEventType.Firewall;
            }
            if (event instanceof FilteringLogEvents.BypassedRequest) {
                return FilterEventType.Connection;
            }
            if (event instanceof FilteringLogEvents.RemovedHtmlElement) {
                return FilterEventType.RemovedHtmlElement;
            }
            if (event instanceof FilteringLogEvents.ModifiedCookie) {
                return FilterEventType.CookieModified;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: b */
        public final String m3534b(FilteringLogEvents event) {
            Intrinsics3.m34267g(event, "event");
            if (event instanceof FilteringLogEvents.BlockedByFirewallRequest) {
                return ((FilteringLogEvents.BlockedByFirewallRequest) event).getPackageName();
            }
            if (event instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
                return ((FilteringLogEvents.BlockedByNetworkRuleRequest) event).getPackageName();
            }
            if (event instanceof FilteringLogEvents.BlockedGQuicRequest) {
                return ((FilteringLogEvents.BlockedGQuicRequest) event).getPackageName();
            }
            if (event instanceof FilteringLogEvents.BypassedRequest) {
                return ((FilteringLogEvents.BypassedRequest) event).getPackageName();
            }
            if (event instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
                return ((FilteringLogEvents.WhitelistedByNetworkRuleRequest) event).getPackageName();
            }
            if (event instanceof FilteringLogEvents.o) {
                return ((FilteringLogEvents.o) event).getRequest().getPackageName();
            }
            if (event instanceof FilteringLogEvents.RemovedHtmlElement) {
                return ((FilteringLogEvents.RemovedHtmlElement) event).getPackageName();
            }
            if (event instanceof FilteringLogEvents.ModifiedCookie) {
                return ((FilteringLogEvents.ModifiedCookie) event).getPackageName();
            }
            if (event instanceof FilteringLogEvents.k) {
                return ((FilteringLogEvents.k) event).getRequest().getPackageName();
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: c */
        public final String m3535c(FilteringLogEvents event) {
            Intrinsics3.m34267g(event, "event");
            if (event instanceof FilteringLogEvents.BlockedByFirewallRequest) {
                FilteringLogEvents.BlockedByFirewallRequest blockedByFirewallRequest = (FilteringLogEvents.BlockedByFirewallRequest) event;
                String requestUrl = blockedByFirewallRequest.getRequestUrl();
                return requestUrl == null ? blockedByFirewallRequest.getDomain() : requestUrl;
            }
            if (event instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
                FilteringLogEvents.BlockedByNetworkRuleRequest blockedByNetworkRuleRequest = (FilteringLogEvents.BlockedByNetworkRuleRequest) event;
                String requestUrl2 = blockedByNetworkRuleRequest.getRequestUrl();
                return requestUrl2 == null ? blockedByNetworkRuleRequest.getDomain() : requestUrl2;
            }
            if (event instanceof FilteringLogEvents.BlockedGQuicRequest) {
                FilteringLogEvents.BlockedGQuicRequest blockedGQuicRequest = (FilteringLogEvents.BlockedGQuicRequest) event;
                String requestUrl3 = blockedGQuicRequest.getRequestUrl();
                return requestUrl3 == null ? blockedGQuicRequest.getDomain() : requestUrl3;
            }
            if (event instanceof FilteringLogEvents.BypassedRequest) {
                FilteringLogEvents.BypassedRequest bypassedRequest = (FilteringLogEvents.BypassedRequest) event;
                String requestUrl4 = bypassedRequest.getRequestUrl();
                return requestUrl4 == null ? bypassedRequest.getDomain() : requestUrl4;
            }
            if (event instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
                FilteringLogEvents.WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest = (FilteringLogEvents.WhitelistedByNetworkRuleRequest) event;
                String requestUrl5 = whitelistedByNetworkRuleRequest.getRequestUrl();
                return requestUrl5 == null ? whitelistedByNetworkRuleRequest.getDomain() : requestUrl5;
            }
            if (event instanceof FilteringLogEvents.o) {
                FilteringLogEvents.o oVar = (FilteringLogEvents.o) event;
                String requestUrl6 = oVar.getRequest().getRequestUrl();
                return requestUrl6 == null ? oVar.getRequest().getDomain() : requestUrl6;
            }
            if (event instanceof FilteringLogEvents.RemovedHtmlElement) {
                FilteringLogEvents.RemovedHtmlElement removedHtmlElement = (FilteringLogEvents.RemovedHtmlElement) event;
                String requestUrl7 = removedHtmlElement.getRequestUrl();
                return requestUrl7 == null ? removedHtmlElement.getDomain() : requestUrl7;
            }
            if (event instanceof FilteringLogEvents.ModifiedCookie) {
                FilteringLogEvents.ModifiedCookie modifiedCookie = (FilteringLogEvents.ModifiedCookie) event;
                String requestUrl8 = modifiedCookie.getRequestUrl();
                return requestUrl8 == null ? modifiedCookie.getDomain() : requestUrl8;
            }
            if (!(event instanceof FilteringLogEvents.k)) {
                throw new NoWhenBranchMatchedException();
            }
            FilteringLogEvents.k kVar = (FilteringLogEvents.k) event;
            String requestUrl9 = kVar.getRequest().getRequestUrl();
            return requestUrl9 == null ? kVar.getRequest().getDomain() : requestUrl9;
        }

        /* JADX INFO: renamed from: d */
        public final Set<ResourceType> m3536d(FilteringLogEvents event) {
            Intrinsics3.m34267g(event, "event");
            EnumSet<ResourceType> enumSetM3641t = event instanceof FilteringLogEvents.o ? ((FilteringLogEvents.o) event).getRequest().m3641t() : null;
            if (enumSetM3641t != null) {
                EnumSet<ResourceType> enumSet = enumSetM3641t.isEmpty() ^ true ? enumSetM3641t : null;
                if (enumSet != null) {
                    return enumSet;
                }
            }
            EnumSet enumSetOf = EnumSet.of(ResourceType.OTHER);
            Intrinsics3.m34266f(enumSetOf, "of(...)");
            return enumSetOf;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilteringLogEventFilter(Set<? extends FilterRequestType> requestTypes, Set<? extends FilterRequestOrigin> requestOrigins, Set<? extends FilterEventType> eventTypes, Set<? extends ResourceType> resourceTypes, Set<String> apps) {
        Intrinsics3.m34267g(requestTypes, "requestTypes");
        Intrinsics3.m34267g(requestOrigins, "requestOrigins");
        Intrinsics3.m34267g(eventTypes, "eventTypes");
        Intrinsics3.m34267g(resourceTypes, "resourceTypes");
        Intrinsics3.m34267g(apps, "apps");
        this.requestTypes = requestTypes;
        this.requestOrigins = requestOrigins;
        this.eventTypes = eventTypes;
        this.resourceTypes = resourceTypes;
        this.apps = apps;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3530a(FilteringLogEvents.o oVar, FilterRequestType filterRequestType) {
        return m3532c(oVar.getRequest().getThirdPartyRequest()) && this.requestTypes.contains(filterRequestType);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3531b(FilteringLogEvents event) {
        Intrinsics3.m34267g(event, "event");
        Companion companion = INSTANCE;
        FilterEventType filterEventTypeM3533a = companion.m3533a(event);
        if (this.eventTypes.isEmpty() || !this.eventTypes.contains(filterEventTypeM3533a)) {
            return false;
        }
        if (filterEventTypeM3533a == FilterEventType.WebRequest) {
            if (this.resourceTypes.isEmpty()) {
                return false;
            }
            Set<ResourceType> setM3536d = companion.m3536d(event);
            if (!(setM3536d instanceof Collection) || !setM3536d.isEmpty()) {
                Iterator<T> it = setM3536d.iterator();
                while (it.hasNext()) {
                    if (this.resourceTypes.contains((ResourceType) it.next())) {
                    }
                }
            }
            return false;
        }
        if ((!this.apps.isEmpty()) && !this.apps.contains(INSTANCE.m3534b(event))) {
            return false;
        }
        if (event instanceof FilteringLogEvents.BlockedByFirewallRequest) {
            return this.requestTypes.contains(FilterRequestType.Blocked);
        }
        if (event instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
            return this.requestTypes.contains(FilterRequestType.Blocked);
        }
        if (event instanceof FilteringLogEvents.BlockedGQuicRequest) {
            return this.requestTypes.contains(FilterRequestType.Blocked);
        }
        if (event instanceof FilteringLogEvents.BypassedRequest) {
            return this.requestTypes.contains(FilterRequestType.Bypassed);
        }
        if (event instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
            return this.requestTypes.contains(FilterRequestType.Whitelisted);
        }
        if (event instanceof FilteringLogEvents.BlockedProxyRequest) {
            return m3530a((FilteringLogEvents.o) event, FilterRequestType.Blocked);
        }
        if (event instanceof FilteringLogEvents.AllowedProxyRequest) {
            return m3530a((FilteringLogEvents.o) event, FilterRequestType.Whitelisted);
        }
        if (event instanceof FilteringLogEvents.MetaModifiedProxyRequest) {
            return m3530a((FilteringLogEvents.o) event, FilterRequestType.MetaModified);
        }
        if (event instanceof FilteringLogEvents.ContentModifiedProxyRequest) {
            return m3530a((FilteringLogEvents.o) event, FilterRequestType.Modified);
        }
        if (event instanceof FilteringLogEvents.RegularProxyRequest) {
            return m3530a((FilteringLogEvents.o) event, FilterRequestType.Regular);
        }
        if (event instanceof FilteringLogEvents.FailedProxyRequest) {
            return m3530a((FilteringLogEvents.o) event, FilterRequestType.Failed);
        }
        if (event instanceof FilteringLogEvents.RemovedHtmlElement) {
            return this.requestTypes.contains(FilterRequestType.Blocked);
        }
        if (event instanceof FilteringLogEvents.ModifiedCookie) {
            return this.requestTypes.contains(FilterRequestType.Modified);
        }
        if (event instanceof FilteringLogEvents.BlockedDnsRequest) {
            return this.requestTypes.contains(FilterRequestType.Blocked);
        }
        if (event instanceof FilteringLogEvents.AllowedDnsRequest) {
            return this.requestTypes.contains(FilterRequestType.Whitelisted);
        }
        if (event instanceof FilteringLogEvents.RegularDnsRequest) {
            return this.requestTypes.contains(FilterRequestType.Regular);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3532c(boolean thirdPartyRequest) {
        if (this.requestOrigins.isEmpty()) {
            return false;
        }
        if (thirdPartyRequest || this.requestOrigins.contains(FilterRequestOrigin.FirstParty)) {
            return !thirdPartyRequest || this.requestOrigins.contains(FilterRequestOrigin.ThirdParty);
        }
        return false;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilteringLogEventFilter)) {
            return false;
        }
        FilteringLogEventFilter filteringLogEventFilter = (FilteringLogEventFilter) other;
        return Intrinsics3.m34262b(this.requestTypes, filteringLogEventFilter.requestTypes) && Intrinsics3.m34262b(this.requestOrigins, filteringLogEventFilter.requestOrigins) && Intrinsics3.m34262b(this.eventTypes, filteringLogEventFilter.eventTypes) && Intrinsics3.m34262b(this.resourceTypes, filteringLogEventFilter.resourceTypes) && Intrinsics3.m34262b(this.apps, filteringLogEventFilter.apps);
    }

    public int hashCode() {
        return (((((((this.requestTypes.hashCode() * 31) + this.requestOrigins.hashCode()) * 31) + this.eventTypes.hashCode()) * 31) + this.resourceTypes.hashCode()) * 31) + this.apps.hashCode();
    }

    public String toString() {
        return "FilteringLogEventFilter(requestTypes=" + this.requestTypes + ", requestOrigins=" + this.requestOrigins + ", eventTypes=" + this.eventTypes + ", resourceTypes=" + this.resourceTypes + ", apps=" + this.apps + ")";
    }
}
