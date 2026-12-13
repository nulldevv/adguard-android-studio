package p538y3;

import java.util.Locale;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: y3.e, reason: use source file name */
/* JADX INFO: compiled from: Commons.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0003\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u001b\u0010\t\u001a\u00020\u00058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\n"}, m34209d2 = {"", "prefix", "value", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "LC3/a;", "a", "Le7/g;", "()LC3/a;", "ConExtLog", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Commons5 {

    /* JADX INFO: renamed from: a */
    public static final Lazy5 f42049a = LazyJVM.m27662b(a.f42050e);

    /* JADX INFO: renamed from: y3.e$a */
    /* JADX INFO: compiled from: Commons.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LC3/a;", "a", "()LC3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<AsyncLoggerDecorator> {

        /* JADX INFO: renamed from: e */
        public static final a f42050e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsyncLoggerDecorator invoke() {
            return new AsyncLoggerDecorator(LoggerFactory.f756a.m1214a("kit.extension.context"));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AsyncLoggerDecorator m40369a() {
        return (AsyncLoggerDecorator) f42049a.getValue();
    }

    /* JADX INFO: renamed from: b */
    public static final String m40370b(String str, String value) {
        Intrinsics3.m34267g(value, "value");
        if (str != null) {
            String str2 = str + "_" + value;
            if (str2 != null) {
                value = str2;
            }
        }
        Locale US = Locale.US;
        Intrinsics3.m34266f(US, "US");
        String lowerCase = value.toLowerCase(US);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
