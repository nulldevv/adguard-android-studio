package lowered.com.adguard.android.ui.fragment.low_level;

/** InputExtensions.kt (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c$a$a) */
public final class LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c$a$a {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c$a$a) self).i = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** afterTextChanged(Landroid/text/Editable;)V */
    public static void afterTextChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c$a$a) self).e;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getTrimmedText();
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    o0 = "\n";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.x3.CharSequenceExtensions.e(arg1, o0, i1, i2, o3);
                    if (arg1 == null) { block = 12; continue; }
                case 2:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i4 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i1 = i4;
                    block = 9; continue;
                case 4:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o5 = api.G5.Networker.n;
                    i5 = api.G5.NetworkerCommonPart.d(o5, o0, i1, i2, o3);
                    if (i5 != 0) { block = 5; continue; }
                case 7:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 5; continue;
                case 9:
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c$a$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).v();
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c$a$a) self).i;
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c$a$a) self).e;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    block = 12; continue;
                case 11:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c$a$a) self).e;
                    o0 = ((api.android.view.View) arg1).getContext();
                    i1 = api.e.l.Pm;
                    o0 = ((api.android.content.Context) o0).getString(i1);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).z(o0, i4);
                case 12:
                    return;
            }
        }
    }

    /** beforeTextChanged(Ljava/lang/CharSequence;III)V */
    public static void beforeTextChanged(Object self, Object text, int start, int count, int after) throws Throwable {
        return;
    }

    /** onTextChanged(Ljava/lang/CharSequence;III)V */
    public static void onTextChanged(Object self, Object text, int start, int before, int count) throws Throwable {
        return;
    }
}
