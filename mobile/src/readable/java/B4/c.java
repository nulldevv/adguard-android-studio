package b4;

import X3.b;
import b4.c$a;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.jvm.internal.p;

/** ObjectValueMapSerializer.kt */
@kotlin.Metadata(
    d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016\u00a2\u0006\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\r\u0010\u000e\u00a8\u0006\u000f"},
    d2 = {"Lb4/c;", "K", "LX3/b;", "V", "", "map", "<init>", "(Ljava/util/Map;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "map", "Ljava/util/Map;", "jsoner_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class c implements b {
    public final Map map;

    public c(Map map) {
        p.g(map, "map");
        this.map = map;
    }

    public void serialize(c4.b view) {
        p.g(view, "view");

        for (Object elementOfvar4 : this.map.entrySet()) {
            Entry entry = (Entry) elementOfvar4;
            Object key = entry.getKey();
            b value = (b)entry.getValue();
            view.b(String.valueOf(key), new c$a(value));
        }
    }
}
