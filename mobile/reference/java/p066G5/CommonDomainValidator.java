package p066G5;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G5.a, reason: use source file name */
/* JADX INFO: compiled from: CommonDomainValidator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m34209d2 = {"LG5/a;", "LG5/c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface CommonDomainValidator extends DomainValidator {

    /* JADX INFO: renamed from: G5.a$a */
    /* JADX INFO: compiled from: CommonDomainValidator.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static String m3760a(CommonDomainValidator commonDomainValidator, DomainValidator receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            return "^(?:\\*\\.|[\\p{L}\\p{N}](?:[\\p{L}\\p{N}-]{0,61}[\\p{L}\\p{N}])?\\.)*(?:xn--[\\p{L}\\p{N}-]{0,58}[\\p{L}\\p{N}]|[\\p{L}]{2,})$";
        }
    }
}
