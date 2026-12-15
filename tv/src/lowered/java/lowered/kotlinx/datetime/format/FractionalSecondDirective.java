package lowered.kotlinx.datetime.format;

/** LocalTimeFormat.kt (kotlinx.datetime.format.FractionalSecondDirective) */
public final class FractionalSecondDirective {
    /** Lkotlinx/datetime/format/FractionalSecondDirective$Companion; */
    public static Object Companion;
    /** Ljava/util/List; */
    public static Object GROUP_BY_THREE;
    /** Ljava/util/List; */
    public static Object NO_EXTRA_ZEROS;
    public int maxDigits;
    public int minDigits;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0;
        o0 = api.kotlinx.datetime.format.FractionalSecondDirective$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.format.FractionalSecondDirective$Companion) o0).$init(o1);
        api.kotlinx.datetime.format.FractionalSecondDirective.Companion = o0;
        i0 = 0;
        o0 = null;
        o0 = api.java.lang.Integer.valueOf(i0);
        o1 = o0;
        o2 = o0;
        o3 = o0;
        o4 = o0;
        o5 = o0;
        o6 = o0;
        o7 = o0;
        o8 = o0;
        o9 = o0;
        o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o3, (api.java.lang.Integer) o4, (api.java.lang.Integer) o5, (api.java.lang.Integer) o6, (api.java.lang.Integer) o7, (api.java.lang.Integer) o8, (api.java.lang.Integer) o9};
        o1 = api.n6.q.p(o1);
        api.kotlinx.datetime.format.FractionalSecondDirective.NO_EXTRA_ZEROS = o1;
        i1 = 2;
        o7 = api.java.lang.Integer.valueOf(i1);
        i1 = 1;
        o8 = api.java.lang.Integer.valueOf(i1);
        o1 = o7;
        o2 = o8;
        o4 = o7;
        o5 = o8;
        o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o3, (api.java.lang.Integer) o4, (api.java.lang.Integer) o5, (api.java.lang.Integer) o6, (api.java.lang.Integer) o7, (api.java.lang.Integer) o8, (api.java.lang.Integer) o9};
        o0 = api.n6.q.p(o0);
        api.kotlinx.datetime.format.FractionalSecondDirective.GROUP_BY_THREE = o0;
        return;
    }

    /** <init>(IILjava/util/List;)V */
    public static void initialize(Object self, int minDigits, int maxDigits, Object zerosToAdd) throws Throwable {
        Object o0 = null;
        o0 = "zerosToAdd";
        api.kotlin.jvm.internal.Intrinsics.f(zerosToAdd, o0);
        o0 = api.kotlinx.datetime.format.TimeFields.INSTANCE;
        o0 = ((api.kotlinx.datetime.format.TimeFields) o0).getFractionOfSecond();
        ((api.kotlinx.datetime.internal.format.DecimalFractionFieldFormatDirective) self).$init(o0, minDigits, maxDigits, zerosToAdd);
        ((api.kotlinx.datetime.format.FractionalSecondDirective) self).minDigits = minDigits;
        ((api.kotlinx.datetime.format.FractionalSecondDirective) self).maxDigits = maxDigits;
        return;
    }

    /** <init>(IILjava/util/List;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.kotlinx.datetime.format.FractionalSecondDirective.NO_EXTRA_ZEROS;
                case 2:
                    ((api.kotlinx.datetime.format.FractionalSecondDirective) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** access$getGROUP_BY_THREE$cp()Ljava/util/List; */
    public static Object access$getGROUP_BY_THREE$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.FractionalSecondDirective.GROUP_BY_THREE;
        return o0;
    }

    /** access$getNO_EXTRA_ZEROS$cp()Ljava/util/List; */
    public static Object access$getNO_EXTRA_ZEROS$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.FractionalSecondDirective.NO_EXTRA_ZEROS;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.format.FractionalSecondDirective ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).minDigits;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.FractionalSecondDirective.class);
                    i1 = ((api.kotlinx.datetime.format.FractionalSecondDirective) other).minDigits;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    i0 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).maxDigits;
                    iA1 = ((api.kotlinx.datetime.format.FractionalSecondDirective) other).maxDigits;
                    if (i0 != iA1) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** getBuilderRepresentation()Ljava/lang/String; */
    public static Object getBuilderRepresentation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).minDigits;
                    o1 = "secondFraction";
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 1:
                    i3 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).maxDigits;
                    i4 = 9;
                    if (i3 != i4) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "()";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 10; continue;
                case 3:
                    i3 = 41;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "(maxLength = ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).maxDigits;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 10; continue;
                case 5:
                    i4 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).maxDigits;
                    if (i4 != i2) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "(minLength = ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).minDigits;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 10; continue;
                case 7:
                    i2 = 40;
                    if (i4 != i0) { block = 9; continue; }
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    i1 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).minDigits;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 10; continue;
                case 9:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    i1 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).minDigits;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).maxDigits;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 10:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).minDigits;
        i0 = i0 * 31;
        i1 = ((api.kotlinx.datetime.format.FractionalSecondDirective) self).maxDigits;
        i0 = i0 + i1;
        return i0;
    }
}
