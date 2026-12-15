package lowered.c8;

/** ReadKotlinClassHeaderAnnotationVisitor.java (c8.b$e$a) */
public final class ReadKotlinClassHeaderAnnotationVisitor$e$a {
    /** Lc8/b$e; */
    public Object b;

    /** <init>(Lc8/b$e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor$e$a) self).b = arg1;
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor$b) self).$init();
        return;
    }

    /** f(I)V */
    public static void f(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        oA0 = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1";
        o0 = "visitEnd";
        o1 = "data";
        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) oA0, (api.java.lang.Object) o0};
        o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
        oA0 = api.java.lang.String.format(o0, oA0);
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
        throw (Throwable) o0;
    }

    /** g([Ljava/lang/String;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.c8.ReadKotlinClassHeaderAnnotationVisitor$e$a.f(i0);
                case 2:
                    o0 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor$e$a) self).b;
                    o0 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor$e) o0).a;
                    api.c8.ReadKotlinClassHeaderAnnotationVisitor.k(o0, arg1);
                    return;
            }
        }
    }
}
