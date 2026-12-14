package j6;

/** KeyTypeManager.java */
public abstract class d$a {
    public final Class a;

    public d$a(Class type) {
        this.a = type;
    }

    public abstract com.google.crypto.tink.shaded.protobuf.S a(com.google.crypto.tink.shaded.protobuf.S item);

    public final Class b() {
        return this.a;
    }

    public java.util.Map c() {
        return java.util.Collections.emptyMap();
    }

    public abstract com.google.crypto.tink.shaded.protobuf.S d(com.google.crypto.tink.shaded.protobuf.h item);

    public abstract void e(com.google.crypto.tink.shaded.protobuf.S item);
}
