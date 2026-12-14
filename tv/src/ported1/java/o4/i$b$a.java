package o4;

/** DivSwitchWrapper.kt */
public final class i$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.E e;
    public final kotlin.jvm.internal.E i;
    public final kotlin.jvm.internal.E j;
    public final kotlin.jvm.internal.E k;
    public final kotlin.jvm.internal.E l;
    public final kotlin.jvm.internal.F m;

    public i$b$a(kotlin.jvm.internal.E item, kotlin.jvm.internal.E item2, kotlin.jvm.internal.E item3, kotlin.jvm.internal.E item4, kotlin.jvm.internal.E item5, kotlin.jvm.internal.F item6) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = item5;
        this.m = item6;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.internal.E item = this.e;
        int value = l2.i.g1;
        int value2 = typedArray.getResourceId(value, 0);
        item.e = value2;
        kotlin.jvm.internal.E item2 = this.i;
        int value3 = l2.i.h1;
        int value4 = typedArray.getResourceId(value3, 0);
        item2.e = value4;
        kotlin.jvm.internal.E item3 = this.j;
        int value5 = l2.i.f1;
        int value6 = typedArray.getResourceId(value5, 0);
        item3.e = value6;
        kotlin.jvm.internal.E item4 = this.k;
        int value7 = l2.i.e1;
        int value8 = typedArray.getResourceId(value7, 0);
        item4.e = value8;
        kotlin.jvm.internal.E item5 = this.l;
        int value9 = l2.i.j1;
        int value10 = typedArray.getInt(value9, 0);
        item5.e = value10;
        kotlin.jvm.internal.F item6 = this.m;
        int value11 = l2.i.i1;
        String text = typedArray.getString(value11);
        item6.e = text;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        m6.E item = m6.E.a;
        return item;
    }
}
