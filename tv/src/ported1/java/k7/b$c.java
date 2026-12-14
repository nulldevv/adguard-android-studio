package k7;

/** ReadKotlinClassHeaderAnnotationVisitor.java */
public class b$c implements j7.t$a {
    public final k7.b a;

    public b$c(k7.b item) {
        this.a = item;
    }

    public b$c(k7.b item, k7.b$a item2) {
        this(item);
    }

    public static void g(int value) {
        Object[] array = new Object[3];
        if (value == 1) {
            array[0] = "enumClassId";
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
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
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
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
            array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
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
        array[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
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

    public j7.t$b b(q7.f item) {
        if (item == null) {
            boolean flag = "d1".equals((Object) null);
            if (!flag) {
                boolean flag2 = "d2".equals((Object) null);
                if (!flag2) {
                    return null;
                }
                return this.i();
            }
            return this.h();
        }
        String text = item.e();
        boolean flag3 = "d1".equals((Object) text);
        if (!flag3) {
            boolean flag4 = "d2".equals((Object) text);
            if (!flag4) {
                return null;
            }
            return this.i();
        }
        return this.h();
    }

    public void c(q7.f item, Object object) {
        if (item != null) {
            String text = item.e();
            boolean flag = "k".equals((Object) text);
            if (!flag) {
                boolean flag2 = "mv".equals((Object) text);
                if (!flag2) {
                    boolean flag3 = "xs".equals((Object) text);
                    if (!flag3) {
                        boolean flag4 = "xi".equals((Object) text);
                        if (!flag4) {
                            boolean flag5 = "pn".equals((Object) text);
                            if (!flag5) {
                                return;
                            }
                            boolean flag6 = object instanceof String;
                            if (!flag6) {
                                return;
                            }
                            String text2 = (String) object;
                            boolean flag7 = text2.isEmpty();
                            if (flag7) {
                                return;
                            }
                            k7.b item2 = this.a;
                            k7.b.j(item2, text2);
                            return;
                        }
                        boolean flag8 = object instanceof Integer;
                        if (!flag8) {
                            return;
                        }
                        k7.b item3 = this.a;
                        Integer integer = (Integer) object;
                        int value = integer.intValue();
                        k7.b.i(item3, value);
                        return;
                    }
                    boolean flag9 = object instanceof String;
                    if (!flag9) {
                        return;
                    }
                    String text3 = (String) object;
                    boolean flag10 = text3.isEmpty();
                    if (flag10) {
                        return;
                    }
                    k7.b item4 = this.a;
                    k7.b.h(item4, text3);
                    return;
                }
                boolean flag11 = object instanceof int[];
                if (!flag11) {
                    return;
                }
                k7.b item5 = this.a;
                int[] array = (int[]) object;
                k7.b.g(item5, array);
                return;
            }
            boolean flag12 = object instanceof Integer;
            if (!flag12) {
                return;
            }
            k7.b item6 = this.a;
            Integer integer2 = (Integer) object;
            int value2 = integer2.intValue();
            k7.a$a item7 = k7.a$a.getById(value2);
            k7.b.f(item6, item7);
            return;
        }
    }

    public j7.t$a d(q7.f item, q7.b item2) {
        if (item2 != null) {
            return null;
        }
        k7.b$c.g(3);
        return null;
    }

    public void e(q7.f item, q7.b item2, q7.f item3) {
        if (item2 != null) {
            if (item3 != null) {
                return;
            }
            k7.b$c.g(2);
            return;
        }
        k7.b$c.g(1);
        if (item3 != null) {
            return;
        }
        k7.b$c.g(2);
    }

    public void f(q7.f item, w7.f item2) {
        if (item2 != null) {
            return;
        }
        k7.b$c.g(0);
    }

    public final j7.t$b h() {
        k7.b$c$a item = new k7.b$c$a(this);
        return item;
    }

    public final j7.t$b i() {
        k7.b$c$b item = new k7.b$c$b(this);
        return item;
    }
}
