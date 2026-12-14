package androidx.media.app;

/** NotificationCompat.java */
public class NotificationCompat$DecoratedMediaCustomViewStyle extends androidx.media.app.NotificationCompat$MediaStyle {
    public NotificationCompat$DecoratedMediaCustomViewStyle() {
        super();
    }

    private void setBackgroundColor(android.widget.RemoteViews remoteViews) {
        androidx.core.app.NotificationCompat$Builder builder = this.mBuilder;
        int value = builder.getColor();
        if (value == 0) {
            androidx.core.app.NotificationCompat$Builder builder2 = this.mBuilder;
            android.content.Context context = builder2.mContext;
            android.content.res.Resources resources = context.getResources();
            int value2 = androidx.media.R.color.notification_material_background_media_default_color;
            int value3 = resources.getColor(value2);
            int value4 = androidx.media.R.id.status_bar_latest_event_content;
            remoteViews.setInt(value4, "setBackgroundColor", value3);
            return;
        }
        androidx.core.app.NotificationCompat$Builder builder3 = this.mBuilder;
        int value5 = builder3.getColor();
        int value6 = androidx.media.R.id.status_bar_latest_event_content;
        remoteViews.setInt(value6, "setBackgroundColor", value5);
    }

    public void apply(androidx.core.app.NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        android.app.Notification.Builder builder = notificationBuilderWithBuilderAccessor.getBuilder();
        android.app.Notification.DecoratedMediaCustomViewStyle decoratedMediaCustomViewStyle = new android.app.Notification.DecoratedMediaCustomViewStyle();
        android.app.Notification.MediaStyle mediaStyle = this.fillInMediaStyle((android.app.Notification.MediaStyle) decoratedMediaCustomViewStyle);
        builder.setStyle((android.app.Notification.Style) mediaStyle);
    }

    public int getBigContentViewLayoutResource(int value) {
        if (value > 3) {
            return androidx.media.R.layout.notification_template_big_media_custom;
        }
        int value2 = androidx.media.R.layout.notification_template_big_media_narrow_custom;
        return value2;
    }

    public int getContentViewLayoutResource() {
        androidx.core.app.NotificationCompat$Builder builder = this.mBuilder;
        android.widget.RemoteViews remoteViews = builder.getContentView();
        if (remoteViews == null) {
            return super.getContentViewLayoutResource();
        }
        int value = androidx.media.R.layout.notification_template_media_custom;
        return value;
    }

    public android.widget.RemoteViews makeBigContentView(androidx.core.app.NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        return null;
    }

    public android.widget.RemoteViews makeContentView(androidx.core.app.NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        return null;
    }

    public android.widget.RemoteViews makeHeadsUpContentView(androidx.core.app.NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        return null;
    }
}
