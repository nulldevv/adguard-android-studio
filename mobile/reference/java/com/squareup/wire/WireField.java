package com.squareup.wire;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: com.squareup.wire.A, reason: use source file name */
/* JADX INFO: compiled from: WireField.kt */
/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.FIELD})
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0012R\u0011\u0010\b\u001a\u00020\u00078\u0006¢\u0006\u0006\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\n\u001a\u00020\t8\u0006¢\u0006\u0006\u001a\u0004\b\n\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0012R\u0011\u0010\f\u001a\u00020\u00048\u0006¢\u0006\u0006\u001a\u0004\b\f\u0010\u0012R\u0011\u0010\r\u001a\u00020\u00048\u0006¢\u0006\u0006\u001a\u0004\b\r\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0016"}, m34209d2 = {"Lcom/squareup/wire/A;", "", "", "tag", "", "keyAdapter", "adapter", "Lcom/squareup/wire/A$a;", "label", "", "redacted", "declaredName", "jsonName", "oneofName", "schemaIndex", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/squareup/wire/A$a;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "()I", "()Ljava/lang/String;", "()Lcom/squareup/wire/A$a;", "()Z", "a", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
@Retention(RetentionPolicy.RUNTIME)
public @interface WireField {

    /* JADX INFO: renamed from: com.squareup.wire.A$a */
    /* JADX INFO: compiled from: WireField.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0005\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0011\u0010\b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/squareup/wire/A$a;", "", "<init>", "(Ljava/lang/String;I)V", "", "isRepeated", "()Z", "isPacked", "isOneOf", "REQUIRED", "OPTIONAL", "REPEATED", "ONE_OF", "PACKED", "OMIT_IDENTITY", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        REQUIRED,
        OPTIONAL,
        REPEATED,
        ONE_OF,
        PACKED,
        OMIT_IDENTITY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public final boolean isOneOf() {
            return this == ONE_OF;
        }

        public final boolean isPacked() {
            return this == PACKED;
        }

        public final boolean isRepeated() {
            return this == REPEATED || this == PACKED;
        }
    }

    String adapter();

    String declaredName() default "";

    String jsonName() default "";

    String keyAdapter() default "";

    a label() default a.OPTIONAL;

    String oneofName() default "";

    boolean redacted() default false;

    int schemaIndex() default -1;

    int tag();
}
