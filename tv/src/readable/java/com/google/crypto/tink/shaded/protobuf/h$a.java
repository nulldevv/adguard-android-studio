package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.h;
import com.google.crypto.tink.shaded.protobuf.h$c;
import java.util.NoSuchElementException;

/** ByteString.java */
public class h$a extends h$c {
    public int e;
    public final int i;
    public final h j;

    public h$a(h h3) {
        this.j = h3;
        this.e = 0;
        this.i = h3.size();
    }

    public boolean hasNext() {
        boolean bl = this.e < this.i;
        return bl;
    }

    public byte nextByte() {
        int n3 = this.e;
        if (n3 < this.i) {
            this.e = n3 + 1;
            return this.j.k(n3);
        }
        throw new NoSuchElementException();
    }
}
