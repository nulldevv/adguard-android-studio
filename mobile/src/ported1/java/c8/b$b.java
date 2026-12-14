package c8;

/** ReadKotlinClassHeaderAnnotationVisitor.java */
public abstract class b$b implements b8.t$b {
    public final java.util.List a;

    public b$b() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.a = arrayList;
    }

    private static void f(int value) {
        Object[] array = new Object[3];
        if (value == 1) {
            array[0] = "enumEntryName";
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (value == 2) {
                array[2] = "visitClassLiteral";
                String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
                throw illegalArgumentException;
            }
            if (value == 3) {
                array[2] = "visitAnnotation";
                String text2 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
                throw illegalArgumentException2;
            }
            array[2] = "visitEnum";
            String text3 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text3);
            throw illegalArgumentException3;
        }
        if (value == 2) {
            array[0] = "classLiteralValue";
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (value == 2) {
                array[2] = "visitClassLiteral";
                String text4 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException(text4);
                throw illegalArgumentException4;
            }
            if (value == 3) {
                array[2] = "visitAnnotation";
                String text5 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException(text5);
                throw illegalArgumentException5;
            }
            array[2] = "visitEnum";
            String text6 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException(text6);
            throw illegalArgumentException6;
        }
        if (value == 3) {
            array[0] = "classId";
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (value == 2) {
                array[2] = "visitClassLiteral";
                String text7 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException7 = new IllegalArgumentException(text7);
                throw illegalArgumentException7;
            }
            if (value == 3) {
                array[2] = "visitAnnotation";
                String text8 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException8 = new IllegalArgumentException(text8);
                throw illegalArgumentException8;
            }
            array[2] = "visitEnum";
            String text9 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException9 = new IllegalArgumentException(text9);
            throw illegalArgumentException9;
        }
        array[0] = "enumClassId";
        array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
        if (value == 2) {
            array[2] = "visitClassLiteral";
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
        array[2] = "visitEnum";
        String text12 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException12 = new IllegalArgumentException(text12);
        throw illegalArgumentException12;
    }

    public void a() {
        java.util.List list = this.a;
        String[] array = new String[0];
        Object[] array2 = list.toArray((Object[]) array);
        String[] array3 = (String[]) array2;
        this.g(array3);
    }

    public void b(Object object) {
        boolean flag = object instanceof String;
        if (!flag) {
            return;
        }
        java.util.List list = this.a;
        String text = (String) object;
        list.add((Object) text);
    }

    public void c(o8.f item) {
        if (item != null) {
            return;
        }
        c8.b$b.f(2);
    }

    public b8.t$a d(i8.b item) {
        if (item != null) {
            return null;
        }
        c8.b$b.f(3);
        return null;
    }

    public void e(i8.b item, i8.f item2) {
        if (item != null) {
            if (item2 != null) {
                return;
            }
            c8.b$b.f(1);
            return;
        }
        c8.b$b.f(0);
        if (item2 != null) {
            return;
        }
        c8.b$b.f(1);
    }

    public abstract void g(String[] array);
}
