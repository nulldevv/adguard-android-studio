package a7;

/** SpecialGenericSignatures.kt */
public final class I$a$a {
    public final String a;
    public final q7.f b;
    public final String c;
    public final String d;
    public final String e;

    public I$a$a(String classInternalName, q7.f name, String parameters, String returnType) {
        kotlin.jvm.internal.p.f((Object) classInternalName, "classInternalName");
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) parameters, "parameters");
        kotlin.jvm.internal.p.f((Object) returnType, "returnType");
        this.a = classInternalName;
        this.b = name;
        this.c = parameters;
        this.d = returnType;
        j7.A item = j7.A.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object) name);
        stringBuilder.append((char) 40);
        stringBuilder.append(parameters);
        stringBuilder.append((char) 41);
        stringBuilder.append(returnType);
        String text = stringBuilder.toString();
        String text2 = item.k(classInternalName, text);
        this.e = text2;
    }

    public static a7.I$a$a b(a7.I$a$a item, String text, q7.f item2, String text2, String text3, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                int value4 = (value & 4);
                if (value4 == 0) {
                    int value5 = (value & 8);
                    if (value5 == 0) {
                        return item.a(text, item2, text2, text3);
                    }
                    String text4 = item.d;
                    return item.a(text, item2, text2, text4);
                }
                String text5 = item.c;
                int value6 = (value & 8);
                if (value6 == 0) {
                    return item.a(text, item2, text5, text3);
                }
                String text6 = item.d;
                return item.a(text, item2, text5, text6);
            }
            q7.f item3 = item.b;
            int value7 = (value & 4);
            if (value7 == 0) {
                int value8 = (value & 8);
                if (value8 == 0) {
                    return item.a(text, item3, text2, text3);
                }
                String text7 = item.d;
                return item.a(text, item3, text2, text7);
            }
            String text8 = item.c;
            int value9 = (value & 8);
            if (value9 == 0) {
                return item.a(text, item3, text8, text3);
            }
            String text9 = item.d;
            return item.a(text, item3, text8, text9);
        }
        String text10 = item.a;
        int value10 = (value & 2);
        if (value10 == 0) {
            int value11 = (value & 4);
            if (value11 == 0) {
                int value12 = (value & 8);
                if (value12 == 0) {
                    return item.a(text10, item2, text2, text3);
                }
                String text11 = item.d;
                return item.a(text10, item2, text2, text11);
            }
            String text12 = item.c;
            int value13 = (value & 8);
            if (value13 == 0) {
                return item.a(text10, item2, text12, text3);
            }
            String text13 = item.d;
            return item.a(text10, item2, text12, text13);
        }
        q7.f item4 = item.b;
        int value14 = (value & 4);
        if (value14 == 0) {
            int value15 = (value & 8);
            if (value15 == 0) {
                return item.a(text10, item4, text2, text3);
            }
            String text14 = item.d;
            return item.a(text10, item4, text2, text14);
        }
        String text15 = item.c;
        int value16 = (value & 8);
        if (value16 == 0) {
            return item.a(text10, item4, text15, text3);
        }
        String text16 = item.d;
        return item.a(text10, item4, text15, text16);
    }

    public final a7.I$a$a a(String classInternalName, q7.f name, String parameters, String returnType) {
        kotlin.jvm.internal.p.f((Object) classInternalName, "classInternalName");
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) parameters, "parameters");
        kotlin.jvm.internal.p.f((Object) returnType, "returnType");
        return new a7.I$a$a(classInternalName, name, parameters, returnType);
    }

    public final q7.f c() {
        return this.b;
    }

    public final String d() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof a7.I$a$a;
            if (flag) {
                a7.I$a$a item = (a7.I$a$a) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    q7.f item2 = this.b;
                    q7.f item3 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                    if (flag3) {
                        String text3 = this.c;
                        String text4 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                        if (flag4) {
                            String text5 = this.d;
                            String text6 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.a((Object) text5, (Object) text6);
                            if (flag5) {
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
        return true;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        q7.f item = this.b;
        int value3 = item.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text2 = this.c;
        int value6 = text2.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        String text3 = this.d;
        int value9 = text3.hashCode();
        return (value8 + value9);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NameAndSignature(classInternalName=");
        String text = this.a;
        stringBuilder.append(text);
        stringBuilder.append(", name=");
        q7.f item = this.b;
        stringBuilder.append((Object) item);
        stringBuilder.append(", parameters=");
        String text2 = this.c;
        stringBuilder.append(text2);
        stringBuilder.append(", returnType=");
        String text3 = this.d;
        stringBuilder.append(text3);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
