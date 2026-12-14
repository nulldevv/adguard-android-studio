package Z5;

/** Exceptions.java */
public final class b {
    private b() {}

    public static RuntimeException a(Throwable throwable) {
        RuntimeException runtimeException = h6.a.d(throwable);
        throw runtimeException;
    }

    public static void b(Throwable throwable) {
        boolean flag = throwable instanceof VirtualMachineError;
        if (flag) {
            VirtualMachineError virtualMachineError = (VirtualMachineError) throwable;
            throw virtualMachineError;
        }
        boolean flag2 = throwable instanceof ThreadDeath;
        if (flag2) {
            ThreadDeath threadDeath = (ThreadDeath) throwable;
            throw threadDeath;
        }
        boolean flag3 = throwable instanceof LinkageError;
        if (flag3) {
            LinkageError linkageError = (LinkageError) throwable;
            throw linkageError;
        }
    }
}
