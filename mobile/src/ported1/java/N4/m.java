package N4;

/** SwipeHandlers.kt */
public final class m extends N4.d0 {
    public m(N4.Z direction, android.content.Context context) {
        super(direction, context);
        kotlin.jvm.internal.p.g((Object) direction, "direction");
        kotlin.jvm.internal.p.g((Object) context, "context");
    }

    public final R4.k o(androidx.recyclerview.widget.RecyclerView recyclerView, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function1 function12, kotlin.jvm.functions.Function1 function13) {
        kotlin.jvm.internal.p.g((Object) recyclerView, "recycler");
        kotlin.jvm.internal.p.g((Object) function1, "processOnSwiped");
        kotlin.jvm.internal.p.g((Object) function12, "processSwipeIf");
        kotlin.jvm.internal.p.g((Object) function13, "snackCreated");
        kotlin.jvm.functions.Function1 function14 = this.m();
        kotlin.jvm.functions.Function1 function15 = this.n();
        i5.d item = this.f();
        this.e();
        int value = this.d();
        N4.Z item2 = this.c();
        R4.k item3 = new R4.k(recyclerView, function14, function15, item, (R4.e) null, value, item2, function1, function2, function12, function13);
        return item3;
    }

    public final kotlin.jvm.functions.Function1 p() {
        return this.b();
    }

    public final kotlin.jvm.functions.Function1 q() {
        return this.g();
    }

    public final kotlin.jvm.functions.Function1 r() {
        return this.h();
    }
}
