package x3;

import java.util.Map;
import java.util.Map.Entry;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;

/** MapExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010&\n\u0002\b\u0003\u001a5\u0010\u0004\u001a\u0004\u0018\u00018\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0014\b\u0002\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002*\u00028\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u001aQ\u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\f"},
    d2 = {"K", "V", "", "M", "b", "(Ljava/util/Map;)Ljava/util/Map;", "Lkotlin/Function2;", "", "predicate", "", "a", "(Ljava/util/Map;Lkotlin/jvm/functions/Function2;)Ljava/util/Map$Entry;", "common_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class o {
    private o() {}

    public static final Entry a(Map map, Function2 predicate) {
        p.g(map, "<this>");
        p.g(predicate, "predicate");

        for (Object elementOfvar2 : map.entrySet()) {
            Entry entry = (Entry) elementOfvar2;
            if ((Boolean)predicate.invoke(entry.getKey(), entry.getValue())) {
                return entry;
            }
        }

        return null;
    }

    public static final Map b(Map map) {
        p.g(map, "<this>");
        if (!(map.isEmpty() ^ true)) {
            map = null;
        }

        return map;
    }
}
