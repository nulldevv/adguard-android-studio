package androidx.loader.content;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.loader.content.ModernAsyncTask$AsyncTaskResult;

/** ModernAsyncTask.java */
class ModernAsyncTask$InternalHandler extends Handler {
    public ModernAsyncTask$InternalHandler() {
        super(Looper.getMainLooper());
    }

    public void handleMessage(Message message) {
        ModernAsyncTask$AsyncTaskResult asyncTaskResult = (ModernAsyncTask$AsyncTaskResult)message.obj;
        int number = message.what;
        if (number != 1) {
            if (number == 2) {
                asyncTaskResult.mTask.onProgressUpdate(asyncTaskResult.mData);
            }
        } else {
            asyncTaskResult.mTask.finish(asyncTaskResult.mData[0]);
        }
    }
}
