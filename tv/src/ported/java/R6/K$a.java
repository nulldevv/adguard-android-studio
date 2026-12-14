package R6;

/** NotFoundClasses.kt */
public final class K$a {
    public final q7.b a;
    public final java.util.List b;

    public K$a(q7.b classId, java.util.List typeParametersCount) {
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        kotlin.jvm.internal.p.f((Object) typeParametersCount, "typeParametersCount");
        this.a = classId;
        this.b = typeParametersCount;
    }

    public final q7.b a() {
        return this.a;
    }

    public final java.util.List b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof R6.K$a;
            if (flag) {
                R6.K$a item = (R6.K$a) object;
                q7.b item2 = this.a;
                q7.b item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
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
        q7.b item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        java.util.List list = this.b;
        int value3 = list.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClassRequest(classId=");
        q7.b item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(", typeParametersCount=");
        java.util.List list = this.b;
        stringBuilder.append((Object) list);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
