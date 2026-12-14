package m4;

/** TvSwitchWrapper.kt */
public final class f$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.E e;
    public final kotlin.jvm.internal.E i;
    public final kotlin.jvm.internal.E j;
    public final kotlin.jvm.internal.E k;
    public final kotlin.jvm.internal.E l;
    public final kotlin.jvm.internal.F m;
    public final kotlin.jvm.functions.Function1 n;
    public final B6.a o;

    public f$a$b(kotlin.jvm.internal.E item, kotlin.jvm.internal.E item2, kotlin.jvm.internal.E item3, kotlin.jvm.internal.E item4, kotlin.jvm.internal.E item5, kotlin.jvm.internal.F item6, kotlin.jvm.functions.Function1 function1, B6.a item7) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = item5;
        this.m = item6;
        this.n = function1;
        this.o = item7;
    }

    public final m4.f a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.internal.E item = this.e;
        int value = item.e;
        kotlin.jvm.internal.E item2 = this.i;
        int value2 = item2.e;
        kotlin.jvm.internal.E item3 = this.j;
        int value3 = item3.e;
        kotlin.jvm.internal.E item4 = this.k;
        int value4 = item4.e;
        kotlin.jvm.internal.E item5 = this.l;
        int value5 = item5.e;
        kotlin.jvm.internal.F item6 = this.m;
        Object object = item6.e;
        String text = (String) object;
        kotlin.jvm.functions.Function1 function1 = this.n;
        B6.a item7 = this.o;
        m4.f item8 = new m4.f(value, value2, value3, value4, value5, text, function1, false, item7, 128, (kotlin.jvm.internal.h) null);
        return item8;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        m4.f item = this.a(typedArray);
        return item;
    }
}
