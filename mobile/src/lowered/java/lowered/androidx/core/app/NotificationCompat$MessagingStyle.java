package lowered.androidx.core.app;

/** NotificationCompat.java (androidx.core.app.NotificationCompat$MessagingStyle) */
public final class NotificationCompat$MessagingStyle {
    public static final int MAXIMUM_RETAINED_MESSAGES = 25;
    public static final String TEMPLATE_CLASS_NAME = "androidx.core.app.NotificationCompat$MessagingStyle";
    /** Ljava/lang/CharSequence; */
    public Object mConversationTitle;
    /** Ljava/util/List; */
    public Object mHistoricMessages;
    /** Ljava/lang/Boolean; */
    public Object mIsGroupConversation;
    /** Ljava/util/List; */
    public Object mMessages;
    /** Landroidx/core/app/Person; */
    public Object mUser;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.app.NotificationCompat$Style) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mHistoricMessages = o0;
        return;
    }

    /** <init>(Landroidx/core/app/Person;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.app.NotificationCompat$Style) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mHistoricMessages = o0;
                    o0 = ((api.androidx.core.app.Person) arg1).getName();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mUser = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "User\'s name must not be empty.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** <init>(Ljava/lang/CharSequence;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.app.NotificationCompat$Style) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mHistoricMessages = o0;
        o0 = api.androidx.core.app.Person$Builder.$allocate();
        ((api.androidx.core.app.Person$Builder) o0).$init();
        arg1 = ((api.androidx.core.app.Person$Builder) o0).setName(arg1);
        arg1 = ((api.androidx.core.app.Person$Builder) arg1).build();
        ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mUser = arg1;
        return;
    }

    /** extractMessagingStyleFromNotification(Landroid/app/Notification;)Landroidx/core/app/NotificationCompat$MessagingStyle; */
    public static Object extractMessagingStyleFromNotification(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.app.NotificationCompat$Style.extractStyleFromNotification(arg1);
                    i0 = (arg1 instanceof api.androidx.core.app.NotificationCompat$MessagingStyle ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.app.NotificationCompat$MessagingStyle.class);
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findLatestIncomingMessage()Landroidx/core/app/NotificationCompat$MessagingStyle$Message; */
    public static Object findLatestIncomingMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.NotificationCompat$MessagingStyle$Message.class);
                    o2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o1).getPerson();
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o1).getPerson();
                    o2 = ((api.androidx.core.app.Person) o2).getName();
                    i2 = api.android.text.TextUtils.isEmpty(o2);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    i1 = ((api.java.util.List) o0).size();
                    i1 = i1 + -1;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.app.NotificationCompat$MessagingStyle$Message.class);
                    return o0;
                case 8:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** hasMessagesWithoutSender()Z */
    public static int hasMessagesWithoutSender(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    if (i0 < 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.app.NotificationCompat$MessagingStyle$Message.class);
                    o3 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o2).getPerson();
                    if (o3 == null) { block = 5; continue; }
                case 3:
                    o2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o2).getPerson();
                    o2 = ((api.androidx.core.app.Person) o2).getName();
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** makeFontColorSpan(I)Landroid/text/style/TextAppearanceSpan; */
    public static Object makeFontColorSpan(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        o6 = api.android.text.style.TextAppearanceSpan.$allocate();
        o4 = api.android.content.res.ColorStateList.valueOf(arg1);
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        ((api.android.text.style.TextAppearanceSpan) o0).$init(o1, i2, i3, o4, o5);
        return o6;
    }

    /** makeMessageLine(Landroidx/core/app/NotificationCompat$MessagingStyle$Message;)Ljava/lang/CharSequence; */
    public static Object makeMessageLine(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.text.BidiFormatter.getInstance();
                    o1 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o1).$init();
                    o2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) arg1).getPerson();
                    o3 = "";
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = o3;
                    block = 3; continue;
                case 2:
                    o2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) arg1).getPerson();
                    o2 = ((api.androidx.core.app.Person) o2).getName();
                case 3:
                    i4 = api.android.text.TextUtils.isEmpty(o2);
                    i5 = -16777216;
                    if (i4 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mUser;
                    o2 = ((api.androidx.core.app.Person) o2).getName();
                    o4 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    i4 = ((api.androidx.core.app.NotificationCompat$Builder) o4).getColor();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    i5 = ((api.androidx.core.app.NotificationCompat$Builder) o4).getColor();
                case 6:
                    o2 = ((api.androidx.core.text.BidiFormatter) o0).unicodeWrap(o2);
                    ((api.android.text.SpannableStringBuilder) o1).append(o2);
                    o4 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).makeFontColorSpan(i5);
                    i5 = ((api.android.text.SpannableStringBuilder) o1).length();
                    i2 = ((api.java.lang.CharSequence) o2).length();
                    i5 = i5 - i2;
                    i2 = ((api.android.text.SpannableStringBuilder) o1).length();
                    i6 = 33;
                    ((api.android.text.SpannableStringBuilder) o1).setSpan(o4, i5, i2, i6);
                    o2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) arg1).getText();
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o3 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) arg1).getText();
                case 9:
                    arg1 = "  ";
                    arg1 = ((api.android.text.SpannableStringBuilder) o1).append(arg1);
                    o0 = ((api.androidx.core.text.BidiFormatter) o0).unicodeWrap(o3);
                    ((api.android.text.SpannableStringBuilder) arg1).append(o0);
                    return o1;
            }
        }
    }

    /** addCompatExtras(Landroid/os/Bundle;)V */
    public static void addCompatExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.app.NotificationCompat$Style) self).$parent$addCompatExtras(arg1);
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mUser;
                    o0 = ((api.androidx.core.app.Person) o0).getName();
                    o1 = "android.selfDisplayName";
                    ((api.android.os.Bundle) arg1).putCharSequence(o1, o0);
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mUser;
                    o0 = ((api.androidx.core.app.Person) o0).toBundle();
                    o1 = "android.messagingStyleUser";
                    ((api.android.os.Bundle) arg1).putBundle(o1, o0);
                    o0 = "android.hiddenConversationTitle";
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mConversationTitle;
                    ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mConversationTitle;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mIsGroupConversation;
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = "android.conversationTitle";
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mConversationTitle;
                    ((api.android.os.Bundle) arg1).putCharSequence(o0, o1);
                case 3:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    o0 = api.androidx.core.app.NotificationCompat$MessagingStyle$Message.getBundleArrayForMessages(o0);
                    o1 = "android.messages";
                    ((api.android.os.Bundle) arg1).putParcelableArray(o1, o0);
                case 5:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mHistoricMessages;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mHistoricMessages;
                    o0 = api.androidx.core.app.NotificationCompat$MessagingStyle$Message.getBundleArrayForMessages(o0);
                    o1 = "android.messages.historic";
                    ((api.android.os.Bundle) arg1).putParcelableArray(o1, o0);
                case 7:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mIsGroupConversation;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = "android.isGroupConversation";
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.android.os.BaseBundle) arg1).putBoolean(o1, i0);
                case 9:
                    return;
            }
        }
    }

    /** addHistoricMessage(Landroidx/core/app/NotificationCompat$MessagingStyle$Message;)Landroidx/core/app/NotificationCompat$MessagingStyle; */
    public static Object addHistoricMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mHistoricMessages;
                    ((api.java.util.List) o0).add(arg1);
                    arg1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mHistoricMessages;
                    iA1 = ((api.java.util.List) arg1).size();
                    i0 = 25;
                    if (iA1 <= i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mHistoricMessages;
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.List) arg1).remove(i0);
                case 3:
                    return self;
            }
        }
    }

    /** addMessage(Landroidx/core/app/NotificationCompat$MessagingStyle$Message;)Landroidx/core/app/NotificationCompat$MessagingStyle; */
    public static Object addMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    ((api.java.util.List) o0).add(arg1);
                    arg1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    iA1 = ((api.java.util.List) arg1).size();
                    i0 = 25;
                    if (iA1 <= i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.List) arg1).remove(i0);
                case 3:
                    return self;
            }
        }
    }

    /** addMessage(Ljava/lang/CharSequence;JLandroidx/core/app/Person;)Landroidx/core/app/NotificationCompat$MessagingStyle; */
    public static Object addMessage$2(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.NotificationCompat$MessagingStyle$Message.$allocate();
        ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o0).$init(arg1, arg2, arg3);
        ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).addMessage(o0);
        return self;
    }

    /** addMessage(Ljava/lang/CharSequence;JLjava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$MessagingStyle; */
    public static Object addMessage$3(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    o1 = api.androidx.core.app.NotificationCompat$MessagingStyle$Message.$allocate();
                    o2 = api.androidx.core.app.Person$Builder.$allocate();
                    ((api.androidx.core.app.Person$Builder) o2).$init();
                    arg3 = ((api.androidx.core.app.Person$Builder) o2).setName(arg3);
                    arg3 = ((api.androidx.core.app.Person$Builder) arg3).build();
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o1).$init(arg1, arg2, arg3);
                    ((api.java.util.List) o0).add(o1);
                    arg1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    iA1 = ((api.java.util.List) arg1).size();
                    iA2 = 25;
                    if (iA1 <= iA2) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    iA2 = 0;
                    oA2 = null;
                    ((api.java.util.List) arg1).remove(iA2);
                case 2:
                    return self;
            }
        }
    }

    /** apply(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)V */
    public static void apply(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).isGroupConversation();
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).setGroupConversation(i0);
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mUser;
                    o0 = ((api.androidx.core.app.Person) o0).toAndroidPerson();
                    o0 = api.androidx.core.app.NotificationCompat$MessagingStyle$Api28Impl.createMessagingStyle(o0);
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.app.NotificationCompat$MessagingStyle$Message.class);
                    o2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o2).toAndroidMessage();
                    api.androidx.core.app.NotificationCompat$MessagingStyle$Api24Impl.addMessage(o0, o2);
                    block = 1; continue;
                case 3:
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mHistoricMessages;
                    o1 = ((api.java.util.List) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.app.NotificationCompat$MessagingStyle$Message.class);
                    o2 = ((api.androidx.core.app.NotificationCompat$MessagingStyle$Message) o2).toAndroidMessage();
                    api.androidx.core.app.NotificationCompat$MessagingStyle$Api26Impl.addHistoricMessage(o0, o2);
                    block = 4; continue;
                case 6:
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mIsGroupConversation;
                    ((api.java.lang.Boolean) o1).booleanValue();
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mConversationTitle;
                    api.androidx.core.app.NotificationCompat$MessagingStyle$Api24Impl.setConversationTitle(o0, o1);
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mIsGroupConversation;
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    api.androidx.core.app.NotificationCompat$MessagingStyle$Api28Impl.setGroupConversation(o0, i1);
                    arg1 = ((api.androidx.core.app.NotificationBuilderWithBuilderAccessor) arg1).getBuilder();
                    ((api.android.app.Notification$Style) o0).setBuilder(arg1);
                    return;
            }
        }
    }

    /** clearCompatExtraKeys(Landroid/os/Bundle;)V */
    public static void clearCompatExtraKeys(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.app.NotificationCompat$Style) self).$parent$clearCompatExtraKeys(arg1);
        o0 = "android.messagingStyleUser";
        ((api.android.os.Bundle) arg1).remove(o0);
        o0 = "android.selfDisplayName";
        ((api.android.os.Bundle) arg1).remove(o0);
        o0 = "android.conversationTitle";
        ((api.android.os.Bundle) arg1).remove(o0);
        o0 = "android.hiddenConversationTitle";
        ((api.android.os.Bundle) arg1).remove(o0);
        o0 = "android.messages";
        ((api.android.os.Bundle) arg1).remove(o0);
        o0 = "android.messages.historic";
        ((api.android.os.Bundle) arg1).remove(o0);
        o0 = "android.isGroupConversation";
        ((api.android.os.Bundle) arg1).remove(o0);
        return;
    }

    /** getClassName()Ljava/lang/String; */
    public static Object getClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = "androidx.core.app.NotificationCompat$MessagingStyle";
        return o0;
    }

    /** getConversationTitle()Ljava/lang/CharSequence; */
    public static Object getConversationTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mConversationTitle;
        return o0;
    }

    /** getHistoricMessages()Ljava/util/List; */
    public static Object getHistoricMessages(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mHistoricMessages;
        return o0;
    }

    /** getMessages()Ljava/util/List; */
    public static Object getMessages(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
        return o0;
    }

    /** getUser()Landroidx/core/app/Person; */
    public static Object getUser(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mUser;
        return o0;
    }

    /** getUserDisplayName()Ljava/lang/CharSequence; */
    public static Object getUserDisplayName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mUser;
        o0 = ((api.androidx.core.app.Person) o0).getName();
        return o0;
    }

    /** isGroupConversation()Z */
    public static int isGroupConversation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mContext;
                    o0 = ((api.android.content.Context) o0).getApplicationInfo();
                    i0 = ((api.android.content.pm.ApplicationInfo) o0).targetSdkVersion;
                    i2 = 28;
                    if (i0 >= i2) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mIsGroupConversation;
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mConversationTitle;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mIsGroupConversation;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.Boolean) o0).booleanValue();
                case 8:
                    return i1;
            }
        }
    }

    /** restoreFromCompatExtras(Landroid/os/Bundle;)V */
    public static void restoreFromCompatExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.app.NotificationCompat$Style) self).$parent$restoreFromCompatExtras(arg1);
                    o0 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    ((api.java.util.List) o0).clear();
                    o0 = "android.messagingStyleUser";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.os.Bundle) arg1).getBundle(o0);
                    o0 = api.androidx.core.app.Person.fromBundle(o0);
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mUser = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.core.app.Person$Builder.$allocate();
                    ((api.androidx.core.app.Person$Builder) o0).$init();
                    o1 = "android.selfDisplayName";
                    o1 = ((api.android.os.BaseBundle) arg1).getString(o1);
                    o0 = ((api.androidx.core.app.Person$Builder) o0).setName(o1);
                    o0 = ((api.androidx.core.app.Person$Builder) o0).build();
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mUser = o0;
                case 3:
                    o0 = "android.conversationTitle";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mConversationTitle = o0;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = "android.hiddenConversationTitle";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mConversationTitle = o0;
                case 5:
                    o0 = "android.messages";
                    o0 = ((api.android.os.Bundle) arg1).getParcelableArray(o0);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mMessages;
                    o0 = api.androidx.core.app.NotificationCompat$MessagingStyle$Message.getMessagesFromBundleArray(o0);
                    ((api.java.util.List) o1).addAll(o0);
                case 7:
                    o0 = "android.messages.historic";
                    o0 = ((api.android.os.Bundle) arg1).getParcelableArray(o0);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mHistoricMessages;
                    o0 = api.androidx.core.app.NotificationCompat$MessagingStyle$Message.getMessagesFromBundleArray(o0);
                    ((api.java.util.List) o1).addAll(o0);
                case 9:
                    o0 = "android.isGroupConversation";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    iA1 = ((api.android.os.BaseBundle) arg1).getBoolean(o0);
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mIsGroupConversation = arg1;
                case 11:
                    return;
            }
        }
    }

    /** setConversationTitle(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$MessagingStyle; */
    public static Object setConversationTitle(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mConversationTitle = arg1;
        return self;
    }

    /** setGroupConversation(Z)Landroidx/core/app/NotificationCompat$MessagingStyle; */
    public static Object setGroupConversation(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.androidx.core.app.NotificationCompat$MessagingStyle) self).mIsGroupConversation = oA1;
        return self;
    }
}
