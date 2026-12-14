package com.adguard.mobile.multikit.common.ui.activity;

/** VpnPrepareActivity.kt */
public final class VpnPrepareActivity$b extends androidx.activity.result.contract.ActivityResultContract {
    public VpnPrepareActivity$b() {
        super();
    }

    public com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a a(int value, android.content.Intent intent) {
        F2.a item = com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.g();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onActivityResult resultCode=");
        stringBuilder.append(value);
        String text = stringBuilder.toString();
        item.info(text);
        if (value != -1) {
            com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$c item2 = com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$c.a;
            return item2;
        }
        com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$b item3 = com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$b.a;
        return item3;
    }

    public android.content.Intent createIntent(android.content.Context context, android.content.Intent input) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) input, "input");
        return input;
    }

    public android.content.Intent createIntent(android.content.Context context, Object object) {
        android.content.Intent intent = (android.content.Intent) object;
        return this.createIntent(context, intent);
    }

    public Object parseResult(int value, android.content.Intent intent) {
        com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a item = this.a(value, intent);
        return item;
    }
}
