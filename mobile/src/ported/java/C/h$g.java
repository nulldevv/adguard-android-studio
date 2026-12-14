package C;

/** ExtensionsManagerImpl.kt */
public final class h$g extends kotlin.jvm.internal.r implements t7.a {
    public final C.h e;
    public final C.h$d i;
    public final java.util.HashMap j;

    public h$g(C.h item, C.h$d item2, java.util.HashMap hashMap) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = hashMap;
    }

    public final e7.n invokeTyped() {
        C.h item = this.e;
        C.h$d item2 = this.i;
        String text = item2.d();
        C.h$d item3 = this.i;
        String text2 = item3.c();
        C.h$d item4 = this.i;
        String text3 = item4.a();
        C.h$d item5 = this.i;
        String text4 = item5.b();
        C.b$c item6 = C.h.O2(item, text, text2, text3, text4);
        if (item6 == null) {
            java.util.HashMap hashMap = this.j;
            C.f item7 = new C.f((java.util.Map) hashMap);
            Boolean item8 = Boolean.TRUE;
            return e7.t.a((Object) item7, (Object) item8);
        }
        java.util.HashMap hashMap2 = this.j;
        C.h$d item9 = this.i;
        String text5 = item9.b();
        C.b$b item10 = item6.a();
        C.b$b item11 = C.b$b.AllOkay;
        if (item10 != item11) {
            Boolean item12 = Boolean.valueOf(false);
            ((java.util.Map) hashMap2).put((Object) text5, (Object) item12);
            java.util.HashMap hashMap3 = this.j;
            C.f item13 = new C.f((java.util.Map) hashMap3);
            Boolean item14 = Boolean.TRUE;
            return e7.t.a((Object) item13, (Object) item14);
        }
        String text6 = item6.b();
        if (text6 == null) {
            Boolean item15 = Boolean.valueOf(false);
            ((java.util.Map) hashMap2).put((Object) text5, (Object) item15);
            java.util.HashMap hashMap4 = this.j;
            C.f item16 = new C.f((java.util.Map) hashMap4);
            Boolean item17 = Boolean.TRUE;
            return e7.t.a((Object) item16, (Object) item17);
        }
        boolean flag = N8.o.y((CharSequence) text6);
        if (!flag) {
            Boolean item18 = Boolean.valueOf(true);
            ((java.util.Map) hashMap2).put((Object) text5, (Object) item18);
            java.util.HashMap hashMap5 = this.j;
            C.f item19 = new C.f((java.util.Map) hashMap5);
            Boolean item20 = Boolean.TRUE;
            return e7.t.a((Object) item19, (Object) item20);
        }
        Boolean item21 = Boolean.valueOf(false);
        ((java.util.Map) hashMap2).put((Object) text5, (Object) item21);
        java.util.HashMap hashMap6 = this.j;
        C.f item22 = new C.f((java.util.Map) hashMap6);
        Boolean item23 = Boolean.TRUE;
        return e7.t.a((Object) item22, (Object) item23);
    }

    public Object invoke() {
        e7.n item = this.invokeTyped();
        return item;
    }
}
