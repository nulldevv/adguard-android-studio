package p023C2;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C2.b, reason: use source file name */
/* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m34209d2 = {"LC2/b;", "", "<init>", "()V", "a", "b", "c", "LC2/b$a;", "LC2/b$b;", "LC2/b$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class LocaleSwitchAssistant2 {

    /* JADX INFO: renamed from: C2.b$a, reason: from toString */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"LC2/b$a;", "LC2/b;", "", "code", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ClearedToSystem extends LocaleSwitchAssistant2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClearedToSystem(String code) {
            super(null);
            Intrinsics3.m34267g(code, "code");
            this.code = code;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ClearedToSystem) && Intrinsics3.m34262b(this.code, ((ClearedToSystem) other).code);
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return "ClearedToSystem(code=" + this.code + ")";
        }
    }

    /* JADX INFO: renamed from: C2.b$b, reason: from toString */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"LC2/b$b;", "LC2/b;", "", "code", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class StoredLanguage extends LocaleSwitchAssistant2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoredLanguage(String code) {
            super(null);
            Intrinsics3.m34267g(code, "code");
            this.code = code;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StoredLanguage) && Intrinsics3.m34262b(this.code, ((StoredLanguage) other).code);
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return "StoredLanguage(code=" + this.code + ")";
        }
    }

    /* JADX INFO: renamed from: C2.b$c */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LC2/b$c;", "LC2/b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends LocaleSwitchAssistant2 {

        /* JADX INFO: renamed from: a */
        public static final c f684a = new c();

        public c() {
            super(null);
        }
    }

    public LocaleSwitchAssistant2() {
    }

    public /* synthetic */ LocaleSwitchAssistant2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
