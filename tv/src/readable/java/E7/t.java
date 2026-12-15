package E7;

import kotlin.jvm.internal.p;
import q7.b;

/** IncompatibleVersionErrorData.kt */
public final class t {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final String e;
    public final b f;

    public t(Object object, Object object2, Object object3, Object object4, String string2, b b4) {
        p.f(string2, "filePath");
        p.f(b4, "classId");
        this.a = object;
        this.b = object2;
        this.c = object3;
        this.d = object4;
        this.e = string2;
        this.f = b4;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof t)) {
            return false;
        }
        object = (t)object;
        if (!p.a(this.a, ((t)object).a)) {
            return false;
        }
        if (!p.a(this.b, ((t)object).b)) {
            return false;
        }
        if (!p.a(this.c, ((t)object).c)) {
            return false;
        }
        if (!p.a(this.d, ((t)object).d)) {
            return false;
        }
        if (!p.a(this.e, ((t)object).e)) {
            return false;
        }
        return p.a(this.f, ((t)object).f);
    }

    public int hashCode() {
        Object object = this.a;
        int n3 = 0;
        int n4 = object == null ? 0 : object.hashCode();
        object = this.b;
        int n5 = object == null ? 0 : object.hashCode();
        object = this.c;
        int n6 = object == null ? 0 : object.hashCode();
        object = this.d;
        if (object != null) {
            n3 = object.hashCode();
        }
        return ((((n4 * 31 + n5) * 31 + n6) * 31 + n3) * 31 + this.e.hashCode()) * 31 + this.f.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IncompatibleVersionErrorData(actualVersion=");
        stringBuilder.append(this.a);
        stringBuilder.append(", compilerVersion=");
        stringBuilder.append(this.b);
        stringBuilder.append(", languageVersion=");
        stringBuilder.append(this.c);
        stringBuilder.append(", expectedVersion=");
        stringBuilder.append(this.d);
        stringBuilder.append(", filePath=");
        stringBuilder.append(this.e);
        stringBuilder.append(", classId=");
        stringBuilder.append(this.f);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
