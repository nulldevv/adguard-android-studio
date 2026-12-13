package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.corelibs.proxy.ProxyUtils;
import com.adguard.dnslibs.proxy.DnsProxy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p026C5.Holder;
import p094J3.EventsManager;
import p126M5.UiStateViewModel;
import p139N8.Strings2;
import p193T2.FilterRuleAction;
import p193T2.RuleDestination;
import p193T2.RuleModifier;
import p193T2.RuleTemplate2;
import p193T2.RuleType2;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Sets2;
import p334f7._Collections;
import p334f7._Sets;
import p395l2.AddFilterRuleFragmentSetUpEvent;
import p395l2.FilterRuleActionSentEvent;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: I2.f, reason: use source file name */
/* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004=>?@B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010%\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0013¢\u0006\u0004\b'\u0010\u0017J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b)\u0010\u001cJ\u0019\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020#2\u0006\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020#2\u0006\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006A"}, m34209d2 = {"LI2/f;", "LM5/b;", "LI2/f$a;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Ly/c;", "dnsFilteringManager", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Ly/c;Lm3/e;LJ3/t;Lm3/N;)V", "k", "()LI2/f$a;", "previousConfiguration", "configuration", "Le7/E;", "l", "(LI2/f$a;LI2/f$a;)V", "onCleared", "()V", "C", "", "text", "E", "(Ljava/lang/String;)V", "LT2/j;", "template", "A", "(LT2/j;)V", "LT2/i;", "modifier", "", "enabled", "z", "(LT2/i;Z)V", "B", "ruleText", "D", "LI2/f$b;", "v", "(Ljava/lang/String;)LI2/f$b;", "y", "(Ljava/lang/String;)Z", "x", "w", "e", "Lcom/adguard/android/management/filtering/a;", "f", "Ly/c;", "g", "Lm3/e;", "h", "Lm3/N;", "LT2/c;", IntegerTokenConverter.CONVERTER_KEY, "LT2/c;", "filterRuleAction", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AddFilterRuleViewModel extends UiStateViewModel<Configuration> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public FilterRuleAction filterRuleAction;

    /* JADX INFO: renamed from: I2.f$a, reason: from toString */
    /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014Jt\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b,\u00104\"\u0004\b5\u00106R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u00108\u001a\u0004\b7\u0010:\"\u0004\b=\u0010<R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010>\u001a\u0004\b2\u0010?\"\u0004\b@\u0010A¨\u0006B"}, m34209d2 = {"LI2/f$a;", "LM5/b$a;", "LT2/k;", "ruleType", "LC5/a;", "", "ruleTextHolder", "LT2/j;", "selectedTemplate", "", "LT2/i;", "allowedModifiers", "", "LI2/f$d;", "templates", "LI2/f$c;", "modifiers", "LI2/f$b;", "errorType", "<init>", "(LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;)V", "a", "(LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;)LI2/f$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LT2/k;", "g", "()LT2/k;", "n", "(LT2/k;)V", "b", "LC5/a;", "f", "()LC5/a;", "m", "(LC5/a;)V", "c", "LT2/j;", "h", "()LT2/j;", "o", "(LT2/j;)V", DateTokenConverter.CONVERTER_KEY, "Ljava/util/Set;", "()Ljava/util/Set;", "j", "(Ljava/util/Set;)V", "e", "Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "p", "(Ljava/util/List;)V", "l", "LI2/f$b;", "()LI2/f$b;", "k", "(LI2/f$b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration implements UiStateViewModel.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public RuleType2 ruleType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public Holder<String> ruleTextHolder;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public RuleTemplate2 selectedTemplate;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public Set<? extends RuleModifier> allowedModifiers;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public List<TemplateItem> templates;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public List<ModifierItem> modifiers;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public b errorType;

        public Configuration() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Configuration m5666b(Configuration configuration, RuleType2 ruleType2, Holder holder, RuleTemplate2 ruleTemplate2, Set set, List list, List list2, b bVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                ruleType2 = configuration.ruleType;
            }
            if ((i10 & 2) != 0) {
                holder = configuration.ruleTextHolder;
            }
            Holder holder2 = holder;
            if ((i10 & 4) != 0) {
                ruleTemplate2 = configuration.selectedTemplate;
            }
            RuleTemplate2 ruleTemplate3 = ruleTemplate2;
            if ((i10 & 8) != 0) {
                set = configuration.allowedModifiers;
            }
            Set set2 = set;
            if ((i10 & 16) != 0) {
                list = configuration.templates;
            }
            List list3 = list;
            if ((i10 & 32) != 0) {
                list2 = configuration.modifiers;
            }
            List list4 = list2;
            if ((i10 & 64) != 0) {
                bVar = configuration.errorType;
            }
            return configuration.m5667a(ruleType2, holder2, ruleTemplate3, set2, list3, list4, bVar);
        }

        /* JADX INFO: renamed from: a */
        public final Configuration m5667a(RuleType2 ruleType, Holder<String> ruleTextHolder, RuleTemplate2 selectedTemplate, Set<? extends RuleModifier> allowedModifiers, List<TemplateItem> templates, List<ModifierItem> modifiers, b errorType) {
            Intrinsics3.m34267g(ruleTextHolder, "ruleTextHolder");
            Intrinsics3.m34267g(allowedModifiers, "allowedModifiers");
            Intrinsics3.m34267g(templates, "templates");
            Intrinsics3.m34267g(modifiers, "modifiers");
            return new Configuration(ruleType, ruleTextHolder, selectedTemplate, allowedModifiers, templates, modifiers, errorType);
        }

        /* JADX INFO: renamed from: c */
        public final Set<RuleModifier> m5668c() {
            return this.allowedModifiers;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final b getErrorType() {
            return this.errorType;
        }

        /* JADX INFO: renamed from: e */
        public final List<ModifierItem> m5670e() {
            return this.modifiers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.ruleType == configuration.ruleType && Intrinsics3.m34262b(this.ruleTextHolder, configuration.ruleTextHolder) && Intrinsics3.m34262b(this.selectedTemplate, configuration.selectedTemplate) && Intrinsics3.m34262b(this.allowedModifiers, configuration.allowedModifiers) && Intrinsics3.m34262b(this.templates, configuration.templates) && Intrinsics3.m34262b(this.modifiers, configuration.modifiers) && this.errorType == configuration.errorType;
        }

        /* JADX INFO: renamed from: f */
        public final Holder<String> m5671f() {
            return this.ruleTextHolder;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final RuleType2 getRuleType() {
            return this.ruleType;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final RuleTemplate2 getSelectedTemplate() {
            return this.selectedTemplate;
        }

        public int hashCode() {
            RuleType2 ruleType2 = this.ruleType;
            int iHashCode = (((ruleType2 == null ? 0 : ruleType2.hashCode()) * 31) + this.ruleTextHolder.hashCode()) * 31;
            RuleTemplate2 ruleTemplate2 = this.selectedTemplate;
            int iHashCode2 = (((((((iHashCode + (ruleTemplate2 == null ? 0 : ruleTemplate2.hashCode())) * 31) + this.allowedModifiers.hashCode()) * 31) + this.templates.hashCode()) * 31) + this.modifiers.hashCode()) * 31;
            b bVar = this.errorType;
            return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i */
        public final List<TemplateItem> m5674i() {
            return this.templates;
        }

        /* JADX INFO: renamed from: j */
        public final void m5675j(Set<? extends RuleModifier> set) {
            Intrinsics3.m34267g(set, "<set-?>");
            this.allowedModifiers = set;
        }

        /* JADX INFO: renamed from: k */
        public final void m5676k(b bVar) {
            this.errorType = bVar;
        }

        /* JADX INFO: renamed from: l */
        public final void m5677l(List<ModifierItem> list) {
            Intrinsics3.m34267g(list, "<set-?>");
            this.modifiers = list;
        }

        /* JADX INFO: renamed from: m */
        public final void m5678m(Holder<String> holder) {
            Intrinsics3.m34267g(holder, "<set-?>");
            this.ruleTextHolder = holder;
        }

        /* JADX INFO: renamed from: n */
        public final void m5679n(RuleType2 ruleType2) {
            this.ruleType = ruleType2;
        }

        /* JADX INFO: renamed from: o */
        public final void m5680o(RuleTemplate2 ruleTemplate2) {
            this.selectedTemplate = ruleTemplate2;
        }

        /* JADX INFO: renamed from: p */
        public final void m5681p(List<TemplateItem> list) {
            Intrinsics3.m34267g(list, "<set-?>");
            this.templates = list;
        }

        public String toString() {
            return "Configuration(ruleType=" + this.ruleType + ", ruleTextHolder=" + this.ruleTextHolder + ", selectedTemplate=" + this.selectedTemplate + ", allowedModifiers=" + this.allowedModifiers + ", templates=" + this.templates + ", modifiers=" + this.modifiers + ", errorType=" + this.errorType + ")";
        }

        public Configuration(RuleType2 ruleType2, Holder<String> ruleTextHolder, RuleTemplate2 ruleTemplate2, Set<? extends RuleModifier> allowedModifiers, List<TemplateItem> templates, List<ModifierItem> modifiers, b bVar) {
            Intrinsics3.m34267g(ruleTextHolder, "ruleTextHolder");
            Intrinsics3.m34267g(allowedModifiers, "allowedModifiers");
            Intrinsics3.m34267g(templates, "templates");
            Intrinsics3.m34267g(modifiers, "modifiers");
            this.ruleType = ruleType2;
            this.ruleTextHolder = ruleTextHolder;
            this.selectedTemplate = ruleTemplate2;
            this.allowedModifiers = allowedModifiers;
            this.templates = templates;
            this.modifiers = modifiers;
            this.errorType = bVar;
        }

        public /* synthetic */ Configuration(RuleType2 ruleType2, Holder holder, RuleTemplate2 ruleTemplate2, Set set, List list, List list2, b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : ruleType2, (i10 & 2) != 0 ? new Holder("") : holder, (i10 & 4) != 0 ? null : ruleTemplate2, (i10 & 8) != 0 ? Sets2.m28321d() : set, (i10 & 16) != 0 ? Collections4.m28624m() : list, (i10 & 32) != 0 ? Collections4.m28624m() : list2, (i10 & 64) != 0 ? null : bVar);
        }
    }

    /* JADX INFO: renamed from: I2.f$b */
    /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/f$b;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "Duplicate", "InvalidSyntax", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        Empty,
        Duplicate,
        InvalidSyntax;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: I2.f$c, reason: from toString */
    /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"LI2/f$c;", "", "LT2/i;", "modifier", "", "enabled", "<init>", "(LT2/i;Z)V", "a", "(LT2/i;Z)LI2/f$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "LT2/i;", DateTokenConverter.CONVERTER_KEY, "()LT2/i;", "b", "Z", "c", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ModifierItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final RuleModifier modifier;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean enabled;

        public ModifierItem(RuleModifier modifier, boolean z9) {
            Intrinsics3.m34267g(modifier, "modifier");
            this.modifier = modifier;
            this.enabled = z9;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ ModifierItem m5682b(ModifierItem modifierItem, RuleModifier ruleModifier, boolean z9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                ruleModifier = modifierItem.modifier;
            }
            if ((i10 & 2) != 0) {
                z9 = modifierItem.enabled;
            }
            return modifierItem.m5683a(ruleModifier, z9);
        }

        /* JADX INFO: renamed from: a */
        public final ModifierItem m5683a(RuleModifier modifier, boolean enabled) {
            Intrinsics3.m34267g(modifier, "modifier");
            return new ModifierItem(modifier, enabled);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final RuleModifier getModifier() {
            return this.modifier;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModifierItem)) {
                return false;
            }
            ModifierItem modifierItem = (ModifierItem) other;
            return Intrinsics3.m34262b(this.modifier, modifierItem.modifier) && this.enabled == modifierItem.enabled;
        }

        public int hashCode() {
            return (this.modifier.hashCode() * 31) + Boolean.hashCode(this.enabled);
        }

        public String toString() {
            return "ModifierItem(modifier=" + this.modifier + ", enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: renamed from: I2.f$d, reason: from toString */
    /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"LI2/f$d;", "", "LT2/j;", "template", "", "selected", "<init>", "(LT2/j;Z)V", "a", "(LT2/j;Z)LI2/f$d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "LT2/j;", DateTokenConverter.CONVERTER_KEY, "()LT2/j;", "b", "Z", "c", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class TemplateItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final RuleTemplate2 template;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean selected;

        public TemplateItem(RuleTemplate2 template, boolean z9) {
            Intrinsics3.m34267g(template, "template");
            this.template = template;
            this.selected = z9;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ TemplateItem m5686b(TemplateItem templateItem, RuleTemplate2 ruleTemplate2, boolean z9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                ruleTemplate2 = templateItem.template;
            }
            if ((i10 & 2) != 0) {
                z9 = templateItem.selected;
            }
            return templateItem.m5687a(ruleTemplate2, z9);
        }

        /* JADX INFO: renamed from: a */
        public final TemplateItem m5687a(RuleTemplate2 template, boolean selected) {
            Intrinsics3.m34267g(template, "template");
            return new TemplateItem(template, selected);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final RuleTemplate2 getTemplate() {
            return this.template;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TemplateItem)) {
                return false;
            }
            TemplateItem templateItem = (TemplateItem) other;
            return Intrinsics3.m34262b(this.template, templateItem.template) && this.selected == templateItem.selected;
        }

        public int hashCode() {
            return (this.template.hashCode() * 31) + Boolean.hashCode(this.selected);
        }

        public String toString() {
            return "TemplateItem(template=" + this.template + ", selected=" + this.selected + ")";
        }
    }

    /* JADX INFO: renamed from: I2.f$e */
    /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4654a;

        static {
            int[] iArr = new int[RuleDestination.values().length];
            try {
                iArr[RuleDestination.UserRules.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RuleDestination.DnsUserRules.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4654a = iArr;
        }
    }

    /* JADX INFO: renamed from: I2.f$f */
    /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {
        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AddFilterRuleViewModel.this.bus.mo35001a(Reflection.m34216b(AddFilterRuleFragmentSetUpEvent.class), AddFilterRuleFragmentSetUpEvent.f36849a);
        }
    }

    /* JADX INFO: renamed from: I2.f$g */
    /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RuleModifier f4657i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4658j;

        /* JADX INFO: renamed from: I2.f$g$a */
        /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/f$a;", "config", "a", "(LI2/f$a;)LI2/f$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterRuleAction f4659e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AddFilterRuleViewModel f4660i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ RuleModifier f4661j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f4662k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilterRuleAction filterRuleAction, AddFilterRuleViewModel addFilterRuleViewModel, RuleModifier ruleModifier, boolean z9) {
                super(1);
                this.f4659e = filterRuleAction;
                this.f4660i = addFilterRuleViewModel;
                this.f4661j = ruleModifier;
                this.f4662k = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration config) {
                Intrinsics3.m34267g(config, "config");
                Set<RuleModifier> setM5668c = config.m5668c();
                RuleModifier ruleModifier = this.f4661j;
                boolean z9 = this.f4662k;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(setM5668c, 10));
                for (RuleModifier ruleModifier2 : setM5668c) {
                    if (Intrinsics3.m34262b(ruleModifier2.getClass(), ruleModifier.getClass())) {
                        ruleModifier2.m11474b(z9);
                    }
                    arrayList.add(ruleModifier2);
                }
                Set setM28202d1 = _Collections.m28202d1(arrayList);
                RuleTemplate2 selectedTemplate = config.getSelectedTemplate();
                if (selectedTemplate == null && (selectedTemplate = (RuleTemplate2) _Collections.m28216n0(this.f4659e.getTemplates())) == null) {
                    return config;
                }
                String strMo11417b = selectedTemplate.mo11417b(_Sets.m28329l(setM28202d1, this.f4659e.mo11413U()));
                b bVarM5661v = this.f4660i.m5661v(strMo11417b);
                this.f4660i.m5655D(strMo11417b);
                List<ModifierItem> listM5670e = config.m5670e();
                RuleModifier ruleModifier3 = this.f4661j;
                boolean z10 = this.f4662k;
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM5670e, 10));
                for (ModifierItem modifierItemM5682b : listM5670e) {
                    if (Intrinsics3.m34262b(modifierItemM5682b.getModifier().getClass(), ruleModifier3.getClass())) {
                        modifierItemM5682b = ModifierItem.m5682b(modifierItemM5682b, null, z10, 1, null);
                    }
                    arrayList2.add(modifierItemM5682b);
                }
                return Configuration.m5666b(config, null, null, null, setM28202d1, null, arrayList2, bVarM5661v, 23, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(RuleModifier ruleModifier, boolean z9) {
            super(0);
            this.f4657i = ruleModifier;
            this.f4658j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilterRuleAction filterRuleAction = AddFilterRuleViewModel.this.filterRuleAction;
            if (filterRuleAction == null) {
                return;
            }
            AddFilterRuleViewModel.this.m7884g().m28164d(new a(filterRuleAction, AddFilterRuleViewModel.this, this.f4657i, this.f4658j));
        }
    }

    /* JADX INFO: renamed from: I2.f$h */
    /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RuleTemplate2 f4664i;

        /* JADX INFO: renamed from: I2.f$h$a */
        /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/f$a;", "config", "a", "(LI2/f$a;)LI2/f$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterRuleAction f4665e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RuleTemplate2 f4666i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AddFilterRuleViewModel f4667j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilterRuleAction filterRuleAction, RuleTemplate2 ruleTemplate2, AddFilterRuleViewModel addFilterRuleViewModel) {
                super(1);
                this.f4665e = filterRuleAction;
                this.f4666i = ruleTemplate2;
                this.f4667j = addFilterRuleViewModel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration config) {
                Intrinsics3.m34267g(config, "config");
                String strMo11417b = this.f4666i.mo11417b(_Sets.m28329l(config.m5668c(), this.f4665e.mo11413U()));
                b bVarM5661v = this.f4667j.m5661v(strMo11417b);
                this.f4667j.m5655D(strMo11417b);
                List<TemplateItem> listM5674i = config.m5674i();
                RuleTemplate2 ruleTemplate2 = this.f4666i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5674i, 10));
                for (TemplateItem templateItem : listM5674i) {
                    arrayList.add(TemplateItem.m5686b(templateItem, null, Intrinsics3.m34262b(templateItem.getTemplate().getTemplateString(), ruleTemplate2.getTemplateString()), 1, null));
                }
                return Configuration.m5666b(config, null, null, this.f4666i, null, arrayList, null, bVarM5661v, 43, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(RuleTemplate2 ruleTemplate2) {
            super(0);
            this.f4664i = ruleTemplate2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilterRuleAction filterRuleAction = AddFilterRuleViewModel.this.filterRuleAction;
            if (filterRuleAction == null) {
                return;
            }
            AddFilterRuleViewModel.this.m7884g().m28164d(new a(filterRuleAction, this.f4664i, AddFilterRuleViewModel.this));
        }
    }

    /* JADX INFO: renamed from: I2.f$i */
    /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.f$i$a */
        /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f4669a;

            static {
                int[] iArr = new int[RuleDestination.values().length];
                try {
                    iArr[RuleDestination.UserRules.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RuleDestination.DnsUserRules.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f4669a = iArr;
            }
        }

        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Holder<String> holderM5671f;
            String strM1361a;
            String string;
            FilterRuleAction filterRuleAction;
            RuleDestination ruleDestination;
            Configuration configuration = (Configuration) AddFilterRuleViewModel.this.m7883f().m13805b().m34994a();
            if ((configuration != null ? configuration.getErrorType() : null) != null || configuration == null || (holderM5671f = configuration.m5671f()) == null || (strM1361a = holderM5671f.m1361a()) == null || (string = Strings2.m9045c1(strM1361a).toString()) == null || (filterRuleAction = AddFilterRuleViewModel.this.filterRuleAction) == null || (ruleDestination = filterRuleAction.getRuleDestination()) == null) {
                return;
            }
            int i10 = a.f4669a[ruleDestination.ordinal()];
            if (i10 == 1) {
                AddFilterRuleViewModel.this.filteringManager.mo16541h0(string);
            } else {
                if (i10 != 2) {
                    return;
                }
                AddFilterRuleViewModel.this.dnsFilteringManager.mo40099h0(string);
            }
        }
    }

    /* JADX INFO: renamed from: I2.f$j */
    /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.f$j$a */
        /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/f$a;", "it", "a", "(LI2/f$a;)LI2/f$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AddFilterRuleViewModel f4671e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AddFilterRuleViewModel addFilterRuleViewModel) {
                super(1);
                this.f4671e = addFilterRuleViewModel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                return AddFilterRuleViewModel.m5643m(this.f4671e, configuration);
            }
        }

        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AddFilterRuleViewModel.this.m7884g().m28161a(new a(AddFilterRuleViewModel.this));
        }
    }

    /* JADX INFO: renamed from: I2.f$k */
    /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4673i;

        /* JADX INFO: renamed from: I2.f$k$a */
        /* JADX INFO: compiled from: AddFilterRuleViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/f$a;", "config", "a", "(LI2/f$a;)LI2/f$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AddFilterRuleViewModel f4674e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f4675i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AddFilterRuleViewModel addFilterRuleViewModel, String str) {
                super(1);
                this.f4674e = addFilterRuleViewModel;
                this.f4675i = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration config) {
                Intrinsics3.m34267g(config, "config");
                b bVarM5661v = this.f4674e.m5661v(this.f4675i);
                this.f4674e.m5655D(this.f4675i);
                return Configuration.m5666b(config, null, null, null, null, null, null, bVarM5661v, 63, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str) {
            super(0);
            this.f4673i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AddFilterRuleViewModel.this.m7884g().m28164d(new a(AddFilterRuleViewModel.this, this.f4673i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddFilterRuleViewModel(FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, Bus bus, EventsManager eventsManager, Threading threading) {
        super(eventsManager, "add-filter-rule", threading);
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.bus = bus;
        this.threading = threading;
    }

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ Configuration m5643m(AddFilterRuleViewModel addFilterRuleViewModel, Configuration configuration) {
        return addFilterRuleViewModel.m7882c(configuration);
    }

    /* JADX INFO: renamed from: A */
    public final void m5652A(RuleTemplate2 template) {
        Intrinsics3.m34267g(template, "template");
        getSerial().mo34931d(new h(template));
    }

    /* JADX INFO: renamed from: B */
    public final void m5653B() {
        getSerial().mo34931d(new i());
    }

    /* JADX INFO: renamed from: C */
    public final void m5654C() {
        getSerial().mo34931d(new j());
    }

    /* JADX INFO: renamed from: D */
    public final void m5655D(String ruleText) {
        Holder<String> holderM5671f;
        Configuration configurationM34994a = m7883f().m13805b().m34994a();
        if (configurationM34994a == null || (holderM5671f = configurationM34994a.m5671f()) == null) {
            return;
        }
        holderM5671f.m1362b(ruleText);
    }

    /* JADX INFO: renamed from: E */
    public final void m5656E(String text) {
        Intrinsics3.m34267g(text, "text");
        getSerial().mo34931d(new k(text));
    }

    @Override // p126M5.UiStateViewModel
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Configuration mo5657d() {
        return new Configuration(null, null, null, null, null, null, null, 127, null);
    }

    @Override // p126M5.UiStateViewModel
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo5658e(Configuration previousConfiguration, Configuration configuration) {
        RuleTemplate2 selectedTemplate;
        Set<RuleModifier> setM28202d1;
        String strMo11417b;
        b bVarM5661v;
        Holder<String> holderM5671f;
        Intrinsics3.m34267g(configuration, "configuration");
        if (this.filterRuleAction == null) {
            m5662w();
        }
        FilterRuleAction filterRuleAction = this.filterRuleAction;
        if (filterRuleAction == null) {
            return;
        }
        if (previousConfiguration == null || (selectedTemplate = previousConfiguration.getSelectedTemplate()) == null) {
            selectedTemplate = (RuleTemplate2) _Collections.m28216n0(filterRuleAction.getTemplates());
        }
        if (previousConfiguration == null || (setM28202d1 = previousConfiguration.m5668c()) == null) {
            setM28202d1 = _Collections.m28202d1(filterRuleAction.mo11412O0());
        }
        if (previousConfiguration == null || (holderM5671f = previousConfiguration.m5671f()) == null || (strMo11417b = holderM5671f.m1361a()) == null) {
            strMo11417b = selectedTemplate != null ? selectedTemplate.mo11417b(_Sets.m28329l(setM28202d1, filterRuleAction.mo11413U())) : "";
        }
        if (previousConfiguration == null || (bVarM5661v = previousConfiguration.getErrorType()) == null) {
            bVarM5661v = m5661v(strMo11417b);
        }
        configuration.m5679n(filterRuleAction.getRuleType());
        configuration.m5678m(new Holder<>(strMo11417b));
        configuration.m5680o(selectedTemplate);
        configuration.m5675j(setM28202d1);
        List<RuleTemplate2> templates = filterRuleAction.getTemplates();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(templates, 10));
        for (RuleTemplate2 ruleTemplate2 : templates) {
            arrayList.add(new TemplateItem(ruleTemplate2, Intrinsics3.m34262b(selectedTemplate != null ? selectedTemplate.getTemplateString() : null, ruleTemplate2.getTemplateString())));
        }
        configuration.m5681p(arrayList);
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(setM28202d1, 10));
        for (RuleModifier ruleModifier : setM28202d1) {
            arrayList2.add(new ModifierItem(ruleModifier, ruleModifier.getEnabled()));
        }
        configuration.m5677l(arrayList2);
        configuration.m5676k(bVarM5661v);
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() throws IOException {
        super.onCleared();
        FilterRuleAction filterRuleAction = this.filterRuleAction;
        if (filterRuleAction != null) {
            filterRuleAction.close();
        }
    }

    /* JADX INFO: renamed from: v */
    public final b m5661v(String ruleText) {
        String string = Strings2.m9045c1(ruleText).toString();
        if (string.length() == 0) {
            return b.Empty;
        }
        if (m5663x(string)) {
            return b.Duplicate;
        }
        if (m5664y(string)) {
            return b.InvalidSyntax;
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public final void m5662w() {
        FilterRuleAction filterRuleAction;
        FilterRuleActionSentEvent filterRuleActionSentEvent = (FilterRuleActionSentEvent) ChannelExtensions.m35016a(this.bus, this.threading.getBackground(), 1000L, new KClass[]{Reflection.m34216b(FilterRuleActionSentEvent.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new f());
        if (filterRuleActionSentEvent == null || (filterRuleAction = filterRuleActionSentEvent.getFilterRuleAction()) == null) {
            return;
        }
        this.filterRuleAction = filterRuleAction;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m5663x(String ruleText) {
        FilterRuleAction filterRuleAction = this.filterRuleAction;
        RuleDestination ruleDestination = filterRuleAction != null ? filterRuleAction.getRuleDestination() : null;
        int i10 = ruleDestination == null ? -1 : e.f4654a[ruleDestination.ordinal()];
        if (i10 == -1) {
            return false;
        }
        if (i10 == 1) {
            return this.filteringManager.mo16515a().contains(ruleText);
        }
        if (i10 == 2) {
            return this.dnsFilteringManager.mo40081a().contains(ruleText);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: y */
    public final boolean m5664y(String ruleText) {
        FilterRuleAction filterRuleAction = this.filterRuleAction;
        RuleDestination ruleDestination = filterRuleAction != null ? filterRuleAction.getRuleDestination() : null;
        int i10 = ruleDestination == null ? -1 : e.f4654a[ruleDestination.ordinal()];
        if (i10 == -1) {
            return false;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (DnsProxy.isValidRule(ruleText)) {
                return false;
            }
        } else if (ProxyUtils.isRuleValid(ruleText)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final void m5665z(RuleModifier modifier, boolean enabled) {
        Intrinsics3.m34267g(modifier, "modifier");
        getSerial().mo34931d(new g(modifier, enabled));
    }
}
