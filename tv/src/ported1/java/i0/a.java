package i0;

/** DefaultProtectionRestartDecision.kt */
public final class a implements i0.f {
    public a() {}

    public boolean a(i0.e item, i0.e newState) {
        kotlin.jvm.internal.p.f((Object) newState, "newState");
        if (item != null) {
            boolean flag = item.a();
            boolean flag2 = newState.a();
            if (flag != flag2) {
                return true;
            }
            com.adguard.kit.integration.WorkState workState = item.e();
            com.adguard.kit.integration.WorkState workState2 = newState.e();
            if (workState == workState2) {
                boolean flag3 = item.a();
                if (!flag3) {
                    return false;
                }
                com.adguard.kit.integration.WorkState workState3 = item.e();
                com.adguard.kit.integration.WorkState workState4 = com.adguard.kit.integration.WorkState.CollectiveWork;
                if (workState3 == workState4) {
                    int value = item.c();
                    int value2 = newState.c();
                    if (value != value2) {
                        return true;
                    }
                    String text = item.d();
                    String text2 = newState.d();
                    boolean flag4 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                    if (!flag4) {
                        return true;
                    }
                    String text3 = item.b();
                    String text4 = newState.b();
                    boolean flag5 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                    if (flag5) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }
}
