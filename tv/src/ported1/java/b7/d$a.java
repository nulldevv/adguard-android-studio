package b7;

/** JavaAnnotationMapper.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final b7.d$a e;

    static {
        b7.d$a item = new b7.d$a();
        e = item;
    }

    public d$a() {
        super(1);
    }

    public final I7.G a(R6.H module) {
        kotlin.jvm.internal.p.f((Object) module, "module");
        b7.c item = b7.c.a;
        q7.f item2 = item.d();
        O6.h item3 = module.n();
        q7.c item4 = O6.k$a.H;
        R6.e item5 = item3.o(item4);
        R6.k0 item6 = b7.a.b(item2, item5);
        if (item6 == null) {
            if (0 != 0) {
                return null;
            }
            K7.j item7 = K7.j.UNMAPPED_ANNOTATION_TARGET_TYPE;
            String[] array = new String[0];
            K7.h item8 = K7.k.d(item7, array);
            return item8;
        }
        I7.G item9 = ((R6.j0) item6).getType();
        if (item9 != null) {
            return item9;
        }
        K7.j item10 = K7.j.UNMAPPED_ANNOTATION_TARGET_TYPE;
        String[] array2 = new String[0];
        K7.h item11 = K7.k.d(item10, array2);
        return item11;
    }

    public Object invoke(Object object) {
        R6.H item = (R6.H) object;
        I7.G item2 = this.a(item);
        return item2;
    }
}
