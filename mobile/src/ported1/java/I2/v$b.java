package I2;

/** ExtensionEditorViewModel.kt */
public final class v$b implements M5.b$a {
    public I2.v$d a;
    public I2.v$e b;
    public String c;
    public I2.v$g d;
    public I2.v$f e;

    public v$b(I2.v$d mode, I2.v$e type, String source, I2.v$g state, I2.v$f item) {
        kotlin.jvm.internal.p.g((Object) mode, "mode");
        kotlin.jvm.internal.p.g((Object) type, "type");
        kotlin.jvm.internal.p.g((Object) source, "source");
        kotlin.jvm.internal.p.g((Object) state, "state");
        this.a = mode;
        this.b = type;
        this.c = source;
        this.d = state;
        this.e = item;
    }

    public final I2.v$d a() {
        return this.a;
    }

    public final I2.v$f b() {
        return this.e;
    }

    public final String c() {
        return this.c;
    }

    public final I2.v$g d() {
        return this.d;
    }

    public final I2.v$e e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.v$b;
            if (flag) {
                I2.v$b item = (I2.v$b) object;
                I2.v$d item2 = this.a;
                I2.v$d item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    I2.v$e item4 = this.b;
                    I2.v$e item5 = item.b;
                    if (item4 == item5) {
                        String text = this.c;
                        String text2 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                        if (flag3) {
                            I2.v$g item6 = this.d;
                            I2.v$g item7 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
                            if (flag4) {
                                I2.v$f item8 = this.e;
                                I2.v$f item9 = item.e;
                                boolean flag5 = kotlin.jvm.internal.p.b((Object) item8, (Object) item9);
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
            return false;
        }
        return true;
    }

    public final void f(I2.v$d item) {
        kotlin.jvm.internal.p.g((Object) item, "<set-?>");
        this.a = item;
    }

    public final void g(I2.v$f item) {
        this.e = item;
    }

    public final void h(String text) {
        kotlin.jvm.internal.p.g((Object) text, "<set-?>");
        this.c = text;
    }

    public int hashCode() {
        I2.v$d item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        I2.v$e item2 = this.b;
        int value3 = item2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text = this.c;
        int value6 = text.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        I2.v$g item3 = this.d;
        int value9 = item3.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        I2.v$f item4 = this.e;
        if (item4 != null) {
            int value12 = item4.hashCode();
            return (value11 + value12);
        }
        return (value11 + 0);
    }

    public final void i(I2.v$g item) {
        kotlin.jvm.internal.p.g((Object) item, "<set-?>");
        this.d = item;
    }

    public final void j(I2.v$e item) {
        kotlin.jvm.internal.p.g((Object) item, "<set-?>");
        this.b = item;
    }

    public String toString() {
        I2.v$d item = this.a;
        I2.v$e item2 = this.b;
        String text = this.c;
        I2.v$g item3 = this.d;
        I2.v$f item4 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(mode=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", type=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", source=");
        stringBuilder.append(text);
        stringBuilder.append(", state=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(", notifyAction=");
        stringBuilder.append((Object) item4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
