package y4;

/** OptionalHolder.kt */
public class b implements a3.b {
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

    public final void c() {
        this.e = null;
    }

    public final void d(Object object) {
        this.e = object;
    }

    public final void e(Object object) {
        this.e = object;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Object object = this.e;
        if (object == null) {
            return;
        }
        boolean flag = object instanceof a3.b;
        if (!flag) {
            return;
        }
        a3.b item = (a3.b) object;
        view.n("value", item);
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
