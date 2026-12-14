package A8;

/** TypeParameterUpperBoundEraser.kt */
public final class k0$b {
    public final J7.g0 a;
    public final A8.y b;

    public k0$b(J7.g0 typeParameter, A8.y typeAttr) {
        kotlin.jvm.internal.p.g((Object) typeParameter, "typeParameter");
        kotlin.jvm.internal.p.g((Object) typeAttr, "typeAttr");
        this.a = typeParameter;
        this.b = typeAttr;
    }

    public final A8.y a() {
        return this.b;
    }

    public final J7.g0 b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof A8.k0$b;
        if (flag) {
            A8.k0$b item = (A8.k0$b) object;
            J7.g0 item2 = item.a;
            J7.g0 item3 = this.a;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
            if (!flag2) {
                return false;
            }
            A8.y item4 = item.b;
            A8.y item5 = this.b;
            boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
            if (!flag3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        J7.g0 item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        A8.y item2 = this.b;
        int value3 = item2.hashCode();
        int value4 = (value2 + value3);
        return (value + value4);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DataToEraseUpperBound(typeParameter=");
        J7.g0 item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(", typeAttr=");
        A8.y item2 = this.b;
        stringBuilder.append((Object) item2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
