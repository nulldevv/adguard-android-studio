package com.adguard.mobile.multikit.common.ui.view;

/** AnimatedSwitch.kt */
public final class AnimatedSwitch$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.E e;
    public final kotlin.jvm.internal.E i;
    public final kotlin.jvm.internal.E j;
    public final kotlin.jvm.internal.E k;
    public final kotlin.jvm.internal.E l;
    public final kotlin.jvm.internal.E m;
    public final kotlin.jvm.internal.E n;
    public final kotlin.jvm.internal.G o;
    public final kotlin.jvm.internal.G p;
    public final kotlin.jvm.internal.G q;
    public final kotlin.jvm.internal.G r;
    public final kotlin.jvm.internal.D s;

    public AnimatedSwitch$a(kotlin.jvm.internal.E item, kotlin.jvm.internal.E item2, kotlin.jvm.internal.E item3, kotlin.jvm.internal.E item4, kotlin.jvm.internal.E item5, kotlin.jvm.internal.E item6, kotlin.jvm.internal.E item7, kotlin.jvm.internal.G item8, kotlin.jvm.internal.G item9, kotlin.jvm.internal.G item10, kotlin.jvm.internal.G item11, kotlin.jvm.internal.D item12) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = item5;
        this.m = item6;
        this.n = item7;
        this.o = item8;
        this.p = item9;
        this.q = item10;
        this.r = item11;
        this.s = item12;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.internal.E item = this.e;
        int value = i3.j.g;
        int value2 = typedArray.getResourceId(value, 0);
        item.e = value2;
        kotlin.jvm.internal.E item2 = this.i;
        int value3 = i3.j.d;
        int value4 = typedArray.getResourceId(value3, 0);
        item2.e = value4;
        kotlin.jvm.internal.E item3 = this.j;
        int value5 = i3.j.f;
        int value6 = typedArray.getResourceId(value5, 0);
        item3.e = value6;
        kotlin.jvm.internal.E item4 = this.k;
        int value7 = i3.j.e;
        int value8 = typedArray.getResourceId(value7, 0);
        item4.e = value8;
        kotlin.jvm.internal.E item5 = this.l;
        int value9 = i3.j.c;
        int value10 = typedArray.getColor(value9, 0);
        item5.e = value10;
        kotlin.jvm.internal.E item6 = this.m;
        int value11 = i3.j.b;
        int value12 = typedArray.getColor(value11, 0);
        item6.e = value12;
        kotlin.jvm.internal.E item7 = this.n;
        int value13 = i3.j.h;
        int value14 = typedArray.getColor(value13, 0);
        item7.e = value14;
        kotlin.jvm.internal.G item8 = this.o;
        int value15 = i3.j.l;
        String text = typedArray.getString(value15);
        item8.e = text;
        kotlin.jvm.internal.G item9 = this.p;
        int value16 = i3.j.k;
        String text2 = typedArray.getString(value16);
        item9.e = text2;
        kotlin.jvm.internal.G item10 = this.q;
        int value17 = i3.j.m;
        String text3 = typedArray.getString(value17);
        item10.e = text3;
        kotlin.jvm.internal.G item11 = this.r;
        int value18 = i3.j.i;
        int value19 = typedArray.getInt(value18, 0);
        Integer integer = Integer.valueOf(value19);
        int value20 = ((Number) integer).intValue();
        if (value20 <= 0) {
            if (0 == 0) {
                item11.e = null;
                kotlin.jvm.internal.D item12 = this.s;
                int value21 = i3.j.j;
                boolean flag = typedArray.getBoolean(value21, false);
                item12.e = flag;
                return;
            }
            int value22 = ((Integer) 0).intValue();
            long value23 = (long) value22;
            Long item13 = Long.valueOf(value23);
            item11.e = item13;
            kotlin.jvm.internal.D item14 = this.s;
            int value24 = i3.j.j;
            boolean flag2 = typedArray.getBoolean(value24, false);
            item14.e = flag2;
            return;
        }
        if (integer == null) {
            item11.e = null;
            kotlin.jvm.internal.D item15 = this.s;
            int value25 = i3.j.j;
            boolean flag3 = typedArray.getBoolean(value25, false);
            item15.e = flag3;
            return;
        }
        int value26 = integer.intValue();
        long value27 = (long) value26;
        Long item16 = Long.valueOf(value27);
        item11.e = item16;
        kotlin.jvm.internal.D item17 = this.s;
        int value28 = i3.j.j;
        boolean flag4 = typedArray.getBoolean(value28, false);
        item17.e = flag4;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        e7.E item = e7.E.a;
        return item;
    }
}
