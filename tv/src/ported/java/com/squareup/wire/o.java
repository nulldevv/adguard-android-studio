package com.squareup.wire;

/** OneOf.kt */
public final class o {
    public final com.squareup.wire.o$a a;
    public final Object b;

    public o(com.squareup.wire.o$a key, Object object) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        this.a = key;
        this.b = object;
    }

    public final Object a(com.squareup.wire.o$a key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        com.squareup.wire.o$a item = this.a;
        boolean flag = kotlin.jvm.internal.p.a((Object) item, (Object) key);
        if (!flag) {
            return null;
        }
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.squareup.wire.o;
            if (flag) {
                com.squareup.wire.o item = (com.squareup.wire.o) object;
                com.squareup.wire.o$a item2 = this.a;
                com.squareup.wire.o$a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    Object object2 = this.b;
                    Object object3 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a(object2, object3);
                    if (flag3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        com.squareup.wire.o$a item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        Object object = this.b;
        if (object != null) {
            int value3 = object.hashCode();
            return (value2 + value3);
        }
        return (value2 + 0);
    }

    public String toString() {
        com.squareup.wire.o$a item = this.a;
        com.squareup.wire.q item2 = item.a();
        com.squareup.wire.q item3 = com.squareup.wire.q.STRING;
        boolean flag = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
        if (!flag) {
            com.squareup.wire.q item4 = com.squareup.wire.q.STRING_VALUE;
            boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item4);
            if (!flag2) {
                Object object = this.b;
                String text = String.valueOf(object);
                StringBuilder stringBuilder = new StringBuilder();
                com.squareup.wire.o$a item5 = this.a;
                String text2 = item5.b();
                stringBuilder.append(text2);
                stringBuilder.append((char) 61);
                stringBuilder.append(text);
                return stringBuilder.toString();
            }
            Object object2 = this.b;
            String text3 = String.valueOf(object2);
            String text4 = M5.d.f(text3);
            StringBuilder stringBuilder2 = new StringBuilder();
            com.squareup.wire.o$a item6 = this.a;
            String text5 = item6.b();
            stringBuilder2.append(text5);
            stringBuilder2.append((char) 61);
            stringBuilder2.append(text4);
            return stringBuilder2.toString();
        }
        Object object3 = this.b;
        String text6 = String.valueOf(object3);
        String text7 = M5.d.f(text6);
        StringBuilder stringBuilder3 = new StringBuilder();
        com.squareup.wire.o$a item7 = this.a;
        String text8 = item7.b();
        stringBuilder3.append(text8);
        stringBuilder3.append((char) 61);
        stringBuilder3.append(text7);
        return stringBuilder3.toString();
    }
}
