package b7;

/** DescriptorResolverUtils.java */
public class a$a$a implements kotlin.jvm.functions.Function1 {
    public final b7.a$a e;

    public a$a$a(b7.a$a item) {
        this.e = item;
    }

    private static void a(int value) {
        Object[] array = new Object[] {"descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"};
        String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
        throw illegalArgumentException;
    }

    public m6.E b(R6.b item) {
        if (item != null) {
            b7.a$a item2 = this.e;
            E7.r item3 = item2.a;
            item3.b(item);
            return m6.E.a;
        }
        b7.a$a$a.a(0);
        b7.a$a item4 = this.e;
        E7.r item5 = item4.a;
        item5.b(item);
        return m6.E.a;
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        m6.E item2 = this.b(item);
        return item2;
    }
}
