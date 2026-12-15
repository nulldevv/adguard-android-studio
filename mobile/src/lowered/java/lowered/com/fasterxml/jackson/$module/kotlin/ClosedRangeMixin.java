package lowered.com.fasterxml.jackson.$module.kotlin;

/** KotlinMixins.kt (com.fasterxml.jackson.module.kotlin.ClosedRangeMixin) */
public abstract class ClosedRangeMixin {
    /** Ljava/lang/Object; */
    public Object endInclusive;
    /** Ljava/lang/Object; */
    public Object start;

    /** getEnd()Ljava/lang/Object; */
    public abstract Object getEnd();

    /** getFirst()Ljava/lang/Object; */
    public abstract Object getFirst();

    /** getIncrement()Ljava/lang/Object; */
    public abstract Object getIncrement();

    /** getLast()Ljava/lang/Object; */
    public abstract Object getLast();

    /** getStep()Ljava/lang/Object; */
    public abstract Object getStep();

    /** isEmpty()Z */
    public abstract boolean isEmpty();

    /** <init>(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object start, Object endInclusive) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.$module.kotlin.ClosedRangeMixin) self).start = start;
        ((api.com.fasterxml.jackson.$module.kotlin.ClosedRangeMixin) self).endInclusive = endInclusive;
        return;
    }

    /** getEndInclusive()Ljava/lang/Object; */
    public static Object getEndInclusive(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.$module.kotlin.ClosedRangeMixin) self).endInclusive;
        return o0;
    }

    /** getStart()Ljava/lang/Object; */
    public static Object getStart(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.$module.kotlin.ClosedRangeMixin) self).start;
        return o0;
    }
}
