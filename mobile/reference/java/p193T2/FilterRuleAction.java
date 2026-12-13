package p193T2;

import com.adguard.filter.NativeFilterRule;
import java.io.Closeable;
import java.util.List;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: T2.c, reason: use source file name */
/* JADX INFO: compiled from: FilterRuleAction.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"LT2/c;", "Ljava/io/Closeable;", "Lcom/adguard/filter/NativeFilterRule;", "q", "()Lcom/adguard/filter/NativeFilterRule;", "rule", "", "LT2/i;", "U", "()Ljava/util/List;", "requiredModifiers", "O0", "allowedModifiers", "LT2/j;", "getTemplates", "templates", "LT2/k;", "Z", "()LT2/k;", "ruleType", "LT2/h;", "J0", "()LT2/h;", "ruleDestination", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface FilterRuleAction extends Closeable {
    /* JADX INFO: renamed from: J0 */
    RuleDestination mo11411J0();

    /* JADX INFO: renamed from: O0 */
    List<RuleModifier> mo11412O0();

    /* JADX INFO: renamed from: U */
    List<RuleModifier> mo11413U();

    /* JADX INFO: renamed from: Z */
    RuleType2 mo11414Z();

    List<RuleTemplate2> getTemplates();

    /* JADX INFO: renamed from: q */
    NativeFilterRule mo11415q();
}
