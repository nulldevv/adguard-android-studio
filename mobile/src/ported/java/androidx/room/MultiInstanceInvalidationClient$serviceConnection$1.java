package androidx.room;

/** MultiInstanceInvalidationClient.kt */
public final class MultiInstanceInvalidationClient$serviceConnection$1 implements android.content.ServiceConnection {
    final androidx.room.MultiInstanceInvalidationClient this$0;

    public MultiInstanceInvalidationClient$serviceConnection$1(androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient) {
        this.this$0 = multiInstanceInvalidationClient;
    }

    public void onServiceConnected(android.content.ComponentName name, android.os.IBinder service) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) service, "service");
        androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.this$0;
        androidx.room.IMultiInstanceInvalidationService iMultiInstanceInvalidationService = androidx.room.IMultiInstanceInvalidationService$Stub.asInterface(service);
        multiInstanceInvalidationClient.setService(iMultiInstanceInvalidationService);
        androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient2 = this.this$0;
        java.util.concurrent.Executor executor = multiInstanceInvalidationClient2.getExecutor();
        androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient3 = this.this$0;
        Runnable runnable = multiInstanceInvalidationClient3.getSetUpRunnable();
        executor.execute(runnable);
    }

    public void onServiceDisconnected(android.content.ComponentName name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.this$0;
        java.util.concurrent.Executor executor = multiInstanceInvalidationClient.getExecutor();
        androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient2 = this.this$0;
        Runnable runnable = multiInstanceInvalidationClient2.getRemoveObserverRunnable();
        executor.execute(runnable);
        androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient3 = this.this$0;
        multiInstanceInvalidationClient3.setService((androidx.room.IMultiInstanceInvalidationService) null);
    }
}
