package lowered.androidx.appcompat.widget;

/** ActivityChooserModel.java (androidx.appcompat.widget.ActivityChooserModel) */
public final class ActivityChooserModel {
    public static final String ATTRIBUTE_ACTIVITY = "activity";
    public static final String ATTRIBUTE_TIME = "time";
    public static final String ATTRIBUTE_WEIGHT = "weight";
    public static final boolean DEBUG = false;
    public static final int DEFAULT_ACTIVITY_INFLATION = 5;
    public static final float DEFAULT_HISTORICAL_RECORD_WEIGHT = 0x1.0000000000000p+0f;
    public static final String DEFAULT_HISTORY_FILE_NAME = "activity_choser_model_history.xml";
    public static final int DEFAULT_HISTORY_MAX_LENGTH = 50;
    public static final String HISTORY_FILE_EXTENSION = ".xml";
    public static final int INVALID_INDEX = -1;
    public static final String LOG_TAG = "ActivityChooserModel";
    public static final String TAG_HISTORICAL_RECORD = "historical-record";
    public static final String TAG_HISTORICAL_RECORDS = "historical-records";
    /** Ljava/util/Map; */
    public static Object sDataModelRegistry;
    /** Ljava/lang/Object; */
    public static Object sRegistryLock;
    /** Ljava/util/List; */
    public Object mActivities;
    /** Landroidx/appcompat/widget/ActivityChooserModel$OnChooseActivityListener; */
    public Object mActivityChoserModelPolicy;
    /** Landroidx/appcompat/widget/ActivityChooserModel$ActivitySorter; */
    public Object mActivitySorter;
    public boolean mCanReadHistoricalData;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Ljava/util/List; */
    public Object mHistoricalRecords;
    public boolean mHistoricalRecordsChanged;
    public String mHistoryFileName;
    public int mHistoryMaxSize;
    /** Ljava/lang/Object; */
    public Object mInstanceLock;
    /** Landroid/content/Intent; */
    public Object mIntent;
    public boolean mReadShareHistoryCalled;
    public boolean mReloadActivities;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.appcompat.widget.ActivityChooserModel.sRegistryLock = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.androidx.appcompat.widget.ActivityChooserModel.sDataModelRegistry = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.database.DataSetObservable) self).$init();
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecords = o0;
                    o0 = api.androidx.appcompat.widget.ActivityChooserModel$DefaultSorter.$allocate();
                    ((api.androidx.appcompat.widget.ActivityChooserModel$DefaultSorter) o0).$init();
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivitySorter = o0;
                    i0 = 50;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryMaxSize = i0;
                    i0 = 1;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mCanReadHistoricalData = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mReadShareHistoryCalled = i1;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecordsChanged = i0;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mReloadActivities = i1;
                    arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mContext = arg1;
                    iA1 = api.android.text.TextUtils.isEmpty(arg2);
                    if (iA1 != 0) { block = 3; continue; }
                case 1:
                    arg1 = ".xml";
                    i0 = ((api.java.lang.String) arg2).endsWith(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryFileName = arg1;
                    block = 4; continue;
                case 3:
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryFileName = arg2;
                case 4:
                    return;
            }
        }
    }

    /** addHistoricalRecord(Landroidx/appcompat/widget/ActivityChooserModel$HistoricalRecord;)Z */
    public static int addHistoricalRecord(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecords;
                    iA1 = ((api.java.util.List) o0).add(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecordsChanged = i0;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).pruneExcessiveHistoricalRecordsIfNeeded();
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).persistHistoricalDataIfNeeded();
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).sortActivitiesIfNeeded();
                    ((api.android.database.DataSetObservable) self).notifyChanged();
                case 2:
                    return iA1;
            }
        }
    }

    /** ensureConsistentState()V */
    public static void ensureConsistentState(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).loadActivitiesIfNeeded();
                    i1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).readHistoricalDataIfNeeded();
                    i0 = i0 | i1;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).pruneExcessiveHistoricalRecordsIfNeeded();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).sortActivitiesIfNeeded();
                    ((api.android.database.DataSetObservable) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** get(Landroid/content/Context;Ljava/lang/String;)Landroidx/appcompat/widget/ActivityChooserModel; */
    public static Object get(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.ActivityChooserModel.sRegistryLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.appcompat.widget.ActivityChooserModel.sDataModelRegistry;
                        o2 = ((api.java.util.Map) o1).get(arg2);
                        o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.ActivityChooserModel.class);
                        if (o2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.androidx.appcompat.widget.ActivityChooserModel.$allocate();
                        ((api.androidx.appcompat.widget.ActivityChooserModel) o2).$init(arg1, arg2);
                        ((api.java.util.Map) o1).put(arg2, o2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** loadActivitiesIfNeeded()Z */
    public static int loadActivitiesIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mReloadActivities;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mIntent;
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mReloadActivities = i1;
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                    ((api.java.util.List) o0).clear();
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mContext;
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                    o2 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mIntent;
                    o0 = ((api.android.content.pm.PackageManager) o0).queryIntentActivities(o2, i1);
                    i2 = ((api.java.util.List) o0).size();
                case 3:
                    if (i1 >= i2) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.List) o0).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.android.content.pm.ResolveInfo.class);
                    o4 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                    o5 = api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo.$allocate();
                    ((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) o5).$init(o3);
                    ((api.java.util.List) o4).add(o5);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    i0 = 1;
                    return i0;
                case 6:
                    return i1;
            }
        }
    }

    /** persistHistoricalDataIfNeeded()V */
    public static void persistHistoricalDataIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mReadShareHistoryCalled;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecordsChanged;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecordsChanged = i0;
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryFileName;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask.$allocate();
                    ((api.androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask) o0).$init(self);
                    o1 = api.android.os.AsyncTask.THREAD_POOL_EXECUTOR;
                    o2 = api.java.util.ArrayList.$allocate();
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecords;
                    ((api.java.util.ArrayList) o2).$init(o3);
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryFileName;
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    ((api.android.os.AsyncTask) o0).executeOnExecutor(o1, o2);
                case 5:
                    return;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "No preceding call to #readHistoricalData";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** pruneExcessiveHistoricalRecordsIfNeeded()V */
    public static void pruneExcessiveHistoricalRecordsIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecords;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryMaxSize;
                    i0 = i0 - i1;
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 1;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecordsChanged = i1;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecords;
                    o3 = ((api.java.util.List) o3).remove(i1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord.class);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** readHistoricalDataIfNeeded()Z */
    public static int readHistoricalDataIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mCanReadHistoricalData;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecordsChanged;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryFileName;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mCanReadHistoricalData = i1;
                    i0 = 1;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).mReadShareHistoryCalled = i0;
                    ((api.androidx.appcompat.widget.ActivityChooserModel) self).readHistoricalDataImpl();
                    return i0;
                case 4:
                    return i1;
            }
        }
    }

    /** readHistoricalDataImpl()V */
    public static void readHistoricalDataImpl(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Error reading historical recrod file: ";
                case 1:
                    try {
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mContext;
                        o2 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryFileName;
                        o1 = ((api.android.content.Context) o1).openFileInput(o2);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 2:
                    try {
                        o2 = api.android.util.Xml.newPullParser();
                        o3 = "UTF-8";
                        ((api.org.xmlpull.v1.XmlPullParser) o2).setInput(o1, o3);
                        i3 = 0;
                        o3 = null;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i4 = 1;
                        if (i3 == i4) { block = 9; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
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
                        i5 = 2;
                        if (i3 == i5) { block = 9; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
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
                        i3 = ((api.org.xmlpull.v1.XmlPullParser) o2).next();
                        block = 3; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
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
                        block = 29; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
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
                        o2 = caughtError;
                        block = 23; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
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
                        o2 = caughtError;
                        block = 25; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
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
                        o3 = "historical-records";
                        o5 = ((api.org.xmlpull.v1.XmlPullParser) o2).getName();
                        i3 = ((api.java.lang.String) o3).$equals(o5);
                        if (i3 == 0) { block = 22; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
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
                        o3 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecords;
                        ((api.java.util.List) o3).clear();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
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
                    try {
                        i5 = ((api.org.xmlpull.v1.XmlPullParser) o2).next();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    if (i5 != i4) { block = 16; continue; }
                case 13:
                    if (o1 == null) { block = 28; continue; }
                case 14:
                    try {
                        ((api.java.io.FileInputStream) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 15:
                    block = 28; continue;
                case 16:
                    i6 = 3;
                    if (i5 == i6) { block = 11; continue; }
                case 17:
                    i6 = 4;
                    if (i5 != i6) { block = 19; continue; }
                case 18:
                    block = 11; continue;
                case 19:
                    try {
                        o5 = ((api.org.xmlpull.v1.XmlPullParser) o2).getName();
                        o6 = "historical-record";
                        i5 = ((api.java.lang.String) o6).$equals(o5);
                        if (i5 == 0) { block = 21; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 20:
                    try {
                        o5 = "activity";
                        i6 = 0;
                        o6 = null;
                        o5 = ((api.org.xmlpull.v1.XmlPullParser) o2).getAttributeValue(o6, o5);
                        o7 = "time";
                        o7 = ((api.org.xmlpull.v1.XmlPullParser) o2).getAttributeValue(o6, o7);
                        l7 = api.java.lang.Long.parseLong(o7);
                        o9 = "weight";
                        o6 = ((api.org.xmlpull.v1.XmlPullParser) o2).getAttributeValue(o6, o9);
                        i6 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(o6));
                        o9 = api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord.$allocate();
                        ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) o9).$init(o5, l7, Float.intBitsToFloat(i6));
                        ((api.java.util.List) o3).add(o9);
                        block = 11; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 21:
                    try {
                        o2 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                        o3 = "Share records file not well-formed.";
                        ((api.org.xmlpull.v1.XmlPullParserException) o2).$init(o3);
                        throw (Throwable) o2;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 22:
                    try {
                        o2 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                        o3 = "Share records file does not start with historical-records tag.";
                        ((api.org.xmlpull.v1.XmlPullParserException) o2).$init(o3);
                        throw (Throwable) o2;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 23:
                    try {
                        o3 = api.androidx.appcompat.widget.ActivityChooserModel.LOG_TAG;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryFileName;
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o4).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o0, o2);
                        if (o1 == null) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 24:
                    try {
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 25:
                    try {
                        o3 = api.androidx.appcompat.widget.ActivityChooserModel.LOG_TAG;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryFileName;
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o4).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 26:
                    if (o1 == null) { block = 28; continue; }
                case 27:
                    block = 14; continue;
                case 28:
                    return;
                case 29:
                    if (o1 == null) { block = 31; continue; }
                case 30:
                    try {
                        ((api.java.io.FileInputStream) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 31:
                    throw (Throwable) o0;
                case 32:
                    return;
            }
        }
    }

    /** sortActivitiesIfNeeded()Z */
    public static int sortActivitiesIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivitySorter;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mIntent;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecords;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivitySorter;
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mIntent;
                    o2 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecords;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.androidx.appcompat.widget.ActivityChooserModel$ActivitySorter) o0).sort(o1, o2, o3);
                    i0 = 1;
                    return i0;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** chooseActivity(I)Landroid/content/Intent; */
    public static Object chooseActivity(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mIntent;
                        i2 = 0;
                        o2 = null;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).ensureConsistentState();
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                        oA1 = ((api.java.util.List) o1).get(arg1);
                        oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo.class);
                        o1 = api.android.content.ComponentName.$allocate();
                        oA1 = ((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) oA1).resolveInfo;
                        oA1 = ((api.android.content.pm.ResolveInfo) oA1).activityInfo;
                        o3 = ((api.android.content.pm.ActivityInfo) oA1).packageName;
                        oA1 = ((api.android.content.pm.ActivityInfo) oA1).name;
                        ((api.android.content.ComponentName) o1).$init$3(o3, oA1);
                        oA1 = api.android.content.Intent.$allocate();
                        o3 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mIntent;
                        ((api.android.content.Intent) oA1).$init$2(o3);
                        ((api.android.content.Intent) oA1).setComponent(o1);
                        o3 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivityChoserModelPolicy;
                        if (o3 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o3 = api.android.content.Intent.$allocate();
                        ((api.android.content.Intent) o3).$init$2(oA1);
                        o4 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivityChoserModelPolicy;
                        i3 = ((api.androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener) o4).onChooseActivity(self, o3);
                        if (i3 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord.$allocate();
                        l3 = api.java.lang.System.currentTimeMillis();
                        i5 = 0x3f800000;
                        ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) o2).$init$2(o1, l3, Float.intBitsToFloat(i5));
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).addHistoricalRecord(o2);
                        bridge.Runtime.unlock(o0);
                        return oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    throw (Throwable) oA1;
            }
        }
    }

    /** getActivity(I)Landroid/content/pm/ResolveInfo; */
    public static Object getActivity(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).ensureConsistentState();
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                        oA1 = ((api.java.util.List) o1).get(arg1);
                        oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo.class);
                        oA1 = ((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) oA1).resolveInfo;
                        bridge.Runtime.unlock(o0);
                        return oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        oA1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) oA1;
            }
        }
    }

    /** getActivityCount()I */
    public static int getActivityCount(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).ensureConsistentState();
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                        i1 = ((api.java.util.List) o1).size();
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** getActivityIndex(Landroid/content/pm/ResolveInfo;)I */
    public static int getActivityIndex(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).ensureConsistentState();
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                        i2 = ((api.java.util.List) o1).size();
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (i3 >= i2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.List) o1).get(i3);
                        o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo.class);
                        o4 = ((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) o4).resolveInfo;
                        if (o4 != arg1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i3 = i3 + 1;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        iA1 = -1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getDefaultActivity()Landroid/content/pm/ResolveInfo; */
    public static Object getDefaultActivity(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).ensureConsistentState();
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                        i1 = ((api.java.util.List) o1).isEmpty();
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                        i2 = 0;
                        o2 = null;
                        o1 = ((api.java.util.List) o1).get(i2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo.class);
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) o1).resolveInfo;
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        i0 = 0;
                        o0 = null;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** getHistoryMaxSize()I */
    public static int getHistoryMaxSize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryMaxSize;
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** getHistorySize()I */
    public static int getHistorySize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).ensureConsistentState();
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoricalRecords;
                        i1 = ((api.java.util.List) o1).size();
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** getIntent()Landroid/content/Intent; */
    public static Object getIntent(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mIntent;
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** setActivitySorter(Landroidx/appcompat/widget/ActivityChooserModel$ActivitySorter;)V */
    public static void setActivitySorter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivitySorter;
                        if (o1 != arg1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivitySorter = arg1;
                        iA1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).sortActivitiesIfNeeded();
                        if (iA1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.database.DataSetObservable) self).notifyChanged();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** setDefaultActivity(I)V */
    public static void setDefaultActivity(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).ensureConsistentState();
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                        oA1 = ((api.java.util.List) o1).get(arg1);
                        oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo.class);
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivities;
                        i2 = 0;
                        o2 = null;
                        o1 = ((api.java.util.List) o1).get(i2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo.class);
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) o1).weight);
                        i2 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) oA1).weight);
                        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                        i2 = 0x40a00000;
                        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = 0x3f800000;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o2 = api.android.content.ComponentName.$allocate();
                        oA1 = ((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) oA1).resolveInfo;
                        oA1 = ((api.android.content.pm.ResolveInfo) oA1).activityInfo;
                        o3 = ((api.android.content.pm.ActivityInfo) oA1).packageName;
                        oA1 = ((api.android.content.pm.ActivityInfo) oA1).name;
                        ((api.android.content.ComponentName) o2).$init$3(o3, oA1);
                        oA1 = api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord.$allocate();
                        l3 = api.java.lang.System.currentTimeMillis();
                        ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) oA1).$init$2(o2, l3, Float.intBitsToFloat(i1));
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).addHistoricalRecord(oA1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) oA1;
            }
        }
    }

    /** setHistoryMaxSize(I)V */
    public static void setHistoryMaxSize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryMaxSize;
                        if (i1 != arg1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).mHistoryMaxSize = arg1;
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).pruneExcessiveHistoricalRecordsIfNeeded();
                        arg1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).sortActivitiesIfNeeded();
                        if (arg1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.database.DataSetObservable) self).notifyChanged();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    throw (Throwable) oA1;
            }
        }
    }

    /** setIntent(Landroid/content/Intent;)V */
    public static void setIntent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mIntent;
                        if (o1 != arg1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).mIntent = arg1;
                        iA1 = 1;
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).mReloadActivities = iA1;
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).ensureConsistentState();
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** setOnChooseActivityListener(Landroidx/appcompat/widget/ActivityChooserModel$OnChooseActivityListener;)V */
    public static void setOnChooseActivityListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel) self).mInstanceLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.androidx.appcompat.widget.ActivityChooserModel) self).mActivityChoserModelPolicy = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }
}
