package p098J7;

import ch.qos.logback.core.joran.action.Action;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;

/* JADX INFO: renamed from: J7.f, reason: use source file name */
/* JADX INFO: compiled from: ClassKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum ClassKind {
    CLASS(Action.CLASS_ATTRIBUTE),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final String codeRepresentation;

    ClassKind(String str) {
        this.codeRepresentation = str;
    }

    public final boolean isSingleton() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
