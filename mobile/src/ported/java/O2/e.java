package O2;

/** ExportUiState.kt */
public final class e implements M5.b$a {
    public final O2.b a;
    public final O2.f b;

    public e(O2.b item, O2.f ui) {
        kotlin.jvm.internal.p.g((Object) ui, "ui");
        this.a = item;
        this.b = ui;
    }

    public static O2.e b(O2.e item, O2.b item2, O2.f item3, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.a(item2, item3);
            }
            O2.f item4 = item.b;
            return item.a(item2, item4);
        }
        O2.b item5 = item.a;
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.a(item5, item3);
        }
        O2.f item6 = item.b;
        return item.a(item5, item6);
    }

    public final O2.e a(O2.b item, O2.f ui) {
        kotlin.jvm.internal.p.g((Object) ui, "ui");
        return new O2.e(item, ui);
    }

    public final O2.b c() {
        return this.a;
    }

    public final O2.f d() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.e;
            if (flag) {
                O2.e item = (O2.e) object;
                O2.b item2 = this.a;
                O2.b item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    O2.f item4 = this.b;
                    O2.f item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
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
        O2.b item = this.a;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            O2.f item2 = this.b;
            int value3 = item2.hashCode();
            return (value2 + value3);
        }
        int value4 = (0 * 31);
        O2.f item3 = this.b;
        int value5 = item3.hashCode();
        return (value4 + value5);
    }

    public String toString() {
        O2.b item = this.a;
        O2.f item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExportState(dataForExport=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", ui=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
