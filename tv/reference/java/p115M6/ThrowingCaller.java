package p115M6;

import androidx.core.app.NotificationCompat;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M6.i, reason: use source file name */
/* JADX INFO: compiled from: ThrowingCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"LM6/i;", "LM6/e;", "", "<init>", "()V", "", "args", "", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "b", "()Ljava/lang/Void;", "member", "", "Ljava/lang/reflect/Type;", "a", "()Ljava/util/List;", "parameterTypes", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ThrowingCaller implements Caller2 {

    /* JADX INFO: renamed from: a */
    public static final ThrowingCaller f3500a = new ThrowingCaller();

    @Override // p115M6.Caller2
    /* JADX INFO: renamed from: a */
    public List<Type> mo4199a() {
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: b */
    public Void m4227b() {
        return null;
    }

    @Override // p115M6.Caller2
    public Object call(Object[] args) {
        Intrinsics.m19859f(args, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // p115M6.Caller2
    public /* bridge */ /* synthetic */ Member getMember() {
        return (Member) m4227b();
    }

    @Override // p115M6.Caller2
    public Type getReturnType() {
        Class TYPE = Void.TYPE;
        Intrinsics.m19858e(TYPE, "TYPE");
        return TYPE;
    }
}
