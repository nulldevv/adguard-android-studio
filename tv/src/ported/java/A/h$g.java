package A;

/** ExtensionsManagerImpl.kt */
public final class h$g extends kotlin.jvm.internal.r implements B6.a {
    public final A.h e;
    public final A.h$d i;
    public final java.util.HashMap j;

    public h$g(A.h item, A.h$d item2, java.util.HashMap hashMap) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = hashMap;
    }

    public Object invoke() {
        m6.n item = this.invokeTyped();
        return item;
    }

    public final m6.n invokeTyped() {
        A.h item = this.e;
        A.h$d item2 = this.i;
        String text = item2.d();
        A.h$d item3 = this.i;
        String text2 = item3.c();
        A.h$d item4 = this.i;
        String text3 = item4.a();
        A.h$d item5 = this.i;
        String text4 = item5.b();
        A.b$c item6 = A.h.W1(item, text, text2, text3, text4);
        if (item6 == null) {
            java.util.HashMap hashMap = this.j;
            A.e item7 = new A.e((java.util.Map) hashMap);
            Boolean item8 = Boolean.TRUE;
            return m6.t.a((Object) item7, (Object) item8);
        }
        java.util.HashMap hashMap2 = this.j;
        A.h$d item9 = this.i;
        String text5 = item9.b();
        A.b$b item10 = item6.a();
        A.b$b item11 = A.b$b.AllOkay;
        if (item10 != item11) {
            Boolean item12 = Boolean.valueOf(false);
            ((java.util.Map) hashMap2).put((Object) text5, (Object) item12);
            java.util.HashMap hashMap3 = this.j;
            A.e item13 = new A.e((java.util.Map) hashMap3);
            Boolean item14 = Boolean.TRUE;
            return m6.t.a((Object) item13, (Object) item14);
        }
        String text6 = item6.b();
        if (text6 == null) {
            Boolean item15 = Boolean.valueOf(false);
            ((java.util.Map) hashMap2).put((Object) text5, (Object) item15);
            java.util.HashMap hashMap4 = this.j;
            A.e item16 = new A.e((java.util.Map) hashMap4);
            Boolean item17 = Boolean.TRUE;
            return m6.t.a((Object) item16, (Object) item17);
        }
        boolean flag = V7.o.y((CharSequence) text6);
        if (!flag) {
            Boolean item18 = Boolean.valueOf(true);
            ((java.util.Map) hashMap2).put((Object) text5, (Object) item18);
            java.util.HashMap hashMap5 = this.j;
            A.e item19 = new A.e((java.util.Map) hashMap5);
            Boolean item20 = Boolean.TRUE;
            return m6.t.a((Object) item19, (Object) item20);
        }
        Boolean item21 = Boolean.valueOf(false);
        ((java.util.Map) hashMap2).put((Object) text5, (Object) item21);
        java.util.HashMap hashMap6 = this.j;
        A.e item22 = new A.e((java.util.Map) hashMap6);
        Boolean item23 = Boolean.TRUE;
        return m6.t.a((Object) item22, (Object) item23);
    }
}
