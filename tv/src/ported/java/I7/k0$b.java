package I7;

/** TypeParameterUpperBoundEraser.kt */
public final class k0$b {
    public final R6.g0 a;
    public final I7.y b;

    public k0$b(R6.g0 typeParameter, I7.y typeAttr) {
        kotlin.jvm.internal.p.f((Object) typeParameter, "typeParameter");
        kotlin.jvm.internal.p.f((Object) typeAttr, "typeAttr");
        this.a = typeParameter;
        this.b = typeAttr;
    }

    public final I7.y a() {
        return this.b;
    }

    public final R6.g0 b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof I7.k0$b;
        if (flag) {
            I7.k0$b item = (I7.k0$b) object;
            R6.g0 item2 = item.a;
            R6.g0 item3 = this.a;
            boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
            if (!flag2) {
                return false;
            }
            I7.y item4 = item.b;
            I7.y item5 = this.b;
            boolean flag3 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
            if (!flag3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        R6.g0 item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        I7.y item2 = this.b;
        int value3 = item2.hashCode();
        int value4 = (value2 + value3);
        return (value + value4);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DataToEraseUpperBound(typeParameter=");
        R6.g0 item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(", typeAttr=");
        I7.y item2 = this.b;
        stringBuilder.append((Object) item2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
