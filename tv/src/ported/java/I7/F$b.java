package I7;

/** Comparisons.kt */
public final class F$b implements java.util.Comparator {
    public final kotlin.jvm.functions.Function1 e;

    public F$b(kotlin.jvm.functions.Function1 function1) {
        this.e = function1;
    }

    public final int compare(Object object, Object object2) {
        I7.G item = (I7.G) object;
        kotlin.jvm.functions.Function1 function1 = this.e;
        kotlin.jvm.internal.p.c((Object) item);
        Object object3 = function1.invoke((Object) item);
        String text = object3.toString();
        I7.G item2 = (I7.G) object2;
        kotlin.jvm.functions.Function1 function12 = this.e;
        kotlin.jvm.internal.p.c((Object) item2);
        Object object4 = function12.invoke((Object) item2);
        String text2 = object4.toString();
        return q6.a.d((Comparable) text, (Comparable) text2);
    }
}
