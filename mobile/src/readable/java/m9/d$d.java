package m9;

import java.util.Iterator;
import k9.b;
import l9.a;
import l9.h;

/** Evaluator.java */
public final class d$d extends d {
    public String a;

    public d$d(String text) {
        j9.d.h(text);
        this.a = b.a(text);
    }

    public boolean a(h value, h value2) {
        Iterator iterator = value2.e().g().iterator();

        while (iterator.hasNext()) {
            if (b.a(((a)iterator.next()).b()).startsWith(this.a)) {
                return true;
            }
        }

        return false;
    }

    public String toString() {
        return String.format("[^%s]", this.a);
    }
}
