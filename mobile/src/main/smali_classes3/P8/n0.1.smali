.class public interface abstract LP8/n0;
.super Ljava/lang/Object;
.source "Job.kt"

# interfaces
.implements Lj7/g$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP8/n0$a;,
        LP8/n0$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008f\u0018\u0000 &2\u00020\u0001:\u0001\'J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\'\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J!\u0010\u000b\u001a\u00020\n2\u0010\u0008\u0002\u0010\t\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\'\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\nH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J)\u0010\u0019\u001a\u00020\u00182\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H&\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ=\u0010\u001d\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u00062\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H\'\u00a2\u0006\u0004\u0008\u001d\u0010\u001eR\u001c\u0010#\u001a\u0004\u0018\u00010\u00008&X\u00a7\u0004\u00a2\u0006\u000c\u0012\u0004\u0008!\u0010\"\u001a\u0004\u0008\u001f\u0010 R\u0014\u0010%\u001a\u00020\u00068&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010\u0008\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006("
    }
    d2 = {
        "LP8/n0;",
        "Lj7/g$b;",
        "Ljava/util/concurrent/CancellationException;",
        "Lkotlinx/coroutines/CancellationException;",
        "D",
        "()Ljava/util/concurrent/CancellationException;",
        "",
        "start",
        "()Z",
        "cause",
        "Le7/E;",
        "i",
        "(Ljava/util/concurrent/CancellationException;)V",
        "LP8/t;",
        "child",
        "LP8/r;",
        "l0",
        "(LP8/t;)LP8/r;",
        "p0",
        "(Lj7/d;)Ljava/lang/Object;",
        "Lkotlin/Function1;",
        "",
        "Lkotlinx/coroutines/CompletionHandler;",
        "handler",
        "LP8/U;",
        "X",
        "(Lkotlin/jvm/functions/Function1;)LP8/U;",
        "onCancelling",
        "invokeImmediately",
        "v",
        "(ZZLkotlin/jvm/functions/Function1;)LP8/U;",
        "getParent",
        "()LP8/n0;",
        "getParent$annotations",
        "()V",
        "parent",
        "f",
        "isActive",
        "d",
        "b",
        "kotlinx-coroutines-core"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# static fields
.field public static final d:LP8/n0$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LP8/n0$b;->e:LP8/n0$b;

    .line 2
    .line 3
    sput-object v0, LP8/n0;->d:LP8/n0$b;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract D()Ljava/util/concurrent/CancellationException;
.end method

.method public abstract X(Lkotlin/jvm/functions/Function1;)LP8/U;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Throwable;",
            "Le7/E;",
            ">;)",
            "LP8/U;"
        }
    .end annotation
.end method

.method public abstract f()Z
.end method

.method public abstract getParent()LP8/n0;
.end method

.method public abstract i(Ljava/util/concurrent/CancellationException;)V
.end method

.method public abstract l0(LP8/t;)LP8/r;
.end method

.method public abstract p0(Lj7/d;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj7/d<",
            "-",
            "Le7/E;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract start()Z
.end method

.method public abstract v(ZZLkotlin/jvm/functions/Function1;)LP8/U;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Throwable;",
            "Le7/E;",
            ">;)",
            "LP8/U;"
        }
    .end annotation
.end method
