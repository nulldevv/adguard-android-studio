package o4;

/** SwitchTextIconSyncWrapper.kt */
public final class m$a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final kotlin.jvm.internal.F i;
    public final kotlin.jvm.internal.F j;
    public final kotlin.jvm.internal.F k;
    public final CharSequence l;
    public final kotlin.jvm.functions.Function1 m;
    public final kotlin.jvm.internal.F n;
    public final kotlin.jvm.internal.F o;
    public final android.graphics.drawable.Drawable p;
    public final kotlin.jvm.functions.Function1 q;
    public final kotlin.jvm.functions.Function1 r;
    public final B6.a s;

    public m$a$d(boolean flag, kotlin.jvm.internal.F item, kotlin.jvm.internal.F item2, kotlin.jvm.internal.F item3, CharSequence charSequence, kotlin.jvm.functions.Function1 function1, kotlin.jvm.internal.F item4, kotlin.jvm.internal.F item5, android.graphics.drawable.Drawable drawable, kotlin.jvm.functions.Function1 function12, kotlin.jvm.functions.Function1 function13, B6.a item6) {
        super(1);
        this.e = flag;
        this.i = item;
        this.j = item2;
        this.k = item3;
        this.l = charSequence;
        this.m = function1;
        this.n = item4;
        this.o = item5;
        this.p = drawable;
        this.q = function12;
        this.r = function13;
        this.s = item6;
    }

    public final o4.m a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        boolean flag = this.e;
        kotlin.jvm.internal.F item = this.i;
        Object object = item.e;
        String text = (String) object;
        int value = l2.i.g1;
        int value2 = typedArray.getResourceId(value, 0);
        int value3 = l2.i.h1;
        int value4 = typedArray.getResourceId(value3, 0);
        int value5 = l2.i.f1;
        int value6 = typedArray.getResourceId(value5, 0);
        int value7 = l2.i.e1;
        int value8 = typedArray.getResourceId(value7, 0);
        int value9 = l2.i.j1;
        int value10 = typedArray.getInt(value9, 0);
        kotlin.jvm.internal.F item2 = this.j;
        Object object2 = item2.e;
        CharSequence charSequence = (CharSequence) object2;
        kotlin.jvm.internal.F item3 = this.k;
        Object object3 = item3.e;
        CharSequence charSequence2 = (CharSequence) object3;
        CharSequence charSequence3 = this.l;
        kotlin.jvm.functions.Function1 function1 = this.m;
        kotlin.jvm.internal.F item4 = this.n;
        Object object4 = item4.e;
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object4;
        kotlin.jvm.internal.F item5 = this.o;
        Object object5 = item5.e;
        android.graphics.drawable.Drawable drawable2 = (android.graphics.drawable.Drawable) object5;
        android.graphics.drawable.Drawable drawable3 = this.p;
        kotlin.jvm.functions.Function1 function12 = this.q;
        kotlin.jvm.functions.Function1 function13 = this.r;
        B6.a item6 = this.s;
        o4.m item7 = new o4.m(flag, text, value2, value4, value6, value8, value10, charSequence, charSequence2, charSequence3, function1, drawable, drawable2, drawable3, function12, function13, item6, (kotlin.jvm.internal.h) null);
        return item7;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        o4.m item = this.a(typedArray);
        return item;
    }
}
