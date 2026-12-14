package t5;

/** HybridCheckBoxWrapper.kt */
public final class k$a {
    public k$a() {}

    public k$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final t5.k a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, t7.a getParentEnabled) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.g((Object) getParentEnabled, "getParentEnabled");
        int[] array = i3.j.Z4;
        kotlin.jvm.internal.p.f((Object) array, "StartCompoundButtonWrapper");
        t5.k$a$a item = new t5.k$a$a(findViewById, context, getParentEnabled);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (t5.k) object;
    }

    public final com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c b() {
        return t5.k.z();
    }
}
