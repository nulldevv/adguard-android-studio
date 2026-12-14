package L6;

/** KTypeImpl.kt */
public final class C$a$a extends kotlin.jvm.internal.r implements B6.a {
    public final L6.C e;
    public final int i;
    public final m6.g j;

    public C$a$a(L6.C item, int value, m6.g item2) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = item2;
    }

    public final java.lang.reflect.Type a() {
        L6.C item = this.e;
        java.lang.reflect.Type type = item.q();
        boolean flag = type instanceof Class;
        if (!flag) {
            boolean flag2 = type instanceof java.lang.reflect.GenericArrayType;
            if (!flag2) {
                boolean flag3 = type instanceof java.lang.reflect.ParameterizedType;
                if (!flag3) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Non-generic type has been queried for arguments: ");
                    L6.C item2 = this.e;
                    stringBuilder.append((Object) item2);
                    String text = stringBuilder.toString();
                    L6.F item3 = new L6.F(text);
                    throw item3;
                }
                m6.g item4 = this.j;
                java.util.List list = L6.C$a.a(item4);
                int value = this.i;
                Object object = list.get(value);
                java.lang.reflect.Type type2 = (java.lang.reflect.Type) object;
                boolean flag4 = type2 instanceof java.lang.reflect.WildcardType;
                if (flag4) {
                    java.lang.reflect.WildcardType wildcardType = (java.lang.reflect.WildcardType) type2;
                    java.lang.reflect.Type[] array = wildcardType.getLowerBounds();
                    kotlin.jvm.internal.p.e((Object) array, "getLowerBounds(...)");
                    Object object2 = n6.i.J((Object[]) array);
                    java.lang.reflect.Type type3 = (java.lang.reflect.Type) object2;
                    if (type3 != null) {
                        kotlin.jvm.internal.p.c((Object) type3);
                        return type3;
                    }
                    java.lang.reflect.Type[] array2 = wildcardType.getUpperBounds();
                    kotlin.jvm.internal.p.e((Object) array2, "getUpperBounds(...)");
                    Object object3 = n6.i.I((Object[]) array2);
                    java.lang.reflect.Type type4 = (java.lang.reflect.Type) object3;
                    kotlin.jvm.internal.p.c((Object) type4);
                    return type4;
                }
                kotlin.jvm.internal.p.c((Object) type2);
                return type2;
            }
            int value2 = this.i;
            if (value2 != 0) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Array type has been queried for a non-0th argument: ");
                L6.C item5 = this.e;
                stringBuilder2.append((Object) item5);
                String text2 = stringBuilder2.toString();
                L6.F item6 = new L6.F(text2);
                throw item6;
            }
            java.lang.reflect.GenericArrayType genericArrayType = (java.lang.reflect.GenericArrayType) type;
            java.lang.reflect.Type type5 = genericArrayType.getGenericComponentType();
            kotlin.jvm.internal.p.c((Object) type5);
            return type5;
        }
        Class type6 = (Class) type;
        boolean flag5 = type6.isArray();
        if (!flag5) {
            Class type7 = Object.class;
            kotlin.jvm.internal.p.c((Object) type7);
            return type7;
        }
        Class type8 = type6.getComponentType();
        kotlin.jvm.internal.p.c((Object) type8);
        return type8;
    }

    public Object invoke() {
        java.lang.reflect.Type type = this.a();
        return type;
    }
}
