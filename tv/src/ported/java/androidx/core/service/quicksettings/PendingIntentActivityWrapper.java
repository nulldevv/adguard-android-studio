package androidx.core.service.quicksettings;

/** PendingIntentActivityWrapper.java */
public class PendingIntentActivityWrapper {
    private final android.content.Context mContext;
    private final int mFlags;
    private final android.content.Intent mIntent;
    private final boolean mIsMutable;
    private final android.os.Bundle mOptions;
    private final android.app.PendingIntent mPendingIntent;
    private final int mRequestCode;

    public PendingIntentActivityWrapper(android.content.Context context, int value, android.content.Intent intent, int value2, android.os.Bundle bundle, boolean flag) {
        this.mContext = context;
        this.mRequestCode = value;
        this.mIntent = intent;
        this.mFlags = value2;
        this.mOptions = bundle;
        this.mIsMutable = flag;
        android.app.PendingIntent pendingIntent = this.createPendingIntent();
        this.mPendingIntent = pendingIntent;
    }

    public PendingIntentActivityWrapper(android.content.Context context, int value, android.content.Intent intent, int value2, boolean flag) {
        this(context, value, intent, value2, (android.os.Bundle) null, flag);
    }

    private android.app.PendingIntent createPendingIntent() {
        android.os.Bundle bundle = this.mOptions;
        if (bundle != null) {
            android.content.Context context = this.mContext;
            int value = this.mRequestCode;
            android.content.Intent intent = this.mIntent;
            int value2 = this.mFlags;
            boolean flag = this.mIsMutable;
            return androidx.core.app.PendingIntentCompat.getActivity(context, value, intent, value2, bundle, flag);
        }
        android.content.Context context2 = this.mContext;
        int value3 = this.mRequestCode;
        android.content.Intent intent2 = this.mIntent;
        int value4 = this.mFlags;
        boolean flag2 = this.mIsMutable;
        return androidx.core.app.PendingIntentCompat.getActivity(context2, value3, intent2, value4, flag2);
    }

    public android.content.Context getContext() {
        return this.mContext;
    }

    public int getFlags() {
        return this.mFlags;
    }

    public android.content.Intent getIntent() {
        return this.mIntent;
    }

    public android.os.Bundle getOptions() {
        return this.mOptions;
    }

    public android.app.PendingIntent getPendingIntent() {
        return this.mPendingIntent;
    }

    public int getRequestCode() {
        return this.mRequestCode;
    }

    public boolean isMutable() {
        return this.mIsMutable;
    }
}
