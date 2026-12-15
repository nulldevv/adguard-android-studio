package P5;

import S5.d;
import java.util.ArrayList;
import java.util.List;

/** MaskKeyframeAnimation.java */
public class h {
    public final List a;
    public final List b;
    public final List c;

    public h(List list) {
        this.c = list;
        this.a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());

        for (int index = 0; index < list.size(); index++) {
            this.a.add(((T5.h)list.get(index)).b().a());
            d value = ((T5.h)list.get(index)).c();
            this.b.add(value.m());
        }
    }

    public List a() {
        return this.a;
    }

    public List b() {
        return this.c;
    }

    public List c() {
        return this.b;
    }
}
