package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k0$a;
import com.google.crypto.tink.shaded.protobuf.k0$b;
import com.google.crypto.tink.shaded.protobuf.k0$g;
import java.util.Iterator;

/** SmallSortedMap.java */
public class k0$c extends k0$g {
    public final k0 i;

    public k0$c(k0 value) {
        super(value, null);
        this.i = value;
    }

    public k0$c(k0 value, k0$a value2) {
        this(value);
    }

    public Iterator iterator() {
        return new k0$b(this.i, null);
    }
}
