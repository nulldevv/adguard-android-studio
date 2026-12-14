package y8;

/** DeserializedMemberScope.kt */
public final class h$c$a extends kotlin.jvm.internal.r implements t7.a {
    public final k8.s e;
    public final java.io.ByteArrayInputStream i;
    public final y8.h j;

    public h$c$a(k8.s item, java.io.ByteArrayInputStream byteArrayInputStream, y8.h item2) {
        super(0);
        this.e = item;
        this.i = byteArrayInputStream;
        this.j = item2;
    }

    public final k8.q a() {
        k8.s item = this.e;
        java.io.ByteArrayInputStream byteArrayInputStream = this.i;
        y8.h item2 = this.j;
        w8.m item3 = item2.p();
        w8.k item4 = item3.c();
        k8.g item5 = item4.k();
        Object object = item.b((java.io.InputStream) byteArrayInputStream, item5);
        return (k8.q) object;
    }

    public Object invoke() {
        k8.q item = this.a();
        return item;
    }
}
