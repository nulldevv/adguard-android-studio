package O;

/** ImpExAppMigrationAdapterFactory.kt */
public final class a implements r0.a {
    public static final O.a$a f;
    public final l4.e a;
    public final e4.f b;
    public final java.util.Map c;
    public final m3.N d;
    public final P.c e;

    static {
        O.a$a item = new O.a$a((kotlin.jvm.internal.h) null);
        f = item;
    }

    public a(l4.e virtualRootDir, e4.f systemCallConfiguration, java.util.Map preferencesMap, l4.c fsAdapter, m3.N threading) {
        kotlin.jvm.internal.p.g((Object) virtualRootDir, "virtualRootDir");
        kotlin.jvm.internal.p.g((Object) systemCallConfiguration, "systemCallConfiguration");
        kotlin.jvm.internal.p.g((Object) preferencesMap, "preferencesMap");
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = virtualRootDir;
        this.b = systemCallConfiguration;
        this.c = preferencesMap;
        this.d = threading;
        P.c item = new P.c(fsAdapter, virtualRootDir);
        this.e = item;
    }

    public h4.a a(h4.c info) {
        kotlin.jvm.internal.p.g((Object) info, "info");
        P.c item = this.e;
        e4.f item2 = this.b;
        m3.N item3 = this.d;
        P.b item4 = new P.b((l4.c) item, item2, item3);
        return item4;
    }

    public o4.b b(String name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        java.util.Map map = this.c;
        Object object = map.get((Object) name);
        if (object != null) {
            return (o4.b) object;
        }
        P.a item = new P.a();
        map.put((Object) name, (Object) item);
        return (o4.b) item;
    }

    public f3.d c(r0.f preset) {
        kotlin.jvm.internal.p.g((Object) preset, "preset");
        return null;
    }

    public l4.c d() {
        P.c item = this.e;
        return item;
    }

    public o4.b e(o4.c info) {
        kotlin.jvm.internal.p.g((Object) info, "info");
        boolean flag = info instanceof o4.c$a;
        if (!flag) {
            e7.l item = new e7.l();
            throw item;
        }
        o4.c$a item2 = (o4.c$a) info;
        String text = item2.b();
        if (text != null) {
            return this.b(text);
        }
        return this.b("default");
    }
}
