package s2;

/** StoriesViewerSetup.kt */
public final class p$c implements d5.c, kotlin.jvm.internal.k {
    public final s2.p$a a;

    public p$c(s2.p$a item) {
        this.a = item;
    }

    public final void a(android.os.Bundle bundle, kotlin.jvm.functions.Function1 p1) {
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        s2.p$a item = this.a;
        item.c(bundle, p1);
    }

    public final boolean equals(Object object) {
        boolean flag = object instanceof d5.c;
        if (!flag) {
            return false;
        }
        boolean flag2 = object instanceof kotlin.jvm.internal.k;
        if (!flag2) {
            return false;
        }
        kotlin.Function function = this.getFunctionDelegate();
        kotlin.jvm.internal.k item = (kotlin.jvm.internal.k) object;
        kotlin.Function function2 = item.getFunctionDelegate();
        return kotlin.jvm.internal.p.b((Object) function, (Object) function2);
    }

    public final kotlin.Function getFunctionDelegate() {
        s2.p$a item = this.a;
        Class type = s2.p$a.class;
        kotlin.jvm.internal.n item2 = new kotlin.jvm.internal.n(2, (Object) item, type, "loadContent", "loadContent(Landroid/os/Bundle;Lkotlin/jvm/functions/Function1;)V", 0);
        return item2;
    }

    public final int hashCode() {
        kotlin.Function function = this.getFunctionDelegate();
        return function.hashCode();
    }
}
