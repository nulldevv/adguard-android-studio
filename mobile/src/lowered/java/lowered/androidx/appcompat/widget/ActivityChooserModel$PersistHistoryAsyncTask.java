package lowered.androidx.appcompat.widget;

/** ActivityChooserModel.java (androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) */
public final class ActivityChooserModel$PersistHistoryAsyncTask {
    /** Landroidx/appcompat/widget/ActivityChooserModel; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ActivityChooserModel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) self).this$0 = arg1;
        ((api.android.os.AsyncTask) self).$init();
        return;
    }

    /** doInBackground([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object doInBackground(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) self).doInBackground(arg1);
        return arg1;
    }

    /** doInBackground([Ljava/lang/Object;)Ljava/lang/Void; */
    public static Object doInBackground$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i3 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l12 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "historical-record";
                    o1 = "historical-records";
                    o2 = "Error writing historical record file: ";
                    i3 = 0;
                    o3 = null;
                    o4 = ((Object[]) arg1)[i3];
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    i5 = 1;
                    arg1 = ((Object[]) arg1)[i5];
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    i6 = 0;
                    o6 = null;
                case 1:
                    try {
                        o7 = ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) self).this$0;
                        o7 = ((api.androidx.appcompat.widget.ActivityChooserModel) o7).mContext;
                        arg1 = ((api.android.content.Context) o7).openFileOutput(arg1, i3);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 2:
                    o7 = api.android.util.Xml.newSerializer();
                case 3:
                    try {
                        ((api.org.xmlpull.v1.XmlSerializer) o7).setOutput(arg1, o6);
                        o8 = "UTF-8";
                        o9 = api.java.lang.Boolean.TRUE;
                        ((api.org.xmlpull.v1.XmlSerializer) o7).startDocument(o8, o9);
                        ((api.org.xmlpull.v1.XmlSerializer) o7).startTag(o6, o1);
                        i8 = ((api.java.util.List) o4).size();
                        i9 = i3;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (i9 >= i8) { block = 10; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o10 = ((api.java.util.List) o4).remove(i3);
                        o10 = bridge.Runtime.cast(o10, api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord.class);
                        ((api.org.xmlpull.v1.XmlSerializer) o7).startTag(o6, o0);
                        o11 = "activity";
                        o12 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) o10).activity;
                        o12 = ((api.android.content.ComponentName) o12).flattenToString();
                        ((api.org.xmlpull.v1.XmlSerializer) o7).attribute(o6, o11, o12);
                        o11 = "time";
                        l12 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) o10).time;
                        o12 = api.java.lang.String.valueOf(l12);
                        ((api.org.xmlpull.v1.XmlSerializer) o7).attribute(o6, o11, o12);
                        o11 = "weight";
                        i10 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) o10).weight);
                        o10 = api.java.lang.String.valueOf(Float.intBitsToFloat(i10));
                        ((api.org.xmlpull.v1.XmlSerializer) o7).attribute(o6, o11, o10);
                        ((api.org.xmlpull.v1.XmlSerializer) o7).endTag(o6, o0);
                        i9 = i9 + 1;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 24; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 14; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 17; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o0 = caughtError;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        ((api.org.xmlpull.v1.XmlSerializer) o7).endTag(o6, o1);
                        ((api.org.xmlpull.v1.XmlSerializer) o7).endDocument();
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) self).this$0;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) o0).mCanReadHistoricalData = i5;
                    if (arg1 == null) { block = 23; continue; }
                case 12:
                    try {
                        ((api.java.io.FileOutputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 13:
                    block = 23; continue;
                case 14:
                    try {
                        o1 = api.androidx.appcompat.widget.ActivityChooserModel.LOG_TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) self).this$0;
                        o2 = ((api.androidx.appcompat.widget.ActivityChooserModel) o2).mHistoryFileName;
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) self).this$0;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) o0).mCanReadHistoricalData = i5;
                    if (arg1 == null) { block = 23; continue; }
                case 16:
                    block = 12; continue;
                case 17:
                    try {
                        o1 = api.androidx.appcompat.widget.ActivityChooserModel.LOG_TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) self).this$0;
                        o2 = ((api.androidx.appcompat.widget.ActivityChooserModel) o2).mHistoryFileName;
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) self).this$0;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) o0).mCanReadHistoricalData = i5;
                    if (arg1 == null) { block = 23; continue; }
                case 19:
                    block = 12; continue;
                case 20:
                    try {
                        o1 = api.androidx.appcompat.widget.ActivityChooserModel.LOG_TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) self).this$0;
                        o2 = ((api.androidx.appcompat.widget.ActivityChooserModel) o2).mHistoryFileName;
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 21:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) self).this$0;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) o0).mCanReadHistoricalData = i5;
                    if (arg1 == null) { block = 23; continue; }
                case 22:
                    block = 12; continue;
                case 23:
                    return o6;
                case 24:
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) self).this$0;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) o1).mCanReadHistoricalData = i5;
                    if (arg1 == null) { block = 26; continue; }
                case 25:
                    try {
                        ((api.java.io.FileOutputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    throw (Throwable) o0;
                case 27:
                    o0 = caughtError;
                    o1 = api.androidx.appcompat.widget.ActivityChooserModel.LOG_TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, arg1, o0);
                    return o6;
            }
        }
    }
}
