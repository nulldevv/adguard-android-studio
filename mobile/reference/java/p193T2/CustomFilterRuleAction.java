package p193T2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.filter.NativeFilterRule;
import java.util.List;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T2.a, reason: use source file name */
/* JADX INFO: compiled from: CustomFilterRuleAction.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010&\u001a\u0004\u0018\u00010!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, m34209d2 = {"LT2/a;", "LT2/c;", "", "LT2/i;", "allowedModifiers", "requiredModifiers", "LT2/b;", "templates", "LT2/k;", "ruleType", "LT2/h;", "ruleDestination", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;LT2/k;LT2/h;)V", "Le7/E;", "close", "()V", "e", "Ljava/util/List;", "O0", "()Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "U", "j", "getTemplates", "k", "LT2/k;", "Z", "()LT2/k;", "l", "LT2/h;", "J0", "()LT2/h;", "Lcom/adguard/filter/NativeFilterRule;", "m", "Lcom/adguard/filter/NativeFilterRule;", "q", "()Lcom/adguard/filter/NativeFilterRule;", "rule", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CustomFilterRuleAction implements FilterRuleAction {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<RuleModifier> allowedModifiers;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final List<RuleModifier> requiredModifiers;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final List<CustomTemplate> templates;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final RuleType2 ruleType;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final RuleDestination ruleDestination;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final NativeFilterRule rule;

    /* JADX WARN: Multi-variable type inference failed */
    public CustomFilterRuleAction(List<? extends RuleModifier> allowedModifiers, List<? extends RuleModifier> requiredModifiers, List<CustomTemplate> templates, RuleType2 ruleType, RuleDestination ruleDestination) {
        Intrinsics3.m34267g(allowedModifiers, "allowedModifiers");
        Intrinsics3.m34267g(requiredModifiers, "requiredModifiers");
        Intrinsics3.m34267g(templates, "templates");
        Intrinsics3.m34267g(ruleType, "ruleType");
        Intrinsics3.m34267g(ruleDestination, "ruleDestination");
        this.allowedModifiers = allowedModifiers;
        this.requiredModifiers = requiredModifiers;
        this.templates = templates;
        this.ruleType = ruleType;
        this.ruleDestination = ruleDestination;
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

    @Override // p193T2.FilterRuleAction
    public List<CustomTemplate> getTemplates() {
        return this.templates;
    }

    @Override // p193T2.FilterRuleAction
    /* JADX INFO: renamed from: q, reason: from getter */
    public NativeFilterRule getRule() {
        return this.rule;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
