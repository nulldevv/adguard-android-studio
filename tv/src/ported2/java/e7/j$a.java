package e7;

/** LazyJavaScope.kt */
public final class j$a {
    public final I7.G a;
    public final I7.G b;
    public final java.util.List c;
    public final java.util.List d;
    public final boolean e;
    public final java.util.List f;

    public j$a(I7.G returnType, I7.G item, java.util.List valueParameters, java.util.List typeParameters, boolean flag, java.util.List errors) {
        kotlin.jvm.internal.p.f((Object) returnType, "returnType");
        kotlin.jvm.internal.p.f((Object) valueParameters, "valueParameters");
        kotlin.jvm.internal.p.f((Object) typeParameters, "typeParameters");
        kotlin.jvm.internal.p.f((Object) errors, "errors");
        this.a = returnType;
        this.b = item;
        this.c = valueParameters;
        this.d = typeParameters;
        this.e = flag;
        this.f = errors;
    }

    public final java.util.List a() {
        return this.f;
    }

    public final boolean b() {
        return this.e;
    }

    public final I7.G c() {
        return this.b;
    }

    public final I7.G d() {
        return this.a;
    }

    public final java.util.List e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof e7.j$a;
            if (flag) {
                e7.j$a item = (e7.j$a) object;
                I7.G item2 = this.a;
                I7.G item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    I7.G item4 = this.b;
                    I7.G item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                    if (flag3) {
                        java.util.List list = this.c;
                        java.util.List list2 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
                        if (flag4) {
                            java.util.List list3 = this.d;
                            java.util.List list4 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.a((Object) list3, (Object) list4);
                            if (flag5) {
                                boolean flag6 = this.e;
                                boolean flag7 = item.e;
                                if (flag6 == flag7) {
                                    java.util.List list5 = this.f;
                                    java.util.List list6 = item.f;
                                    boolean flag8 = kotlin.jvm.internal.p.a((Object) list5, (Object) list6);
                                    if (flag8) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final java.util.List f() {
        return this.c;
    }

    public int hashCode() {
        I7.G item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        I7.G item2 = this.b;
        if (item2 != null) {
            int value3 = item2.hashCode();
            int value4 = (value2 + value3);
            int value5 = (value4 * 31);
            java.util.List list = this.c;
            int value6 = list.hashCode();
            int value7 = (value5 + value6);
            int value8 = (value7 * 31);
            java.util.List list2 = this.d;
            int value9 = list2.hashCode();
            int value10 = (value8 + value9);
            int value11 = (value10 * 31);
            boolean flag = this.e;
            int value12 = Boolean.hashCode(flag);
            int value13 = (value11 + value12);
            int value14 = (value13 * 31);
            java.util.List list3 = this.f;
            int value15 = list3.hashCode();
            return (value14 + value15);
        }
        int value16 = (value2 + 0);
        int value17 = (value16 * 31);
        java.util.List list4 = this.c;
        int value18 = list4.hashCode();
        int value19 = (value17 + value18);
        int value20 = (value19 * 31);
        java.util.List list5 = this.d;
        int value21 = list5.hashCode();
        int value22 = (value20 + value21);
        int value23 = (value22 * 31);
        boolean flag2 = this.e;
        int value24 = Boolean.hashCode(flag2);
        int value25 = (value23 + value24);
        int value26 = (value25 * 31);
        java.util.List list6 = this.f;
        int value27 = list6.hashCode();
        return (value26 + value27);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MethodSignatureData(returnType=");
        I7.G item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(", receiverType=");
        I7.G item2 = this.b;
        stringBuilder.append((Object) item2);
        stringBuilder.append(", valueParameters=");
        java.util.List list = this.c;
        stringBuilder.append((Object) list);
        stringBuilder.append(", typeParameters=");
        java.util.List list2 = this.d;
        stringBuilder.append((Object) list2);
        stringBuilder.append(", hasStableParameterNames=");
        boolean flag = this.e;
        stringBuilder.append(flag);
        stringBuilder.append(", errors=");
        java.util.List list3 = this.f;
        stringBuilder.append((Object) list3);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
