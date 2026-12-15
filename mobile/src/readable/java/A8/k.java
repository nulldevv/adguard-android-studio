package a8;

import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** predefinedEnhancementInfo.kt */
public final class k {
    public final q a;
    public final List b;

    public k() {
        this(null, null, 3, null);
    }

    public k(q value, List parametersInfo) {
        p.g(parametersInfo, "parametersInfo");
        this.a = value;
        this.b = parametersInfo;
    }

    public k(q value, List list, int number, h value2) {
        this(((number & 1) != 0 ? null : value), ((number & 2) != 0 ? f7.q.m() : list));
    }

    public final List a() {
        return this.b;
    }

    public final q b() {
        return this.a;
    }
}
