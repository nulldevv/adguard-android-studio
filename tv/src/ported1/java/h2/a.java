package h2;

/** R8$$SyntheticClass */
public final class a implements com.adguard.corelibs.logger.NativeLogger.Facade {
    public final Class a;

    public a(Class type) {
        this.a = type;
    }

    public final void log(com.adguard.corelibs.logger.NativeLoggerLogLevel nativeLoggerLogLevel, String text, Object[] array) {
        Class type = this.a;
        com.adguard.corelibs.logger.NativeLogger.a(type, nativeLoggerLogLevel, text, array);
    }
}
