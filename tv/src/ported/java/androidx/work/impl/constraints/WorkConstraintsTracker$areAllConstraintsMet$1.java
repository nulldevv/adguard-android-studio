package androidx.work.impl.constraints;

/** WorkConstraintsTracker.kt */
final class WorkConstraintsTracker$areAllConstraintsMet$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.work.impl.constraints.WorkConstraintsTracker$areAllConstraintsMet$1 INSTANCE;

    static {
        androidx.work.impl.constraints.WorkConstraintsTracker$areAllConstraintsMet$1 item = new androidx.work.impl.constraints.WorkConstraintsTracker$areAllConstraintsMet$1();
        INSTANCE = item;
    }

    public WorkConstraintsTracker$areAllConstraintsMet$1() {
        super(1);
    }

    public final CharSequence invoke(androidx.work.impl.constraints.controllers.ConstraintController it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        Class type = it.getClass();
        String text = type.getSimpleName();
        kotlin.jvm.internal.p.e((Object) text, "it.javaClass.simpleName");
        return text;
    }

    public Object invoke(Object object) {
        androidx.work.impl.constraints.controllers.ConstraintController constraintController = (androidx.work.impl.constraints.controllers.ConstraintController) object;
        CharSequence charSequence = this.invoke(constraintController);
        return charSequence;
    }
}
