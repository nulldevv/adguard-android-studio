package G7;

/** DeserializedMemberScope.kt */
public final class h$c$a extends kotlin.jvm.internal.r implements B6.a {
    public final s7.s e;
    public final java.io.ByteArrayInputStream i;
    public final G7.h j;

    public h$c$a(s7.s item, java.io.ByteArrayInputStream byteArrayInputStream, G7.h item2) {
        super(0);
        this.e = item;
        this.i = byteArrayInputStream;
        this.j = item2;
    }

    public final s7.q a() {
        s7.s item = this.e;
        java.io.ByteArrayInputStream byteArrayInputStream = this.i;
        G7.h item2 = this.j;
        E7.m item3 = item2.p();
        E7.k item4 = item3.c();
        s7.g item5 = item4.k();
        Object object = item.d((java.io.InputStream) byteArrayInputStream, item5);
        return (s7.q) object;
    }

    public Object invoke() {
        s7.q item = this.a();
        return item;
    }
}
