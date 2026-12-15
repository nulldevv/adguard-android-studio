package androidx.core.app;

import android.app.Notification.InboxStyle;
import android.os.Bundle;
import androidx.core.app.NotificationCompat$Builder;
import androidx.core.app.NotificationCompat$Style;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/** NotificationCompat.java */
public class NotificationCompat$InboxStyle extends NotificationCompat$Style {
    private static final String TEMPLATE_CLASS_NAME = "androidx.core.app.NotificationCompat$InboxStyle";
    private ArrayList mTexts = new ArrayList();

    public NotificationCompat$InboxStyle() {
    }

    public NotificationCompat$InboxStyle(NotificationCompat$Builder builder) {
        this.setBuilder(builder);
    }

    public NotificationCompat$InboxStyle addLine(CharSequence charSequence) {
        if (charSequence != null) {
            this.mTexts.add(NotificationCompat$Builder.limitCharSequenceLength(charSequence));
        }

        return this;
    }

    public void apply(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        InboxStyle inboxStyle = new InboxStyle(notificationBuilderWithBuilderAccessor.getBuilder()).setBigContentTitle(super.mBigContentTitle);
        if (super.mSummaryTextSet) {
            inboxStyle.setSummaryText(super.mSummaryText);
        }

        Iterator iterator = this.mTexts.iterator();

        while (iterator.hasNext()) {
            inboxStyle.addLine((CharSequence)iterator.next());
        }
    }

    public void clearCompatExtraKeys(Bundle bundle) {
        super.clearCompatExtraKeys(bundle);
        bundle.remove("android.textLines");
    }

    public String getClassName() {
        return "androidx.core.app.NotificationCompat$InboxStyle";
    }

    public void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        this.mTexts.clear();
        if (bundle.containsKey("android.textLines")) {
            Collections.addAll(this.mTexts, bundle.getCharSequenceArray("android.textLines"));
        }
    }

    public NotificationCompat$InboxStyle setBigContentTitle(CharSequence charSequence) {
        super.mBigContentTitle = NotificationCompat$Builder.limitCharSequenceLength(charSequence);
        return this;
    }

    public NotificationCompat$InboxStyle setSummaryText(CharSequence charSequence) {
        super.mSummaryText = NotificationCompat$Builder.limitCharSequenceLength(charSequence);
        super.mSummaryTextSet = true;
        return this;
    }
}
