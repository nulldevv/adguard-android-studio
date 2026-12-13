package p193T2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.proxy.FilteringLogAction;
import com.adguard.corelibs.proxy.RequestProcessedEvent;
import com.adguard.filter.NativeFilterRule;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import p334f7.Iterables2;
import p334f7._Sets;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T2.e, reason: use source file name */
/* JADX INFO: compiled from: NativeFilterRuleAction.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00060\u0010j\u0002`\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R \u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R \u0010.\u001a\b\u0012\u0004\u0012\u00020+0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0013\u001a\u00020\u0012*\u00060\u0010j\u0002`\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00067"}, m34209d2 = {"LT2/e;", "LT2/c;", "Lcom/adguard/corelibs/proxy/FilteringLogAction;", "Lcom/adguard/android/ui/viewmodel/request_details/CoreLibsFilteringLogAction;", "filteringLogAction", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent;", "requestProcessedEvent", "LT2/k;", "ruleType", "Lcom/adguard/filter/NativeFilterRule;", "rule", "<init>", "(Lcom/adguard/corelibs/proxy/FilteringLogAction;Lcom/adguard/corelibs/proxy/RequestProcessedEvent;LT2/k;Lcom/adguard/filter/NativeFilterRule;)V", "Le7/E;", "close", "()V", "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;", "Lcom/adguard/android/ui/viewmodel/request_details/CoreLibsRuleOption;", "", "enabled", "LT2/i;", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;Z)LT2/i;", "e", "Lcom/adguard/corelibs/proxy/FilteringLogAction;", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent;", "j", "LT2/k;", "Z", "()LT2/k;", "k", "Lcom/adguard/filter/NativeFilterRule;", "q", "()Lcom/adguard/filter/NativeFilterRule;", "", "l", "Ljava/util/List;", "U", "()Ljava/util/List;", "requiredModifiers", "m", "O0", "allowedModifiers", "LT2/j;", "n", "getTemplates", "templates", "LT2/h;", "o", "LT2/h;", "J0", "()LT2/h;", "ruleDestination", "f", "(Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NativeFilterRuleAction implements FilterRuleAction {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FilteringLogAction filteringLogAction;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final RequestProcessedEvent requestProcessedEvent;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RuleType2 ruleType;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final NativeFilterRule rule;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final List<RuleModifier> requiredModifiers;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final List<RuleModifier> allowedModifiers;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final List<RuleTemplate2> templates;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final RuleDestination ruleDestination;

    /* JADX INFO: renamed from: T2.e$a */
    /* JADX INFO: compiled from: NativeFilterRuleAction.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9947a;

        static {
            int[] iArr = new int[FilteringLogAction.RuleTemplate.Option.values().length];
            try {
                iArr[FilteringLogAction.RuleTemplate.Option.ALL_DOMAINS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilteringLogAction.RuleTemplate.Option.IMPORTANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FilteringLogAction.RuleTemplate.Option.THIRDPARTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FilteringLogAction.RuleTemplate.Option.APPNAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FilteringLogAction.RuleTemplate.Option.REMOVEPARAM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f9947a = iArr;
        }
    }

    public NativeFilterRuleAction(FilteringLogAction filteringLogAction, RequestProcessedEvent requestProcessedEvent, RuleType2 ruleType, NativeFilterRule nativeFilterRule) {
        Intrinsics3.m34267g(filteringLogAction, "filteringLogAction");
        Intrinsics3.m34267g(requestProcessedEvent, "requestProcessedEvent");
        Intrinsics3.m34267g(ruleType, "ruleType");
        this.filteringLogAction = filteringLogAction;
        this.requestProcessedEvent = requestProcessedEvent;
        this.ruleType = ruleType;
        this.rule = nativeFilterRule;
        EnumSet<FilteringLogAction.RuleTemplate.Option> requiredOptions = filteringLogAction.getRequiredOptions();
        Intrinsics3.m34266f(requiredOptions, "getRequiredOptions(...)");
        ArrayList arrayList = new ArrayList();
        for (FilteringLogAction.RuleTemplate.Option option : requiredOptions) {
            Intrinsics3.m34264d(option);
            RuleModifier ruleModifierM11432i = m11432i(option, true);
            if (ruleModifierM11432i != null) {
                arrayList.add(ruleModifierM11432i);
            }
        }
        this.requiredModifiers = arrayList;
        EnumSet<FilteringLogAction.RuleTemplate.Option> allowedOptions = this.filteringLogAction.getAllowedOptions();
        Intrinsics3.m34266f(allowedOptions, "getAllowedOptions(...)");
        EnumSet<FilteringLogAction.RuleTemplate.Option> requiredOptions2 = this.filteringLogAction.getRequiredOptions();
        Intrinsics3.m34266f(requiredOptions2, "getRequiredOptions(...)");
        Set<FilteringLogAction.RuleTemplate.Option> setM28327j = _Sets.m28327j(allowedOptions, requiredOptions2);
        ArrayList arrayList2 = new ArrayList();
        for (FilteringLogAction.RuleTemplate.Option option2 : setM28327j) {
            Intrinsics3.m34264d(option2);
            RuleModifier ruleModifierM11432i2 = m11432i(option2, m11431f(option2));
            if (ruleModifierM11432i2 != null) {
                arrayList2.add(ruleModifierM11432i2);
            }
        }
        this.allowedModifiers = arrayList2;
        List<FilteringLogAction.RuleTemplate> templates = this.filteringLogAction.getTemplates();
        Intrinsics3.m34266f(templates, "getTemplates(...)");
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(templates, 10));
        for (FilteringLogAction.RuleTemplate ruleTemplate : templates) {
            Intrinsics3.m34264d(ruleTemplate);
            arrayList3.add(new NativeTemplate(ruleTemplate));
        }
        this.templates = arrayList3;
        this.ruleDestination = RuleDestination.UserRules;
    }

    @Override // p193T2.FilterRuleAction
    /* JADX INFO: renamed from: J0, reason: from getter */
    public RuleDestination getRuleDestination() {
        return this.ruleDestination;
    }

    @Override // p193T2.FilterRuleAction
    /* JADX INFO: renamed from: O0 */
    public List<RuleModifier> mo11412O0() {
        return this.allowedModifiers;
    }

    @Override // p193T2.FilterRuleAction
    /* JADX INFO: renamed from: U */
    public List<RuleModifier> mo11413U() {
        return this.requiredModifiers;
    }

    @Override // p193T2.FilterRuleAction
    /* JADX INFO: renamed from: Z, reason: from getter */
    public RuleType2 getRuleType() {
        return this.ruleType;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.filteringLogAction.close();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m11431f(FilteringLogAction.RuleTemplate.Option option) {
        return this.filteringLogAction.getSuggestedOptions().contains(option);
    }

    @Override // p193T2.FilterRuleAction
    public List<RuleTemplate2> getTemplates() {
        return this.templates;
    }

    /* JADX INFO: renamed from: i */
    public final RuleModifier m11432i(FilteringLogAction.RuleTemplate.Option option, boolean z9) {
        int i10 = a.f9947a[option.ordinal()];
        if (i10 == 1) {
            RequestProcessedEvent requestProcessedEvent = this.requestProcessedEvent;
            String str = requestProcessedEvent.requestUrl;
            if (str == null) {
                str = requestProcessedEvent.referrerUrl;
            }
            return new RuleModifier.a(z9, str);
        }
        if (i10 == 2) {
            return new RuleModifier.c(z9);
        }
        if (i10 == 3) {
            return new RuleModifier.e(z9);
        }
        if (i10 != 4) {
            if (i10 != 5) {
                return null;
            }
            return new RuleModifier.d(z9);
        }
        String appName = this.requestProcessedEvent.appName;
        Intrinsics3.m34266f(appName, "appName");
        return new RuleModifier.b(z9, appName);
    }

    @Override // p193T2.FilterRuleAction
    /* JADX INFO: renamed from: q, reason: from getter */
    public NativeFilterRule getRule() {
        return this.rule;
    }
}
