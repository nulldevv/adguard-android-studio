package lowered.A8;

/** AbstractTypeConstructor.kt (A8.g$e) */
public final class AbstractTypeConstructor$e {
    /** LA8/g; */
    public Object e;

    /** <init>(LA8/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.A8.AbstractTypeConstructor$e) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LA8/g$b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "supertypes";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.A8.AbstractTypeConstructor$e) self).e;
                    o0 = ((api.A8.AbstractTypeConstructor) o0).l();
                    o1 = ((api.A8.AbstractTypeConstructor$e) self).e;
                    o2 = ((api.A8.AbstractTypeConstructor$b) arg1).a();
                    o3 = api.A8.AbstractTypeConstructor$e$c.$allocate();
                    o4 = ((api.A8.AbstractTypeConstructor$e) self).e;
                    ((api.A8.AbstractTypeConstructor$e$c) o3).$init(o4);
                    o4 = api.A8.AbstractTypeConstructor$e$d.$allocate();
                    o5 = ((api.A8.AbstractTypeConstructor$e) self).e;
                    ((api.A8.AbstractTypeConstructor$e$d) o4).$init(o5);
                    o0 = ((api.J7.SupertypeLoopChecker) o0).a(o1, o2, o3, o4);
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.A8.AbstractTypeConstructor$e) self).e;
                    o0 = ((api.A8.AbstractTypeConstructor) o0).i();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.f7.q.e(o0);
                    block = 4; continue;
                case 3:
                    o0 = o2;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.f7.q.m();
                case 6:
                    o1 = ((api.A8.AbstractTypeConstructor$e) self).e;
                    i1 = ((api.A8.AbstractTypeConstructor) o1).k();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.A8.AbstractTypeConstructor$e) self).e;
                    o1 = ((api.A8.AbstractTypeConstructor) o1).l();
                    o3 = ((api.A8.AbstractTypeConstructor$e) self).e;
                    o4 = api.A8.AbstractTypeConstructor$e$a.$allocate();
                    ((api.A8.AbstractTypeConstructor$e$a) o4).$init(o3);
                    o5 = api.A8.AbstractTypeConstructor$e$b.$allocate();
                    o6 = ((api.A8.AbstractTypeConstructor$e) self).e;
                    ((api.A8.AbstractTypeConstructor$e$b) o5).$init(o6);
                    ((api.J7.SupertypeLoopChecker) o1).a(o3, o0, o4, o5);
                case 8:
                    o1 = ((api.A8.AbstractTypeConstructor$e) self).e;
                    i3 = (o0 instanceof api.java.util.List ? 1 : 0);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                case 10:
                    if (o2 != null) { block = 12; continue; }
                case 11:
                    o2 = api.f7.q.Z0(o0);
                case 12:
                    o0 = ((api.A8.AbstractTypeConstructor) o1).n(o2);
                    ((api.A8.AbstractTypeConstructor$b) arg1).c(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.A8.AbstractTypeConstructor$b.class);
        ((api.A8.AbstractTypeConstructor$e) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
