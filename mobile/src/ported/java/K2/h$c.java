package K2;

/** TabConfiguration.kt */
public final class h$c extends K2.h {
    public final v2.o a;

    public h$c(v2.o pageLoadingState) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) pageLoadingState, "pageLoadingState");
        this.a = pageLoadingState;
    }

    public final v2.o d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K2.h$c;
            if (flag) {
                K2.h$c item = (K2.h$c) object;
                v2.o item2 = this.a;
                v2.o item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        v2.o item = this.a;
        return item.hashCode();
    }

    public String toString() {
        v2.o item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PageLoading(pageLoadingState=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
