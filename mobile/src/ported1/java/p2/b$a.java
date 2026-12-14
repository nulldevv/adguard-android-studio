package p2;
import t7.o;
import q0.a$f;
import q0.a$e;
import p3.a;
import p2.b$a$b;
import p2.b$a$a;
import p2.b;
import m3.e;
import f7.q;
import e.l;

/** Kind.kt */
public final class b$a extends b {
    public static final p2.b$a i;

    static {
        p2.b$a item = new p2.b$a();
        i = item;
    }

    public b$a() {
        super(false, kotlin.jvm.internal.H.b(a$e.class), l.Mo, l.No, l.Oo, l.Ko, l.Po, l.Lo, (kotlin.jvm.internal.h) null);
    }

    public String a(q0.a manager) {
        kotlin.jvm.internal.p.g((Object) manager, "manager");
        long value = System.currentTimeMillis();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("adguard_db_");
        stringBuilder.append(value);
        stringBuilder.append(".zip");
        return stringBuilder.toString();
    }

    public void b(q0.a manager, android.content.Context context, android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) manager, "manager");
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        manager.k(context, uri);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof p2.b$a;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x648e7b3f;
    }

    public java.util.List k(e bus, kotlin.jvm.functions.Function1 onProgress, o onResult) {
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) onProgress, "onProgress");
        kotlin.jvm.internal.p.g((Object) onResult, "onResult");
        b$a$a item = new b$a$a(onProgress);
        Class type = a$f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        a item2 = bus.b((Object) kClass, true, true, true, (kotlin.jvm.functions.Function1) item);
        b$a$b item3 = new b$a$b(onResult, bus);
        Class type2 = a$e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        a item4 = bus.b((Object) kClass2, true, true, true, (kotlin.jvm.functions.Function1) item3);
        a[] array = new a[] {item2, item4};
        return q.p((Object[]) array);
    }

    public String toString() {
        return "Database";
    }
}
