package androidx.lifecycle;

import androidx.lifecycle.Lifecycle$Event;
import kotlin.jvm.internal.p;

@kotlin.Metadata(
    d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0004\u0010\u000e\u00a8\u0006\u000f"},
    d2 = {"Landroidx/lifecycle/CompositeGeneratedAdaptersObserver;", "Landroidx/lifecycle/LifecycleEventObserver;", "", "Landroidx/lifecycle/GeneratedAdapter;", "generatedAdapters", "<init>", "([Landroidx/lifecycle/GeneratedAdapter;)V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "event", "Le7/E;", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "[Landroidx/lifecycle/GeneratedAdapter;", "lifecycle-common"},
    k = 1,
    mv = {1, 8, 0}
)
public final class CompositeGeneratedAdaptersObserver implements LifecycleEventObserver {
    private final GeneratedAdapter[] generatedAdapters;

    public CompositeGeneratedAdaptersObserver(GeneratedAdapter[] generatedAdapters2) {
        p.g(generatedAdapters2, "generatedAdapters");
        this.generatedAdapters = generatedAdapters2;
    }

    public void onStateChanged(LifecycleOwner source, Lifecycle$Event event) {
        p.g(source, "source");
        p.g(event, "event");
        MethodCallsLogger methodCallsLogger = new MethodCallsLogger();
        GeneratedAdapter[] generatedAdapters = this.generatedAdapters;
        int number = generatedAdapters.length;
        byte octet = 0;

        for (int index = 0; index < number; index++) {
            generatedAdapters[index].callMethods(source, event, false, methodCallsLogger);
        }

        generatedAdapters = this.generatedAdapters;
        number = generatedAdapters.length;

        for (int index2 = octet; index2 < number; index2++) {
            generatedAdapters[index2].callMethods(source, event, true, methodCallsLogger);
        }
    }
}
