package androidx.loader.content;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.core.util.TimeUtils;
import androidx.loader.content.AsyncTaskLoader$LoadTask;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.Executor;

public abstract class AsyncTaskLoader extends Loader {
    static final boolean DEBUG = false;
    static final String TAG = "AsyncTaskLoader";
    volatile AsyncTaskLoader$LoadTask mCancellingTask;
    private final Executor mExecutor;
    Handler mHandler;
    long mLastLoadCompleteTime = -10000L;
    volatile AsyncTaskLoader$LoadTask mTask;
    long mUpdateThrottle;

    public AsyncTaskLoader(Context context) {
        this(context, ModernAsyncTask.THREAD_POOL_EXECUTOR);
    }

    private AsyncTaskLoader(Context context, Executor mExecutor) {
        super(context);
        this.mExecutor = mExecutor;
    }

    public void cancelLoadInBackground() {
    }

    public void dispatchOnCancelled(AsyncTaskLoader$LoadTask loadTask, Object value) {
        this.onCanceled(value);
        if (this.mCancellingTask == loadTask) {
            this.rollbackContentChanged();
            this.mLastLoadCompleteTime = SystemClock.uptimeMillis();
            this.mCancellingTask = null;
            this.deliverCancellation();
            this.executePendingTask();
        }
    }

    public void dispatchOnLoadComplete(AsyncTaskLoader$LoadTask loadTask, Object value) {
        if (this.mTask != loadTask) {
            this.dispatchOnCancelled(loadTask, value);
        } else if (this.isAbandoned()) {
            this.onCanceled(value);
        } else {
            this.commitContentChanged();
            this.mLastLoadCompleteTime = SystemClock.uptimeMillis();
            this.mTask = null;
            this.deliverResult(value);
        }
    }

    public void dump(String text, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strings) {
        super.dump(text, fileDescriptor, printWriter, strings);
        if (this.mTask != null) {
            printWriter.print(text);
            printWriter.print("mTask=");
            printWriter.print(this.mTask);
            printWriter.print(" waiting=");
            printWriter.println(this.mTask.waiting);
        }

        if (this.mCancellingTask != null) {
            printWriter.print(text);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.mCancellingTask);
            printWriter.print(" waiting=");
            printWriter.println(this.mCancellingTask.waiting);
        }

        if (this.mUpdateThrottle != 0L) {
            printWriter.print(text);
            printWriter.print("mUpdateThrottle=");
            TimeUtils.formatDuration(this.mUpdateThrottle, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            TimeUtils.formatDuration(this.mLastLoadCompleteTime, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    public void executePendingTask() {
        if (this.mCancellingTask == null && this.mTask != null) {
            if (this.mTask.waiting) {
                this.mTask.waiting = false;
                this.mHandler.removeCallbacks(this.mTask);
            }

            if (this.mUpdateThrottle > 0L && SystemClock.uptimeMillis() < this.mLastLoadCompleteTime + this.mUpdateThrottle) {
                this.mTask.waiting = true;
                this.mHandler.postAtTime(this.mTask, this.mLastLoadCompleteTime + this.mUpdateThrottle);
                return;
            }

            this.mTask.executeOnExecutor(this.mExecutor, null);
        }
    }

    public boolean isLoadInBackgroundCanceled() {
        boolean flag = this.mCancellingTask != null;

        return flag;
    }

    public abstract Object loadInBackground();

    public boolean onCancelLoad() {
        if (this.mTask != null) {
            if (!super.mStarted) {
                super.mContentChanged = true;
            }

            if (this.mCancellingTask != null) {
                if (this.mTask.waiting) {
                    this.mTask.waiting = false;
                    this.mHandler.removeCallbacks(this.mTask);
                }

                this.mTask = null;
                return false;
            } else if (this.mTask.waiting) {
                this.mTask.waiting = false;
                this.mHandler.removeCallbacks(this.mTask);
                this.mTask = null;
                return false;
            } else {
                boolean flag = this.mTask.cancel(false);
                if (flag) {
                    this.mCancellingTask = this.mTask;
                    this.cancelLoadInBackground();
                }

                this.mTask = null;
                return flag;
            }
        } else {
            return false;
        }
    }

    public void onCanceled(Object value) {
    }

    public void onForceLoad() {
        super.onForceLoad();
        this.cancelLoad();
        this.mTask = new AsyncTaskLoader$LoadTask(this);
        this.executePendingTask();
    }

    public Object onLoadInBackground() {
        return this.loadInBackground();
    }

    public void setUpdateThrottle(long mUpdateThrottle) {
        this.mUpdateThrottle = mUpdateThrottle;
        if (mUpdateThrottle != 0L) {
            this.mHandler = new Handler();
        }
    }

    public void waitForLoader() {
        AsyncTaskLoader$LoadTask mTask = this.mTask;
        if (mTask != null) {
            mTask.waitForLoader();
        }
    }
}
