package androidx.work;

/** DirectExecutor.kt */
public enum DirectExecutor implements java.util.concurrent.Executor {
    INSTANCE;

    public void execute(Runnable command) {
        kotlin.jvm.internal.p.g((Object) command, "command");
        command.run();
    }

    public String toString() {
        return "DirectExecutor";
    }
}
