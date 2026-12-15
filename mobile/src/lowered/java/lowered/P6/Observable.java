package lowered.P6;

/** Observable.java (P6.d) */
public abstract class Observable {

    /** j(LP6/f;)V */
    public abstract void j(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** e()I */
    public static int e() throws Throwable {
        int i0 = 0;
        i0 = api.P6.Flowable.a();
        return i0;
    }

    /** d(LP6/f;)V */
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
                        arg1 = api.b7.RxJavaPlugins.n(self, arg1);
                        o0 = "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins";
                        api.java.util.Objects.requireNonNull(arg1, o0);
                        ((api.P6.Observable) self).j(arg1);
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
                    api.R6.Exceptions.b(arg1);
                    api.b7.RxJavaPlugins.k(arg1);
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

    /** f(LP6/g;)LP6/d; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = api.P6.Observable.e();
        arg1 = ((api.P6.Observable) self).g(arg1, i0, i1);
        return arg1;
    }

    /** g(LP6/g;ZI)LP6/d; */
    public static Object g(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "scheduler is null";
        api.java.util.Objects.requireNonNull(arg1, o0);
        o0 = "bufferSize";
        api.U6.ObjectHelper.a(arg3, o0);
        o0 = api.W6.ObservableObserveOn.$allocate();
        ((api.W6.ObservableObserveOn) o0).$init(self, arg1, arg2, arg3);
        arg1 = api.b7.RxJavaPlugins.j(o0);
        return arg1;
    }

    /** h(LS6/c;LS6/c;)LQ6/b; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.U6.Functions.c;
        arg1 = ((api.P6.Observable) self).i(arg1, arg2, o0);
        return arg1;
    }

    /** i(LS6/c;LS6/c;LS6/a;)LQ6/b; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "onNext is null";
        api.java.util.Objects.requireNonNull(arg1, o0);
        o0 = "onError is null";
        api.java.util.Objects.requireNonNull(arg2, o0);
        o0 = "onComplete is null";
        api.java.util.Objects.requireNonNull(arg3, o0);
        o0 = api.V6.LambdaObserver.$allocate();
        o1 = api.U6.Functions.a();
        ((api.V6.LambdaObserver) o0).$init(arg1, arg2, arg3, o1);
        ((api.P6.Observable) self).d(o0);
        return o0;
    }
}
