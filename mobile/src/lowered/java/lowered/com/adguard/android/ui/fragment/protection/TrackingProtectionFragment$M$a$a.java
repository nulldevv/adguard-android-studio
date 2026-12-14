package lowered.com.adguard.android.ui.fragment.protection;

/** com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a$a */
public final class TrackingProtectionFragment$M$a$a {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object e;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a$a) self).e = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** afterTextChanged(Landroid/text/Editable;)V */
    public static void afterTextChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a$a) self).e;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getTrimmedText();
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i0 = api.N8.o.y(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = api.G5.e.n;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    iA1 = api.G5.f.d(o0, arg1, i3, i1, o2);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a$a) self).e;
                    i0 = api.e.l.QC;
                    i1 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(i0, i1);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).v();
                case 7:
                    return;
            }
        }
    }

    /** beforeTextChanged(Ljava/lang/CharSequence;III)V */
    public static void beforeTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        return;
    }

    /** onTextChanged(Ljava/lang/CharSequence;III)V */
    public static void onTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        return;
    }
}
