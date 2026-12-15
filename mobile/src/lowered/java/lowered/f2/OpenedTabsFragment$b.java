package lowered.f2;

/** OpenedTabsFragment.kt (f2.w$b) */
public final class OpenedTabsFragment$b {
    public String sessionId;
    public String title;
    public String url;
    /** Landroid/graphics/drawable/Drawable; */
    public Object icon;
    /** Lf2/w; */
    public Object k;

    /** <init>(Lf2/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "sessionId";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "title";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        ((api.f2.OpenedTabsFragment$b) self).k = arg1;
        i2 = api.e.g.M2;
        o0 = api.f2.OpenedTabsFragment$b$a.$allocate();
        o3 = o0;
        o4 = arg1;
        o5 = arg5;
        o6 = arg3;
        o7 = arg4;
        o8 = arg2;
        ((api.f2.OpenedTabsFragment$b$a) o3).$init(o4, o5, o6, o7, o8);
        o5 = api.f2.OpenedTabsFragment$b$b.$allocate();
        ((api.f2.OpenedTabsFragment$b$b) o5).$init(arg2);
        o6 = api.f2.OpenedTabsFragment$b$c.$allocate();
        ((api.f2.OpenedTabsFragment$b$c) o6).$init(arg3, arg4, arg5);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$A) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.f2.OpenedTabsFragment$b) self).sessionId = arg2;
        ((api.f2.OpenedTabsFragment$b) self).title = arg3;
        ((api.f2.OpenedTabsFragment$b) self).url = arg4;
        ((api.f2.OpenedTabsFragment$b) self).icon = arg5;
        return;
    }

    /** i()Landroid/graphics/drawable/Drawable; */
    public static Object getIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.OpenedTabsFragment$b) self).icon;
        return o0;
    }

    /** j()Ljava/lang/String; */
    public static Object getSessionId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.OpenedTabsFragment$b) self).sessionId;
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.OpenedTabsFragment$b) self).title;
        return o0;
    }

    /** l()Ljava/lang/String; */
    public static Object getUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.OpenedTabsFragment$b) self).url;
        return o0;
    }
}
