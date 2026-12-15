package lowered.P8;

/** CompletionState.kt (P8.x) */
public final class CompletionState$x {
    /** Ljava/lang/Object; */
    public Object result;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onCancellation;

    /** <init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object onCancellation) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.P8.CompletionState$x) self).result = arg1;
        ((api.P8.CompletionState$x) self).onCancellation = onCancellation;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.P8.CompletionState$x ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.P8.CompletionState$x.class);
                    o1 = ((api.P8.CompletionState$x) self).result;
                    o3 = ((api.P8.CompletionState$x) other).result;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.P8.CompletionState$x) self).onCancellation;
                    other = ((api.P8.CompletionState$x) other).onCancellation;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.CompletionState$x) self).result;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o1 = ((api.P8.CompletionState$x) self).onCancellation;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "CompletedWithCancellation(result=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.P8.CompletionState$x) self).result;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", onCancellation=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.P8.CompletionState$x) self).onCancellation;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
