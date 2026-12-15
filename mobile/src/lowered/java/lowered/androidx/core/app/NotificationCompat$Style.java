package lowered.androidx.core.app;

/** NotificationCompat.java (androidx.core.app.NotificationCompat$Style) */
public final class NotificationCompat$Style {
    /** Ljava/lang/CharSequence; */
    public Object mBigContentTitle;
    /** Landroidx/core/app/NotificationCompat$Builder; */
    public Object mBuilder;
    /** Ljava/lang/CharSequence; */
    public Object mSummaryText;
    public boolean mSummaryTextSet;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryTextSet = i0;
        return;
    }

    /** calculateTopPadding()I */
    public static int calculateTopPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mContext;
        o0 = ((api.android.content.Context) o0).getResources();
        i1 = api.androidx.core.R$dimen.notification_top_pad;
        i1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
        i2 = api.androidx.core.R$dimen.notification_top_pad_large_text;
        i2 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i2);
        o0 = ((api.android.content.res.Resources) o0).getConfiguration();
        i0 = Float.floatToRawIntBits(((api.android.content.res.Configuration) o0).fontScale);
        i3 = 0x3fa66666;
        i4 = 0x3f800000;
        i0 = Float.floatToRawIntBits(api.androidx.core.app.NotificationCompat$Style.constrain(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4), Float.intBitsToFloat(i3)));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i4));
        i3 = 0x3e999998;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i0));
        i1 = Float.floatToRawIntBits((float) i1);
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i1));
        i1 = Float.floatToRawIntBits((float) i2);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
        i0 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
        return i0;
    }

    /** constrain(FFF)F */
    public static float constrain(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    bits0 = bits1;
                    block = 4; continue;
                case 2:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits2));
                    if (bits1 <= 0) { block = 4; continue; }
                case 3:
                    bits0 = bits2;
                case 4:
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** constructCompatStyleByName(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Style; */
    public static Object constructCompatStyleByName(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 29; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1;
                    switch (i0) {
                        case -716705180: block = 18; continue;
                        case -171946061: block = 15; continue;
                        case 714386739: block = 12; continue;
                        case 912942987: block = 9; continue;
                        case 919595044: block = 6; continue;
                        case 2090799565: block = 3; continue;
                    }
                case 2:
                    block = 21; continue;
                case 3:
                    o0 = "androidx.core.app.NotificationCompat$MessagingStyle";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 5; continue; }
                case 4:
                    block = 21; continue;
                case 5:
                    i1 = 5;
                    block = 21; continue;
                case 6:
                    o0 = "androidx.core.app.NotificationCompat$BigTextStyle";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 8; continue; }
                case 7:
                    block = 21; continue;
                case 8:
                    i1 = 4;
                    block = 21; continue;
                case 9:
                    o0 = "androidx.core.app.NotificationCompat$InboxStyle";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 11; continue; }
                case 10:
                    block = 21; continue;
                case 11:
                    i1 = 3;
                    block = 21; continue;
                case 12:
                    o0 = "androidx.core.app.NotificationCompat$CallStyle";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 14; continue; }
                case 13:
                    block = 21; continue;
                case 14:
                    i1 = 2;
                    block = 21; continue;
                case 15:
                    o0 = "androidx.core.app.NotificationCompat$BigPictureStyle";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 17; continue; }
                case 16:
                    block = 21; continue;
                case 17:
                    i1 = 1;
                    block = 21; continue;
                case 18:
                    o0 = "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i1 = 0;
                    o1 = null;
                case 21:
                    switch (i1) {
                        case 0: block = 28; continue;
                        case 1: block = 27; continue;
                        case 2: block = 26; continue;
                        case 3: block = 25; continue;
                        case 4: block = 24; continue;
                        case 5: block = 23; continue;
                    }
                case 22:
                    block = 29; continue;
                case 23:
                    arg1 = api.androidx.core.app.NotificationCompat$MessagingStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) arg1).$init();
                    return arg1;
                case 24:
                    arg1 = api.androidx.core.app.NotificationCompat$BigTextStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$BigTextStyle) arg1).$init();
                    return arg1;
                case 25:
                    arg1 = api.androidx.core.app.NotificationCompat$InboxStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$InboxStyle) arg1).$init();
                    return arg1;
                case 26:
                    arg1 = api.androidx.core.app.NotificationCompat$CallStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$CallStyle) arg1).$init();
                    return arg1;
                case 27:
                    arg1 = api.androidx.core.app.NotificationCompat$BigPictureStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) arg1).$init();
                    return arg1;
                case 28:
                    arg1 = api.androidx.core.app.NotificationCompat$DecoratedCustomViewStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$DecoratedCustomViewStyle) arg1).$init();
                    return arg1;
                case 29:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** constructCompatStyleByPlatformName(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Style; */
    public static Object constructCompatStyleByPlatformName(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.android.app.Notification$BigPictureStyle.class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    i1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.app.NotificationCompat$BigPictureStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) arg1).$init();
                    return arg1;
                case 4:
                    o1 = api.android.app.Notification$BigTextStyle.class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    i1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.androidx.core.app.NotificationCompat$BigTextStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$BigTextStyle) arg1).$init();
                    return arg1;
                case 6:
                    o1 = api.android.app.Notification$InboxStyle.class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    i1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.androidx.core.app.NotificationCompat$InboxStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$InboxStyle) arg1).$init();
                    return arg1;
                case 8:
                    o1 = api.android.app.Notification$MessagingStyle.class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    i1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.androidx.core.app.NotificationCompat$MessagingStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) arg1).$init();
                    return arg1;
                case 10:
                    o1 = api.android.app.Notification$DecoratedCustomViewStyle.class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    iA0 = ((api.java.lang.String) arg1).$equals(o1);
                    if (iA0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.androidx.core.app.NotificationCompat$DecoratedCustomViewStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$DecoratedCustomViewStyle) arg1).$init();
                    return arg1;
                case 12:
                    return o0;
            }
        }
    }

    /** constructCompatStyleForBundle(Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$Style; */
    public static Object constructCompatStyleForBundle(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "androidx.core.app.extra.COMPAT_TEMPLATE";
                    o0 = ((api.android.os.BaseBundle) arg1).getString(o0);
                    o0 = api.androidx.core.app.NotificationCompat$Style.constructCompatStyleByName(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "android.selfDisplayName";
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i0 != 0) { block = 16; continue; }
                case 3:
                    o0 = "android.messagingStyleUser";
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 16; continue;
                case 5:
                    o0 = "android.picture";
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 6:
                    o0 = "android.pictureIcon";
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 15; continue;
                case 8:
                    o0 = "android.bigText";
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.androidx.core.app.NotificationCompat$BigTextStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$BigTextStyle) arg1).$init();
                    return arg1;
                case 10:
                    o0 = "android.textLines";
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.androidx.core.app.NotificationCompat$InboxStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$InboxStyle) arg1).$init();
                    return arg1;
                case 12:
                    o0 = "android.callType";
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.androidx.core.app.NotificationCompat$CallStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$CallStyle) arg1).$init();
                    return arg1;
                case 14:
                    o0 = "android.template";
                    arg1 = ((api.android.os.BaseBundle) arg1).getString(o0);
                    arg1 = api.androidx.core.app.NotificationCompat$Style.constructCompatStyleByPlatformName(arg1);
                    return arg1;
                case 15:
                    arg1 = api.androidx.core.app.NotificationCompat$BigPictureStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$BigPictureStyle) arg1).$init();
                    return arg1;
                case 16:
                    arg1 = api.androidx.core.app.NotificationCompat$MessagingStyle.$allocate();
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) arg1).$init();
                    return arg1;
            }
        }
    }

    /** constructStyleForExtras(Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$Style; */
    public static Object constructStyleForExtras(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.NotificationCompat$Style.constructCompatStyleForBundle(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    try {
                        ((api.androidx.core.app.NotificationCompat$Style) o0).restoreFromCompatExtras(arg1);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o0;
                case 4:
                    return o1;
            }
        }
    }

    /** createColoredBitmap(III)Landroid/graphics/Bitmap; */
    public static Object createColoredBitmap(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mContext;
        oA1 = api.androidx.core.graphics.drawable.IconCompat.createWithResource(o0, arg1);
        oA1 = ((api.androidx.core.app.NotificationCompat$Style) self).createColoredBitmap(oA1, arg2, arg3);
        return oA1;
    }

    /** createColoredBitmap(Landroidx/core/graphics/drawable/IconCompat;II)Landroid/graphics/Bitmap; */
    public static Object createColoredBitmap$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null, oA3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mContext;
                    arg1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).loadDrawable(o0);
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicWidth();
                    block = 3; continue;
                case 2:
                    i0 = arg3;
                case 3:
                    if (arg3 != 0) { block = 5; continue; }
                case 4:
                    arg3 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                case 5:
                    o1 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o1 = api.android.graphics.Bitmap.createBitmap(i0, arg3, o1);
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(i2, i2, i0, arg3);
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    oA3 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    o0 = api.android.graphics.PorterDuffColorFilter.$allocate();
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    ((api.android.graphics.PorterDuffColorFilter) o0).$init(arg2, o2);
                    ((api.android.graphics.drawable.Drawable) oA3).setColorFilter(o0);
                case 7:
                    oA2 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) oA2).$init(o1);
                    ((api.android.graphics.drawable.Drawable) arg1).draw(oA2);
                    return o1;
            }
        }
    }

    /** createIconWithBackground(IIII)Landroid/graphics/Bitmap; */
    public static Object createIconWithBackground(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.R$drawable.notification_icon_background;
                    if (arg4 != 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA4 = null;
                case 2:
                    oA4 = ((api.androidx.core.app.NotificationCompat$Style) self).createColoredBitmap(i0, arg4, arg2);
                    o0 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o0).$init(oA4);
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mContext;
                    o1 = ((api.android.content.Context) o1).getResources();
                    oA1 = ((api.android.content.res.Resources) o1).getDrawable(arg1);
                    oA1 = ((api.android.graphics.drawable.Drawable) oA1).mutate();
                    i1 = 1;
                    ((api.android.graphics.drawable.Drawable) oA1).setFilterBitmap(i1);
                    arg2 = arg2 - arg3;
                    arg2 = arg2 / 2;
                    arg3 = arg3 + arg2;
                    ((api.android.graphics.drawable.Drawable) oA1).setBounds(arg2, arg2, arg3, arg3);
                    oA2 = api.android.graphics.PorterDuffColorFilter.$allocate();
                    arg3 = -1;
                    o1 = api.android.graphics.PorterDuff$Mode.SRC_ATOP;
                    ((api.android.graphics.PorterDuffColorFilter) oA2).$init(arg3, o1);
                    ((api.android.graphics.drawable.Drawable) oA1).setColorFilter(oA2);
                    ((api.android.graphics.drawable.Drawable) oA1).draw(o0);
                    return oA4;
            }
        }
    }

    /** extractStyleFromNotification(Landroid/app/Notification;)Landroidx/core/app/NotificationCompat$Style; */
    public static Object extractStyleFromNotification(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.app.NotificationCompat.getExtras(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = api.androidx.core.app.NotificationCompat$Style.constructStyleForExtras(arg1);
                    return arg1;
            }
        }
    }

    /** hideNormalContent(Landroid/widget/RemoteViews;)V */
    public static void hideNormalContent(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.androidx.core.R$id.title;
        i1 = 8;
        ((api.android.widget.RemoteViews) arg1).setViewVisibility(i0, i1);
        i0 = api.androidx.core.R$id.text2;
        ((api.android.widget.RemoteViews) arg1).setViewVisibility(i0, i1);
        i0 = api.androidx.core.R$id.text;
        ((api.android.widget.RemoteViews) arg1).setViewVisibility(i0, i1);
        return;
    }

    /** addCompatExtras(Landroid/os/Bundle;)V */
    public static void addCompatExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryTextSet;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "android.summaryText";
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryText;
                    ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
                case 2:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBigContentTitle;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "android.title.big";
                    ((api.android.os.Bundle) arg1).putCharSequence(o1, o0);
                case 4:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).getClassName();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "androidx.core.app.extra.COMPAT_TEMPLATE";
                    ((api.android.os.BaseBundle) arg1).putString(o1, o0);
                case 6:
                    return;
            }
        }
    }

    /** apply(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)V */
    public static void apply(Object self, Object arg1) throws Throwable {
        return;
    }

    /** applyStandardTemplate(ZIZ)Landroid/widget/RemoteViews; */
    public static Object applyStandardTemplate(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o7 = api.android.widget.RemoteViews.$allocate();
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mContext;
                    o1 = ((api.android.content.Context) o1).getPackageName();
                    ((api.android.widget.RemoteViews) o7).$init(o1, arg2);
                    oA2 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    ((api.androidx.core.app.NotificationCompat$Builder) oA2).getPriority();
                    oA2 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) oA2).mLargeIcon;
                    i8 = 0;
                    o8 = null;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    arg2 = api.androidx.core.R$id.icon;
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(arg2, i8);
                    arg2 = api.androidx.core.R$id.icon;
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mLargeIcon;
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).createColoredBitmap(o1, i8);
                    ((api.android.widget.RemoteViews) o7).setImageViewBitmap(arg2, o1);
                    if (arg1 == 0) { block = 7; continue; }
                case 2:
                    oA1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    oA1 = ((api.androidx.core.app.NotificationCompat$Builder) oA1).mNotification;
                    arg1 = ((api.android.app.Notification) oA1).icon;
                    if (arg1 == 0) { block = 7; continue; }
                case 3:
                    arg1 = api.androidx.core.R$dimen.notification_right_icon_size;
                    arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
                    arg2 = api.androidx.core.R$dimen.notification_small_icon_background_padding;
                    arg2 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg2);
                    arg2 = arg2 * 2;
                    arg2 = arg1 - arg2;
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o2 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mNotification;
                    i2 = ((api.android.app.Notification) o2).icon;
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).getColor();
                    oA1 = ((api.androidx.core.app.NotificationCompat$Style) self).createIconWithBackground(i2, arg1, arg2, i1);
                    arg2 = api.androidx.core.R$id.right_icon;
                    ((api.android.widget.RemoteViews) o7).setImageViewBitmap(arg2, oA1);
                    arg1 = api.androidx.core.R$id.right_icon;
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(arg1, i8);
                    block = 7; continue;
                case 4:
                    if (arg1 == 0) { block = 7; continue; }
                case 5:
                    oA1 = ((api.androidx.core.app.NotificationCompat$Builder) oA2).mNotification;
                    arg1 = ((api.android.app.Notification) oA1).icon;
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.androidx.core.R$id.icon;
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(arg1, i8);
                    arg1 = api.androidx.core.R$dimen.notification_large_icon_width;
                    arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
                    arg2 = api.androidx.core.R$dimen.notification_big_circle_margin;
                    arg2 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg2);
                    arg1 = arg1 - arg2;
                    arg2 = api.androidx.core.R$dimen.notification_small_icon_size_as_large;
                    arg2 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o2 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mNotification;
                    i2 = ((api.android.app.Notification) o2).icon;
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).getColor();
                    oA1 = ((api.androidx.core.app.NotificationCompat$Style) self).createIconWithBackground(i2, arg1, arg2, i1);
                    arg2 = api.androidx.core.R$id.icon;
                    ((api.android.widget.RemoteViews) o7).setImageViewBitmap(arg2, oA1);
                case 7:
                    oA1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    oA1 = ((api.androidx.core.app.NotificationCompat$Builder) oA1).mContentTitle;
                    if (oA1 == null) { block = 9; continue; }
                case 8:
                    arg2 = api.androidx.core.R$id.title;
                    ((api.android.widget.RemoteViews) o7).setTextViewText(arg2, oA1);
                case 9:
                    oA1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    oA1 = ((api.androidx.core.app.NotificationCompat$Builder) oA1).mContentText;
                    arg2 = 1;
                    if (oA1 == null) { block = 11; continue; }
                case 10:
                    i1 = api.androidx.core.R$id.text;
                    ((api.android.widget.RemoteViews) o7).setTextViewText(i1, oA1);
                    arg1 = arg2;
                    block = 12; continue;
                case 11:
                    arg1 = i8;
                case 12:
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o2 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mContentInfo;
                    i9 = 8;
                    if (o2 == null) { block = 15; continue; }
                case 13:
                    arg1 = api.androidx.core.R$id.info;
                    ((api.android.widget.RemoteViews) o7).setTextViewText(arg1, o2);
                    arg1 = api.androidx.core.R$id.info;
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(arg1, i8);
                case 14:
                    arg1 = arg2;
                    i10 = arg1;
                    block = 21; continue;
                case 15:
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mNumber;
                    if (i1 <= 0) { block = 20; continue; }
                case 16:
                    arg1 = api.androidx.core.R$integer.status_bar_notification_info_maxnum;
                    arg1 = ((api.android.content.res.Resources) o0).getInteger(arg1);
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mNumber;
                    if (i1 <= arg1) { block = 18; continue; }
                case 17:
                    arg1 = api.androidx.core.R$id.info;
                    i1 = api.androidx.core.R$string.status_bar_notification_info_overflow;
                    o1 = ((api.android.content.res.Resources) o0).getString(i1);
                    ((api.android.widget.RemoteViews) o7).setTextViewText(arg1, o1);
                    block = 19; continue;
                case 18:
                    oA1 = api.java.text.NumberFormat.getIntegerInstance();
                    i1 = api.androidx.core.R$id.info;
                    o2 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    i2 = ((api.androidx.core.app.NotificationCompat$Builder) o2).mNumber;
                    l2 = (long) i2;
                    oA1 = ((api.java.text.NumberFormat) oA1).format(l2);
                    ((api.android.widget.RemoteViews) o7).setTextViewText(i1, oA1);
                case 19:
                    arg1 = api.androidx.core.R$id.info;
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(arg1, i8);
                    block = 14; continue;
                case 20:
                    i1 = api.androidx.core.R$id.info;
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(i1, i9);
                    i10 = i8;
                case 21:
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mSubText;
                    if (o1 == null) { block = 27; continue; }
                case 22:
                    i2 = api.androidx.core.R$id.text;
                    ((api.android.widget.RemoteViews) o7).setTextViewText(i2, o1);
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mContentText;
                    if (o1 == null) { block = 26; continue; }
                case 23:
                    i2 = api.androidx.core.R$id.text2;
                    ((api.android.widget.RemoteViews) o7).setTextViewText(i2, o1);
                    i1 = api.androidx.core.R$id.text2;
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(i1, i8);
                    if (arg3 == 0) { block = 25; continue; }
                case 24:
                    arg3 = api.androidx.core.R$dimen.notification_subtext_size;
                    arg3 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg3);
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    i0 = api.androidx.core.R$id.text;
                    ((api.android.widget.RemoteViews) o7).setTextViewTextSize(i0, i8, Float.intBitsToFloat(arg3));
                case 25:
                    i2 = api.androidx.core.R$id.line1;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = o7;
                    ((api.android.widget.RemoteViews) o1).setViewPadding(i2, i3, i4, i5, i6);
                    block = 27; continue;
                case 26:
                    arg3 = api.androidx.core.R$id.text2;
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(arg3, i9);
                case 27:
                    oA3 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    l0 = ((api.androidx.core.app.NotificationCompat$Builder) oA3).getWhenIfShowing();
                    l2 = 0L;
                    arg3 = Long.compare(l0, l2);
                    if (arg3 == 0) { block = 32; continue; }
                case 28:
                    oA3 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    arg3 = ((api.androidx.core.app.NotificationCompat$Builder) oA3).mUseChronometer;
                    if (arg3 == 0) { block = 31; continue; }
                case 29:
                    arg3 = api.androidx.core.R$id.chronometer;
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(arg3, i8);
                    arg3 = api.androidx.core.R$id.chronometer;
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    l0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).getWhenIfShowing();
                    l2 = api.android.os.SystemClock.elapsedRealtime();
                    l4 = api.java.lang.System.currentTimeMillis();
                    l2 = l2 - l4;
                    l0 = l0 + l2;
                    o2 = "setBase";
                    ((api.android.widget.RemoteViews) o7).setLong(arg3, o2, l0);
                    arg3 = api.androidx.core.R$id.chronometer;
                    o0 = "setStarted";
                    ((api.android.widget.RemoteViews) o7).setBoolean(arg3, o0, arg2);
                    oA3 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    arg3 = ((api.androidx.core.app.NotificationCompat$Builder) oA3).mChronometerCountDown;
                    if (arg3 == 0) { block = 33; continue; }
                case 30:
                    i0 = api.androidx.core.R$id.chronometer;
                    api.androidx.core.app.NotificationCompat$Style$Api24Impl.setChronometerCountDown(o7, i0, arg3);
                    block = 33; continue;
                case 31:
                    arg3 = api.androidx.core.R$id.time;
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(arg3, i8);
                    arg3 = api.androidx.core.R$id.time;
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    l0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).getWhenIfShowing();
                    o2 = "setTime";
                    ((api.android.widget.RemoteViews) o7).setLong(arg3, o2, l0);
                    block = 33; continue;
                case 32:
                    arg2 = i10;
                case 33:
                    arg3 = api.androidx.core.R$id.right_side;
                    if (arg2 == 0) { block = 35; continue; }
                case 34:
                    arg2 = i8;
                    block = 36; continue;
                case 35:
                    arg2 = i9;
                case 36:
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(arg3, arg2);
                    arg2 = api.androidx.core.R$id.line3;
                    if (arg1 == 0) { block = 38; continue; }
                case 37:
                    block = 39; continue;
                case 38:
                    i8 = i9;
                case 39:
                    ((api.android.widget.RemoteViews) o7).setViewVisibility(arg2, i8);
                    return o7;
            }
        }
    }

    /** build()Landroid/app/Notification; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).build();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** buildIntoRemoteViews(Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V */
    public static void buildIntoRemoteViews(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        ((api.androidx.core.app.NotificationCompat$Style) self).hideNormalContent(arg1);
        i0 = api.androidx.core.R$id.notification_main_column;
        ((api.android.widget.RemoteViews) arg1).removeAllViews(i0);
        i0 = api.androidx.core.R$id.notification_main_column;
        arg2 = ((api.android.widget.RemoteViews) arg2).$clone();
        ((api.android.widget.RemoteViews) arg1).addView(i0, arg2);
        iA2 = api.androidx.core.R$id.notification_main_column;
        i0 = 0;
        o0 = null;
        ((api.android.widget.RemoteViews) arg1).setViewVisibility(iA2, i0);
        i4 = ((api.androidx.core.app.NotificationCompat$Style) self).calculateTopPadding();
        i2 = api.androidx.core.R$id.notification_main_column_container;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        o1 = arg1;
        ((api.android.widget.RemoteViews) o1).setViewPadding(i2, i3, i4, i5, i6);
        return;
    }

    /** clearCompatExtraKeys(Landroid/os/Bundle;)V */
    public static void clearCompatExtraKeys(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "android.summaryText";
        ((api.android.os.Bundle) arg1).remove(o0);
        o0 = "android.title.big";
        ((api.android.os.Bundle) arg1).remove(o0);
        o0 = "androidx.core.app.extra.COMPAT_TEMPLATE";
        ((api.android.os.Bundle) arg1).remove(o0);
        return;
    }

    /** createColoredBitmap(II)Landroid/graphics/Bitmap; */
    public static Object createColoredBitmap$3(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.core.app.NotificationCompat$Style) self).createColoredBitmap(arg1, arg2, i0);
        return oA1;
    }

    /** createColoredBitmap(Landroidx/core/graphics/drawable/IconCompat;I)Landroid/graphics/Bitmap; */
    public static Object createColoredBitmap$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.core.app.NotificationCompat$Style) self).createColoredBitmap(arg1, arg2, i0);
        return arg1;
    }

    /** displayCustomViewInline()Z */
    public static int displayCustomViewInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getClassName()Ljava/lang/String; */
    public static Object getClassName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** makeBigContentView(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)Landroid/widget/RemoteViews; */
    public static Object makeBigContentView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** makeContentView(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)Landroid/widget/RemoteViews; */
    public static Object makeContentView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** makeHeadsUpContentView(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)Landroid/widget/RemoteViews; */
    public static Object makeHeadsUpContentView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** restoreFromCompatExtras(Landroid/os/Bundle;)V */
    public static void restoreFromCompatExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android.summaryText";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryText = o0;
                    i0 = 1;
                    ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryTextSet = i0;
                case 2:
                    o0 = "android.title.big";
                    arg1 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.core.app.NotificationCompat$Style) self).mBigContentTitle = arg1;
                    return;
            }
        }
    }

    /** setBuilder(Landroidx/core/app/NotificationCompat$Builder;)V */
    public static void setBuilder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    if (o0 == arg1) { block = 3; continue; }
                case 1:
                    ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder = arg1;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.core.app.NotificationCompat$Builder) arg1).setStyle(self);
                case 3:
                    return;
            }
        }
    }
}
