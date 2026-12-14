package c8;

/** ReadKotlinClassHeaderAnnotationVisitor.java */
public class b$d implements b8.t$a {
    public final c8.b a;

    public b$d(c8.b item) {
        this.a = item;
    }

    public b$d(c8.b item, c8.b$a item2) {
        this(item);
    }

    private static void g(int value) {
        Object[] array = new Object[3];
        if (value == 1) {
            array[0] = "enumClassId";
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (value == 1) {
                array[2] = "visitEnum";
                String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
                throw illegalArgumentException;
            }
            if (value == 2) {
                array[2] = "visitEnum";
                String text2 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
                throw illegalArgumentException2;
            }
            if (value == 3) {
                array[2] = "visitAnnotation";
                String text3 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text3);
                throw illegalArgumentException3;
            }
            array[2] = "visitClassLiteral";
            String text4 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException(text4);
            throw illegalArgumentException4;
        }
        if (value == 2) {
            array[0] = "enumEntryName";
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (value == 1) {
                array[2] = "visitEnum";
                String text5 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException(text5);
                throw illegalArgumentException5;
            }
            if (value == 2) {
                array[2] = "visitEnum";
                String text6 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException(text6);
                throw illegalArgumentException6;
            }
            if (value == 3) {
                array[2] = "visitAnnotation";
                String text7 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException7 = new IllegalArgumentException(text7);
                throw illegalArgumentException7;
            }
            array[2] = "visitClassLiteral";
            String text8 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException8 = new IllegalArgumentException(text8);
            throw illegalArgumentException8;
        }
        if (value == 3) {
            array[0] = "classId";
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (value == 1) {
                array[2] = "visitEnum";
                String text9 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException9 = new IllegalArgumentException(text9);
                throw illegalArgumentException9;
            }
            if (value == 2) {
                array[2] = "visitEnum";
                String text10 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException10 = new IllegalArgumentException(text10);
                throw illegalArgumentException10;
            }
            if (value == 3) {
                array[2] = "visitAnnotation";
                String text11 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException11 = new IllegalArgumentException(text11);
                throw illegalArgumentException11;
            }
            array[2] = "visitClassLiteral";
            String text12 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException12 = new IllegalArgumentException(text12);
            throw illegalArgumentException12;
        }
        array[0] = "classLiteralValue";
        array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
        if (value == 1) {
            array[2] = "visitEnum";
            String text13 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException13 = new IllegalArgumentException(text13);
            throw illegalArgumentException13;
        }
        if (value == 2) {
            array[2] = "visitEnum";
            String text14 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException14 = new IllegalArgumentException(text14);
            throw illegalArgumentException14;
        }
        if (value == 3) {
            array[2] = "visitAnnotation";
            String text15 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException15 = new IllegalArgumentException(text15);
            throw illegalArgumentException15;
        }
        array[2] = "visitClassLiteral";
        String text16 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException16 = new IllegalArgumentException(text16);
        throw illegalArgumentException16;
    }

    public void a() {

    }

    public void b(i8.f item, i8.b item2, i8.f item3) {
        if (item2 != null) {
            if (item3 != null) {
                return;
            }
            c8.b$d.g(2);
            return;
        }
        c8.b$d.g(1);
        if (item3 != null) {
            return;
        }
        c8.b$d.g(2);
    }

    public b8.t$a c(i8.f item, i8.b item2) {
        if (item2 != null) {
            return null;
        }
        c8.b$d.g(3);
        return null;
    }

    public void d(i8.f item, o8.f item2) {
        if (item2 != null) {
            return;
        }
        c8.b$d.g(0);
    }

    public b8.t$b e(i8.f item) {
        if (item == null) {
            boolean flag = "b".equals((Object) null);
            if (!flag) {
                return null;
            }
            return this.h();
        }
        String text = item.d();
        boolean flag2 = "b".equals((Object) text);
        if (!flag2) {
            return null;
        }
        return this.h();
    }

    public void f(i8.f item, Object object) {

    }

    public final b8.t$b h() {
        c8.b$d$a item = new c8.b$d$a(this);
        return item;
    }
}
