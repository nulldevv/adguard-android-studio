package o2;
import o2.v;
import e7.E;
import e.b;

/** GeneralSettingActions.kt */
public final class v$c$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final o2.v$c$a$b e;

    static {
        o2.v$c$a$b item = new o2.v$c$a$b();
        e = item;
    }

    public v$c$a$b() {
        super(2);
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, com.adguard.android.storage.Theme theme) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) theme, "theme");
        v item = v.a;
        int value = item.e(theme);
        int value2 = v.b(item, theme);
        view.setMiddleTitle(value);
        view.setMiddleNote(value2);
        int value3 = b.t;
        view.setMiddleNoteColorByAttr(value3);
        view.setCompoundButtonTalkback(value);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        com.adguard.android.storage.Theme theme = (com.adguard.android.storage.Theme) object2;
        this.a(constructRTI, theme);
        E item = E.a;
        return item;
    }
}
