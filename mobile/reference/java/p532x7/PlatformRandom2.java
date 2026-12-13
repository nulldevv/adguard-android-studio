package p532x7;

import java.util.Random;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x7.b, reason: use source file name */
/* JADX INFO: compiled from: PlatformRandom.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m34209d2 = {"Lx7/b;", "Lx7/a;", "<init>", "()V", "x7/b$a", "j", "Lx7/b$a;", "implStorage", "Ljava/util/Random;", "h", "()Ljava/util/Random;", "impl", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PlatformRandom2 extends PlatformRandom {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final a implStorage = new a();

    /* JADX INFO: renamed from: x7.b$a */
    /* JADX INFO: compiled from: PlatformRandom.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"x7/b$a", "Ljava/lang/ThreadLocal;", "Ljava/util/Random;", "a", "()Ljava/util/Random;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // p532x7.PlatformRandom
    /* JADX INFO: renamed from: h */
    public Random mo40000h() {
        Random random = this.implStorage.get();
        Intrinsics3.m34266f(random, "get(...)");
        return random;
    }
}
