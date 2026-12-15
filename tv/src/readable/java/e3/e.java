package e3;

import a3.b;
import e3.e$a;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.jvm.internal.p;

/** PrimitiveValueMapSerializer.kt */
@kotlin.Metadata(
    d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u0010B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016\u00a2\u0006\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\r\u0010\u000e\u00a8\u0006\u0011"},
    d2 = {"Le3/e;", "K", "V", "La3/b;", "", "map", "<init>", "(Ljava/util/Map;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "Ljava/util/Map;", "i", "a", "jsoner_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class e implements b {
    public static final e$a i = new e$a(null);
    public final Map e;

    public e(Map map) {
        p.f(map, "map");
        this.e = map;
    }

    public void serialize(f3.b view) {
        p.f(view, "view");

        for (Object elementOfvar4 : this.e.entrySet()) {
            Entry entry = (Entry) elementOfvar4;
            Object key = entry.getKey();
            Object value = entry.getValue();
            key = String.valueOf(key);
            if (value != null) {
                if (value instanceof String) {
                    view.b((String)key, (String)value);
                } else if (value instanceof Boolean) {
                    view.l((String)key, (Boolean)value);
                } else if (value instanceof Integer) {
                    view.g((String)key, (Integer)value);
                } else if (value instanceof Long) {
                    view.c((String)key, (Long)value);
                } else if (value instanceof Double) {
                    view.i((String)key, (Double)value);
                } else if (value instanceof Float) {
                    view.i((String)key, (double)((Number)value).floatValue());
                } else {
                    view.b((String)key, value.toString());
                }
            }
        }
    }
}
