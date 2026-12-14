package T7;

/** JavaAnnotationMapper.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final T7.d$a e;

    static {
        T7.d$a item = new T7.d$a();
        e = item;
    }

    public d$a() {
        super(1);
    }

    public final A8.G a(J7.H module) {
        kotlin.jvm.internal.p.g((Object) module, "module");
        T7.c item = T7.c.a;
        i8.f item2 = item.d();
        G7.h item3 = module.o();
        i8.c item4 = G7.k$a.H;
        J7.e item5 = item3.o(item4);
        J7.k0 item6 = T7.a.b(item2, item5);
        if (item6 == null) {
            if (0 != 0) {
                return null;
            }
            C8.j item7 = C8.j.UNMAPPED_ANNOTATION_TARGET_TYPE;
            String[] array = new String[0];
            C8.h item8 = C8.k.d(item7, array);
            return item8;
        }
        A8.G item9 = ((J7.j0) item6).getType();
        if (item9 != null) {
            return item9;
        }
        C8.j item10 = C8.j.UNMAPPED_ANNOTATION_TARGET_TYPE;
        String[] array2 = new String[0];
        C8.h item11 = C8.k.d(item10, array2);
        return item11;
    }

    public Object invoke(Object object) {
        J7.H item = (J7.H) object;
        A8.G item2 = this.a(item);
        return item2;
    }
}
