package X2;

import X4.a;
import java.util.List;
import kotlin.jvm.internal.h;

/** UserRulesViewModel.kt */
@kotlin.Metadata(
    d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u000e\u0012BI\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u00a2\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00078\u0006\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\u0082\u0001\u0002\u001e\u001f\u00a8\u0006 "},
    d2 = {"LX2/c$d;", "", "", "highLevelFeatureEnabled", "LX4/a;", "colorStrategy", "", "", "allRules", "disabledRules", "redirectToKbLink", "userFiltersEnabled", "<init>", "(Ljava/lang/Boolean;LX4/a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "a", "Ljava/lang/Boolean;", "d", "()Ljava/lang/Boolean;", "b", "LX4/a;", "()LX4/a;", "c", "Ljava/util/List;", "()Ljava/util/List;", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "Z", "()Z", "LX2/c$d$a;", "LX2/c$d$b;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class c$d {
    public final Boolean a;
    public final a b;
    public final List c;
    public final List d;
    public final String e;
    public final boolean f;

    public c$d(Boolean highLevelFeatureEnabled, a colorStrategy, List allRules, List disabledRules, String redirectToKbLink, boolean userFiltersEnabled) {
        this.a = highLevelFeatureEnabled;
        this.b = colorStrategy;
        this.c = allRules;
        this.d = disabledRules;
        this.e = redirectToKbLink;
        this.f = userFiltersEnabled;
    }

    public c$d(Boolean value, a value2, List list, List list2, String text, boolean flag, int number, h value3) {
        this(((number & 1) != 0 ? null : value), value2, list, list2, text, flag, null);
    }

    public c$d(Boolean value, a value2, List list, List list2, String text, boolean flag, h value3) {
        this(value, value2, list, list2, text, flag);
    }

    public final List a() {
        return this.c;
    }

    public final a b() {
        return this.b;
    }

    public final List c() {
        return this.d;
    }

    public final Boolean d() {
        return this.a;
    }

    public final String e() {
        return this.e;
    }

    public final boolean f() {
        return this.f;
    }
}
