package f2;

/** TabFragment.kt */
public final class L$y$a$a$c extends N4.v {
    public final String g;
    public final String h;
    public final String i;

    public L$y$a$a$c(f2.L item, y4.b item2, String name, String packageName, String url) {
        super((t7.o) new f2.L$y$a$a$c$a(name, item, packageName, item2, url), (t7.a) null, (kotlin.jvm.functions.Function1) new f2.L$y$a$a$c$b(name), (kotlin.jvm.functions.Function1) new f2.L$y$a$a$c$c(packageName, url), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) item2, "$dialog");
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) url, "url");
        this.g = name;
        this.h = packageName;
        this.i = url;
    }

    public final String i() {
        return this.g;
    }

    public final String j() {
        return this.h;
    }

    public final String k() {
        return this.i;
    }
}
