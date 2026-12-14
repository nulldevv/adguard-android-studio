package N4;

/** LinearRecyclerPackager.kt */
public final class K {
    private K() {}

    public static final N4.Q a(android.view.View rootView, int value, N4.T orientation, kotlin.jvm.functions.Function1 buildRecyclerManager) {
        kotlin.jvm.internal.p.g((Object) rootView, "rootView");
        kotlin.jvm.internal.p.g((Object) orientation, "orientation");
        kotlin.jvm.internal.p.g((Object) buildRecyclerManager, "buildRecyclerManager");
        android.view.View view = rootView.findViewById(value);
        kotlin.jvm.internal.p.f((Object) view, "findViewById(...)");
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view;
        return N4.K.b(recyclerView, orientation, buildRecyclerManager);
    }

    public static final N4.Q b(androidx.recyclerview.widget.RecyclerView recycler, N4.T orientation, kotlin.jvm.functions.Function1 buildRecyclerManager) {
        kotlin.jvm.internal.p.g((Object) recycler, "recycler");
        kotlin.jvm.internal.p.g((Object) orientation, "orientation");
        kotlin.jvm.internal.p.g((Object) buildRecyclerManager, "buildRecyclerManager");
        v3.d item = v3.d.a;
        Class type = m3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.f((Object) kClass, (String) null);
        m3.e item2 = (m3.e) object;
        N4.J item3 = new N4.J(recycler, orientation, item2);
        buildRecyclerManager.invoke((Object) item3);
        return ((N4.a) item3).w();
    }

    public static N4.Q c(android.view.View view, int value, N4.T item, kotlin.jvm.functions.Function1 function1, int value2, Object object) {
        int value3 = (value2 & 4);
        if (value3 == 0) {
            return N4.K.a(view, value, item, function1);
        }
        N4.T item2 = N4.T.VERTICAL;
        return N4.K.a(view, value, item2, function1);
    }

    public static N4.Q d(androidx.recyclerview.widget.RecyclerView recyclerView, N4.T item, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            return N4.K.b(recyclerView, item, function1);
        }
        N4.T item2 = N4.T.VERTICAL;
        return N4.K.b(recyclerView, item2, function1);
    }
}
