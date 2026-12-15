package c5;

import d5.c;
import d5.d;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** StoryViewerIntegration.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\n\u0010\u0012\u00a8\u0006\u0013"},
    d2 = {"Lc5/r;", "", "Ld5/c;", "dataSource", "Ld5/d;", "observer", "Le5/d;", "config", "<init>", "(Ld5/c;Ld5/d;Le5/d;)V", "a", "Ld5/c;", "b", "()Ld5/c;", "Ld5/d;", "c", "()Ld5/d;", "Le5/d;", "()Le5/d;", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class r {
    public final c a;
    public final d b;
    public final e5.d c;

    public r(c dataSource, d observer, e5.d config) {
        p.g(dataSource, "dataSource");
        p.g(config, "config");
        this.a = dataSource;
        this.b = observer;
        this.c = config;
    }

    public r(c value, d value2, e5.d value3, int number, h value4) {
        this(value, ((number & 2) != 0 ? null : value2), ((number & 4) != 0 ? new e5.d(0L, false, 3, null) : value3));
    }

    public final e5.d a() {
        return this.c;
    }

    public final c b() {
        return this.a;
    }

    public final d c() {
        return this.b;
    }
}
