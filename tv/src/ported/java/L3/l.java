package L3;

/** LinearRecyclerPackager.kt */
public final class l {
    private l() {}

    public static final L3.o a(androidx.recyclerview.widget.RecyclerView recycler, L3.q orientation, kotlin.jvm.functions.Function1 buildRecyclerManager) {
        kotlin.jvm.internal.p.f((Object) recycler, "recycler");
        kotlin.jvm.internal.p.f((Object) orientation, "orientation");
        kotlin.jvm.internal.p.f((Object) buildRecyclerManager, "buildRecyclerManager");
        y2.d item = y2.d.a;
        Class type = p2.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.f((Object) kClass, (String) null);
        p2.e item2 = (p2.e) object;
        L3.k item3 = new L3.k(recycler, orientation, item2);
        buildRecyclerManager.invoke((Object) item3);
        return ((L3.a) item3).r();
    }

    public static L3.o b(androidx.recyclerview.widget.RecyclerView recyclerView, L3.q item, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            return L3.l.a(recyclerView, item, function1);
        }
        L3.q item2 = L3.q.VERTICAL;
        return L3.l.a(recyclerView, item2, function1);
    }
}
