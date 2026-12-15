package lowered.androidx.core.app;

/** NotificationCompat.java (androidx.core.app.NotificationCompat$BigPictureStyle) */
public final class NotificationCompat$BigPictureStyle {
    public static final String TEMPLATE_CLASS_NAME = "androidx.core.app.NotificationCompat$BigPictureStyle";
    /** Landroidx/core/graphics/drawable/IconCompat; */
    public Object mBigLargeIcon;
    public boolean mBigLargeIconSet;
    /** Ljava/lang/CharSequence; */
    public Object mPictureContentDescription;
    /** Landroidx/core/graphics/drawable/IconCompat; */
    public Object mPictureIcon;
    public boolean mShowBigPictureWhenCollapsed;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Style) self).$init();
        return;
    }

    /** <init>(Landroidx/core/app/NotificationCompat$Builder;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Style) self).$init();
        ((api.androidx.core.app.NotificationCompat$Style) self).setBuilder(arg1);
        return;
    }

    /** asIconCompat(Landroid/os/Parcelable;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object asIconCompat(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = (arg1 instanceof api.android.graphics.drawable.Icon ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.Icon.class);
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createFromIcon(arg1);
                    return arg1;
                case 3:
                    i0 = (arg1 instanceof api.android.graphics.Bitmap ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Bitmap.class);
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithBitmap(arg1);
                    return arg1;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getPictureIcon(Landroid/os/Bundle;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object getPictureIcon(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = "android.picture";
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.app.NotificationCompat$BigPictureStyle.asIconCompat(o0);
                    return arg1;
                case 4:
                    o0 = "android.pictureIcon";
                    arg1 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    arg1 = api.androidx.core.app.NotificationCompat$BigPictureStyle.asIconCompat(arg1);
                    return arg1;
            }
        }
    }

    /** apply(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)V */
    public static void apply(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationBuilderWithBuilderAccessor) arg1).getBuilder();
                    o1 = api.android.app.Notification$BigPictureStyle.$allocate();
                    ((api.android.app.Notification$BigPictureStyle) o1).$init(o0);
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBigContentTitle;
                    o0 = ((api.android.app.Notification$BigPictureStyle) o1).setBigContentTitle(o0);
                    o1 = ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mPictureIcon;
                    i2 = 31;
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 8; continue; }
                case 1:
                    i4 = api.android.os.Build$VERSION.SDK_INT;
                    if (i4 < i2) { block = 6; continue; }
                case 2:
                    i1 = (arg1 instanceof api.androidx.core.app.NotificationCompatBuilder ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.NotificationCompatBuilder.class);
                    o1 = ((api.androidx.core.app.NotificationCompatBuilder) o1).getContext();
                    block = 5; continue;
                case 4:
                    o1 = o3;
                case 5:
                    o4 = ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mPictureIcon;
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) o4).toIcon(o1);
                    api.androidx.core.app.NotificationCompat$BigPictureStyle$Api31Impl.setBigPicture(o0, o1);
                    block = 8; continue;
                case 6:
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) o1).getType();
                    i4 = 1;
                    if (i1 != i4) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mPictureIcon;
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) o1).getBitmap();
                    o0 = ((api.android.app.Notification$BigPictureStyle) o0).bigPicture(o1);
                case 8:
                    i1 = ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mBigLargeIconSet;
                    if (i1 == 0) { block = 14; continue; }
                case 9:
                    o1 = ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mBigLargeIcon;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    ((api.android.app.Notification$BigPictureStyle) o0).bigLargeIcon(o3);
                    block = 14; continue;
                case 11:
                    i1 = (arg1 instanceof api.androidx.core.app.NotificationCompatBuilder ? 1 : 0);
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.app.NotificationCompatBuilder.class);
                    o3 = ((api.androidx.core.app.NotificationCompatBuilder) arg1).getContext();
                case 13:
                    arg1 = ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mBigLargeIcon;
                    arg1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).toIcon(o3);
                    api.androidx.core.app.NotificationCompat$BigPictureStyle$Api23Impl.setBigLargeIcon(o0, arg1);
                case 14:
                    iA1 = ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryTextSet;
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryText;
                    ((api.android.app.Notification$BigPictureStyle) o0).setSummaryText(arg1);
                case 16:
                    iA1 = api.android.os.Build$VERSION.SDK_INT;
                    if (iA1 < i2) { block = 18; continue; }
                case 17:
                    iA1 = ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mShowBigPictureWhenCollapsed;
                    api.androidx.core.app.NotificationCompat$BigPictureStyle$Api31Impl.showBigPictureWhenCollapsed(o0, iA1);
                    arg1 = ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mPictureContentDescription;
                    api.androidx.core.app.NotificationCompat$BigPictureStyle$Api31Impl.setContentDescription(o0, arg1);
                case 18:
                    return;
            }
        }
    }

    /** bigLargeIcon(Landroid/graphics/Bitmap;)Landroidx/core/app/NotificationCompat$BigPictureStyle; */
    public static Object bigLargeIcon(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithBitmap(arg1);
                case 3:
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mBigLargeIcon = arg1;
                    iA1 = 1;
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mBigLargeIconSet = iA1;
                    return self;
            }
        }
    }

    /** bigLargeIcon(Landroid/graphics/drawable/Icon;)Landroidx/core/app/NotificationCompat$BigPictureStyle; */
    public static Object bigLargeIcon$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createFromIcon(arg1);
                case 3:
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mBigLargeIcon = arg1;
                    iA1 = 1;
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mBigLargeIconSet = iA1;
                    return self;
            }
        }
    }

    /** bigPicture(Landroid/graphics/Bitmap;)Landroidx/core/app/NotificationCompat$BigPictureStyle; */
    public static Object bigPicture(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithBitmap(arg1);
                case 3:
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mPictureIcon = arg1;
                    return self;
            }
        }
    }

    /** bigPicture(Landroid/graphics/drawable/Icon;)Landroidx/core/app/NotificationCompat$BigPictureStyle; */
    public static Object bigPicture$2(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.graphics.drawable.IconCompat.createFromIcon(arg1);
        ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mPictureIcon = arg1;
        return self;
    }

    /** clearCompatExtraKeys(Landroid/os/Bundle;)V */
    public static void clearCompatExtraKeys(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.app.NotificationCompat$Style) self).$parent$clearCompatExtraKeys(arg1);
        o0 = "android.largeIcon.big";
        ((api.android.os.Bundle) arg1).remove(o0);
        o0 = "android.picture";
        ((api.android.os.Bundle) arg1).remove(o0);
        o0 = "android.pictureIcon";
        ((api.android.os.Bundle) arg1).remove(o0);
        o0 = "android.showBigPictureWhenCollapsed";
        ((api.android.os.Bundle) arg1).remove(o0);
        return;
    }

    /** getClassName()Ljava/lang/String; */
    public static Object getClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = "androidx.core.app.NotificationCompat$BigPictureStyle";
        return o0;
    }

    /** restoreFromCompatExtras(Landroid/os/Bundle;)V */
    public static void restoreFromCompatExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.app.NotificationCompat$Style) self).$parent$restoreFromCompatExtras(arg1);
                    o0 = "android.largeIcon.big";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = api.androidx.core.app.NotificationCompat$BigPictureStyle.asIconCompat(o0);
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mBigLargeIcon = o0;
                    i0 = 1;
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mBigLargeIconSet = i0;
                case 2:
                    o0 = api.androidx.core.app.NotificationCompat$BigPictureStyle.getPictureIcon(arg1);
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mPictureIcon = o0;
                    o0 = "android.showBigPictureWhenCollapsed";
                    iA1 = ((api.android.os.BaseBundle) arg1).getBoolean(o0);
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mShowBigPictureWhenCollapsed = iA1;
                    return;
            }
        }
    }

    /** setBigContentTitle(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$BigPictureStyle; */
    public static Object setBigContentTitle(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
        ((api.androidx.core.app.NotificationCompat$Style) self).mBigContentTitle = arg1;
        return self;
    }

    /** setContentDescription(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$BigPictureStyle; */
    public static Object setContentDescription(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mPictureContentDescription = arg1;
        return self;
    }

    /** setSummaryText(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$BigPictureStyle; */
    public static Object setSummaryText(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
        ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryText = arg1;
        iA1 = 1;
        ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryTextSet = iA1;
        return self;
    }

    /** showBigPictureWhenCollapsed(Z)Landroidx/core/app/NotificationCompat$BigPictureStyle; */
    public static Object showBigPictureWhenCollapsed(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$BigPictureStyle) self).mShowBigPictureWhenCollapsed = arg1;
        return self;
    }
}
