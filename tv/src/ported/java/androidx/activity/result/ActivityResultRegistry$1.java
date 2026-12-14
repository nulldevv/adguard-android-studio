package androidx.activity.result;

/** ActivityResultRegistry.java */
class ActivityResultRegistry$1 implements androidx.lifecycle.LifecycleEventObserver {
    final androidx.activity.result.ActivityResultRegistry this$0;
    final androidx.activity.result.ActivityResultCallback val$callback;
    final androidx.activity.result.contract.ActivityResultContract val$contract;
    final String val$key;

    public ActivityResultRegistry$1(androidx.activity.result.ActivityResultRegistry activityResultRegistry, String text, androidx.activity.result.ActivityResultCallback activityResultCallback, androidx.activity.result.contract.ActivityResultContract activityResultContract) {
        this.this$0 = activityResultRegistry;
        this.val$key = text;
        this.val$callback = activityResultCallback;
        this.val$contract = activityResultContract;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_START;
        boolean flag = event2.equals((Object) event);
        if (!flag) {
            androidx.lifecycle.Lifecycle$Event event3 = androidx.lifecycle.Lifecycle$Event.ON_STOP;
            boolean flag2 = event3.equals((Object) event);
            if (!flag2) {
                androidx.lifecycle.Lifecycle$Event event4 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                boolean flag3 = event4.equals((Object) event);
                if (!flag3) {
                    return;
                }
                androidx.activity.result.ActivityResultRegistry activityResultRegistry = this.this$0;
                String text = this.val$key;
                activityResultRegistry.unregister(text);
                return;
            }
            androidx.activity.result.ActivityResultRegistry activityResultRegistry2 = this.this$0;
            java.util.Map map = activityResultRegistry2.mKeyToCallback;
            String text2 = this.val$key;
            map.remove((Object) text2);
            return;
        }
        androidx.activity.result.ActivityResultRegistry activityResultRegistry3 = this.this$0;
        java.util.Map map2 = activityResultRegistry3.mKeyToCallback;
        String text3 = this.val$key;
        androidx.activity.result.ActivityResultCallback activityResultCallback = this.val$callback;
        androidx.activity.result.contract.ActivityResultContract activityResultContract = this.val$contract;
        androidx.activity.result.ActivityResultRegistry$CallbackAndContract callbackAndContract = new androidx.activity.result.ActivityResultRegistry$CallbackAndContract(activityResultCallback, activityResultContract);
        map2.put((Object) text3, (Object) callbackAndContract);
        androidx.activity.result.ActivityResultRegistry activityResultRegistry4 = this.this$0;
        java.util.Map map3 = activityResultRegistry4.mParsedPendingResults;
        String text4 = this.val$key;
        boolean flag4 = map3.containsKey((Object) text4);
        if (!flag4) {
            androidx.activity.result.ActivityResultRegistry activityResultRegistry5 = this.this$0;
            android.os.Bundle bundle = activityResultRegistry5.mPendingResults;
            String text5 = this.val$key;
            android.os.Parcelable parcelable = bundle.getParcelable(text5);
            androidx.activity.result.ActivityResult activityResult = (androidx.activity.result.ActivityResult) parcelable;
            if (activityResult == null) {
                return;
            }
            androidx.activity.result.ActivityResultRegistry activityResultRegistry6 = this.this$0;
            android.os.Bundle bundle2 = activityResultRegistry6.mPendingResults;
            String text6 = this.val$key;
            bundle2.remove(text6);
            androidx.activity.result.ActivityResultCallback activityResultCallback2 = this.val$callback;
            androidx.activity.result.contract.ActivityResultContract activityResultContract2 = this.val$contract;
            int value = activityResult.getResultCode();
            android.content.Intent intent = activityResult.getData();
            Object object = activityResultContract2.parseResult(value, intent);
            activityResultCallback2.onActivityResult(object);
            return;
        }
        androidx.activity.result.ActivityResultRegistry activityResultRegistry7 = this.this$0;
        java.util.Map map4 = activityResultRegistry7.mParsedPendingResults;
        String text7 = this.val$key;
        Object object2 = map4.get((Object) text7);
        androidx.activity.result.ActivityResultRegistry activityResultRegistry8 = this.this$0;
        java.util.Map map5 = activityResultRegistry8.mParsedPendingResults;
        String text8 = this.val$key;
        map5.remove((Object) text8);
        androidx.activity.result.ActivityResultCallback activityResultCallback3 = this.val$callback;
        activityResultCallback3.onActivityResult(object2);
        androidx.activity.result.ActivityResultRegistry activityResultRegistry9 = this.this$0;
        android.os.Bundle bundle3 = activityResultRegistry9.mPendingResults;
        String text9 = this.val$key;
        android.os.Parcelable parcelable2 = bundle3.getParcelable(text9);
        androidx.activity.result.ActivityResult activityResult2 = (androidx.activity.result.ActivityResult) parcelable2;
        if (activityResult2 == null) {
            return;
        }
        androidx.activity.result.ActivityResultRegistry activityResultRegistry10 = this.this$0;
        android.os.Bundle bundle4 = activityResultRegistry10.mPendingResults;
        String text10 = this.val$key;
        bundle4.remove(text10);
        androidx.activity.result.ActivityResultCallback activityResultCallback4 = this.val$callback;
        androidx.activity.result.contract.ActivityResultContract activityResultContract3 = this.val$contract;
        int value2 = activityResult2.getResultCode();
        android.content.Intent intent2 = activityResult2.getData();
        Object object3 = activityResultContract3.parseResult(value2, intent2);
        activityResultCallback4.onActivityResult(object3);
    }
}
