package lowered.androidx.core.app;

/** androidx.core.app.RemoteInput */
public final class RemoteInput {
    public static final int EDIT_CHOICES_BEFORE_SENDING_AUTO = 0;
    public static final int EDIT_CHOICES_BEFORE_SENDING_DISABLED = 1;
    public static final int EDIT_CHOICES_BEFORE_SENDING_ENABLED = 2;
    public static final String EXTRA_DATA_TYPE_RESULTS_DATA = "android.remoteinput.dataTypeResultsData";
    public static final String EXTRA_RESULTS_DATA = "android.remoteinput.resultsData";
    public static final String EXTRA_RESULTS_SOURCE = "android.remoteinput.resultsSource";
    public static final String RESULTS_CLIP_LABEL = "android.remoteinput.results";
    public static final int SOURCE_CHOICE = 1;
    public static int SOURCE_FREE_FORM_INPUT;
    public boolean mAllowFreeFormTextInput;
    /** Ljava/util/Set; */
    public Object mAllowedDataTypes;
    /** [Ljava/lang/CharSequence; */
    public Object[] mChoices;
    public int mEditChoicesBeforeSending;
    /** Landroid/os/Bundle; */
    public Object mExtras;
    /** Ljava/lang/CharSequence; */
    public Object mLabel;
    public String mResultKey;

    /** <init>(Ljava/lang/String;Ljava/lang/CharSequence;[Ljava/lang/CharSequence;ZILandroid/os/Bundle;Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.core.app.RemoteInput) self).mResultKey = arg1;
                    ((api.androidx.core.app.RemoteInput) self).mLabel = arg2;
                    ((api.androidx.core.app.RemoteInput) self).mChoices = arg3;
                    ((api.androidx.core.app.RemoteInput) self).mAllowFreeFormTextInput = arg4;
                    ((api.androidx.core.app.RemoteInput) self).mEditChoicesBeforeSending = arg5;
                    ((api.androidx.core.app.RemoteInput) self).mExtras = arg6;
                    ((api.androidx.core.app.RemoteInput) self).mAllowedDataTypes = arg7;
                    iA1 = ((api.androidx.core.app.RemoteInput) self).getEditChoicesBeforeSending();
                    iA2 = 2;
                    if (iA1 != iA2) { block = 4; continue; }
                case 1:
                    iA1 = ((api.androidx.core.app.RemoteInput) self).getAllowFreeFormInput();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "setEditChoicesBeforeSending requires setAllowFreeFormInput";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    return;
            }
        }
    }

    /** addDataResultToIntent(Landroidx/core/app/RemoteInput;Landroid/content/Intent;Ljava/util/Map;)V */
    public static void addDataResultToIntent(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.core.app.RemoteInput$Api26Impl.addDataResultToIntent(arg1, arg2, arg3);
        return;
    }

    /** addResultsToIntent([Landroidx/core/app/RemoteInput;Landroid/content/Intent;Landroid/os/Bundle;)V */
    public static void addResultsToIntent(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.androidx.core.app.RemoteInput.fromCompat(arg1);
        api.androidx.core.app.RemoteInput$Api20Impl.addResultsToIntent(arg1, arg2, arg3);
        return;
    }

    /** fromCompat(Landroidx/core/app/RemoteInput;)Landroid/app/RemoteInput; */
    public static Object fromCompat(Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.RemoteInput$Api20Impl.fromCompat(arg1);
        return arg1;
    }

    /** fromCompat([Landroidx/core/app/RemoteInput;)[Landroid/app/RemoteInput; */
    public static Object fromCompat$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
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
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.android.app.RemoteInput[i0];
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 5; continue; }
                case 4:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = api.androidx.core.app.RemoteInput.fromCompat$2(o2);
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** fromPlatform(Landroid/app/RemoteInput;)Landroidx/core/app/RemoteInput; */
    public static Object fromPlatform(Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.RemoteInput$Api20Impl.fromPlatform(arg1);
        return arg1;
    }

    /** getClipDataIntentFromIntent(Landroid/content/Intent;)Landroid/content/Intent; */
    public static Object getClipDataIntentFromIntent(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Intent) arg1).getClipData();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.android.content.ClipData) arg1).getDescription();
                    o2 = "text/vnd.android.intent";
                    i2 = ((api.android.content.ClipDescription) o1).hasMimeType(o2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o1 = ((api.android.content.ClipDescription) o1).getLabel();
                    o1 = ((api.java.lang.CharSequence) o1).$toString();
                    o2 = "android.remoteinput.results";
                    i1 = ((api.java.lang.String) o1).contentEquals(o2);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.android.content.ClipData) arg1).getItemAt(i0);
                    arg1 = ((api.android.content.ClipData$Item) arg1).getIntent();
                    return arg1;
            }
        }
    }

    /** getDataResultsFromIntent(Landroid/content/Intent;Ljava/lang/String;)Ljava/util/Map; */
    public static Object getDataResultsFromIntent(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.core.app.RemoteInput$Api26Impl.getDataResultsFromIntent(arg1, arg2);
        return arg1;
    }

    /** getExtraResultsKeyForData(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getExtraResultsKeyForData(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "android.remoteinput.dataTypeResultsData";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** getResultsFromIntent(Landroid/content/Intent;)Landroid/os/Bundle; */
    public static Object getResultsFromIntent(Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.RemoteInput$Api20Impl.getResultsFromIntent(arg1);
        return arg1;
    }

    /** getResultsSource(Landroid/content/Intent;)I */
    public static int getResultsSource(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.app.RemoteInput$Api28Impl.getResultsSource(arg1);
        return iA0;
    }

    /** setResultsSource(Landroid/content/Intent;I)V */
    public static void setResultsSource(Object arg1, int arg2) throws Throwable {
        api.androidx.core.app.RemoteInput$Api28Impl.setResultsSource(arg1, arg2);
        return;
    }

    /** getAllowFreeFormInput()Z */
    public static int getAllowFreeFormInput(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.RemoteInput) self).mAllowFreeFormTextInput;
        return i0;
    }

    /** getAllowedDataTypes()Ljava/util/Set; */
    public static Object getAllowedDataTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.RemoteInput) self).mAllowedDataTypes;
        return o0;
    }

    /** getChoices()[Ljava/lang/CharSequence; */
    public static Object getChoices(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.RemoteInput) self).mChoices;
        return o0;
    }

    /** getEditChoicesBeforeSending()I */
    public static int getEditChoicesBeforeSending(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.RemoteInput) self).mEditChoicesBeforeSending;
        return i0;
    }

    /** getExtras()Landroid/os/Bundle; */
    public static Object getExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.RemoteInput) self).mExtras;
        return o0;
    }

    /** getLabel()Ljava/lang/CharSequence; */
    public static Object getLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.RemoteInput) self).mLabel;
        return o0;
    }

    /** getResultKey()Ljava/lang/String; */
    public static Object getResultKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.RemoteInput) self).mResultKey;
        return o0;
    }

    /** isDataOnly()Z */
    public static int isDataOnly(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.RemoteInput) self).getAllowFreeFormInput();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.RemoteInput) self).getChoices();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.app.RemoteInput) self).getChoices();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.core.app.RemoteInput) self).getAllowedDataTypes();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.core.app.RemoteInput) self).getAllowedDataTypes();
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }
}
