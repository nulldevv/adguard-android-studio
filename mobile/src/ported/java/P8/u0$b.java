package P8;

/** JobSupport.kt */
public final class u0$b implements P8.i0 {
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater i;
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater j;
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater k;
    private volatile Object _exceptionsHolder;
    private volatile int _isCompleting;
    private volatile Object _rootCause;
    public final P8.y0 e;

    static {
        Class type = P8.u0$b.class;
        java.util.concurrent.atomic.AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(type, "_isCompleting");
        i = atomicIntegerFieldUpdater;
        Class type2 = Object.class;
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(type, type2, "_rootCause");
        j = atomicReferenceFieldUpdater;
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(type, type2, "_exceptionsHolder");
        k = atomicReferenceFieldUpdater2;
    }

    public u0$b(P8.y0 item, boolean flag, Throwable throwable) {
        this.e = item;
        this._isCompleting = (flag ? 1 : 0);
        this._rootCause = throwable;
    }

    public final void a(Throwable throwable) {
        Throwable throwable2 = this.e();
        if (throwable2 != null) {
            if (throwable != throwable2) {
                Object object = this.d();
                if (object != null) {
                    boolean flag = object instanceof Throwable;
                    if (!flag) {
                        boolean flag2 = object instanceof java.util.ArrayList;
                        if (!flag2) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("State is ");
                            stringBuilder.append(object);
                            String text = stringBuilder.toString();
                            String text2 = text.toString();
                            IllegalStateException illegalStateException = new IllegalStateException(text2);
                            throw illegalStateException;
                        }
                        java.util.ArrayList arrayList = (java.util.ArrayList) object;
                        arrayList.add((Object) throwable);
                        return;
                    }
                    if (throwable != object) {
                        java.util.ArrayList arrayList2 = this.c();
                        arrayList2.add(object);
                        arrayList2.add((Object) throwable);
                        this.l((Object) arrayList2);
                        return;
                    }
                    return;
                }
                this.l((Object) throwable);
                return;
            }
            return;
        }
        this.m(throwable);
    }

    public P8.y0 b() {
        return this.e;
    }

    public final java.util.ArrayList c() {
        return new java.util.ArrayList(4);
    }

    public final Object d() {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P8.u0$b.k;
        return atomicReferenceFieldUpdater.get((Object) this);
    }

    public final Throwable e() {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P8.u0$b.j;
        Object object = atomicReferenceFieldUpdater.get((Object) this);
        return (Throwable) object;
    }

    public boolean f() {
        Throwable throwable = this.e();
        if (throwable != null) {
            return false;
        }
        return true;
    }

    public final boolean g() {
        Throwable throwable = this.e();
        if (throwable == null) {
            return false;
        }
        return true;
    }

    public final boolean h() {
        java.util.concurrent.atomic.AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = P8.u0$b.i;
        int value = atomicIntegerFieldUpdater.get((Object) this);
        if (value == 0) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        Object object = this.d();
        U8.F item = P8.v0.e();
        if (object != item) {
            return false;
        }
        return true;
    }

    public final java.util.List j(Throwable throwable) {
        Object object = this.d();
        if (object != null) {
            boolean flag = object instanceof Throwable;
            if (!flag) {
                boolean flag2 = object instanceof java.util.ArrayList;
                if (!flag2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("State is ");
                    stringBuilder.append(object);
                    String text = stringBuilder.toString();
                    String text2 = text.toString();
                    IllegalStateException illegalStateException = new IllegalStateException(text2);
                    throw illegalStateException;
                }
                java.util.ArrayList arrayList = (java.util.ArrayList) object;
                Throwable throwable2 = this.e();
                if (throwable2 == null) {
                    if (throwable == null) {
                        U8.F item = P8.v0.e();
                        this.l((Object) item);
                        return arrayList;
                    }
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) throwable, (Object) throwable2);
                    if (flag3) {
                        U8.F item2 = P8.v0.e();
                        this.l((Object) item2);
                        return arrayList;
                    }
                    arrayList.add((Object) throwable);
                    U8.F item3 = P8.v0.e();
                    this.l((Object) item3);
                    return arrayList;
                }
                arrayList.add(0, (Object) throwable2);
                if (throwable == null) {
                    U8.F item4 = P8.v0.e();
                    this.l((Object) item4);
                    return arrayList;
                }
                boolean flag4 = kotlin.jvm.internal.p.b((Object) throwable, (Object) throwable2);
                if (flag4) {
                    U8.F item5 = P8.v0.e();
                    this.l((Object) item5);
                    return arrayList;
                }
                arrayList.add((Object) throwable);
                U8.F item6 = P8.v0.e();
                this.l((Object) item6);
                return arrayList;
            }
            java.util.ArrayList arrayList2 = this.c();
            arrayList2.add(object);
            Throwable throwable3 = this.e();
            if (throwable3 == null) {
                if (throwable == null) {
                    U8.F item7 = P8.v0.e();
                    this.l((Object) item7);
                    return arrayList2;
                }
                boolean flag5 = kotlin.jvm.internal.p.b((Object) throwable, (Object) throwable3);
                if (flag5) {
                    U8.F item8 = P8.v0.e();
                    this.l((Object) item8);
                    return arrayList2;
                }
                arrayList2.add((Object) throwable);
                U8.F item9 = P8.v0.e();
                this.l((Object) item9);
                return arrayList2;
            }
            arrayList2.add(0, (Object) throwable3);
            if (throwable == null) {
                U8.F item10 = P8.v0.e();
                this.l((Object) item10);
                return arrayList2;
            }
            boolean flag6 = kotlin.jvm.internal.p.b((Object) throwable, (Object) throwable3);
            if (flag6) {
                U8.F item11 = P8.v0.e();
                this.l((Object) item11);
                return arrayList2;
            }
            arrayList2.add((Object) throwable);
            U8.F item12 = P8.v0.e();
            this.l((Object) item12);
            return arrayList2;
        }
        java.util.ArrayList arrayList3 = this.c();
        Throwable throwable4 = this.e();
        if (throwable4 == null) {
            if (throwable == null) {
                U8.F item13 = P8.v0.e();
                this.l((Object) item13);
                return arrayList3;
            }
            boolean flag7 = kotlin.jvm.internal.p.b((Object) throwable, (Object) throwable4);
            if (flag7) {
                U8.F item14 = P8.v0.e();
                this.l((Object) item14);
                return arrayList3;
            }
            arrayList3.add((Object) throwable);
            U8.F item15 = P8.v0.e();
            this.l((Object) item15);
            return arrayList3;
        }
        arrayList3.add(0, (Object) throwable4);
        if (throwable == null) {
            U8.F item16 = P8.v0.e();
            this.l((Object) item16);
            return arrayList3;
        }
        boolean flag8 = kotlin.jvm.internal.p.b((Object) throwable, (Object) throwable4);
        if (flag8) {
            U8.F item17 = P8.v0.e();
            this.l((Object) item17);
            return arrayList3;
        }
        arrayList3.add((Object) throwable);
        U8.F item18 = P8.v0.e();
        this.l((Object) item18);
        return arrayList3;
    }

    public final void k(boolean flag) {
        java.util.concurrent.atomic.AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = P8.u0$b.i;
        atomicIntegerFieldUpdater.set((Object) this, (flag ? 1 : 0));
    }

    public final void l(Object object) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P8.u0$b.k;
        atomicReferenceFieldUpdater.set((Object) this, object);
    }

    public final void m(Throwable throwable) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P8.u0$b.j;
        atomicReferenceFieldUpdater.set((Object) this, (Object) throwable);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Finishing[cancelling=");
        boolean flag = this.g();
        stringBuilder.append(flag);
        stringBuilder.append(", completing=");
        boolean flag2 = this.h();
        stringBuilder.append(flag2);
        stringBuilder.append(", rootCause=");
        Throwable throwable = this.e();
        stringBuilder.append((Object) throwable);
        stringBuilder.append(", exceptions=");
        Object object = this.d();
        stringBuilder.append(object);
        stringBuilder.append(", list=");
        P8.y0 item = this.b();
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
