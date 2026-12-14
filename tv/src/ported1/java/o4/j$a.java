package o4;

/** HybridCheckBoxWrapper.kt */
public final class j$a {
    public j$a() {}

    public j$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final o4.j a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, B6.a getParentEnabled) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.f((Object) getParentEnabled, "getParentEnabled");
        int[] array = l2.i.M4;
        kotlin.jvm.internal.p.e((Object) array, "StartCompoundButtonWrapper");
        o4.j$a$a item = new o4.j$a$a(findViewById, context, getParentEnabled);
        Object object = B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (o4.j) object;
    }

    public final com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c b() {
        return o4.j.B();
    }
}
