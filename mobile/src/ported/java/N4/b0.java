package N4;

/** SwipeHandlerGroups.kt */
public class b0 {
    public final android.content.Context a;
    public final java.util.ArrayList b;

    public b0(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a = context;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.b = arrayList;
    }

    public final void a(N4.Z direction, kotlin.jvm.functions.Function1 setUpSwipeToEditHandler) {
        kotlin.jvm.internal.p.g((Object) direction, "direction");
        kotlin.jvm.internal.p.g((Object) setUpSwipeToEditHandler, "setUpSwipeToEditHandler");
        java.util.ArrayList arrayList = this.b;
        android.content.Context context = this.a;
        N4.l item = new N4.l(direction, context);
        setUpSwipeToEditHandler.invoke((Object) item);
        arrayList.add((Object) item);
    }

    public final java.util.ArrayList b() {
        return this.b;
    }

    public final void c(N4.Z direction, kotlin.jvm.functions.Function1 setUpSwipeToRemoveHandler) {
        kotlin.jvm.internal.p.g((Object) direction, "direction");
        kotlin.jvm.internal.p.g((Object) setUpSwipeToRemoveHandler, "setUpSwipeToRemoveHandler");
        java.util.ArrayList arrayList = this.b;
        android.content.Context context = this.a;
        N4.m item = new N4.m(direction, context);
        setUpSwipeToRemoveHandler.invoke((Object) item);
        arrayList.add((Object) item);
    }
}
