package T0;

/** StateInfo.kt */
public final class i {
    public final T0.i$d a;
    public T0.i$a b;
    public T0.i$b c;
    public T0.i$c d;
    public n0.d e;

    public i(T0.i$d state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        this.a = state;
        T0.i$a item = T0.i$a.None;
        this.b = item;
        T0.i$b item2 = T0.i$b.NoCause;
        this.c = item2;
    }

    public final T0.i a() {
        T0.i$d item = this.a;
        T0.i item2 = new T0.i(item);
        T0.i$b item3 = this.c;
        T0.i item4 = item2.h(item3);
        n0.d item5 = this.e;
        T0.i item6 = item4.j(item5);
        T0.i$a item7 = this.b;
        T0.i item8 = item6.g(item7);
        T0.i$d item9 = this.a;
        T0.i$d item10 = T0.i$d.Paused;
        if (item9 != item10) {
            return item8;
        }
        T0.i$c item11 = this.d;
        if (item11 == null) {
            return item8;
        }
        item8.i(item11);
        return item8;
    }

    public final T0.i$a b() {
        return this.b;
    }

    public final T0.i$b c() {
        return this.c;
    }

    public final n0.d d() {
        return this.e;
    }

    public final T0.i$c e() {
        return this.d;
    }

    public final T0.i$d f() {
        return this.a;
    }

    public final T0.i g(T0.i$a action) {
        kotlin.jvm.internal.p.g((Object) action, "action");
        this.b = action;
        return this;
    }

    public final T0.i h(T0.i$b cause) {
        kotlin.jvm.internal.p.g((Object) cause, "cause");
        this.c = cause;
        return this;
    }

    public final T0.i i(T0.i$c pauseReason) {
        kotlin.jvm.internal.p.g((Object) pauseReason, "pauseReason");
        this.d = pauseReason;
        return this;
    }

    public final T0.i j(n0.d item) {
        this.e = item;
        return this;
    }

    public String toString() {
        T0.i$d item = this.a;
        T0.i$a item2 = this.b;
        T0.i$b item3 = this.c;
        n0.d item4 = this.e;
        T0.i$c item5 = this.d;
        if (item5 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[state=");
            stringBuilder.append((Object) item);
            stringBuilder.append(" action=");
            stringBuilder.append((Object) item2);
            stringBuilder.append(" cause=");
            stringBuilder.append((Object) item3);
            stringBuilder.append(" functionalityState=(");
            stringBuilder.append((Object) item4);
            stringBuilder.append(")");
            stringBuilder.append("");
            stringBuilder.append("]");
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(", pause reason=");
        stringBuilder2.append((Object) item5);
        String text = stringBuilder2.toString();
        if (text != null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("[state=");
            stringBuilder3.append((Object) item);
            stringBuilder3.append(" action=");
            stringBuilder3.append((Object) item2);
            stringBuilder3.append(" cause=");
            stringBuilder3.append((Object) item3);
            stringBuilder3.append(" functionalityState=(");
            stringBuilder3.append((Object) item4);
            stringBuilder3.append(")");
            stringBuilder3.append(text);
            stringBuilder3.append("]");
            return stringBuilder3.toString();
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("[state=");
        stringBuilder4.append((Object) item);
        stringBuilder4.append(" action=");
        stringBuilder4.append((Object) item2);
        stringBuilder4.append(" cause=");
        stringBuilder4.append((Object) item3);
        stringBuilder4.append(" functionalityState=(");
        stringBuilder4.append((Object) item4);
        stringBuilder4.append(")");
        stringBuilder4.append("");
        stringBuilder4.append("]");
        return stringBuilder4.toString();
    }
}
