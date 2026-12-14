package y1;

/** ConnectionIdFinderHolder.kt */
public final class c {
    public volatile kotlin.jvm.functions.Function1 a;
    public volatile kotlin.jvm.functions.Function1 b;

    public c() {}

    public final kotlin.jvm.functions.Function1 a() {
        return this.a;
    }

    public final kotlin.jvm.functions.Function1 b() {
        return this.b;
    }

    public final void c(kotlin.jvm.functions.Function1 tcp, kotlin.jvm.functions.Function1 udp) {
        kotlin.jvm.internal.p.g((Object) tcp, "tcp");
        kotlin.jvm.internal.p.g((Object) udp, "udp");
        this.a = tcp;
        this.b = udp;
    }

    public final void d(kotlin.jvm.functions.Function1 tcp, kotlin.jvm.functions.Function1 udp) {
        kotlin.jvm.internal.p.g((Object) tcp, "tcp");
        kotlin.jvm.internal.p.g((Object) udp, "udp");
        kotlin.jvm.functions.Function1 function1 = this.a;
        if (function1 != tcp) {
            kotlin.jvm.functions.Function1 function12 = this.b;
            if (function12 != udp) {
                return;
            }
            this.b = null;
            return;
        }
        this.a = null;
        kotlin.jvm.functions.Function1 function13 = this.b;
        if (function13 != udp) {
            return;
        }
        this.b = null;
    }
}
