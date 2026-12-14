package o4;

/** DivSwitchWrapper.kt */
public final class i$b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final kotlin.jvm.internal.F i;
    public final kotlin.jvm.internal.E j;
    public final kotlin.jvm.internal.E k;
    public final kotlin.jvm.internal.E l;
    public final kotlin.jvm.internal.E m;
    public final kotlin.jvm.internal.E n;
    public final android.content.Context o;
    public final kotlin.jvm.internal.F p;
    public final kotlin.jvm.internal.F q;
    public final kotlin.jvm.internal.F r;
    public final android.graphics.drawable.Drawable s;
    public final kotlin.jvm.functions.Function1 t;
    public final kotlin.jvm.functions.Function1 u;
    public final B6.a v;

    public i$b$d(boolean flag, kotlin.jvm.internal.F item, kotlin.jvm.internal.E item2, kotlin.jvm.internal.E item3, kotlin.jvm.internal.E item4, kotlin.jvm.internal.E item5, kotlin.jvm.internal.E item6, android.content.Context context, kotlin.jvm.internal.F item7, kotlin.jvm.internal.F item8, kotlin.jvm.internal.F item9, android.graphics.drawable.Drawable drawable, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, B6.a item10) {
        super(1);
        this.e = flag;
        this.i = item;
        this.j = item2;
        this.k = item3;
        this.l = item4;
        this.m = item5;
        this.n = item6;
        this.o = context;
        this.p = item7;
        this.q = item8;
        this.r = item9;
        this.s = drawable;
        this.t = function1;
        this.u = function12;
        this.v = item10;
    }

    public final o4.i a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        boolean flag = this.e;
        kotlin.jvm.internal.F item = this.i;
        Object object = item.e;
        String text = (String) object;
        kotlin.jvm.internal.E item2 = this.j;
        int value = item2.e;
        kotlin.jvm.internal.E item3 = this.k;
        int value2 = item3.e;
        kotlin.jvm.internal.E item4 = this.l;
        int value3 = item4.e;
        kotlin.jvm.internal.E item5 = this.m;
        int value4 = item5.e;
        kotlin.jvm.internal.E item6 = this.n;
        int value5 = item6.e;
        int value6 = l2.i.S0;
        int value7 = typedArray.getResourceId(value6, 0);
        int value8 = l2.i.R0;
        int value9 = typedArray.getResourceId(value8, 0);
        int value10 = l2.i.Q0;
        int value11 = typedArray.getResourceId(value10, 0);
        int value12 = l2.i.P0;
        android.content.Context context = this.o;
        int value13 = com.adguard.mobile.multikit.common.ui.extension.p.a(typedArray, value12, context, 0);
        kotlin.jvm.internal.F item7 = this.p;
        Object object2 = item7.e;
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object2;
        kotlin.jvm.internal.F item8 = this.q;
        Object object3 = item8.e;
        android.graphics.drawable.Drawable drawable2 = (android.graphics.drawable.Drawable) object3;
        kotlin.jvm.internal.F item9 = this.r;
        Object object4 = item9.e;
        android.graphics.drawable.Drawable drawable3 = (android.graphics.drawable.Drawable) object4;
        android.graphics.drawable.Drawable drawable4 = this.s;
        kotlin.jvm.functions.Function1 function1 = this.t;
        kotlin.jvm.functions.Function1 function12 = this.u;
        B6.a item10 = this.v;
        o4.i item11 = new o4.i(flag, text, value, value2, value3, value4, value5, value7, value9, value11, value13, drawable, drawable2, drawable3, drawable4, function1, function12, item10, (kotlin.jvm.internal.h) null);
        return item11;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        o4.i item = this.a(typedArray);
        return item;
    }
}
