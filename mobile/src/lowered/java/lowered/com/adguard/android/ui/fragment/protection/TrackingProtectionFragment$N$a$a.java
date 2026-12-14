package lowered.com.adguard.android.ui.fragment.protection;

/** com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a$a */
public final class TrackingProtectionFragment$N$a$a {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object e;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a$a) self).e = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** afterTextChanged(Landroid/text/Editable;)V */
    public static void afterTextChanged(Object self, Object arg1) throws Throwable {
        return;
    }

    /** beforeTextChanged(Ljava/lang/CharSequence;III)V */
    public static void beforeTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        return;
    }

    /** onTextChanged(Ljava/lang/CharSequence;III)V */
    public static void onTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).v();
                    block = 8; continue;
                case 7:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a$a) self).e;
                    arg2 = api.e.l.yC;
                    arg3 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(arg2, arg3);
                case 8:
                    return;
            }
        }
    }
}
