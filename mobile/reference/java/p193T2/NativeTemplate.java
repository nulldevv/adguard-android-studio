package p193T2;

import com.adguard.corelibs.proxy.FilteringLogAction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Iterables2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T2.f, reason: use source file name */
/* JADX INFO: compiled from: NativeTemplate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\f\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"LT2/f;", "LT2/j;", "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;", "template", "<init>", "(Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;)V", "", "LT2/i;", "options", "", "b", "(Ljava/util/Collection;)Ljava/lang/String;", "a", "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;", "Ljava/lang/String;", "()Ljava/lang/String;", "templateString", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NativeTemplate implements RuleTemplate2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringLogAction.RuleTemplate template;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String templateString;

    public NativeTemplate(FilteringLogAction.RuleTemplate template) {
        Intrinsics3.m34267g(template, "template");
        this.template = template;
        String string = template.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        this.templateString = string;
    }

    @Override // p193T2.RuleTemplate2
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTemplateString() {
        return this.templateString;
    }

    @Override // p193T2.RuleTemplate2
    /* JADX INFO: renamed from: b */
    public String mo11417b(Collection<? extends RuleModifier> options) {
        FilteringLogAction.RuleTemplate.Option option;
        Intrinsics3.m34267g(options, "options");
        ArrayList<RuleModifier> arrayList = new ArrayList();
        for (Object obj : options) {
            if (((RuleModifier) obj).getEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        for (RuleModifier ruleModifier : arrayList) {
            if (ruleModifier instanceof RuleModifier.a) {
                option = FilteringLogAction.RuleTemplate.Option.ALL_DOMAINS;
            } else if (ruleModifier instanceof RuleModifier.b) {
                option = FilteringLogAction.RuleTemplate.Option.APPNAME;
            } else if (ruleModifier instanceof RuleModifier.c) {
                option = FilteringLogAction.RuleTemplate.Option.IMPORTANT;
            } else if (ruleModifier instanceof RuleModifier.d) {
                option = FilteringLogAction.RuleTemplate.Option.REMOVEPARAM;
            } else {
                if (!(ruleModifier instanceof RuleModifier.e)) {
                    throw new NoWhenBranchMatchedException();
                }
                option = FilteringLogAction.RuleTemplate.Option.THIRDPARTY;
            }
            arrayList2.add(option);
        }
        EnumSet<FilteringLogAction.RuleTemplate.Option> enumSetNoneOf = EnumSet.noneOf(FilteringLogAction.RuleTemplate.Option.class);
        enumSetNoneOf.addAll(arrayList2);
        String strGenerateRuleWithOptions = this.template.generateRuleWithOptions(enumSetNoneOf);
        Intrinsics3.m34266f(strGenerateRuleWithOptions, "generateRuleWithOptions(...)");
        return strGenerateRuleWithOptions;
    }
}
