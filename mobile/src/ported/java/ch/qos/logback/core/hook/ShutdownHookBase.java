package ch.qos.logback.core.hook;

public abstract class ShutdownHookBase extends ch.qos.logback.core.spi.ContextAwareBase implements ch.qos.logback.core.hook.ShutdownHook {
    public ShutdownHookBase() {
        super();
    }

    public void stop() {
        this.addInfo("Logback context being closed via shutdown hook");
        ch.qos.logback.core.Context context = this.getContext();
        boolean flag = context instanceof ch.qos.logback.core.ContextBase;
        if (!flag) {
            return;
        }
        ch.qos.logback.core.ContextBase contextBase = (ch.qos.logback.core.ContextBase) context;
        contextBase.stop();
    }
}
