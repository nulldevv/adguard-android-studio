package androidx.loader.content;

/** Loader.java */
public class Loader {
    boolean mAbandoned;
    boolean mContentChanged;
    android.content.Context mContext;
    int mId;
    androidx.loader.content.Loader$OnLoadCompleteListener mListener;
    androidx.loader.content.Loader$OnLoadCanceledListener mOnLoadCanceledListener;
    boolean mProcessingChange;
    boolean mReset;
    boolean mStarted;

    public Loader(android.content.Context context) {
        this.mStarted = false;
        this.mAbandoned = false;
        this.mReset = true;
        this.mContentChanged = false;
        this.mProcessingChange = false;
        android.content.Context context2 = context.getApplicationContext();
        this.mContext = context2;
    }

    public void abandon() {
        this.mAbandoned = true;
        this.onAbandon();
    }

    public boolean cancelLoad() {
        return this.onCancelLoad();
    }

    public void commitContentChanged() {
        this.mProcessingChange = false;
    }

    public String dataToString(Object object) {
        StringBuilder stringBuilder = new StringBuilder(64);
        androidx.core.util.DebugUtils.buildShortClassTag(object, stringBuilder);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public void deliverCancellation() {
        androidx.loader.content.Loader$OnLoadCanceledListener onLoadCanceledListener = this.mOnLoadCanceledListener;
        if (onLoadCanceledListener == null) {
            return;
        }
        onLoadCanceledListener.onLoadCanceled(this);
    }

    public void deliverResult(Object object) {
        androidx.loader.content.Loader$OnLoadCompleteListener onLoadCompleteListener = this.mListener;
        if (onLoadCompleteListener == null) {
            return;
        }
        onLoadCompleteListener.onLoadComplete(this, object);
    }

    public void dump(String text, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, String[] array) {
        printWriter.print(text);
        printWriter.print("mId=");
        int value = this.mId;
        printWriter.print(value);
        printWriter.print(" mListener=");
        androidx.loader.content.Loader$OnLoadCompleteListener onLoadCompleteListener = this.mListener;
        printWriter.println((Object) onLoadCompleteListener);
        boolean flag = this.mStarted;
        if (flag) {
            printWriter.print(text);
            printWriter.print("mStarted=");
            boolean flag2 = this.mStarted;
            printWriter.print(flag2);
            printWriter.print(" mContentChanged=");
            boolean flag3 = this.mContentChanged;
            printWriter.print(flag3);
            printWriter.print(" mProcessingChange=");
            boolean flag4 = this.mProcessingChange;
            printWriter.println(flag4);
            boolean flag5 = this.mAbandoned;
            if (flag5) {
                printWriter.print(text);
                printWriter.print("mAbandoned=");
                boolean flag6 = this.mAbandoned;
                printWriter.print(flag6);
                printWriter.print(" mReset=");
                boolean flag7 = this.mReset;
                printWriter.println(flag7);
                return;
            }
            boolean flag8 = this.mReset;
            if (!flag8) {
                return;
            }
            printWriter.print(text);
            printWriter.print("mAbandoned=");
            boolean flag9 = this.mAbandoned;
            printWriter.print(flag9);
            printWriter.print(" mReset=");
            boolean flag10 = this.mReset;
            printWriter.println(flag10);
            return;
        }
        boolean flag11 = this.mContentChanged;
        if (flag11) {
            printWriter.print(text);
            printWriter.print("mStarted=");
            boolean flag12 = this.mStarted;
            printWriter.print(flag12);
            printWriter.print(" mContentChanged=");
            boolean flag13 = this.mContentChanged;
            printWriter.print(flag13);
            printWriter.print(" mProcessingChange=");
            boolean flag14 = this.mProcessingChange;
            printWriter.println(flag14);
            boolean flag15 = this.mAbandoned;
            if (flag15) {
                printWriter.print(text);
                printWriter.print("mAbandoned=");
                boolean flag16 = this.mAbandoned;
                printWriter.print(flag16);
                printWriter.print(" mReset=");
                boolean flag17 = this.mReset;
                printWriter.println(flag17);
                return;
            }
            boolean flag18 = this.mReset;
            if (!flag18) {
                return;
            }
            printWriter.print(text);
            printWriter.print("mAbandoned=");
            boolean flag19 = this.mAbandoned;
            printWriter.print(flag19);
            printWriter.print(" mReset=");
            boolean flag20 = this.mReset;
            printWriter.println(flag20);
            return;
        }
        boolean flag21 = this.mProcessingChange;
        if (!flag21) {
            boolean flag22 = this.mAbandoned;
            if (flag22) {
                printWriter.print(text);
                printWriter.print("mAbandoned=");
                boolean flag23 = this.mAbandoned;
                printWriter.print(flag23);
                printWriter.print(" mReset=");
                boolean flag24 = this.mReset;
                printWriter.println(flag24);
                return;
            }
            boolean flag25 = this.mReset;
            if (!flag25) {
                return;
            }
            printWriter.print(text);
            printWriter.print("mAbandoned=");
            boolean flag26 = this.mAbandoned;
            printWriter.print(flag26);
            printWriter.print(" mReset=");
            boolean flag27 = this.mReset;
            printWriter.println(flag27);
            return;
        }
        printWriter.print(text);
        printWriter.print("mStarted=");
        boolean flag28 = this.mStarted;
        printWriter.print(flag28);
        printWriter.print(" mContentChanged=");
        boolean flag29 = this.mContentChanged;
        printWriter.print(flag29);
        printWriter.print(" mProcessingChange=");
        boolean flag30 = this.mProcessingChange;
        printWriter.println(flag30);
        boolean flag31 = this.mAbandoned;
        if (flag31) {
            printWriter.print(text);
            printWriter.print("mAbandoned=");
            boolean flag32 = this.mAbandoned;
            printWriter.print(flag32);
            printWriter.print(" mReset=");
            boolean flag33 = this.mReset;
            printWriter.println(flag33);
            return;
        }
        boolean flag34 = this.mReset;
        if (!flag34) {
            return;
        }
        printWriter.print(text);
        printWriter.print("mAbandoned=");
        boolean flag35 = this.mAbandoned;
        printWriter.print(flag35);
        printWriter.print(" mReset=");
        boolean flag36 = this.mReset;
        printWriter.println(flag36);
    }

    public void forceLoad() {
        this.onForceLoad();
    }

    public android.content.Context getContext() {
        return this.mContext;
    }

    public int getId() {
        return this.mId;
    }

    public boolean isAbandoned() {
        return this.mAbandoned;
    }

    public boolean isReset() {
        return this.mReset;
    }

    public boolean isStarted() {
        return this.mStarted;
    }

    public void onAbandon() {

    }

    public boolean onCancelLoad() {
        return false;
    }

    public void onContentChanged() {
        boolean flag = this.mStarted;
        if (!flag) {
            this.mContentChanged = true;
            return;
        }
        this.forceLoad();
    }

    public void onForceLoad() {

    }

    public void onReset() {

    }

    public void onStartLoading() {

    }

    public void onStopLoading() {

    }

    public void registerListener(int value, androidx.loader.content.Loader$OnLoadCompleteListener onLoadCompleteListener) {
        androidx.loader.content.Loader$OnLoadCompleteListener onLoadCompleteListener2 = this.mListener;
        if (onLoadCompleteListener2 != null) {
            IllegalStateException illegalStateException = new IllegalStateException("There is already a listener registered");
            throw illegalStateException;
        }
        this.mListener = onLoadCompleteListener;
        this.mId = value;
    }

    public void registerOnLoadCanceledListener(androidx.loader.content.Loader$OnLoadCanceledListener onLoadCanceledListener) {
        androidx.loader.content.Loader$OnLoadCanceledListener onLoadCanceledListener2 = this.mOnLoadCanceledListener;
        if (onLoadCanceledListener2 != null) {
            IllegalStateException illegalStateException = new IllegalStateException("There is already a listener registered");
            throw illegalStateException;
        }
        this.mOnLoadCanceledListener = onLoadCanceledListener;
    }

    public void reset() {
        this.onReset();
        this.mReset = true;
        this.mStarted = false;
        this.mAbandoned = false;
        this.mContentChanged = false;
        this.mProcessingChange = false;
    }

    public void rollbackContentChanged() {
        boolean flag = this.mProcessingChange;
        if (!flag) {
            return;
        }
        this.onContentChanged();
    }

    public final void startLoading() {
        this.mStarted = true;
        this.mReset = false;
        this.mAbandoned = false;
        this.onStartLoading();
    }

    public void stopLoading() {
        this.mStarted = false;
        this.onStopLoading();
    }

    public boolean takeContentChanged() {
        boolean flag = this.mContentChanged;
        this.mContentChanged = false;
        boolean flag2 = this.mProcessingChange;
        boolean flag3 = (flag2 | flag);
        this.mProcessingChange = flag3;
        return flag;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(64);
        androidx.core.util.DebugUtils.buildShortClassTag((Object) this, stringBuilder);
        stringBuilder.append(" id=");
        int value = this.mId;
        stringBuilder.append(value);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public void unregisterListener(androidx.loader.content.Loader$OnLoadCompleteListener onLoadCompleteListener) {
        androidx.loader.content.Loader$OnLoadCompleteListener onLoadCompleteListener2 = this.mListener;
        if (onLoadCompleteListener2 == null) {
            IllegalStateException illegalStateException = new IllegalStateException("No listener register");
            throw illegalStateException;
        }
        if (onLoadCompleteListener2 != onLoadCompleteListener) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Attempting to unregister the wrong listener");
            throw illegalArgumentException;
        }
        this.mListener = null;
    }

    public void unregisterOnLoadCanceledListener(androidx.loader.content.Loader$OnLoadCanceledListener onLoadCanceledListener) {
        androidx.loader.content.Loader$OnLoadCanceledListener onLoadCanceledListener2 = this.mOnLoadCanceledListener;
        if (onLoadCanceledListener2 == null) {
            IllegalStateException illegalStateException = new IllegalStateException("No listener register");
            throw illegalStateException;
        }
        if (onLoadCanceledListener2 != onLoadCanceledListener) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Attempting to unregister the wrong listener");
            throw illegalArgumentException;
        }
        this.mOnLoadCanceledListener = null;
    }
}
