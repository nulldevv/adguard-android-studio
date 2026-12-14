package I7;

/** TypeSubstitutor.java */
public final class q0$a implements kotlin.jvm.functions.Function1 {
    public q0$a() {}

    private static void a(int value) {
        Object[] array = new Object[] {"name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"};
        String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
        throw illegalArgumentException;
    }

    public Boolean b(q7.c item) {
        if (item != null) {
            q7.c item2 = O6.k$a.Q;
            boolean flag = item.equals((Object) item2);
            boolean flag2 = (flag ^ true);
            return Boolean.valueOf(flag2);
        }
        I7.q0$a.a(0);
        q7.c item3 = O6.k$a.Q;
        boolean flag3 = item.equals((Object) item3);
        boolean flag4 = (flag3 ^ true);
        return Boolean.valueOf(flag4);
    }

    public Object invoke(Object object) {
        q7.c item = (q7.c) object;
        Boolean item2 = this.b(item);
        return item2;
    }
}
