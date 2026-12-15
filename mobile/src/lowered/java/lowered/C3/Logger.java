package lowered.C3;

/** Logger.kt (C3.n) */
public abstract class Logger {

    /** a(Ljava/lang/String;)V */
    public abstract void a(String message);

    /** b(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void b(String message, Object throwable);

    /** c()Z */
    public abstract boolean isDebugEnabled();

    /** d(Lt7/a;)V */
    public abstract void d(Object messageGetter);

    /** debug(Ljava/lang/String;)V */
    public abstract void debug(String message);

    /** debug(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void debug2(String message, Object arg2);

    /** e(Lt7/a;)V */
    public abstract void e(Object messageGetter);

    /** error(Ljava/lang/String;)V */
    public abstract void error(String message);

    /** error(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void error2(String message, Object arg2);

    /** f()Ljava/lang/String; */
    public abstract String getLabel();

    /** g(Ljava/lang/Throwable;Lt7/a;)V */
    public abstract void g(Object throwable, Object messageGetter);

    /** info(Ljava/lang/String;)V */
    public abstract void info(String message);

    /** info(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void info2(String message, Object arg2);

    /** j(Ljava/lang/String;)V */
    public abstract void j(String message);

    /** k(Lt7/a;)V */
    public abstract void k(Object messageGetter);

    /** m(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void m(String message, Object throwable);

    /** n(Ljava/lang/String;)V */
    public abstract void n(String message);

    /** o(Lt7/a;)V */
    public abstract void o(Object messageGetter);

    /** trace(Ljava/lang/String;)V */
    public abstract void trace(String message);

    /** warn(Ljava/lang/String;)V */
    public abstract void warn(String message);

    /** warn(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void warn2(String message, Object arg2);
}
