package p510I3;

import p013B3.DialogInflater;
import p510I3.DialogViewModel3;
import p510I3.DialogViewModel4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: I3.f, reason: use source file name */
/* JADX INFO: compiled from: DialogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0003*\b\b\u0002\u0010\u0006*\u00020\u0005*\u0014\b\u0003\u0010\b*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00072\u00020\u0001B+\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\t\u0012\u0006\u0010\u000b\u001a\u00028\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00030\t¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u000b\u001a\u00028\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00030\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, m19802d2 = {"LI3/f;", "", "S", "LB3/n;", "T", "LI3/d;", "E", "LI3/e;", "R", "Lkotlin/reflect/KClass;", "dialogConfiguredEventClass", "dialogCreatedEvent", "dialogCreatedEventType", "<init>", "(Lkotlin/reflect/KClass;LI3/e;Lkotlin/reflect/KClass;)V", "a", "Lkotlin/reflect/KClass;", "()Lkotlin/reflect/KClass;", "b", "LI3/e;", "()LI3/e;", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DialogViewModel5<S, T extends DialogInflater<S>, E extends DialogViewModel3, R extends DialogViewModel4<S, T>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final KClass<E> dialogConfiguredEventClass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final R dialogCreatedEvent;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final KClass<R> dialogCreatedEventType;

    public DialogViewModel5(KClass<E> dialogConfiguredEventClass, R dialogCreatedEvent, KClass<R> dialogCreatedEventType) {
        Intrinsics.m19859f(dialogConfiguredEventClass, "dialogConfiguredEventClass");
        Intrinsics.m19859f(dialogCreatedEvent, "dialogCreatedEvent");
        Intrinsics.m19859f(dialogCreatedEventType, "dialogCreatedEventType");
        this.dialogConfiguredEventClass = dialogConfiguredEventClass;
        this.dialogCreatedEvent = dialogCreatedEvent;
        this.dialogCreatedEventType = dialogCreatedEventType;
    }

    /* JADX INFO: renamed from: a */
    public final KClass<E> m2416a() {
        return this.dialogConfiguredEventClass;
    }

    /* JADX INFO: renamed from: b */
    public final R m2417b() {
        return this.dialogCreatedEvent;
    }

    /* JADX INFO: renamed from: c */
    public final KClass<R> m2418c() {
        return this.dialogCreatedEventType;
    }
}
