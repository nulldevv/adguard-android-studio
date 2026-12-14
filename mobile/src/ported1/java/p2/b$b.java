package p2;
import t7.o;
import q0.a$j;
import q0.a$i;
import p3.a;
import p2.b$b$b;
import p2.b$b$a;
import p2.b;
import m3.e;
import f7.q;
import e.l;

/** Kind.kt */
public final class b$b extends b {
    public static final p2.b$b i;

    static {
        p2.b$b item = new p2.b$b();
        i = item;
    }

    public b$b() {
        super(true, kotlin.jvm.internal.H.b(a$i.class), l.ih, l.jh, l.kh, l.gh, l.lh, l.hh, (kotlin.jvm.internal.h) null);
    }

    public String a(q0.a manager) {
        kotlin.jvm.internal.p.g((Object) manager, "manager");
        return manager.o();
    }

    public void b(q0.a manager, android.content.Context context, android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) manager, "manager");
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        q0.a.m(manager, context, uri, (java.util.Set) null, 4, (Object) null);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof p2.b$b;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x3bbb173;
    }

    public java.util.List k(e bus, kotlin.jvm.functions.Function1 onProgress, o onResult) {
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) onProgress, "onProgress");
        kotlin.jvm.internal.p.g((Object) onResult, "onResult");
        b$b$a item = new b$b$a(onProgress);
        Class type = a$j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        a item2 = bus.b((Object) kClass, true, true, true, (kotlin.jvm.functions.Function1) item);
        b$b$b item3 = new b$b$b(onResult, bus);
        Class type2 = a$i.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        a item4 = bus.b((Object) kClass2, true, true, true, (kotlin.jvm.functions.Function1) item3);
        a[] array = new a[] {item2, item4};
        return q.p((Object[]) array);
    }

    public String toString() {
        return "Logs";
    }
}
