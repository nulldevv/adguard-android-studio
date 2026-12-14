package lowered.X5;

/** X5.d */
public abstract class d {

    /** j(LX5/f;)V */
    public abstract void j(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** e()I */
    public static int e() throws Throwable {
        int i0 = 0;
        i0 = api.X5.b.a();
        return i0;
    }

    /** d(LX5/f;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer is null";
                    api.java.util.Objects.requireNonNull(arg1, o0);
                case 1:
                    try {
                        arg1 = api.j6.a.n(self, arg1);
                        o0 = "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins";
                        api.java.util.Objects.requireNonNull(arg1, o0);
                        ((api.X5.d) self).j(arg1);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    api.Z5.b.b(arg1);
                    api.j6.a.k(arg1);
                    o0 = api.java.lang.NullPointerException.$allocate();
                    o1 = "Actually not, but can\'t throw other exceptions due to RS";
                    ((api.java.lang.NullPointerException) o0).$init(o1);
                    ((api.java.lang.Throwable) o0).initCause(arg1);
                    throw (Throwable) o0;
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(LX5/g;)LX5/d; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = api.X5.d.e();
        arg1 = ((api.X5.d) self).g(arg1, i0, i1);
        return arg1;
    }

    /** g(LX5/g;ZI)LX5/d; */
    public static Object g(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "scheduler is null";
        api.java.util.Objects.requireNonNull(arg1, o0);
        o0 = "bufferSize";
        api.c6.b.a(arg3, o0);
        o0 = api.e6.b.$allocate();
        ((api.e6.b) o0).$init(self, arg1, arg2, arg3);
        arg1 = api.j6.a.j(o0);
        return arg1;
    }

    /** h(La6/c;La6/c;)LY5/b; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.c6.a.c;
        arg1 = ((api.X5.d) self).i(arg1, arg2, o0);
        return arg1;
    }

    /** i(La6/c;La6/c;La6/a;)LY5/b; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "onNext is null";
        api.java.util.Objects.requireNonNull(arg1, o0);
        o0 = "onError is null";
        api.java.util.Objects.requireNonNull(arg2, o0);
        o0 = "onComplete is null";
        api.java.util.Objects.requireNonNull(arg3, o0);
        o0 = api.d6.b.$allocate();
        o1 = api.c6.a.a();
        ((api.d6.b) o0).$init(arg1, arg2, arg3, o1);
        ((api.X5.d) self).d(o0);
        return o0;
    }
}
