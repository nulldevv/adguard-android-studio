package C4;

/** SceneDialogPackager.kt */
public final class i {
    private i() {}

    public static final y4.d a(android.app.Activity activity, String name, y4.f themeStrategy, android.view.View view, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) themeStrategy, "themeStrategy");
        kotlin.jvm.internal.p.g((Object) block, "block");
        v3.d item = v3.d.a;
        Class type = m3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.f((Object) kClass, (String) null);
        m3.e item2 = (m3.e) object;
        Class type2 = y4.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item.f((Object) kClass2, (String) null);
        y4.e item3 = (y4.e) object2;
        if (view == null) {
            C4.g item4 = new C4.g(activity, name, themeStrategy, item2, item3, (Integer) null);
            block.invoke((Object) item4);
            y4.q item5 = item4.v();
            return item5;
        }
        int value = System.identityHashCode((Object) view);
        Integer integer = Integer.valueOf(value);
        C4.g item6 = new C4.g(activity, name, themeStrategy, item2, item3, integer);
        block.invoke((Object) item6);
        y4.q item7 = item6.v();
        return item7;
    }

    public static y4.d b(android.app.Activity activity, String text, y4.f item, android.view.View view, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        int value2 = (value & 4);
        if (value2 == 0) {
            return C4.i.a(activity, text, item, view, function1);
        }
        y4.f item2 = y4.f.Default;
        return C4.i.a(activity, text, item2, view, function1);
    }
}
