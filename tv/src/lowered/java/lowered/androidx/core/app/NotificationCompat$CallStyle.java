package lowered.androidx.core.app;

/** NotificationCompat.java (androidx.core.app.NotificationCompat$CallStyle) */
public final class NotificationCompat$CallStyle {
    public static final int CALL_TYPE_INCOMING = 1;
    public static final int CALL_TYPE_ONGOING = 2;
    public static final int CALL_TYPE_SCREENING = 3;
    public static final int CALL_TYPE_UNKNOWN = 0;
    public static final String KEY_ACTION_PRIORITY = "key_action_priority";
    public static final String TEMPLATE_CLASS_NAME = "androidx.core.app.NotificationCompat$CallStyle";
    /** Ljava/lang/Integer; */
    public Object mAnswerButtonColor;
    /** Landroid/app/PendingIntent; */
    public Object mAnswerIntent;
    public int mCallType;
    /** Ljava/lang/Integer; */
    public Object mDeclineButtonColor;
    /** Landroid/app/PendingIntent; */
    public Object mDeclineIntent;
    /** Landroid/app/PendingIntent; */
    public Object mHangUpIntent;
    public boolean mIsVideo;
    /** Landroidx/core/app/Person; */
    public Object mPerson;
    /** Landroidx/core/graphics/drawable/IconCompat; */
    public Object mVerificationIcon;
    /** Ljava/lang/CharSequence; */
    public Object mVerificationText;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Style) self).$init();
        return;
    }

    /** <init>(ILandroidx/core/app/Person;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.app.NotificationCompat$Style) self).$init();
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.Person) arg2).getName();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mCallType = arg1;
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mPerson = arg2;
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mAnswerIntent = arg5;
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mDeclineIntent = arg4;
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mHangUpIntent = arg3;
                    return;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "person must have a non-empty a name";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** <init>(Landroidx/core/app/NotificationCompat$Builder;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Style) self).$init();
        ((api.androidx.core.app.NotificationCompat$Style) self).setBuilder(arg1);
        return;
    }

    /** forIncomingCall(Landroidx/core/app/Person;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$CallStyle; */
    public static Object forIncomingCall(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0;
        o6 = api.androidx.core.app.NotificationCompat$CallStyle.$allocate();
        o0 = "declineIntent is required";
        api.java.util.Objects.requireNonNull(arg2, o0);
        o0 = "answerIntent is required";
        api.java.util.Objects.requireNonNull(arg3, o0);
        i1 = 1;
        i3 = 0;
        o3 = null;
        o0 = o6;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.androidx.core.app.NotificationCompat$CallStyle) o0).$init(i1, o2, o3, o4, o5);
        return o6;
    }

    /** forOngoingCall(Landroidx/core/app/Person;Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$CallStyle; */
    public static Object forOngoingCall(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        o6 = api.androidx.core.app.NotificationCompat$CallStyle.$allocate();
        o0 = "hangUpIntent is required";
        api.java.util.Objects.requireNonNull(arg2, o0);
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i1 = 2;
        o0 = o6;
        o2 = arg1;
        o3 = arg2;
        ((api.androidx.core.app.NotificationCompat$CallStyle) o0).$init(i1, o2, o3, o4, o5);
        return o6;
    }

    /** forScreeningCall(Landroidx/core/app/Person;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$CallStyle; */
    public static Object forScreeningCall(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i4 = 0;
        o6 = api.androidx.core.app.NotificationCompat$CallStyle.$allocate();
        o0 = "hangUpIntent is required";
        api.java.util.Objects.requireNonNull(arg2, o0);
        o0 = "answerIntent is required";
        api.java.util.Objects.requireNonNull(arg3, o0);
        i1 = 3;
        i4 = 0;
        o4 = null;
        o0 = o6;
        o2 = arg1;
        o3 = arg2;
        o5 = arg3;
        ((api.androidx.core.app.NotificationCompat$CallStyle) o0).$init(i1, o2, o3, o4, o5);
        return o6;
    }

    /** getDefaultText()Ljava/lang/String; */
    public static Object getDefaultText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mCallType;
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 4:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    i1 = api.androidx.core.R$string.call_notification_screening_text;
                    o0 = ((api.android.content.res.Resources) o0).getString(i1);
                    return o0;
                case 5:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    i1 = api.androidx.core.R$string.call_notification_ongoing_text;
                    o0 = ((api.android.content.res.Resources) o0).getString(i1);
                    return o0;
                case 6:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    i1 = api.androidx.core.R$string.call_notification_incoming_text;
                    o0 = ((api.android.content.res.Resources) o0).getString(i1);
                    return o0;
            }
        }
    }

    /** isActionAddedByCallStyle(Landroidx/core/app/NotificationCompat$Action;)Z */
    public static int isActionAddedByCallStyle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getExtras();
                    o0 = "key_action_priority";
                    iA1 = ((api.android.os.BaseBundle) arg1).getBoolean(o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** makeAction(IILjava/lang/Integer;ILandroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$Action; */
    public static Object makeAction(Object self, int arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA4 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    arg3 = ((api.androidx.core.app.NotificationCompat$Builder) arg3).mContext;
                    iA3 = api.androidx.core.content.ContextCompat.getColor(arg3, arg4);
                    arg3 = api.java.lang.Integer.valueOf(iA3);
                case 2:
                    oA4 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) oA4).$init();
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    oA2 = ((api.android.content.res.Resources) o0).getString(arg2);
                    ((api.android.text.SpannableStringBuilder) oA4).append(oA2);
                    oA2 = api.android.text.style.ForegroundColorSpan.$allocate();
                    iA3 = ((api.java.lang.Integer) arg3).intValue();
                    ((api.android.text.style.ForegroundColorSpan) oA2).$init(iA3);
                    iA3 = ((api.android.text.SpannableStringBuilder) oA4).length();
                    i0 = 18;
                    i1 = 0;
                    o1 = null;
                    ((api.android.text.SpannableStringBuilder) oA4).setSpan(oA2, i1, iA3, i0);
                    oA2 = api.androidx.core.app.NotificationCompat$Action$Builder.$allocate();
                    arg3 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    arg3 = ((api.androidx.core.app.NotificationCompat$Builder) arg3).mContext;
                    oA1 = api.androidx.core.graphics.drawable.IconCompat.createWithResource(arg3, arg1);
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) oA2).$init(oA1, oA4, arg5);
                    oA1 = ((api.androidx.core.app.NotificationCompat$Action$Builder) oA2).build();
                    oA2 = ((api.androidx.core.app.NotificationCompat$Action) oA1).getExtras();
                    arg3 = "key_action_priority";
                    arg4 = 1;
                    ((api.android.os.BaseBundle) oA2).putBoolean(arg3, arg4);
                    return oA1;
            }
        }
    }

    /** makeAnswerAction()Landroidx/core/app/NotificationCompat$Action; */
    public static Object makeAnswerAction(Object self) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.R$drawable.ic_call_answer_video;
                    i1 = api.androidx.core.R$drawable.ic_call_answer;
                    o7 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mAnswerIntent;
                    if (o7 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 10; continue;
                case 2:
                    i2 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mIsVideo;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i3 = i0;
                    block = 5; continue;
                case 4:
                    i3 = i1;
                case 5:
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    i0 = api.androidx.core.R$string.call_notification_answer_video_action;
                case 7:
                    i4 = i0;
                    block = 9; continue;
                case 8:
                    i0 = api.androidx.core.R$string.call_notification_answer_action;
                    block = 7; continue;
                case 9:
                    o5 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mAnswerButtonColor;
                    i6 = api.androidx.core.R$color.call_notification_answer_color;
                    o2 = self;
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) o2).makeAction(i3, i4, o5, i6, o7);
                case 10:
                    return o0;
            }
        }
    }

    /** makeNegativeAction()Landroidx/core/app/NotificationCompat$Action; */
    public static Object makeNegativeAction(Object self) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i1 = api.androidx.core.R$drawable.ic_call_decline;
                    o5 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mDeclineIntent;
                    if (o5 != null) { block = 2; continue; }
                case 1:
                    i2 = api.androidx.core.R$string.call_notification_hang_up_action;
                    o3 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mDeclineButtonColor;
                    i4 = api.androidx.core.R$color.call_notification_decline_color;
                    o5 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mHangUpIntent;
                    o0 = self;
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) o0).makeAction(i1, i2, o3, i4, o5);
                    return o0;
                case 2:
                    i2 = api.androidx.core.R$string.call_notification_decline_action;
                    o3 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mDeclineButtonColor;
                    i4 = api.androidx.core.R$color.call_notification_decline_color;
                    o0 = self;
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) o0).makeAction(i1, i2, o3, i4, o5);
                    return o0;
            }
        }
    }

    /** addCompatExtras(Landroid/os/Bundle;)V */
    public static void addCompatExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.app.NotificationCompat$Style) self).$parent$addCompatExtras(arg1);
                    o0 = "android.callType";
                    i1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mCallType;
                    ((api.android.os.BaseBundle) arg1).putInt(o0, i1);
                    o0 = "android.callIsVideo";
                    i1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mIsVideo;
                    ((api.android.os.BaseBundle) arg1).putBoolean(o0, i1);
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mPerson;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.Person) o0).toAndroidPerson();
                    o0 = api.androidx.core.app.NotificationCompat$CallStyle$Api28Impl.castToParcelable(o0);
                    o1 = "android.callPerson";
                    ((api.android.os.Bundle) arg1).putParcelable(o1, o0);
                case 2:
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mVerificationIcon;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mContext;
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) o0).toIcon(o1);
                    o0 = api.androidx.core.app.NotificationCompat$CallStyle$Api23Impl.castToParcelable(o0);
                    o1 = "android.verificationIcon";
                    ((api.android.os.Bundle) arg1).putParcelable(o1, o0);
                case 4:
                    o0 = "android.verificationText";
                    o1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mVerificationText;
                    ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
                    o0 = "android.answerIntent";
                    o1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mAnswerIntent;
                    ((api.android.os.Bundle) arg1).putParcelable(o0, o1);
                    o0 = "android.declineIntent";
                    o1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mDeclineIntent;
                    ((api.android.os.Bundle) arg1).putParcelable(o0, o1);
                    o0 = "android.hangUpIntent";
                    o1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mHangUpIntent;
                    ((api.android.os.Bundle) arg1).putParcelable(o0, o1);
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mAnswerButtonColor;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "android.answerColor";
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    ((api.android.os.BaseBundle) arg1).putInt(o1, i0);
                case 6:
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mDeclineButtonColor;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "android.declineColor";
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    ((api.android.os.BaseBundle) arg1).putInt(o1, i0);
                case 8:
                    return;
            }
        }
    }

    /** apply(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)V */
    public static void apply(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    i2 = 0;
                    o2 = null;
                    if (i0 < i1) { block = 17; continue; }
                case 1:
                    i0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mCallType;
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 4:
                    o0 = "NotifCompat";
                    i1 = api.android.util.Log.isLoggable(o0, i1);
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Unrecognized call type in CallStyle: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    i3 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mCallType;
                    o3 = api.java.lang.String.valueOf$2(i3);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.d(o0, o1);
                    block = 9; continue;
                case 6:
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mPerson;
                    o0 = ((api.androidx.core.app.Person) o0).toAndroidPerson();
                    o1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mHangUpIntent;
                    o2 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mAnswerIntent;
                    o2 = api.androidx.core.app.NotificationCompat$CallStyle$Api31Impl.forScreeningCall(o0, o1, o2);
                    block = 9; continue;
                case 7:
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mPerson;
                    o0 = ((api.androidx.core.app.Person) o0).toAndroidPerson();
                    o1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mHangUpIntent;
                    o2 = api.androidx.core.app.NotificationCompat$CallStyle$Api31Impl.forOngoingCall(o0, o1);
                    block = 9; continue;
                case 8:
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mPerson;
                    o0 = ((api.androidx.core.app.Person) o0).toAndroidPerson();
                    o1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mDeclineIntent;
                    o2 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mAnswerIntent;
                    o2 = api.androidx.core.app.NotificationCompat$CallStyle$Api31Impl.forIncomingCall(o0, o1, o2);
                case 9:
                    if (o2 == null) { block = 30; continue; }
                case 10:
                    arg1 = ((api.androidx.core.app.NotificationBuilderWithBuilderAccessor) arg1).getBuilder();
                    api.androidx.core.app.b.a(o2, arg1);
                    arg1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mAnswerButtonColor;
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    api.androidx.core.app.NotificationCompat$CallStyle$Api31Impl.setAnswerButtonColorHint(o2, iA1);
                case 12:
                    arg1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mDeclineButtonColor;
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    api.androidx.core.app.NotificationCompat$CallStyle$Api31Impl.setDeclineButtonColorHint(o2, iA1);
                case 14:
                    arg1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mVerificationText;
                    api.androidx.core.app.NotificationCompat$CallStyle$Api31Impl.setVerificationText(o2, arg1);
                    arg1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mVerificationIcon;
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mContext;
                    arg1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).toIcon(o0);
                    api.androidx.core.app.NotificationCompat$CallStyle$Api31Impl.setVerificationIcon(o2, arg1);
                case 16:
                    iA1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mIsVideo;
                    api.androidx.core.app.NotificationCompat$CallStyle$Api31Impl.setIsVideo(o2, iA1);
                    block = 30; continue;
                case 17:
                    arg1 = ((api.androidx.core.app.NotificationBuilderWithBuilderAccessor) arg1).getBuilder();
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mPerson;
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    o0 = ((api.androidx.core.app.Person) o0).getName();
                    block = 20; continue;
                case 19:
                    o0 = o2;
                case 20:
                    ((api.android.app.Notification$Builder) arg1).setContentTitle(o0);
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mExtras;
                    if (o0 == null) { block = 23; continue; }
                case 21:
                    o1 = "android.text";
                    i0 = ((api.android.os.BaseBundle) o0).containsKey(o1);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mExtras;
                    o2 = ((api.android.os.Bundle) o0).getCharSequence(o1);
                case 23:
                    if (o2 != null) { block = 25; continue; }
                case 24:
                    o2 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).getDefaultText();
                case 25:
                    ((api.android.app.Notification$Builder) arg1).setContentText(o2);
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mPerson;
                    if (o0 == null) { block = 29; continue; }
                case 26:
                    o0 = ((api.androidx.core.app.Person) o0).getIcon();
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mPerson;
                    o0 = ((api.androidx.core.app.Person) o0).getIcon();
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mContext;
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) o0).toIcon(o1);
                    api.androidx.core.app.NotificationCompat$CallStyle$Api23Impl.setLargeIcon(arg1, o0);
                case 28:
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).mPerson;
                    o0 = ((api.androidx.core.app.Person) o0).toAndroidPerson();
                    api.androidx.core.app.NotificationCompat$CallStyle$Api28Impl.addPerson(arg1, o0);
                case 29:
                    o0 = "call";
                    api.androidx.core.app.NotificationCompat$CallStyle$Api21Impl.setCategory(arg1, o0);
                case 30:
                    return;
            }
        }
    }

    /** displayCustomViewInline()Z */
    public static int displayCustomViewInline(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** getActionsListWithSystemActions()Ljava/util/ArrayList; */
    public static Object getActionsListWithSystemActions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).makeNegativeAction();
                    o1 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).makeAnswerAction();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 3;
                    ((api.java.util.ArrayList) o2).$init(i3);
                    ((api.java.util.ArrayList) o2).add(o0);
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mActions;
                    i3 = 1;
                    i4 = 2;
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    o0 = ((api.java.util.List) o0).iterator();
                case 2:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 12; continue; }
                case 3:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.core.app.NotificationCompat$Action.class);
                    i6 = ((api.androidx.core.app.NotificationCompat$Action) o5).isContextual();
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.ArrayList) o2).add(o5);
                    block = 9; continue;
                case 5:
                    i6 = ((api.androidx.core.app.NotificationCompat$CallStyle) self).isActionAddedByCallStyle(o5);
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    if (i4 <= i3) { block = 9; continue; }
                case 8:
                    ((api.java.util.ArrayList) o2).add(o5);
                    i4 = i4 + -1;
                case 9:
                    if (o1 == null) { block = 2; continue; }
                case 10:
                    if (i4 != i3) { block = 2; continue; }
                case 11:
                    ((api.java.util.ArrayList) o2).add(o1);
                    i4 = i4 + -1;
                    block = 2; continue;
                case 12:
                    if (o1 == null) { block = 15; continue; }
                case 13:
                    if (i4 < i3) { block = 15; continue; }
                case 14:
                    ((api.java.util.ArrayList) o2).add(o1);
                case 15:
                    return o2;
            }
        }
    }

    /** getClassName()Ljava/lang/String; */
    public static Object getClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = "androidx.core.app.NotificationCompat$CallStyle";
        return o0;
    }

    /** restoreFromCompatExtras(Landroid/os/Bundle;)V */
    public static void restoreFromCompatExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.app.NotificationCompat$Style) self).$parent$restoreFromCompatExtras(arg1);
                    o0 = "android.callType";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mCallType = i0;
                    o0 = "android.callIsVideo";
                    i0 = ((api.android.os.BaseBundle) arg1).getBoolean(o0);
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mIsVideo = i0;
                    o0 = "android.callPerson";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.Person.class);
                    o0 = api.androidx.core.app.Person.fromAndroidPerson(o0);
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mPerson = o0;
                    block = 4; continue;
                case 2:
                    o0 = "android.callPersonCompat";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.os.Bundle) arg1).getBundle(o0);
                    o0 = api.androidx.core.app.Person.fromBundle(o0);
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mPerson = o0;
                case 4:
                    o0 = "android.verificationIcon";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.Icon.class);
                    o0 = api.androidx.core.graphics.drawable.IconCompat.createFromIcon(o0);
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mVerificationIcon = o0;
                    block = 8; continue;
                case 6:
                    o0 = "android.verificationIconCompat";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.android.os.Bundle) arg1).getBundle(o0);
                    o0 = api.androidx.core.graphics.drawable.IconCompat.createFromBundle(o0);
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mVerificationIcon = o0;
                case 8:
                    o0 = "android.verificationText";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mVerificationText = o0;
                    o0 = "android.answerIntent";
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.PendingIntent.class);
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mAnswerIntent = o0;
                    o0 = "android.declineIntent";
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.PendingIntent.class);
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mDeclineIntent = o0;
                    o0 = "android.hangUpIntent";
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.PendingIntent.class);
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mHangUpIntent = o0;
                    o0 = "android.answerColor";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 11; continue;
                case 10:
                    o0 = o2;
                case 11:
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mAnswerButtonColor = o0;
                    o0 = "android.declineColor";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    iA1 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 13:
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mDeclineButtonColor = o2;
                    return;
            }
        }
    }

    /** setAnswerButtonColorHint(I)Landroidx/core/app/NotificationCompat$CallStyle; */
    public static Object setAnswerButtonColorHint(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.androidx.core.app.NotificationCompat$CallStyle) self).mAnswerButtonColor = oA1;
        return self;
    }

    /** setDeclineButtonColorHint(I)Landroidx/core/app/NotificationCompat$CallStyle; */
    public static Object setDeclineButtonColorHint(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.androidx.core.app.NotificationCompat$CallStyle) self).mDeclineButtonColor = oA1;
        return self;
    }

    /** setIsVideo(Z)Landroidx/core/app/NotificationCompat$CallStyle; */
    public static Object setIsVideo(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$CallStyle) self).mIsVideo = arg1;
        return self;
    }

    /** setVerificationIcon(Landroid/graphics/Bitmap;)Landroidx/core/app/NotificationCompat$CallStyle; */
    public static Object setVerificationIcon(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithBitmap(arg1);
        ((api.androidx.core.app.NotificationCompat$CallStyle) self).mVerificationIcon = arg1;
        return self;
    }

    /** setVerificationIcon(Landroid/graphics/drawable/Icon;)Landroidx/core/app/NotificationCompat$CallStyle; */
    public static Object setVerificationIcon$2(Object self, Object arg1) throws Throwable {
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
                    ((api.androidx.core.app.NotificationCompat$CallStyle) self).mVerificationIcon = arg1;
                    return self;
            }
        }
    }

    /** setVerificationText(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$CallStyle; */
    public static Object setVerificationText(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$CallStyle) self).mVerificationText = arg1;
        return self;
    }
}
