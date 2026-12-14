package androidx.media;

/** MediaBrowserServiceCompat.java */
public class MediaBrowserServiceCompat$Result {
    private final Object mDebug;
    private boolean mDetachCalled;
    private int mFlags;
    private boolean mSendErrorCalled;
    private boolean mSendResultCalled;

    public MediaBrowserServiceCompat$Result(Object object) {
        this.mDebug = object;
    }

    private void checkExtraFields(android.os.Bundle bundle) {
        if (bundle != null) {
            boolean flag = ((android.os.BaseBundle) bundle).containsKey("android.media.browse.extra.DOWNLOAD_PROGRESS");
            if (!flag) {
                return;
            }
            float value = bundle.getFloat("android.media.browse.extra.DOWNLOAD_PROGRESS");
            int value2 = (value == -9.999999747378752e-06f ? 0 : value < -9.999999747378752e-06f ? -1 : 1);
            if (value2 < 0) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("The value of the EXTRA_DOWNLOAD_PROGRESS field must be a float number within [0.0, 1.0]");
                throw illegalArgumentException;
            }
            int value3 = (value == 1.0000100135803223f ? 0 : value > 1.0000100135803223f ? 1 : -1);
            if (value3 > 0) {
                IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("The value of the EXTRA_DOWNLOAD_PROGRESS field must be a float number within [0.0, 1.0]");
                throw illegalArgumentException2;
            }
            return;
        }
    }

    public void detach() {
        boolean flag = this.mDetachCalled;
        if (flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("detach() called when detach() had already been called for: ");
            Object object = this.mDebug;
            stringBuilder.append(object);
            String text = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        boolean flag2 = this.mSendResultCalled;
        if (flag2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("detach() called when sendResult() had already been called for: ");
            Object object2 = this.mDebug;
            stringBuilder2.append(object2);
            String text2 = stringBuilder2.toString();
            IllegalStateException illegalStateException2 = new IllegalStateException(text2);
            throw illegalStateException2;
        }
        boolean flag3 = this.mSendErrorCalled;
        if (flag3) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("detach() called when sendError() had already been called for: ");
            Object object3 = this.mDebug;
            stringBuilder3.append(object3);
            String text3 = stringBuilder3.toString();
            IllegalStateException illegalStateException3 = new IllegalStateException(text3);
            throw illegalStateException3;
        }
        this.mDetachCalled = true;
    }

    public int getFlags() {
        return this.mFlags;
    }

    public boolean isDone() {
        boolean flag = this.mDetachCalled;
        if (flag) {
            return true;
        }
        boolean flag2 = this.mSendResultCalled;
        if (flag2) {
            return true;
        }
        boolean flag3 = this.mSendErrorCalled;
        if (!flag3) {
            return false;
        }
        return true;
    }

    public void onErrorSent(android.os.Bundle bundle) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("It is not supported to send an error for ");
        Object object = this.mDebug;
        stringBuilder.append(object);
        String text = stringBuilder.toString();
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(text);
        throw unsupportedOperationException;
    }

    public void onProgressUpdateSent(android.os.Bundle bundle) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("It is not supported to send an interim update for ");
        Object object = this.mDebug;
        stringBuilder.append(object);
        String text = stringBuilder.toString();
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(text);
        throw unsupportedOperationException;
    }

    public void onResultSent(Object object) {

    }

    public void sendError(android.os.Bundle bundle) {
        boolean flag = this.mSendResultCalled;
        if (flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendError() called when either sendResult() or sendError() had already been called for: ");
            Object object = this.mDebug;
            stringBuilder.append(object);
            String text = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        boolean flag2 = this.mSendErrorCalled;
        if (flag2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("sendError() called when either sendResult() or sendError() had already been called for: ");
            Object object2 = this.mDebug;
            stringBuilder2.append(object2);
            String text2 = stringBuilder2.toString();
            IllegalStateException illegalStateException2 = new IllegalStateException(text2);
            throw illegalStateException2;
        }
        this.mSendErrorCalled = true;
        this.onErrorSent(bundle);
    }

    public void sendProgressUpdate(android.os.Bundle bundle) {
        boolean flag = this.mSendResultCalled;
        if (flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendProgressUpdate() called when either sendResult() or sendError() had already been called for: ");
            Object object = this.mDebug;
            stringBuilder.append(object);
            String text = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        boolean flag2 = this.mSendErrorCalled;
        if (flag2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("sendProgressUpdate() called when either sendResult() or sendError() had already been called for: ");
            Object object2 = this.mDebug;
            stringBuilder2.append(object2);
            String text2 = stringBuilder2.toString();
            IllegalStateException illegalStateException2 = new IllegalStateException(text2);
            throw illegalStateException2;
        }
        this.checkExtraFields(bundle);
        this.onProgressUpdateSent(bundle);
    }

    public void sendResult(Object object) {
        boolean flag = this.mSendResultCalled;
        if (flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendResult() called when either sendResult() or sendError() had already been called for: ");
            Object object2 = this.mDebug;
            stringBuilder.append(object2);
            String text = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        boolean flag2 = this.mSendErrorCalled;
        if (flag2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("sendResult() called when either sendResult() or sendError() had already been called for: ");
            Object object3 = this.mDebug;
            stringBuilder2.append(object3);
            String text2 = stringBuilder2.toString();
            IllegalStateException illegalStateException2 = new IllegalStateException(text2);
            throw illegalStateException2;
        }
        this.mSendResultCalled = true;
        this.onResultSent(object);
    }

    public void setFlags(int value) {
        this.mFlags = value;
    }
}
