package C5;

/** OptionalHolder.kt */
public class b implements X3.b {
    public Object e;

    public b() {
        this((Object) null, 1, (kotlin.jvm.internal.h) null);
    }

    public b(Object object) {
        this.e = object;
    }

    public b(Object object, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? null : object));
    }

    public final Object a() {
        return this.e;
    }

    public final Object b() {
        return this.e;
    }

    public final boolean c() {
        Object object = this.e;
        if (object == null) {
            return false;
        }
        return true;
    }

    public final void d() {
        this.e = null;
    }

    public final void e(Object object) {
        this.e = object;
    }

    public final void f(Object object) {
        this.e = object;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Object object = this.e;
        if (object == null) {
            return;
        }
        boolean flag = object instanceof X3.b;
        if (!flag) {
            return;
        }
        X3.b item = (X3.b) object;
        view.c("value", item);
    }

    public String toString() {
        Object object = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OptionalHolder(value=");
        stringBuilder.append(object);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
