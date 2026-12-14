package T7;

/** DescriptorResolverUtils.java */
public class a$a$a implements kotlin.jvm.functions.Function1 {
    public final T7.a$a e;

    public a$a$a(T7.a$a item) {
        this.e = item;
    }

    private static void a(int value) {
        Object[] array = new Object[] {"descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"};
        String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
        throw illegalArgumentException;
    }

    public e7.E b(J7.b item) {
        if (item != null) {
            T7.a$a item2 = this.e;
            w8.r item3 = item2.a;
            item3.b(item);
            return e7.E.a;
        }
        T7.a$a$a.a(0);
        T7.a$a item4 = this.e;
        w8.r item5 = item4.a;
        item5.b(item);
        return e7.E.a;
    }

    public Object invoke(Object object) {
        J7.b item = (J7.b) object;
        e7.E item2 = this.b(item);
        return item2;
    }
}
