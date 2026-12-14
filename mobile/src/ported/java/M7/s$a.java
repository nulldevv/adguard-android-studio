package M7;

/** LazySubstitutingClassDescriptor.java */
public class s$a implements kotlin.jvm.functions.Function1 {
    public final M7.s e;

    public s$a(M7.s item) {
        this.e = item;
    }

    public Boolean a(J7.g0 item) {
        boolean flag = item.g0();
        boolean flag2 = (flag ^ true);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        J7.g0 item = (J7.g0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
