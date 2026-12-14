package lowered.androidx.lifecycle;

/** androidx.lifecycle.LifecycleKt */
public final class LifecycleKt {

    /** getCoroutineScope(Landroidx/lifecycle/Lifecycle;)Landroidx/lifecycle/LifecycleCoroutineScope; */
    public static Object getCoroutineScope(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getInternalScopeRef();
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.LifecycleCoroutineScopeImpl.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = api.androidx.lifecycle.LifecycleCoroutineScopeImpl.$allocate();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    o1 = api.X7.F0.b(o2, i1, o2);
                    o3 = api.X7.T.c();
                    o3 = ((api.X7.x0) o3).N();
                    o1 = ((api.r6.g) o1).plus(o3);
                    ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl) o0).$init(arg1, o1);
                    o1 = ((api.androidx.lifecycle.Lifecycle) arg1).getInternalScopeRef();
                    i1 = api.androidx.lifecycle.e.a(o1, o2, o0);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl) o0).register();
                    return o0;
            }
        }
    }
}
