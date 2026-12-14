package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$2 implements Runnable {
    final androidx.appcompat.app.AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$2(androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl) {
        this.this$0 = appCompatDelegateImpl;
    }

    public void run() {
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        int value = appCompatDelegateImpl.mInvalidatePanelMenuFeatures;
        int value2 = (value & 1);
        if (value2 == 0) {
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl2 = this.this$0;
            int value3 = appCompatDelegateImpl2.mInvalidatePanelMenuFeatures;
            int value4 = (value3 & 4096);
            if (value4 == 0) {
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl3 = this.this$0;
                appCompatDelegateImpl3.mInvalidatePanelMenuPosted = false;
                appCompatDelegateImpl3.mInvalidatePanelMenuFeatures = 0;
                return;
            }
            appCompatDelegateImpl2.doInvalidatePanelMenu(108);
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl4 = this.this$0;
            appCompatDelegateImpl4.mInvalidatePanelMenuPosted = false;
            appCompatDelegateImpl4.mInvalidatePanelMenuFeatures = 0;
            return;
        }
        appCompatDelegateImpl.doInvalidatePanelMenu(0);
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl5 = this.this$0;
        int value5 = appCompatDelegateImpl5.mInvalidatePanelMenuFeatures;
        int value6 = (value5 & 4096);
        if (value6 == 0) {
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl6 = this.this$0;
            appCompatDelegateImpl6.mInvalidatePanelMenuPosted = false;
            appCompatDelegateImpl6.mInvalidatePanelMenuFeatures = 0;
            return;
        }
        appCompatDelegateImpl5.doInvalidatePanelMenu(108);
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl7 = this.this$0;
        appCompatDelegateImpl7.mInvalidatePanelMenuPosted = false;
        appCompatDelegateImpl7.mInvalidatePanelMenuFeatures = 0;
    }
}
