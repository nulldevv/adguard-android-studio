package Q1;

/** DeepLinkAction.kt */
public final class c$g implements Q1.c {
    public final P1.a a;
    public final Q1.a b;

    public c$g(P1.a strategy, Q1.a returnTarget) {
        kotlin.jvm.internal.p.f((Object) strategy, "strategy");
        kotlin.jvm.internal.p.f((Object) returnTarget, "returnTarget");
        this.a = strategy;
        this.b = returnTarget;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Q1.c$g;
            if (flag) {
                Q1.c$g item = (Q1.c$g) object;
                P1.a item2 = this.a;
                P1.a item3 = item.a;
                if (item2 == item3) {
                    Q1.a item4 = this.b;
                    Q1.a item5 = item.b;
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
        P1.a item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        Q1.a item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        P1.a item = this.a;
        Q1.a item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CheckActivation(strategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", returnTarget=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
