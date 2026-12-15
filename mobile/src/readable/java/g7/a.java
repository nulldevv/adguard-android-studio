package g7;

import f7.f;
import java.util.Map.Entry;
import kotlin.jvm.internal.p;

/** MapBuilder.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b \u0018\u0000*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001*\u0004\b\u0001\u0010\u0003*\u0004\b\u0002\u0010\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001H&\u00a2\u0006\u0004\b\f\u0010\u000b\u00a8\u0006\r"},
    d2 = {"Lg7/a;", "", "E", "K", "V", "Lf7/f;", "<init>", "()V", "element", "", "b", "(Ljava/util/Map$Entry;)Z", "c", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class a extends f {
    public final boolean b(Entry element) {
        p.g(element, "element");
        return this.c(element);
    }

    public abstract boolean c(Entry element);

    public final boolean contains(Object value) {
        return !(value instanceof Entry) ? false : this.b((Entry)value);
    }

    public boolean d(Entry entry) {
        return super.remove(entry);
    }

    public final boolean remove(Object value) {
        return !(value instanceof Entry) ? false : this.d((Entry)value);
    }
}
