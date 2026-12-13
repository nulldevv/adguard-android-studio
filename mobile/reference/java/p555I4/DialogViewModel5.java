package p555I4;

import p005A4.DialogInflater;
import p025C4.SettingsBundle2;
import p555I4.DialogViewModel3;
import p555I4.DialogViewModel4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: I4.f, reason: use source file name */
/* JADX INFO: compiled from: DialogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0003*\b\b\u0002\u0010\u0006*\u00020\u0005*\u0014\b\u0003\u0010\b*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00072\u00020\tB+\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u0012\u0006\u0010\f\u001a\u00028\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00030\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\f\u001a\u00028\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00030\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, m34209d2 = {"LI4/f;", "LC4/j;", "S", "LA4/u;", "T", "LI4/d;", "E", "LI4/e;", "R", "", "Lkotlin/reflect/KClass;", "dialogConfiguredEventClass", "dialogCreatedEvent", "dialogCreatedEventType", "<init>", "(Lkotlin/reflect/KClass;LI4/e;Lkotlin/reflect/KClass;)V", "a", "Lkotlin/reflect/KClass;", "()Lkotlin/reflect/KClass;", "b", "LI4/e;", "()LI4/e;", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DialogViewModel5<S extends SettingsBundle2, T extends DialogInflater<S>, E extends DialogViewModel3, R extends DialogViewModel4<S, T>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final KClass<E> dialogConfiguredEventClass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final R dialogCreatedEvent;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final KClass<R> dialogCreatedEventType;

    public DialogViewModel5(KClass<E> dialogConfiguredEventClass, R dialogCreatedEvent, KClass<R> dialogCreatedEventType) {
        Intrinsics3.m34267g(dialogConfiguredEventClass, "dialogConfiguredEventClass");
        Intrinsics3.m34267g(dialogCreatedEvent, "dialogCreatedEvent");
        Intrinsics3.m34267g(dialogCreatedEventType, "dialogCreatedEventType");
        this.dialogConfiguredEventClass = dialogConfiguredEventClass;
        this.dialogCreatedEvent = dialogCreatedEvent;
        this.dialogCreatedEventType = dialogCreatedEventType;
    }

    /* JADX INFO: renamed from: a */
    public final KClass<E> m6290a() {
        return this.dialogConfiguredEventClass;
    }

    /* JADX INFO: renamed from: b */
    public final R m6291b() {
        return this.dialogCreatedEvent;
    }

    /* JADX INFO: renamed from: c */
    public final KClass<R> m6292c() {
        return this.dialogCreatedEventType;
    }
}
