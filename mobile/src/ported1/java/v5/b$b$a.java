package v5;

/** BottomTextWrapper.kt */
public final class b$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;
    public final kotlin.jvm.functions.Function2 i;
    public final kotlin.jvm.functions.Function1 j;
    public final kotlin.jvm.functions.Function1 k;
    public final t7.a l;

    public b$b$a(android.content.Context context, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, t7.a item) {
        super(1);
        this.e = context;
        this.i = function2;
        this.j = function1;
        this.k = function12;
        this.l = item;
    }

    public final v5.b a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        android.content.Context context = this.e;
        int value = i3.j.x;
        android.content.res.ColorStateList colorStateList = typedArray.getColorStateList(value);
        int value2 = i3.j.v;
        android.content.res.ColorStateList colorStateList2 = typedArray.getColorStateList(value2);
        int value3 = i3.j.z;
        android.content.Context context2 = this.e;
        int value4 = i3.b.h0;
        float value5 = com.adguard.mobile.multikit.common.ui.extension.o.c(typedArray, value3, context2, value4, 0, 8, (Object) null);
        int value6 = i3.j.u;
        int value7 = typedArray.getResourceId(value6, 0);
        int value8 = i3.j.t;
        int value9 = typedArray.getResourceId(value8, 0);
        int value10 = i3.j.s;
        int value11 = typedArray.getResourceId(value10, 0);
        int value12 = i3.j.q;
        boolean flag = typedArray.getBoolean(value12, false);
        int value13 = i3.j.A;
        int value14 = typedArray.getInt(value13, 0);
        int value15 = i3.j.r;
        int value16 = typedArray.getInt(value15, 0);
        kotlin.jvm.functions.Function2 function2 = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        kotlin.jvm.functions.Function1 function12 = this.k;
        t7.a item = this.l;
        int value17 = i3.j.y;
        int value18 = typedArray.getResourceId(value17, 0);
        Integer integer = Integer.valueOf(value18);
        int value19 = ((Number) integer).intValue();
        if (value19 == 0) {
            if (0 == 0) {
                int value20 = i3.j.w;
                int value21 = typedArray.getResourceId(value20, 0);
                Integer integer2 = Integer.valueOf(value21);
                int value22 = ((Number) integer2).intValue();
                if (value22 == 0) {
                    if (0 == 0) {
                        v5.b item2 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) null, (CharSequence) null);
                        return item2;
                    }
                    android.content.Context context3 = this.e;
                    int value23 = ((Number) 0).intValue();
                    String text = context3.getString(value23);
                    v5.b item3 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) null, (CharSequence) text);
                    return item3;
                }
                if (integer2 == null) {
                    v5.b item4 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) null, (CharSequence) null);
                    return item4;
                }
                android.content.Context context4 = this.e;
                int value24 = ((Number) integer2).intValue();
                String text2 = context4.getString(value24);
                v5.b item5 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) null, (CharSequence) text2);
                return item5;
            }
            android.content.Context context5 = this.e;
            int value25 = ((Number) 0).intValue();
            String text3 = context5.getString(value25);
            int value26 = i3.j.w;
            int value27 = typedArray.getResourceId(value26, 0);
            Integer integer3 = Integer.valueOf(value27);
            int value28 = ((Number) integer3).intValue();
            if (value28 == 0) {
                if (0 == 0) {
                    v5.b item6 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) text3, (CharSequence) null);
                    return item6;
                }
                android.content.Context context6 = this.e;
                int value29 = ((Number) 0).intValue();
                String text4 = context6.getString(value29);
                v5.b item7 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) text3, (CharSequence) text4);
                return item7;
            }
            if (integer3 == null) {
                v5.b item8 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) text3, (CharSequence) null);
                return item8;
            }
            android.content.Context context7 = this.e;
            int value30 = ((Number) integer3).intValue();
            String text5 = context7.getString(value30);
            v5.b item9 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) text3, (CharSequence) text5);
            return item9;
        }
        if (integer == null) {
            int value31 = i3.j.w;
            int value32 = typedArray.getResourceId(value31, 0);
            Integer integer4 = Integer.valueOf(value32);
            int value33 = ((Number) integer4).intValue();
            if (value33 == 0) {
                if (0 == 0) {
                    v5.b item10 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) null, (CharSequence) null);
                    return item10;
                }
                android.content.Context context8 = this.e;
                int value34 = ((Number) 0).intValue();
                String text6 = context8.getString(value34);
                v5.b item11 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) null, (CharSequence) text6);
                return item11;
            }
            if (integer4 == null) {
                v5.b item12 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) null, (CharSequence) null);
                return item12;
            }
            android.content.Context context9 = this.e;
            int value35 = ((Number) integer4).intValue();
            String text7 = context9.getString(value35);
            v5.b item13 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) null, (CharSequence) text7);
            return item13;
        }
        android.content.Context context10 = this.e;
        int value36 = ((Number) integer).intValue();
        String text8 = context10.getString(value36);
        int value37 = i3.j.w;
        int value38 = typedArray.getResourceId(value37, 0);
        Integer integer5 = Integer.valueOf(value38);
        int value39 = ((Number) integer5).intValue();
        if (value39 == 0) {
            if (0 == 0) {
                v5.b item14 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) text8, (CharSequence) null);
                return item14;
            }
            android.content.Context context11 = this.e;
            int value40 = ((Number) 0).intValue();
            String text9 = context11.getString(value40);
            v5.b item15 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) text8, (CharSequence) text9);
            return item15;
        }
        if (integer5 == null) {
            v5.b item16 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) text8, (CharSequence) null);
            return item16;
        }
        android.content.Context context12 = this.e;
        int value41 = ((Number) integer5).intValue();
        String text10 = context12.getString(value41);
        v5.b item17 = new v5.b(context, colorStateList, colorStateList2, value5, value7, value9, value11, flag, value14, value16, function2, function1, function12, item, (CharSequence) text8, (CharSequence) text10);
        return item17;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        v5.b item = this.a(typedArray);
        return item;
    }
}
