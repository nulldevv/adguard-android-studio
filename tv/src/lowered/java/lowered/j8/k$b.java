package lowered.j8;

/** j8.k$b */
public final class k$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.o8.b) self).$init();
        return;
    }

    /** a(Lo8/h;Lo8/g;)Lo8/f; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i2 = ((api.o8.h) arg1).d();
                    o3 = ((api.o8.h) arg1).c();
                    i4 = ((api.o8.h) arg1).b();
                    i5 = 4;
                    if (i4 >= i5) { block = 10; continue; }
                case 1:
                    i4 = ((api.java.lang.CharSequence) o3).charAt(i2);
                    i5 = 60;
                    if (i4 != i5) { block = 10; continue; }
                case 2:
                    i4 = i1;
                case 3:
                    i5 = 7;
                    if (i4 > i5) { block = 10; continue; }
                case 4:
                    if (i4 != i5) { block = 7; continue; }
                case 5:
                    o5 = ((api.o8.g) arg2).a();
                    o5 = ((api.o8.d) o5).g();
                    i5 = (o5 instanceof api.m8.t ? 1 : 0);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    o5 = api.j8.k.i();
                    o5 = ((Object[]) o5)[i4];
                    o5 = ((Object[]) o5)[i0];
                    o6 = api.j8.k.i();
                    o6 = ((Object[]) o6)[i4];
                    o6 = ((Object[]) o6)[i1];
                    i7 = ((api.java.lang.CharSequence) o3).length();
                    o7 = ((api.java.lang.CharSequence) o3).subSequence(i2, i7);
                    o5 = ((api.java.util.regex.Pattern) o5).matcher(o7);
                    i5 = ((api.java.util.regex.Matcher) o5).find();
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    arg2 = api.j8.k.$allocate();
                    i2 = 0;
                    o2 = null;
                    ((api.j8.k) arg2).$init(o6, o2);
                    o1 = new api.o8.d[i1];
                    ((Object[]) o1)[i0] = arg2;
                    arg2 = api.o8.f.d(o1);
                    iA1 = ((api.o8.h) arg1).f();
                    arg1 = ((api.o8.f) arg2).b(iA1);
                    return arg1;
                case 9:
                    i4 = i4 + i1;
                    block = 3; continue;
                case 10:
                    arg1 = api.o8.f.c();
                    return arg1;
            }
        }
    }
}
