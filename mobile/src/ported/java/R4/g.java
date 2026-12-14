package R4;

/** SwipeCallback.kt */
public final class g extends R4.a {
    public final kotlin.jvm.functions.Function1 l;
    public final i5.d m;
    public final int n;
    public final kotlin.jvm.functions.Function1 o;
    public final kotlin.jvm.functions.Function2 p;
    public final kotlin.jvm.functions.Function1 q;
    public final kotlin.jvm.functions.Function1 r;
    public final C5.a s;
    public final kotlin.jvm.functions.Function1 t;

    public g(android.content.Context context, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, i5.d item, R4.e item2, int value, N4.Z item3, kotlin.jvm.functions.Function1 function13, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function1 function14, kotlin.jvm.functions.Function1 function15, C5.a item4, kotlin.jvm.functions.Function1 function16) {
        super(context, function1, function12, item3, function14, item4);
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) function1, "backgroundColorProvider");
        kotlin.jvm.internal.p.g((Object) function12, "swipeContentProvider");
        kotlin.jvm.internal.p.g((Object) item, "message");
        kotlin.jvm.internal.p.g((Object) item3, "direction");
        kotlin.jvm.internal.p.g((Object) function13, "processOnSwiped");
        kotlin.jvm.internal.p.g((Object) function14, "canSwipe");
        kotlin.jvm.internal.p.g((Object) function15, "snackCreated");
        kotlin.jvm.internal.p.g((Object) item4, "isItemViewSwipeEnabledHolder");
        this.l = function1;
        this.m = item;
        this.n = value;
        this.o = function13;
        this.p = function2;
        this.q = function14;
        this.r = function15;
        this.s = item4;
        this.t = function16;
    }

    public void b(android.view.View itemView, android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, float value, boolean flag) {
        kotlin.jvm.internal.p.g((Object) itemView, "itemView");
        kotlin.jvm.internal.p.g((Object) canvas, "canvas");
        kotlin.jvm.internal.p.g((Object) recyclerView, "recyclerView");
        kotlin.jvm.internal.p.g((Object) viewHolder, "viewHolder");
        this.a(canvas, viewHolder, itemView, value);
        this.c(canvas, viewHolder, itemView, value);
    }

    public void onSwiped(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, int value) {
        kotlin.jvm.internal.p.g((Object) viewHolder, "viewHolder");
        kotlin.jvm.functions.Function1 function1 = this.t;
        if (function1 == null) {
            i5.d item = this.m;
            int value2 = this.n;
            Integer integer = Integer.valueOf(value2);
            kotlin.jvm.functions.Function1 function12 = this.o;
            kotlin.jvm.functions.Function2 function2 = this.p;
            kotlin.jvm.functions.Function1 function13 = this.r;
            this.f(viewHolder, item, (R4.e) null, integer, function12, function2, function13);
            return;
        }
        R4.f$a item2 = R4.f.e;
        android.graphics.drawable.ColorDrawable colorDrawable = this.d();
        R4.h item3 = this.e();
        if (value != 4) {
            android.view.View view = viewHolder.itemView;
            kotlin.jvm.internal.p.f((Object) view, "itemView");
            R4.f item4 = item2.a((android.graphics.drawable.Drawable) colorDrawable, item3, false, view);
            function1.invoke((Object) item4);
            i5.d item5 = this.m;
            int value3 = this.n;
            Integer integer2 = Integer.valueOf(value3);
            kotlin.jvm.functions.Function1 function14 = this.o;
            kotlin.jvm.functions.Function2 function22 = this.p;
            kotlin.jvm.functions.Function1 function15 = this.r;
            this.f(viewHolder, item5, (R4.e) null, integer2, function14, function22, function15);
            return;
        }
        android.view.View view2 = viewHolder.itemView;
        kotlin.jvm.internal.p.f((Object) view2, "itemView");
        R4.f item6 = item2.a((android.graphics.drawable.Drawable) colorDrawable, item3, true, view2);
        function1.invoke((Object) item6);
        i5.d item7 = this.m;
        int value4 = this.n;
        Integer integer3 = Integer.valueOf(value4);
        kotlin.jvm.functions.Function1 function16 = this.o;
        kotlin.jvm.functions.Function2 function23 = this.p;
        kotlin.jvm.functions.Function1 function17 = this.r;
        this.f(viewHolder, item7, (R4.e) null, integer3, function16, function23, function17);
    }
}
