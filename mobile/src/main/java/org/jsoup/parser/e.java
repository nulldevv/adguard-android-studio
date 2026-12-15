package org.jsoup.parser;

import java.util.AbstractCollection;
import java.util.ArrayList;

/** ParseErrorList.java */
public class e extends ArrayList {
    public final int e;

    public e(int n3, int n4) {
        super(n3);
        this.e = n4;
    }

    public static e b() {
        return new e(0, 0);
    }

    public boolean a() {
        boolean bl = ((AbstractCollection)this).size() < this.e;
        return bl;
    }
}
