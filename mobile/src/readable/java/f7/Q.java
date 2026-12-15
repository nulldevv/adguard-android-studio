package f7;

import M8.h;
import e7.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.jvm.internal.p;

/** _Maps.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0003\u001a=\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"K", "V", "", "", "Le7/n;", "y", "(Ljava/util/Map;)Ljava/util/List;", "LM8/h;", "", "x", "(Ljava/util/Map;)LM8/h;", "kotlin-stdlib"},
    k = 5,
    mv = {1, 9, 0},
    xs = "kotlin/collections/MapsKt"
)
public class Q extends P {
    public static h x(Map map) {
        p.g(map, "<this>");
        return q.Z(map.entrySet());
    }

    public static List y(Map map) {
        p.g(map, "<this>");
        if (map.size() == 0) {
            return q.m();
        } else {
            Iterator iterator = map.entrySet().iterator();
            if (!iterator.hasNext()) {
                return q.m();
            } else {
                Entry entry = (Entry)iterator.next();
                if (!iterator.hasNext()) {
                    return q.e(new n(entry.getKey(), entry.getValue()));
                } else {
                    ArrayList arrayList = new ArrayList(map.size());
                    arrayList.add(new n(entry.getKey(), entry.getValue()));

                    do {
                        entry = (Entry)iterator.next();
                        arrayList.add(new n(entry.getKey(), entry.getValue()));
                    } while (iterator.hasNext());

                    return arrayList;
                }
            }
        }
    }
}
