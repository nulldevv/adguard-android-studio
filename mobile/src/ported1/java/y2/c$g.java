package y2;

/** DeepLinkAction.kt */
public final class c$g implements y2.c {
    public final w2.b a;
    public final y2.a b;

    public c$g(w2.b strategy, y2.a returnTarget) {
        kotlin.jvm.internal.p.g((Object) strategy, "strategy");
        kotlin.jvm.internal.p.g((Object) returnTarget, "returnTarget");
        this.a = strategy;
        this.b = returnTarget;
    }

    public final y2.a a() {
        return this.b;
    }

    public final w2.b b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof y2.c$g;
            if (flag) {
                y2.c$g item = (y2.c$g) object;
                w2.b item2 = this.a;
                w2.b item3 = item.a;
                if (item2 == item3) {
                    y2.a item4 = this.b;
                    y2.a item5 = item.b;
                    if (item4 == item5) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        w2.b item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        y2.a item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        w2.b item = this.a;
        y2.a item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CheckActivation(strategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", returnTarget=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
