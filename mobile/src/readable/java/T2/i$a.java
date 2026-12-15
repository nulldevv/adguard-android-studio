package T2;

import com.adguard.corelibs.proxy.FilteringLogAction.RuleTemplate.Option;

/** RuleModifier.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\u00a8\u0006\u000b"},
    d2 = {"LT2/i$a;", "LT2/i;", "", "enabled", "", "domain", "<init>", "(ZLjava/lang/String;)V", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class i$a extends i {
    public final String c;

    public i$a(boolean enabled, String domain) {
        super(enabled, Option.ALL_DOMAINS, null);
        this.c = domain;
    }

    public final String c() {
        return this.c;
    }
}
