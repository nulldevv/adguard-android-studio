package com.google.crypto.tink.shaded.protobuf;

/** GeneratedMessageLite.java */
public abstract class y$c extends com.google.crypto.tink.shaded.protobuf.y implements com.google.crypto.tink.shaded.protobuf.T {
    protected com.google.crypto.tink.shaded.protobuf.u extensions;

    public y$c() {
        super();
        com.google.crypto.tink.shaded.protobuf.u item = com.google.crypto.tink.shaded.protobuf.u.h();
        this.extensions = item;
    }

    public com.google.crypto.tink.shaded.protobuf.u V() {
        com.google.crypto.tink.shaded.protobuf.u item = this.extensions;
        boolean flag = item.n();
        if (!flag) {
            return this.extensions;
        }
        com.google.crypto.tink.shaded.protobuf.u item2 = this.extensions;
        com.google.crypto.tink.shaded.protobuf.u item3 = item2.b();
        this.extensions = item3;
        return this.extensions;
    }

    public com.google.crypto.tink.shaded.protobuf.S a() {
        com.google.crypto.tink.shaded.protobuf.y item = super.z();
        return item;
    }

    public com.google.crypto.tink.shaded.protobuf.S$a b() {
        com.google.crypto.tink.shaded.protobuf.y$a item = super.U();
        return item;
    }

    public com.google.crypto.tink.shaded.protobuf.S$a d() {
        com.google.crypto.tink.shaded.protobuf.y$a item = super.I();
        return item;
    }
}
