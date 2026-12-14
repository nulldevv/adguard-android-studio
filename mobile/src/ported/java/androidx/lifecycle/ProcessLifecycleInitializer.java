package androidx.lifecycle;

/** ProcessLifecycleInitializer.kt */
public final class ProcessLifecycleInitializer implements androidx.startup.Initializer {
    public ProcessLifecycleInitializer() {}

    public androidx.lifecycle.LifecycleOwner createTyped(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        androidx.startup.AppInitializer appInitializer = androidx.startup.AppInitializer.getInstance(context);
        kotlin.jvm.internal.p.f((Object) appInitializer, "getInstance(context)");
        Class type = androidx.lifecycle.ProcessLifecycleInitializer.class;
        boolean flag = appInitializer.isEagerlyInitialized(type);
        if (!flag) {
            String text = "ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name=\'androidx.lifecycle.ProcessLifecycleInitializer\'\n                   android:value=\'androidx.startup\' />\n               under InitializationProvider in your AndroidManifest.xml".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        androidx.lifecycle.LifecycleDispatcher.init(context);
        androidx.lifecycle.ProcessLifecycleOwner$Companion companion = androidx.lifecycle.ProcessLifecycleOwner.Companion;
        companion.init$lifecycle_process_release(context);
        return companion.get();
    }

    public Object create(android.content.Context context) {
        androidx.lifecycle.LifecycleOwner lifecycleOwner = this.createTyped(context);
        return lifecycleOwner;
    }

    public java.util.List dependencies() {
        return f7.q.m();
    }
}
