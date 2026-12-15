package lowered.com.adguard.mobile.multikit.common.ui.view.collapsing;

/** CollapsingViewOrchestrator.kt (com.adguard.mobile.multikit.common.ui.view.collapsing.a$c) */
public final class CollapsingViewOrchestrator$c {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object e;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object i;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).e = arg1;
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).i = arg2;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(DI)V */
    public static void a(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o1 = null, o2 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4602678819172646912L;
                    arg2 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(bits1));
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg2 > 0) { block = 25; continue; }
                case 1:
                    l2 = 4607092346807469998L;
                    arg2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    if (arg2 > 0) { block = 25; continue; }
                case 2:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).e;
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) oA1).getText();
                    block = 5; continue;
                case 4:
                    oA1 = o1;
                case 5:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).i;
                    if (oA2 == null) { block = 7; continue; }
                case 6:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) oA2).getText();
                    block = 8; continue;
                case 7:
                    oA2 = o1;
                case 8:
                    oA3 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).e;
                    if (oA3 == null) { block = 13; continue; }
                case 9:
                    oA3 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) oA3).getEditTextView();
                    if (oA3 == null) { block = 13; continue; }
                case 10:
                    arg2 = ((api.android.view.View) oA3).hasFocus();
                    if (arg2 != i0) { block = 13; continue; }
                case 11:
                    oA3 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).i;
                    if (oA3 == null) { block = 13; continue; }
                case 12:
                    ((api.android.view.View) oA3).requestFocus();
                case 13:
                    oA3 = api.java.lang.String.valueOf(oA1);
                    oA2 = api.java.lang.String.valueOf(oA2);
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(oA3, oA2);
                    if (iA2 != 0) { block = 19; continue; }
                case 14:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).i;
                    if (oA2 == null) { block = 16; continue; }
                case 15:
                    oA3 = api.java.lang.String.valueOf(oA1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) oA2).setText(oA3);
                case 16:
                    oA2 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    oA3 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).i;
                    if (oA3 == null) { block = 18; continue; }
                case 17:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) oA3).getText();
                case 18:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) oA2).b(o1, oA1);
                case 19:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).i;
                    if (oA1 == null) { block = 22; continue; }
                case 20:
                    iA1 = ((api.android.view.View) oA1).getVisibility();
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 43; continue;
                case 22:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).i;
                    if (oA1 != null) { block = 24; continue; }
                case 23:
                    block = 43; continue;
                case 24:
                    iA2 = 0;
                    oA2 = null;
                    ((api.android.view.View) oA1).setVisibility(iA2);
                    block = 43; continue;
                case 25:
                    l2 = 0L;
                    arg2 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(bits1));
                    if (arg2 > 0) { block = 43; continue; }
                case 26:
                    l2 = 4602498675187552092L;
                    iA1 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    if (iA1 > 0) { block = 43; continue; }
                case 27:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).i;
                    iA2 = 8;
                    if (oA1 == null) { block = 30; continue; }
                case 28:
                    iA1 = ((api.android.view.View) oA1).getVisibility();
                    if (iA1 != iA2) { block = 30; continue; }
                case 29:
                    block = 43; continue;
                case 30:
                    oA1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    oA3 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).e;
                    if (oA3 == null) { block = 32; continue; }
                case 31:
                    oA3 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) oA3).getText();
                    block = 33; continue;
                case 32:
                    oA3 = o1;
                case 33:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).i;
                    if (o2 == null) { block = 35; continue; }
                case 34:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o2).getText();
                case 35:
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) oA1).b(oA3, o1);
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).i;
                    if (oA1 == null) { block = 40; continue; }
                case 36:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) oA1).getEditTextView();
                    if (oA1 == null) { block = 40; continue; }
                case 37:
                    iA1 = ((api.android.view.View) oA1).hasFocus();
                    if (iA1 != i0) { block = 40; continue; }
                case 38:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).e;
                    if (oA1 == null) { block = 40; continue; }
                case 39:
                    ((api.android.view.View) oA1).requestFocus();
                case 40:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).i;
                    if (oA1 != null) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    ((api.android.view.View) oA1).setVisibility(iA2);
                case 43:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        long l0 = 0L;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg2).intValue();
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator$c) self).a(Double.longBitsToDouble(l0), iA1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
