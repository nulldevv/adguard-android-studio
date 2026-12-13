package p193T2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.proxy.CookieModifiedEvent;
import com.adguard.corelibs.proxy.FilteringLogAction;
import com.adguard.corelibs.proxy.HtmlElementRemovedEvent;
import com.adguard.corelibs.proxy.HttpHeader;
import com.adguard.corelibs.proxy.RequestProcessedEvent;
import com.adguard.corelibs.proxy.RequestStatus;
import com.adguard.filter.NativeFilterRule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p060G.FilteringLogEventMapping;
import p060G.FilteringLogEvents;
import p139N8.Strings2;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T2.d, reason: use source file name */
/* JADX INFO: compiled from: FilterRuleActionSupporter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u0004\u0018\u00010\u0006*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0006*\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0006*\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0006*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\t*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u0004\u0018\u00010\u0006*\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010(\u001a\u0004\u0018\u00010'*\n\u0018\u00010%j\u0004\u0018\u0001`&H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\b\u0012\u0004\u0012\u00020!0\t*\u00020*H\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, m34209d2 = {"LT2/d;", "", "<init>", "()V", "LG/h;", NotificationCompat.CATEGORY_EVENT, "LT2/c;", "a", "(LG/h;)LT2/c;", "", "b", "(LG/h;)Ljava/util/List;", "LG/h$h;", "e", "(LG/h$h;)LT2/c;", "LG/h$d;", DateTokenConverter.CONVERTER_KEY, "(LG/h$d;)LT2/c;", "LG/h$s;", "j", "(LG/h$s;)LT2/c;", "LG/h$k;", "f", "(LG/h$k;)LT2/c;", "LG/h$n;", "g", "(LG/h$n;)LT2/c;", "LG/h$r;", IntegerTokenConverter.CONVERTER_KEY, "(LG/h$r;)LT2/c;", "LG/h$o;", "k", "(LG/h$o;)Ljava/util/List;", "Lcom/adguard/filter/NativeFilterRule;", "rule", "h", "(LG/h$o;Lcom/adguard/filter/NativeFilterRule;)LT2/c;", "Lcom/adguard/corelibs/proxy/FilteringLogAction$Code;", "Lcom/adguard/android/ui/viewmodel/request_details/CoreLibsFilteringLogActionCode;", "LT2/k;", "l", "(Lcom/adguard/corelibs/proxy/FilteringLogAction$Code;)LT2/k;", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "c", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterRuleActionSupporter {

    /* JADX INFO: renamed from: a */
    public static final FilterRuleActionSupporter f9937a = new FilterRuleActionSupporter();

    /* JADX INFO: renamed from: T2.d$a */
    /* JADX INFO: compiled from: FilterRuleActionSupporter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9938a;

        static {
            int[] iArr = new int[FilteringLogAction.Code.values().length];
            try {
                iArr[FilteringLogAction.Code.BLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilteringLogAction.Code.UNBLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9938a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final FilterRuleAction m11419a(FilteringLogEvents event) {
        Intrinsics3.m34267g(event, "event");
        if ((event instanceof FilteringLogEvents.BlockedByFirewallRequest) || (event instanceof FilteringLogEvents.BlockedGQuicRequest)) {
            return null;
        }
        if (event instanceof FilteringLogEvents.BypassedRequest) {
            return m11423e((FilteringLogEvents.BypassedRequest) event);
        }
        if (event instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
            return m11422d((FilteringLogEvents.BlockedByNetworkRuleRequest) event);
        }
        if (event instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
            return m11428j((FilteringLogEvents.WhitelistedByNetworkRuleRequest) event);
        }
        if (event instanceof FilteringLogEvents.k) {
            return m11424f((FilteringLogEvents.k) event);
        }
        if (event instanceof FilteringLogEvents.ModifiedCookie) {
            return m11425g((FilteringLogEvents.ModifiedCookie) event);
        }
        if (event instanceof FilteringLogEvents.RemovedHtmlElement) {
            return m11427i((FilteringLogEvents.RemovedHtmlElement) event);
        }
        if (event instanceof FilteringLogEvents.o) {
            return m11426h((FilteringLogEvents.o) event, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b */
    public final List<FilterRuleAction> m11420b(FilteringLogEvents event) {
        Intrinsics3.m34267g(event, "event");
        return event instanceof FilteringLogEvents.o ? m11429k((FilteringLogEvents.o) event) : Collections4.m28628q(m11419a(event));
    }

    /* JADX INFO: renamed from: c */
    public final List<NativeFilterRule> m11421c(RequestProcessedEvent.AppliedRules appliedRules) {
        List listM28614c = CollectionsJVM.m28614c();
        NativeFilterRule nativeFilterRule = appliedRules.url;
        if (nativeFilterRule != null) {
            Intrinsics3.m34264d(nativeFilterRule);
            listM28614c.add(nativeFilterRule);
        }
        NativeFilterRule nativeFilterRule2 = appliedRules.referrer;
        if (nativeFilterRule2 != null) {
            Intrinsics3.m34264d(nativeFilterRule2);
            listM28614c.add(nativeFilterRule2);
        }
        NativeFilterRule[] nativeFilterRuleArr = appliedRules.removeparam;
        if (nativeFilterRuleArr != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr);
            for (NativeFilterRule nativeFilterRule3 : nativeFilterRuleArr) {
                Intrinsics3.m34264d(nativeFilterRule3);
                listM28614c.add(nativeFilterRule3);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr2 = appliedRules.urltransform;
        if (nativeFilterRuleArr2 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr2);
            for (NativeFilterRule nativeFilterRule4 : nativeFilterRuleArr2) {
                Intrinsics3.m34264d(nativeFilterRule4);
                listM28614c.add(nativeFilterRule4);
            }
        }
        NativeFilterRule nativeFilterRule5 = appliedRules.basicContent;
        if (nativeFilterRule5 != null) {
            Intrinsics3.m34264d(nativeFilterRule5);
            listM28614c.add(nativeFilterRule5);
        }
        NativeFilterRule[] nativeFilterRuleArr3 = appliedRules.xmlprune;
        if (nativeFilterRuleArr3 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr3);
            for (NativeFilterRule nativeFilterRule6 : nativeFilterRuleArr3) {
                Intrinsics3.m34264d(nativeFilterRule6);
                listM28614c.add(nativeFilterRule6);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr4 = appliedRules.jsonprune;
        if (nativeFilterRuleArr4 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr4);
            for (NativeFilterRule nativeFilterRule7 : nativeFilterRuleArr4) {
                Intrinsics3.m34264d(nativeFilterRule7);
                listM28614c.add(nativeFilterRule7);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr5 = appliedRules.hls;
        if (nativeFilterRuleArr5 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr5);
            for (NativeFilterRule nativeFilterRule8 : nativeFilterRuleArr5) {
                Intrinsics3.m34264d(nativeFilterRule8);
                listM28614c.add(nativeFilterRule8);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr6 = appliedRules.csp;
        if (nativeFilterRuleArr6 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr6);
            for (NativeFilterRule nativeFilterRule9 : nativeFilterRuleArr6) {
                Intrinsics3.m34264d(nativeFilterRule9);
                listM28614c.add(nativeFilterRule9);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr7 = appliedRules.replace;
        if (nativeFilterRuleArr7 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr7);
            for (NativeFilterRule nativeFilterRule10 : nativeFilterRuleArr7) {
                Intrinsics3.m34264d(nativeFilterRule10);
                listM28614c.add(nativeFilterRule10);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr8 = appliedRules.removeheader;
        if (nativeFilterRuleArr8 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr8);
            for (NativeFilterRule nativeFilterRule11 : nativeFilterRuleArr8) {
                Intrinsics3.m34264d(nativeFilterRule11);
                listM28614c.add(nativeFilterRule11);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr9 = appliedRules.permissions;
        if (nativeFilterRuleArr9 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr9);
            for (NativeFilterRule nativeFilterRule12 : nativeFilterRuleArr9) {
                Intrinsics3.m34264d(nativeFilterRule12);
                listM28614c.add(nativeFilterRule12);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr10 = appliedRules.referrerpolicy;
        if (nativeFilterRuleArr10 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr10);
            for (NativeFilterRule nativeFilterRule13 : nativeFilterRuleArr10) {
                Intrinsics3.m34264d(nativeFilterRule13);
                listM28614c.add(nativeFilterRule13);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr11 = appliedRules.cookie;
        if (nativeFilterRuleArr11 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr11);
            for (NativeFilterRule nativeFilterRule14 : nativeFilterRuleArr11) {
                Intrinsics3.m34264d(nativeFilterRule14);
                listM28614c.add(nativeFilterRule14);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr12 = appliedRules.stealth;
        if (nativeFilterRuleArr12 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr12);
            for (NativeFilterRule nativeFilterRule15 : nativeFilterRuleArr12) {
                Intrinsics3.m34264d(nativeFilterRule15);
                listM28614c.add(nativeFilterRule15);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr13 = appliedRules.extension;
        if (nativeFilterRuleArr13 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr13);
            for (NativeFilterRule nativeFilterRule16 : nativeFilterRuleArr13) {
                Intrinsics3.m34264d(nativeFilterRule16);
                listM28614c.add(nativeFilterRule16);
            }
        }
        return CollectionsJVM.m28612a(listM28614c);
    }

    /* JADX INFO: renamed from: d */
    public final FilterRuleAction m11422d(FilteringLogEvents.BlockedByNetworkRuleRequest blockedByNetworkRuleRequest) {
        RuleType2 ruleType2M11430l;
        RequestProcessedEvent requestProcessedEvent = new RequestProcessedEvent();
        requestProcessedEvent.appName = blockedByNetworkRuleRequest.getPackageName();
        RequestProcessedEvent.AppliedRules appliedRules = new RequestProcessedEvent.AppliedRules();
        appliedRules.url = blockedByNetworkRuleRequest.getAppliedRule();
        requestProcessedEvent.appliedRules = appliedRules;
        requestProcessedEvent.remoteAddress = blockedByNetworkRuleRequest.getDestinationAddress();
        requestProcessedEvent.mainRequestStatus = RequestStatus.BLOCKED;
        FilteringLogAction filteringLogActionActionFromEvent = FilteringLogAction.actionFromEvent(requestProcessedEvent);
        if (filteringLogActionActionFromEvent == null || (ruleType2M11430l = m11430l(filteringLogActionActionFromEvent.getCode())) == null) {
            return null;
        }
        return new NativeFilterRuleAction(filteringLogActionActionFromEvent, requestProcessedEvent, ruleType2M11430l, null);
    }

    /* JADX INFO: renamed from: e */
    public final FilterRuleAction m11423e(FilteringLogEvents.BypassedRequest bypassedRequest) {
        RuleType2 ruleType2M11430l;
        RequestProcessedEvent requestProcessedEvent = new RequestProcessedEvent();
        requestProcessedEvent.appName = bypassedRequest.getPackageName();
        requestProcessedEvent.appliedRules = new RequestProcessedEvent.AppliedRules();
        requestProcessedEvent.remoteAddress = bypassedRequest.getDestinationAddress();
        requestProcessedEvent.mainRequestStatus = RequestStatus.NONE;
        FilteringLogAction filteringLogActionActionFromEvent = FilteringLogAction.actionFromEvent(requestProcessedEvent);
        if (filteringLogActionActionFromEvent == null || (ruleType2M11430l = m11430l(filteringLogActionActionFromEvent.getCode())) == null) {
            return null;
        }
        return new NativeFilterRuleAction(filteringLogActionActionFromEvent, requestProcessedEvent, ruleType2M11430l, null);
    }

    /* JADX INFO: renamed from: f */
    public final FilterRuleAction m11424f(FilteringLogEvents.k kVar) {
        String strM9067u0;
        String domain = kVar.getRequest().getDomain();
        if (domain == null || (strM9067u0 = Strings2.m9067u0(domain, ".")) == null) {
            return null;
        }
        List listM28627p = Collections4.m28627p("||" + strM9067u0 + "^", "0.0.0.0 " + strM9067u0);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28627p, 10));
        Iterator it = listM28627p.iterator();
        while (it.hasNext()) {
            arrayList.add(new CustomTemplate((String) it.next()));
        }
        if (!(kVar instanceof FilteringLogEvents.BlockedDnsRequest)) {
            if (kVar instanceof FilteringLogEvents.AllowedDnsRequest) {
                return new CustomFilterRuleAction(CollectionsJVM.m28616e(new RuleModifier.c(true)), Collections4.m28624m(), arrayList, RuleType2.Block, RuleDestination.DnsUserRules);
            }
            if (kVar instanceof FilteringLogEvents.RegularDnsRequest) {
                return new CustomFilterRuleAction(Collections4.m28624m(), Collections4.m28624m(), arrayList, RuleType2.Block, RuleDestination.DnsUserRules);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new CustomFilterRuleAction(Collections4.m28624m(), Collections4.m28624m(), CollectionsJVM.m28616e(new CustomTemplate("@@||" + strM9067u0 + "^")), RuleType2.Whitelist, RuleDestination.DnsUserRules);
    }

    /* JADX INFO: renamed from: g */
    public final FilterRuleAction m11425g(FilteringLogEvents.ModifiedCookie modifiedCookie) {
        RuleType2 ruleType2M11430l;
        RequestProcessedEvent requestProcessedEvent = new RequestProcessedEvent();
        requestProcessedEvent.appName = modifiedCookie.getPackageName();
        requestProcessedEvent.requestUrl = modifiedCookie.getRequestUrl();
        requestProcessedEvent.referrerUrl = modifiedCookie.getReferrerUrl();
        CookieModifiedEvent cookieModifiedEvent = new CookieModifiedEvent();
        cookieModifiedEvent.source = modifiedCookie.getSource();
        cookieModifiedEvent.appliedRules = modifiedCookie.getAppliedRules();
        cookieModifiedEvent.original = new HttpHeader(modifiedCookie.getOriginalCookieName(), modifiedCookie.getOriginalCookieValue());
        cookieModifiedEvent.modified = new HttpHeader(modifiedCookie.getModifiedCookieName(), modifiedCookie.getModifiedCookieValue());
        FilteringLogAction filteringLogActionActionFromCookieEvent = FilteringLogAction.actionFromCookieEvent(cookieModifiedEvent, requestProcessedEvent);
        if (filteringLogActionActionFromCookieEvent == null || (ruleType2M11430l = m11430l(filteringLogActionActionFromCookieEvent.getCode())) == null) {
            return null;
        }
        return new NativeFilterRuleAction(filteringLogActionActionFromCookieEvent, requestProcessedEvent, ruleType2M11430l, null);
    }

    /* JADX INFO: renamed from: h */
    public final FilterRuleAction m11426h(FilteringLogEvents.o oVar, NativeFilterRule nativeFilterRule) {
        RuleType2 ruleType2M11430l;
        if ((oVar instanceof FilteringLogEvents.BlockedProxyRequest) && ((FilteringLogEvents.BlockedProxyRequest) oVar).m3392g()) {
            return null;
        }
        RequestProcessedEvent requestProcessedEvent = new RequestProcessedEvent();
        requestProcessedEvent.appName = oVar.getRequest().getPackageName();
        requestProcessedEvent.requestUrl = oVar.getRequest().getRequestUrl();
        requestProcessedEvent.referrerUrl = oVar.getRequest().getReferrerUrl();
        requestProcessedEvent.appliedRules = oVar.getRequest().getAppliedRules();
        requestProcessedEvent.remoteAddress = oVar.getRequest().getRemoteAddress();
        requestProcessedEvent.protocol = FilteringLogEventMapping.m3542f(oVar.getRequest().m3647z());
        requestProcessedEvent.mainRequestStatus = oVar.mo3363a();
        requestProcessedEvent.requestStatus = oVar.getRequest().m3644w();
        FilteringLogAction filteringLogActionActionFromEvent = nativeFilterRule == null ? FilteringLogAction.actionFromEvent(requestProcessedEvent) : FilteringLogAction.actionFromEventAndRule(requestProcessedEvent, nativeFilterRule.ruleText);
        if (filteringLogActionActionFromEvent == null || (ruleType2M11430l = m11430l(filteringLogActionActionFromEvent.getCode())) == null) {
            return null;
        }
        return new NativeFilterRuleAction(filteringLogActionActionFromEvent, requestProcessedEvent, ruleType2M11430l, nativeFilterRule);
    }

    /* JADX INFO: renamed from: i */
    public final FilterRuleAction m11427i(FilteringLogEvents.RemovedHtmlElement removedHtmlElement) {
        RuleType2 ruleType2M11430l;
        RequestProcessedEvent requestProcessedEvent = new RequestProcessedEvent();
        requestProcessedEvent.appName = removedHtmlElement.getPackageName();
        requestProcessedEvent.requestUrl = removedHtmlElement.getRequestUrl();
        requestProcessedEvent.referrerUrl = removedHtmlElement.getReferrerUrl();
        HtmlElementRemovedEvent htmlElementRemovedEvent = new HtmlElementRemovedEvent();
        htmlElementRemovedEvent.filterRule = removedHtmlElement.getAppliedRule();
        htmlElementRemovedEvent.blockedUrl = removedHtmlElement.getBlockedUrl();
        htmlElementRemovedEvent.htmlElementName = removedHtmlElement.getHtmlElementName();
        htmlElementRemovedEvent.htmlElement = removedHtmlElement.getHtmlElement();
        htmlElementRemovedEvent.resourceType = removedHtmlElement.m3509j();
        FilteringLogAction filteringLogActionActionFromHtmlEvent = FilteringLogAction.actionFromHtmlEvent(htmlElementRemovedEvent, requestProcessedEvent);
        if (filteringLogActionActionFromHtmlEvent == null || (ruleType2M11430l = m11430l(filteringLogActionActionFromHtmlEvent.getCode())) == null) {
            return null;
        }
        return new NativeFilterRuleAction(filteringLogActionActionFromHtmlEvent, requestProcessedEvent, ruleType2M11430l, null);
    }

    /* JADX INFO: renamed from: j */
    public final FilterRuleAction m11428j(FilteringLogEvents.WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest) {
        RuleType2 ruleType2M11430l;
        RequestProcessedEvent requestProcessedEvent = new RequestProcessedEvent();
        requestProcessedEvent.appName = whitelistedByNetworkRuleRequest.getPackageName();
        RequestProcessedEvent.AppliedRules appliedRules = new RequestProcessedEvent.AppliedRules();
        appliedRules.url = whitelistedByNetworkRuleRequest.getAppliedRule();
        requestProcessedEvent.appliedRules = appliedRules;
        requestProcessedEvent.remoteAddress = whitelistedByNetworkRuleRequest.getDestinationAddress();
        requestProcessedEvent.mainRequestStatus = RequestStatus.ALLOWED;
        FilteringLogAction filteringLogActionActionFromEvent = FilteringLogAction.actionFromEvent(requestProcessedEvent);
        if (filteringLogActionActionFromEvent == null || (ruleType2M11430l = m11430l(filteringLogActionActionFromEvent.getCode())) == null) {
            return null;
        }
        return new NativeFilterRuleAction(filteringLogActionActionFromEvent, requestProcessedEvent, ruleType2M11430l, null);
    }

    /* JADX INFO: renamed from: k */
    public final List<FilterRuleAction> m11429k(FilteringLogEvents.o oVar) {
        RequestProcessedEvent.AppliedRules appliedRules = oVar.getRequest().getAppliedRules();
        List<NativeFilterRule> listM11421c = appliedRules != null ? m11421c(appliedRules) : null;
        if (listM11421c == null) {
            listM11421c = Collections4.m28624m();
        }
        if (listM11421c.isEmpty()) {
            return Collections4.m28628q(m11426h(oVar, null));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM11421c) {
            if (((NativeFilterRule) obj).filterListId != -1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FilterRuleAction filterRuleActionM11426h = f9937a.m11426h(oVar, (NativeFilterRule) it.next());
            if (filterRuleActionM11426h != null) {
                arrayList2.add(filterRuleActionM11426h);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: l */
    public final RuleType2 m11430l(FilteringLogAction.Code code) {
        int i10 = code == null ? -1 : a.f9938a[code.ordinal()];
        if (i10 == -1) {
            return null;
        }
        if (i10 == 1) {
            return RuleType2.Block;
        }
        if (i10 == 2) {
            return RuleType2.Whitelist;
        }
        throw new NoWhenBranchMatchedException();
    }
}
