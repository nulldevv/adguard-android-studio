package lowered.io.sentry;

/** SentryItemType.java (io.sentry.g2) */
public final class SentryItemType {
    /** [Lio/sentry/g2; */
    public static Object[] $VALUES;
    /** Lio/sentry/g2; */
    public static Object Attachment;
    /** Lio/sentry/g2; */
    public static Object CheckIn;
    /** Lio/sentry/g2; */
    public static Object ClientReport;
    /** Lio/sentry/g2; */
    public static Object Event;
    /** Lio/sentry/g2; */
    public static Object Feedback;
    /** Lio/sentry/g2; */
    public static Object Profile;
    /** Lio/sentry/g2; */
    public static Object ReplayEvent;
    /** Lio/sentry/g2; */
    public static Object ReplayRecording;
    /** Lio/sentry/g2; */
    public static Object ReplayVideo;
    /** Lio/sentry/g2; */
    public static Object Session;
    /** Lio/sentry/g2; */
    public static Object Statsd;
    /** Lio/sentry/g2; */
    public static Object Transaction;
    /** Lio/sentry/g2; */
    public static Object Unknown;
    /** Lio/sentry/g2; */
    public static Object UserFeedback;
    public String itemType;

    /** $values()[Lio/sentry/g2; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        o0 = api.io.sentry.SentryItemType.Session;
        o1 = api.io.sentry.SentryItemType.Event;
        o2 = api.io.sentry.SentryItemType.UserFeedback;
        o3 = api.io.sentry.SentryItemType.Attachment;
        o4 = api.io.sentry.SentryItemType.Transaction;
        o5 = api.io.sentry.SentryItemType.Profile;
        o6 = api.io.sentry.SentryItemType.ClientReport;
        o7 = api.io.sentry.SentryItemType.ReplayEvent;
        o8 = api.io.sentry.SentryItemType.ReplayRecording;
        o9 = api.io.sentry.SentryItemType.ReplayVideo;
        o10 = api.io.sentry.SentryItemType.CheckIn;
        o11 = api.io.sentry.SentryItemType.Statsd;
        o12 = api.io.sentry.SentryItemType.Feedback;
        o13 = api.io.sentry.SentryItemType.Unknown;
        o0 = new api.io.sentry.SentryItemType[] {(api.io.sentry.SentryItemType) o0, (api.io.sentry.SentryItemType) o1, (api.io.sentry.SentryItemType) o2, (api.io.sentry.SentryItemType) o3, (api.io.sentry.SentryItemType) o4, (api.io.sentry.SentryItemType) o5, (api.io.sentry.SentryItemType) o6, (api.io.sentry.SentryItemType) o7, (api.io.sentry.SentryItemType) o8, (api.io.sentry.SentryItemType) o9, (api.io.sentry.SentryItemType) o10, (api.io.sentry.SentryItemType) o11, (api.io.sentry.SentryItemType) o12, (api.io.sentry.SentryItemType) o13};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 0;
        o1 = null;
        o2 = "session";
        o3 = "Session";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.Session = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 1;
        o2 = "event";
        o3 = "Event";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.Event = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 2;
        o2 = "user_report";
        o3 = "UserFeedback";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.UserFeedback = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 3;
        o2 = "attachment";
        o3 = "Attachment";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.Attachment = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 4;
        o2 = "transaction";
        o3 = "Transaction";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.Transaction = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 5;
        o2 = "profile";
        o3 = "Profile";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.Profile = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 6;
        o2 = "client_report";
        o3 = "ClientReport";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.ClientReport = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 7;
        o2 = "replay_event";
        o3 = "ReplayEvent";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.ReplayEvent = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 8;
        o2 = "replay_recording";
        o3 = "ReplayRecording";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.ReplayRecording = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 9;
        o2 = "replay_video";
        o3 = "ReplayVideo";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.ReplayVideo = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 10;
        o2 = "check_in";
        o3 = "CheckIn";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.CheckIn = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 11;
        o2 = "statsd";
        o3 = "Statsd";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.Statsd = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 12;
        o2 = "feedback";
        o3 = "Feedback";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.Feedback = o0;
        o0 = api.io.sentry.SentryItemType.$allocate();
        i1 = 13;
        o2 = "__unknown__";
        o3 = "Unknown";
        ((api.io.sentry.SentryItemType) o0).$init(o3, i1, o2);
        api.io.sentry.SentryItemType.Unknown = o0;
        o0 = api.io.sentry.SentryItemType.$values();
        api.io.sentry.SentryItemType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.io.sentry.SentryItemType) self).itemType = arg3;
        return;
    }

    /** resolve(Ljava/lang/Object;)Lio/sentry/g2; */
    public static Object resolve(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.io.sentry.SentryEvent ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.SentryItemType.Event;
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.io.sentry.protocol.SentryTransaction ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.io.sentry.SentryItemType.Transaction;
                    return arg1;
                case 4:
                    i0 = (arg1 instanceof api.io.sentry.Session ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.io.sentry.SentryItemType.Session;
                    return arg1;
                case 6:
                    iA0 = (arg1 instanceof api.io.sentry.clientreport.ClientReport ? 1 : 0);
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.io.sentry.SentryItemType.ClientReport;
                    return arg1;
                case 8:
                    arg1 = api.io.sentry.SentryItemType.Attachment;
                    return arg1;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lio/sentry/g2; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.SentryItemType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryItemType.class);
        return arg1;
    }

    /** valueOfLabel(Ljava/lang/String;)Lio/sentry/g2; */
    public static Object valueOfLabel(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.SentryItemType.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.io.sentry.SentryItemType) o3).itemType;
                    i4 = ((api.java.lang.String) o4).$equals(arg1);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = api.io.sentry.SentryItemType.Unknown;
                    return arg1;
            }
        }
    }

    /** values()[Lio/sentry/g2; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.SentryItemType.$VALUES;
        o0 = ((api.arrays.api_io_sentry_g2$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.SentryItemType[].class);
        return o0;
    }

    /** getItemType()Ljava/lang/String; */
    public static Object getItemType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryItemType) self).itemType;
        return o0;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.io.sentry.SentryItemType) self).itemType;
        ((api.io.sentry.ObjectWriter) arg1).c(arg2);
        return;
    }
}
