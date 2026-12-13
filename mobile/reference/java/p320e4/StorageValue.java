package p320e4;

import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: e4.e, reason: use source file name */
/* JADX INFO: compiled from: StorageValue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0005\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\b\t¨\u0006\n"}, m34209d2 = {"Le4/e;", "T", "", "<init>", "()V", "a", "()Ljava/lang/Object;", "b", "Le4/e$a;", "Le4/e$b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class StorageValue<T> {

    /* JADX INFO: renamed from: e4.e$a */
    /* JADX INFO: compiled from: StorageValue.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Le4/e$a;", "Le4/e;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class a extends StorageValue {

        /* JADX INFO: renamed from: a */
        public static final a f31209a = new a();

        public a() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 1121681840;
        }

        public String toString() {
            return "Unavailable";
        }
    }

    /* JADX INFO: renamed from: e4.e$b */
    /* JADX INFO: compiled from: StorageValue.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00018\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Le4/e$b;", "T", "Le4/e;", "data", "<init>", "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b<T> extends StorageValue<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final T data;

        public b(T t10) {
            super(null);
            this.data = t10;
        }

        /* JADX INFO: renamed from: b */
        public final T m27613b() {
            return this.data;
        }
    }

    public StorageValue() {
    }

    /* JADX INFO: renamed from: a */
    public final T m27612a() {
        if (this instanceof b) {
            return (T) ((b) this).m27613b();
        }
        if (this instanceof a) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ StorageValue(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
