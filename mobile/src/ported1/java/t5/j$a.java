package t5;

/** DivSwitchWrapper.kt */
public final class j$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public j$a(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final com.adguard.mobile.multikit.common.ui.view.ConstructSwitch a(int value) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        Integer integer = Integer.valueOf(value);
        Object object = function1.invoke((Object) integer);
        boolean flag = object instanceof com.adguard.mobile.multikit.common.ui.view.ConstructSwitch;
        if (!flag) {
            return null;
        }
        com.adguard.mobile.multikit.common.ui.view.ConstructSwitch constructSwitch = (com.adguard.mobile.multikit.common.ui.view.ConstructSwitch) object;
        return constructSwitch;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.ConstructSwitch constructSwitch = this.a(value);
        return constructSwitch;
    }
}
