package K8;

import java.util.ConcurrentModificationException;

/** SmartList.java */
public class f$c extends K8.f$d {
    public final int i;
    public final f j;

    public f$c(f value) {
        super(null);
        this.j = value;
        this.i = f.b(value);
    }

    public void a() {
        if (f.d(this.j) != this.i) {
            StringBuilder builder = new StringBuilder();
            builder.append("ModCount: ");
            builder.append(f.e(this.j));
            builder.append("; expected: ");
            builder.append(this.i);
            throw new ConcurrentModificationException(builder.toString());
        }
    }

    public Object b() {
        return f.c(this.j);
    }

    public void remove() {
        this.a();
        this.j.clear();
    }
}
