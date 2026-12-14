package b4;

/** StoryPlaybackSnapshot.kt */
public final class a {
    public final Z3.k a;

    public a(Z3.l item, Z3.k state) {
        kotlin.jvm.internal.p.f((Object) state, "state");
        this.a = state;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b4.a;
            if (flag) {
                b4.a item = (b4.a) object;
                item.getClass();
                boolean flag2 = kotlin.jvm.internal.p.a((Object) null, (Object) null);
                if (flag2) {
                    Z3.k item2 = this.a;
                    Z3.k item3 = item.a;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                    if (flag3) {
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
        Z3.k item = this.a;
        return item.hashCode();
    }

    public String toString() {
        Z3.k item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StoryPlaybackSnapshot(position=");
        stringBuilder.append((Object) null);
        stringBuilder.append(", state=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
