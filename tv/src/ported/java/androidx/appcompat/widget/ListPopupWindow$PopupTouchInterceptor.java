package androidx.appcompat.widget;

/** ListPopupWindow.java */
class ListPopupWindow$PopupTouchInterceptor implements android.view.View.OnTouchListener {
    final androidx.appcompat.widget.ListPopupWindow this$0;

    public ListPopupWindow$PopupTouchInterceptor(androidx.appcompat.widget.ListPopupWindow listPopupWindow) {
        this.this$0 = listPopupWindow;
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        int value = motionEvent.getAction();
        float value2 = motionEvent.getX();
        int value3 = (int) value2;
        float value4 = motionEvent.getY();
        int value5 = (int) value4;
        if (value != 0) {
            if (value != 1) {
                return false;
            }
            androidx.appcompat.widget.ListPopupWindow listPopupWindow = this.this$0;
            android.os.Handler handler = listPopupWindow.mHandler;
            androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable resizePopupRunnable = listPopupWindow.mResizePopupRunnable;
            handler.removeCallbacks((Runnable) resizePopupRunnable);
            return false;
        }
        androidx.appcompat.widget.ListPopupWindow listPopupWindow2 = this.this$0;
        android.widget.PopupWindow popupWindow = listPopupWindow2.mPopup;
        if (popupWindow == null) {
            if (value != 1) {
                return false;
            }
            androidx.appcompat.widget.ListPopupWindow listPopupWindow3 = this.this$0;
            android.os.Handler handler2 = listPopupWindow3.mHandler;
            androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable resizePopupRunnable2 = listPopupWindow3.mResizePopupRunnable;
            handler2.removeCallbacks((Runnable) resizePopupRunnable2);
            return false;
        }
        boolean flag = popupWindow.isShowing();
        if (!flag) {
            if (value != 1) {
                return false;
            }
            androidx.appcompat.widget.ListPopupWindow listPopupWindow4 = this.this$0;
            android.os.Handler handler3 = listPopupWindow4.mHandler;
            androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable resizePopupRunnable3 = listPopupWindow4.mResizePopupRunnable;
            handler3.removeCallbacks((Runnable) resizePopupRunnable3);
            return false;
        }
        if (value3 < 0) {
            if (value != 1) {
                return false;
            }
            androidx.appcompat.widget.ListPopupWindow listPopupWindow5 = this.this$0;
            android.os.Handler handler4 = listPopupWindow5.mHandler;
            androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable resizePopupRunnable4 = listPopupWindow5.mResizePopupRunnable;
            handler4.removeCallbacks((Runnable) resizePopupRunnable4);
            return false;
        }
        androidx.appcompat.widget.ListPopupWindow listPopupWindow6 = this.this$0;
        android.widget.PopupWindow popupWindow2 = listPopupWindow6.mPopup;
        int value6 = popupWindow2.getWidth();
        if (value3 >= value6) {
            if (value != 1) {
                return false;
            }
            androidx.appcompat.widget.ListPopupWindow listPopupWindow7 = this.this$0;
            android.os.Handler handler5 = listPopupWindow7.mHandler;
            androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable resizePopupRunnable5 = listPopupWindow7.mResizePopupRunnable;
            handler5.removeCallbacks((Runnable) resizePopupRunnable5);
            return false;
        }
        if (value5 < 0) {
            if (value != 1) {
                return false;
            }
            androidx.appcompat.widget.ListPopupWindow listPopupWindow8 = this.this$0;
            android.os.Handler handler6 = listPopupWindow8.mHandler;
            androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable resizePopupRunnable6 = listPopupWindow8.mResizePopupRunnable;
            handler6.removeCallbacks((Runnable) resizePopupRunnable6);
            return false;
        }
        androidx.appcompat.widget.ListPopupWindow listPopupWindow9 = this.this$0;
        android.widget.PopupWindow popupWindow3 = listPopupWindow9.mPopup;
        int value7 = popupWindow3.getHeight();
        if (value5 >= value7) {
            if (value != 1) {
                return false;
            }
            androidx.appcompat.widget.ListPopupWindow listPopupWindow10 = this.this$0;
            android.os.Handler handler7 = listPopupWindow10.mHandler;
            androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable resizePopupRunnable7 = listPopupWindow10.mResizePopupRunnable;
            handler7.removeCallbacks((Runnable) resizePopupRunnable7);
            return false;
        }
        androidx.appcompat.widget.ListPopupWindow listPopupWindow11 = this.this$0;
        android.os.Handler handler8 = listPopupWindow11.mHandler;
        androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable resizePopupRunnable8 = listPopupWindow11.mResizePopupRunnable;
        handler8.postDelayed((Runnable) resizePopupRunnable8, 250L);
        return false;
    }
}
