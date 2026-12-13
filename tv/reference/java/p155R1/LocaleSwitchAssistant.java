package p155R1;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R1.a, reason: use source file name */
/* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m19802d2 = {"LR1/a;", "", "<init>", "()V", "a", "b", "c", "LR1/a$a;", "LR1/a$b;", "LR1/a$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class LocaleSwitchAssistant {

    /* JADX INFO: renamed from: R1.a$a, reason: from toString */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m19802d2 = {"LR1/a$a;", "LR1/a;", "", "code", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ClearedToSystem extends LocaleSwitchAssistant {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClearedToSystem(String code) {
            super(null);
            Intrinsics.m19859f(code, "code");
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
            return (other instanceof ClearedToSystem) && Intrinsics.m19854a(this.code, ((ClearedToSystem) other).code);
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return "ClearedToSystem(code=" + this.code + ")";
        }
    }

    /* JADX INFO: renamed from: R1.a$b, reason: from toString */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m19802d2 = {"LR1/a$b;", "LR1/a;", "", "code", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class StoredLanguage extends LocaleSwitchAssistant {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoredLanguage(String code) {
            super(null);
            Intrinsics.m19859f(code, "code");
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
            return (other instanceof StoredLanguage) && Intrinsics.m19854a(this.code, ((StoredLanguage) other).code);
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return "StoredLanguage(code=" + this.code + ")";
        }
    }

    /* JADX INFO: renamed from: R1.a$c */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LR1/a$c;", "LR1/a;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends LocaleSwitchAssistant {

        /* JADX INFO: renamed from: a */
        public static final c f5034a = new c();

        public c() {
            super(null);
        }
    }

    public LocaleSwitchAssistant() {
    }

    public /* synthetic */ LocaleSwitchAssistant(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
