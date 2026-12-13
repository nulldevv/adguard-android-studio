package p282d2;

import com.adguard.corelibs.proxy.RuleTypes;
import com.adguard.filter.NativeFilterRule;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d2.f, reason: use source file name */
/* JADX INFO: compiled from: FilterUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Ld2/f;", "", "<init>", "()V", "", "rule", "", "a", "(Ljava/lang/String;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilterUtils {

    /* JADX INFO: renamed from: a */
    public static final FilterUtils f12111a = new FilterUtils();

    /* JADX INFO: renamed from: d2.f$a */
    /* JADX INFO: compiled from: FilterUtils.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12112a;

        static {
            int[] iArr = new int[NativeFilterRule.RuleType.values().length];
            try {
                iArr[NativeFilterRule.RuleType.BASIC_BLOCKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NativeFilterRule.RuleType.BASIC_EXCEPTIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NativeFilterRule.RuleType.INVALID_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NativeFilterRule.RuleType.CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NativeFilterRule.RuleType.CSS_INJECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NativeFilterRule.RuleType.ELEMENT_HIDING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NativeFilterRule.RuleType.SCRIPT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f12112a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14324a(String rule) {
        Intrinsics.m19859f(rule, "rule");
        NativeFilterRule.RuleType ruleType = RuleTypes.getRuleType(rule);
        switch (ruleType == null ? -1 : a.f12112a[ruleType.ordinal()]) {
            case 1:
            case 2:
            default:
                return false;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
        }
    }
}
