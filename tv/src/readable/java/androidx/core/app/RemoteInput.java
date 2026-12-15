package androidx.core.app;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.RemoteInput$Api20Impl;
import androidx.core.app.RemoteInput$Api26Impl;
import androidx.core.app.RemoteInput$Api28Impl;
import java.util.Map;
import java.util.Set;

public final class RemoteInput {
    public static final int EDIT_CHOICES_BEFORE_SENDING_AUTO = 0;
    public static final int EDIT_CHOICES_BEFORE_SENDING_DISABLED = 1;
    public static final int EDIT_CHOICES_BEFORE_SENDING_ENABLED = 2;
    private static final String EXTRA_DATA_TYPE_RESULTS_DATA = "android.remoteinput.dataTypeResultsData";
    public static final String EXTRA_RESULTS_DATA = "android.remoteinput.resultsData";
    private static final String EXTRA_RESULTS_SOURCE = "android.remoteinput.resultsSource";
    public static final String RESULTS_CLIP_LABEL = "android.remoteinput.results";
    public static final int SOURCE_CHOICE = 1;
    public static final int SOURCE_FREE_FORM_INPUT = 0;
    private final boolean mAllowFreeFormTextInput;
    private final Set mAllowedDataTypes;
    private final CharSequence[] mChoices;
    private final int mEditChoicesBeforeSending;
    private final Bundle mExtras;
    private final CharSequence mLabel;
    private final String mResultKey;

    public RemoteInput(String mResultKey, CharSequence mLabel, CharSequence[] mChoices, boolean mAllowFreeFormTextInput, int mEditChoicesBeforeSending, Bundle mExtras, Set mAllowedDataTypes) {
        this.mResultKey = mResultKey;
        this.mLabel = mLabel;
        this.mChoices = mChoices;
        this.mAllowFreeFormTextInput = mAllowFreeFormTextInput;
        this.mEditChoicesBeforeSending = mEditChoicesBeforeSending;
        this.mExtras = mExtras;
        this.mAllowedDataTypes = mAllowedDataTypes;
        if (this.getEditChoicesBeforeSending() == 2 && !this.getAllowFreeFormInput()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public static void addDataResultToIntent(RemoteInput remoteInput, Intent intent, Map map) {
        RemoteInput$Api26Impl.addDataResultToIntent(remoteInput, intent, map);
    }

    public static void addResultsToIntent(RemoteInput[] values, Intent intent, Bundle bundle) {
        RemoteInput$Api20Impl.addResultsToIntent(fromCompat(values), intent, bundle);
    }

    public static android.app.RemoteInput fromCompat(RemoteInput remoteInput) {
        return RemoteInput$Api20Impl.fromCompat(remoteInput);
    }

    public static android.app.RemoteInput[] fromCompat(RemoteInput[] values) {
        if (values == null) {
            return null;
        } else {
            android.app.RemoteInput[] values2 = new android.app.RemoteInput[values.length];

            for (int index = 0; index < values.length; index++) {
                values2[index] = fromCompat(values[index]);
            }

            return values2;
        }
    }

    public static RemoteInput fromPlatform(android.app.RemoteInput remoteInput) {
        return RemoteInput$Api20Impl.fromPlatform(remoteInput);
    }

    private static Intent getClipDataIntentFromIntent(Intent intent) {
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            return null;
        } else {
            ClipDescription description = clipData.getDescription();
            if (!description.hasMimeType("text/vnd.android.intent")) {
                return null;
            } else {
                return !description.getLabel().toString().contentEquals("android.remoteinput.results") ? null : clipData.getItemAt(0).getIntent();
            }
        }
    }

    public static Map getDataResultsFromIntent(Intent intent, String text) {
        return RemoteInput$Api26Impl.getDataResultsFromIntent(intent, text);
    }

    private static String getExtraResultsKeyForData(String text) {
        StringBuilder builder = new StringBuilder();
        builder.append("android.remoteinput.dataTypeResultsData");
        builder.append(text);
        return builder.toString();
    }

    public static Bundle getResultsFromIntent(Intent intent) {
        return RemoteInput$Api20Impl.getResultsFromIntent(intent);
    }

    public static int getResultsSource(Intent intent) {
        return RemoteInput$Api28Impl.getResultsSource(intent);
    }

    public static void setResultsSource(Intent intent, int number) {
        RemoteInput$Api28Impl.setResultsSource(intent, number);
    }

    public boolean getAllowFreeFormInput() {
        return this.mAllowFreeFormTextInput;
    }

    public Set getAllowedDataTypes() {
        return this.mAllowedDataTypes;
    }

    public CharSequence[] getChoices() {
        return this.mChoices;
    }

    public int getEditChoicesBeforeSending() {
        return this.mEditChoicesBeforeSending;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public CharSequence getLabel() {
        return this.mLabel;
    }

    public String getResultKey() {
        return this.mResultKey;
    }

    public boolean isDataOnly() {
        boolean flag;
        if (!this.getAllowFreeFormInput()
            && (this.getChoices() == null || this.getChoices().length == 0)
            && this.getAllowedDataTypes() != null
            && !this.getAllowedDataTypes().isEmpty()) {
            flag = true;
        } else {
            flag = false;
        }

        return flag;
    }
}
