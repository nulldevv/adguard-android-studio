package com.squareup.wire;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.squareup.wire.OneOf.a;
import p047E6.C0482d;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.squareup.wire.o, reason: use source file name */
/* JADX INFO: compiled from: OneOf.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000*\u0010\b\u0000\u0010\u0002 \u0001*\b\u0012\u0004\u0012\u00028\u00010\u0001*\u0004\b\u0001\u0010\u00032\u00020\u0004:\u0001\nB\u0017\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u0004\u0018\u00018\u0002\"\u0004\b\u0002\u0010\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"Lcom/squareup/wire/o;", "Lcom/squareup/wire/o$a;", "K", "T", "", Action.KEY_ATTRIBUTE, "value", "<init>", "(Lcom/squareup/wire/o$a;Ljava/lang/Object;)V", "X", "a", "(Lcom/squareup/wire/o$a;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/squareup/wire/o$a;", "getKey", "()Lcom/squareup/wire/o$a;", "b", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class OneOf<K extends a<T>, T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final K key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final T value;

    /* JADX INFO: renamed from: com.squareup.wire.o$a */
    /* JADX INFO: compiled from: OneOf.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0004\u0010\fR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0019"}, m34209d2 = {"Lcom/squareup/wire/o$a;", "T", "", "", "a", "I", "e", "()I", "tag", "Lcom/squareup/wire/q;", "b", "Lcom/squareup/wire/q;", "()Lcom/squareup/wire/q;", "adapter", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "declaredName", "", DateTokenConverter.CONVERTER_KEY, "Z", "()Z", "redacted", "jsonName", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class a<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int tag;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final AbstractC7871q<T> adapter;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String declaredName;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean redacted;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String jsonName;

        /* JADX INFO: renamed from: a */
        public final AbstractC7871q<T> m26119a() {
            return this.adapter;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDeclaredName() {
            return this.declaredName;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getJsonName() {
            return this.jsonName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getRedacted() {
            return this.redacted;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getTag() {
            return this.tag;
        }
    }

    public OneOf(K key, T t10) {
        Intrinsics3.m34267g(key, "key");
        this.key = key;
        this.value = t10;
    }

    /* JADX INFO: renamed from: a */
    public final <X> X m26118a(a<X> key) {
        Intrinsics3.m34267g(key, "key");
        if (Intrinsics3.m34262b(this.key, key)) {
            return this.value;
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneOf)) {
            return false;
        }
        OneOf oneOf = (OneOf) other;
        return Intrinsics3.m34262b(this.key, oneOf.key) && Intrinsics3.m34262b(this.value, oneOf.value);
    }

    public int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        T t10 = this.value;
        return iHashCode + (t10 == null ? 0 : t10.hashCode());
    }

    public String toString() {
        AbstractC7871q<T> abstractC7871qM26119a = this.key.m26119a();
        return this.key.getDeclaredName() + '=' + ((Intrinsics3.m34262b(abstractC7871qM26119a, AbstractC7871q.STRING) || Intrinsics3.m34262b(abstractC7871qM26119a, AbstractC7871q.STRING_VALUE)) ? C0482d.m2954f(String.valueOf(this.value)) : String.valueOf(this.value));
    }
}
