package A6;

/** JvmClassMapping.kt */
public final class a {
    private a() {}

    public static final kotlin.reflect.KClass a(java.lang.annotation.Annotation annotation) {
        kotlin.jvm.internal.p.f((Object) annotation, "<this>");
        Class type = annotation.annotationType();
        kotlin.jvm.internal.p.e((Object) type, "annotationType(...)");
        kotlin.reflect.KClass kClass = A6.a.e(type);
        kotlin.jvm.internal.p.d((Object) kClass, "null cannot be cast to non-null type kotlin.reflect.KClass<out T of kotlin.jvm.JvmClassMappingKt.<get-annotationClass>>");
        return kClass;
    }

    public static final Class b(kotlin.reflect.KClass kClass) {
        kotlin.jvm.internal.p.f((Object) kClass, "<this>");
        kotlin.jvm.internal.e item = (kotlin.jvm.internal.e) kClass;
        Class type = item.i();
        kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return type;
    }

    public static final Class c(kotlin.reflect.KClass kClass) {
        kotlin.jvm.internal.p.f((Object) kClass, "<this>");
        kotlin.jvm.internal.e item = (kotlin.jvm.internal.e) kClass;
        Class type = item.i();
        boolean flag = type.isPrimitive();
        if (flag) {
            String text = type.getName();
            int value = text.hashCode();
            switch (value) {
                case -1325958191:
                {
                    boolean flag2 = text.equals((Object) "double");
                    if (flag2) {
                        Class type2 = Double.class;
                        kotlin.jvm.internal.p.d((Object) type2, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                        return type2;
                    }
                    kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                    return type;
                }
                case 104431:
                {
                    boolean flag3 = text.equals((Object) "int");
                    if (flag3) {
                        Class type3 = Integer.class;
                        kotlin.jvm.internal.p.d((Object) type3, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                        return type3;
                    }
                    kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                    return type;
                }
                case 3039496:
                {
                    boolean flag4 = text.equals((Object) "byte");
                    if (flag4) {
                        Class type4 = Byte.class;
                        kotlin.jvm.internal.p.d((Object) type4, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                        return type4;
                    }
                    kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                    return type;
                }
                case 3052374:
                {
                    boolean flag5 = text.equals((Object) "char");
                    if (flag5) {
                        Class type5 = Character.class;
                        kotlin.jvm.internal.p.d((Object) type5, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                        return type5;
                    }
                    kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                    return type;
                }
                case 3327612:
                {
                    boolean flag6 = text.equals((Object) "long");
                    if (flag6) {
                        Class type6 = Long.class;
                        kotlin.jvm.internal.p.d((Object) type6, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                        return type6;
                    }
                    kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                    return type;
                }
                case 3625364:
                {
                    boolean flag7 = text.equals((Object) "void");
                    if (flag7) {
                        Class type7 = Void.class;
                        kotlin.jvm.internal.p.d((Object) type7, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                        return type7;
                    }
                    kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                    return type;
                }
                case 64711720:
                {
                    boolean flag8 = text.equals((Object) "boolean");
                    if (flag8) {
                        Class type8 = Boolean.class;
                        kotlin.jvm.internal.p.d((Object) type8, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                        return type8;
                    }
                    kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                    return type;
                }
                case 97526364:
                {
                    boolean flag9 = text.equals((Object) "float");
                    if (flag9) {
                        Class type9 = Float.class;
                        kotlin.jvm.internal.p.d((Object) type9, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                        return type9;
                    }
                    kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                    return type;
                }
                case 109413500:
                {
                    boolean flag10 = text.equals((Object) "short");
                    if (flag10) {
                        Class type10 = Short.class;
                        kotlin.jvm.internal.p.d((Object) type10, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                        return type10;
                    }
                    kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
                    return type;
                }
            }
            kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return type;
        }
        kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return type;
    }

    public static final Class d(kotlin.reflect.KClass kClass) {
        kotlin.jvm.internal.p.f((Object) kClass, "<this>");
        kotlin.jvm.internal.e item = (kotlin.jvm.internal.e) kClass;
        Class type = item.i();
        boolean flag = type.isPrimitive();
        if (!flag) {
            String text = type.getName();
            int value = text.hashCode();
            switch (value) {
                case -2056817302:
                {
                    boolean flag2 = text.equals((Object) "java.lang.Integer");
                    if (flag2) {
                        return Integer.TYPE;
                    }
                    return null;
                }
                case -527879800:
                {
                    boolean flag3 = text.equals((Object) "java.lang.Float");
                    if (flag3) {
                        Class type2 = Float.TYPE;
                        return type2;
                    }
                    return null;
                }
                case -515992664:
                {
                    boolean flag4 = text.equals((Object) "java.lang.Short");
                    if (flag4) {
                        Class type3 = Short.TYPE;
                        return type3;
                    }
                    return null;
                }
                case 155276373:
                {
                    boolean flag5 = text.equals((Object) "java.lang.Character");
                    if (flag5) {
                        Class type4 = Character.TYPE;
                        return type4;
                    }
                    return null;
                }
                case 344809556:
                {
                    boolean flag6 = text.equals((Object) "java.lang.Boolean");
                    if (flag6) {
                        Class type5 = Boolean.TYPE;
                        return type5;
                    }
                    return null;
                }
                case 398507100:
                {
                    boolean flag7 = text.equals((Object) "java.lang.Byte");
                    if (flag7) {
                        Class type6 = Byte.TYPE;
                        return type6;
                    }
                    return null;
                }
                case 398795216:
                {
                    boolean flag8 = text.equals((Object) "java.lang.Long");
                    if (flag8) {
                        Class type7 = Long.TYPE;
                        return type7;
                    }
                    return null;
                }
                case 399092968:
                {
                    boolean flag9 = text.equals((Object) "java.lang.Void");
                    if (flag9) {
                        Class type8 = Void.TYPE;
                        return type8;
                    }
                    return null;
                }
                case 761287205:
                {
                    boolean flag10 = text.equals((Object) "java.lang.Double");
                    if (flag10) {
                        Class type9 = Double.TYPE;
                        return type9;
                    }
                    return null;
                }
            }
            return null;
        }
        kotlin.jvm.internal.p.d((Object) type, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaPrimitiveType>>");
        return type;
    }

    public static final kotlin.reflect.KClass e(Class type) {
        kotlin.jvm.internal.p.f((Object) type, "<this>");
        return kotlin.jvm.internal.G.b(type);
    }
}
