package androidx.core.app;

/** NotificationCompat.java */
public class NotificationCompat$BigTextStyle extends androidx.core.app.NotificationCompat$Style {
    private static final String TEMPLATE_CLASS_NAME = "androidx.core.app.NotificationCompat$BigTextStyle";
    private CharSequence mBigText;

    public NotificationCompat$BigTextStyle() {
        super();
    }

    public NotificationCompat$BigTextStyle(androidx.core.app.NotificationCompat$Builder builder) {
        super();
        this.setBuilder(builder);
    }

    public void addCompatExtras(android.os.Bundle bundle) {
        super.addCompatExtras(bundle);
    }

    public void apply(androidx.core.app.NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        android.app.Notification.Builder builder = notificationBuilderWithBuilderAccessor.getBuilder();
        android.app.Notification.BigTextStyle bigTextStyle = new android.app.Notification.BigTextStyle(builder);
        CharSequence charSequence = this.mBigContentTitle;
        android.app.Notification.BigTextStyle bigTextStyle2 = bigTextStyle.setBigContentTitle(charSequence);
        CharSequence charSequence2 = this.mBigText;
        android.app.Notification.BigTextStyle bigTextStyle3 = bigTextStyle2.bigText(charSequence2);
        boolean flag = this.mSummaryTextSet;
        if (!flag) {
            return;
        }
        CharSequence charSequence3 = this.mSummaryText;
        bigTextStyle3.setSummaryText(charSequence3);
    }

    public androidx.core.app.NotificationCompat$BigTextStyle bigText(CharSequence charSequence) {
        CharSequence charSequence2 = androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(charSequence);
        this.mBigText = charSequence2;
        return this;
    }

    public void clearCompatExtraKeys(android.os.Bundle bundle) {
        super.clearCompatExtraKeys(bundle);
        bundle.remove("android.bigText");
    }

    public String getClassName() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }

    public void restoreFromCompatExtras(android.os.Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        CharSequence charSequence = bundle.getCharSequence("android.bigText");
        this.mBigText = charSequence;
    }

    public androidx.core.app.NotificationCompat$BigTextStyle setBigContentTitle(CharSequence charSequence) {
        CharSequence charSequence2 = androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(charSequence);
        this.mBigContentTitle = charSequence2;
        return this;
    }

    public androidx.core.app.NotificationCompat$BigTextStyle setSummaryText(CharSequence charSequence) {
        CharSequence charSequence2 = androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(charSequence);
        this.mSummaryText = charSequence2;
        this.mSummaryTextSet = true;
        return this;
    }
}
