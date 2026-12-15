package x8;

import java.util.AbstractMap;
import java.util.LinkedHashMap;
import java.util.Map;

/** Cache.java */
public class j$a extends LinkedHashMap {
    public int e;

    public j$a(int n3) {
        super(16, 0.75f, true);
        this.e = n3;
    }

    public boolean removeEldestEntry(Map.Entry entry) {
        boolean bl = this.e >= 0 && ((AbstractMap)this).size() > this.e;
        return bl;
    }
}
