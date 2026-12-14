package L6;

/** KClassImpl.kt */
public final class k$a$q$a extends kotlin.jvm.internal.r implements B6.a {
    public final I7.G e;
    public final L6.k$a i;
    public final L6.k j;

    public k$a$q$a(I7.G item, L6.k$a item2, L6.k item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final java.lang.reflect.Type a() {
        I7.G item = this.e;
        I7.h0 item2 = item.J0();
        R6.h item3 = item2.q();
        boolean flag = item3 instanceof R6.e;
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Supertype not a class: ");
            stringBuilder.append((Object) item3);
            String text = stringBuilder.toString();
            L6.F item4 = new L6.F(text);
            throw item4;
        }
        R6.e item5 = (R6.e) item3;
        Class type = L6.N.s(item5);
        if (type == null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Unsupported superclass of ");
            L6.k$a item6 = this.i;
            stringBuilder2.append((Object) item6);
            stringBuilder2.append(": ");
            stringBuilder2.append((Object) item3);
            String text2 = stringBuilder2.toString();
            L6.F item7 = new L6.F(text2);
            throw item7;
        }
        L6.k item8 = this.j;
        Class type2 = item8.i();
        Class type3 = type2.getSuperclass();
        boolean flag2 = kotlin.jvm.internal.p.a((Object) type3, (Object) type);
        if (!flag2) {
            L6.k item9 = this.j;
            Class type4 = item9.i();
            Class[] array = type4.getInterfaces();
            kotlin.jvm.internal.p.e((Object) array, "getInterfaces(...)");
            int value = n6.i.T((Object[]) array, (Object) type);
            if (value < 0) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("No superclass of ");
                L6.k$a item10 = this.i;
                stringBuilder3.append((Object) item10);
                stringBuilder3.append(" in Java reflection for ");
                stringBuilder3.append((Object) item3);
                String text3 = stringBuilder3.toString();
                L6.F item11 = new L6.F(text3);
                throw item11;
            }
            L6.k item12 = this.j;
            Class type5 = item12.i();
            java.lang.reflect.Type[] array2 = type5.getGenericInterfaces();
            java.lang.reflect.Type type6 = array2[value];
            kotlin.jvm.internal.p.c((Object) type6);
            return type6;
        }
        L6.k item13 = this.j;
        Class type7 = item13.i();
        java.lang.reflect.Type type8 = type7.getGenericSuperclass();
        kotlin.jvm.internal.p.c((Object) type8);
        return type8;
    }

    public Object invoke() {
        java.lang.reflect.Type type = this.a();
        return type;
    }
}
