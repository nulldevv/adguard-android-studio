package lowered.F3;

/** SceneStartPayload.kt (F3.c) */
public final class SceneStartPayload {
    public boolean showPreloader;
    /** Lkotlin/jvm/functions/Function1; */
    public Object payload;

    /** a()Lkotlin/jvm/functions/Function1; */
    public static Object getPayload(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F3.SceneStartPayload) self).payload;
        return o0;
    }

    /** b()Z */
    public static int getShowPreloader(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.F3.SceneStartPayload) self).showPreloader;
        return i0;
    }
}
