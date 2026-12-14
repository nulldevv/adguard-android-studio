package y2;

/** MobileNotificationIntentFactory.kt */
public final class i implements y2.j {
    public i() {}

    public android.content.Intent a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        Class type = com.adguard.android.ui.activity.MainActivity.class;
        return new android.content.Intent(context, type);
    }

    public android.content.Intent b(android.content.Context context, y2.k route) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) route, "route");
        int[] array = y2.i$a.a;
        int value = ((Enum) route).ordinal();
        int value2 = array[value];
        Class type = com.adguard.android.ui.activity.MainActivity.class;
        switch (value2) {
            case 1:
            {
                android.content.Intent intent = new android.content.Intent(context, type);
                android.content.Intent intent2 = intent.setAction("android.intent.action.VIEW");
                android.content.Intent intent3 = intent2.putExtra("navigate to updates fragment", true);
                kotlin.jvm.internal.p.f((Object) intent3, "putExtra(...)");
                return intent3;
            }
            case 2:
            {
                android.content.Intent intent4 = new android.content.Intent(context, type);
                android.content.Intent intent5 = intent4.putExtra("navigate to about license", true);
                android.content.Intent intent6 = intent5.setFlags(0x20000);
                kotlin.jvm.internal.p.f((Object) intent6, "setFlags(...)");
                return intent6;
            }
            case 3:
            {
                android.content.Intent intent7 = new android.content.Intent(context, type);
                android.content.Intent intent8 = intent7.putExtra("navigate to promo activity", true);
                android.content.Intent intent9 = intent8.setFlags(0x20000);
                kotlin.jvm.internal.p.f((Object) intent9, "setFlags(...)");
                return intent9;
            }
            case 4:
            {
                android.content.Intent intent10 = new android.content.Intent(context, type);
                android.content.Intent intent11 = intent10.putExtra("navigate to firewall quick actions", true);
                android.content.Intent intent12 = intent11.setFlags(0x20000);
                kotlin.jvm.internal.p.f((Object) intent12, "setFlags(...)");
                return intent12;
            }
            case 5:
            {
                Class type2 = com.adguard.android.ui.activity.PromoActivity.class;
                android.content.Intent intent13 = new android.content.Intent(context, type2);
                android.content.Intent intent14 = intent13.setFlags(0x20000);
                android.content.Intent intent15 = intent14.putExtra("promo_shown", true);
                kotlin.jvm.internal.p.f((Object) intent15, "putExtra(...)");
                return intent15;
            }
            case 6:
            {
                Class type3 = com.adguard.android.ui.activity.AssistantActivity.class;
                android.content.Intent intent16 = new android.content.Intent(context, type3);
                android.content.Intent intent17 = intent16.setFlags(0x40808000);
                com.adguard.android.ui.activity.MainActivity$b item = com.adguard.android.ui.activity.MainActivity$b.Nested;
                android.content.Intent intent18 = intent17.putExtra("navigate strategy", (java.io.Serializable) item);
                kotlin.jvm.internal.p.f((Object) intent18, "putExtra(...)");
                return intent18;
            }
        }
        e7.l item2 = new e7.l();
        throw item2;
    }
}
