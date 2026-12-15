package lowered.F2;

/** Logger.kt (F2.n) */
public abstract class Logger {

    /** a(Ljava/lang/String;)V */
    public abstract void a(String message);

    /** b(LB6/a;)V */
    public abstract void b(Object messageGetter);

    /** c(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void c(String message, Object throwable);

    /** d()Z */
    public abstract boolean isDebugEnabled();

    /** debug(Ljava/lang/String;)V */
    public abstract void debug(String message);

    /** debug(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void debug2(String message, Object arg2);

    /** e(LB6/a;)V */
    public abstract void e(Object messageGetter);

    /** error(Ljava/lang/String;)V */
    public abstract void error(String message);

    /** error(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void error2(String message, Object arg2);

    /** f()Ljava/lang/String; */
    public abstract String getLabel();

    /** i(Ljava/lang/String;)V */
    public abstract void i(String message);

    /** info(Ljava/lang/String;)V */
    public abstract void info(String message);

    /** info(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void info2(String message, Object arg2);

    /** k(LB6/a;)V */
    public abstract void k(Object messageGetter);

    /** l(Ljava/lang/String;)V */
    public abstract void l(String message);

    /** n(Ljava/lang/Throwable;LB6/a;)V */
    public abstract void n(Object throwable, Object messageGetter);

    /** trace(Ljava/lang/String;)V */
    public abstract void trace(String message);

    /** warn(Ljava/lang/String;)V */
    public abstract void warn(String message);

    /** warn(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public abstract void warn2(String message, Object arg2);
}
