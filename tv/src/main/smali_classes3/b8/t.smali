.class public final Lb8/t;
.super Ljava/lang/Object;
.source "ChannelFlow.kt"

# interfaces
.implements Lr6/d;
.implements Lt6/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lr6/d<",
        "TT;>;",
        "Lt6/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0002\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001d\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ \u0010\r\u001a\u00020\u000c2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\nH\u0016\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0018"
    }
    d2 = {
        "Lb8/t;",
        "T",
        "Lr6/d;",
        "Lt6/e;",
        "Lkotlinx/coroutines/internal/CoroutineStackFrame;",
        "uCont",
        "Lr6/g;",
        "context",
        "<init>",
        "(Lr6/d;Lr6/g;)V",
        "Lm6/o;",
        "result",
        "Lm6/E;",
        "resumeWith",
        "(Ljava/lang/Object;)V",
        "e",
        "Lr6/d;",
        "i",
        "Lr6/g;",
        "getContext",
        "()Lr6/g;",
        "getCallerFrame",
        "()Lt6/e;",
        "callerFrame",
        "kotlinx-coroutines-core"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field public final e:Lr6/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr6/d<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final i:Lr6/g;


# direct methods
.method public constructor <init>(Lr6/d;Lr6/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr6/d<",
            "-TT;>;",
            "Lr6/g;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb8/t;->e:Lr6/d;

    .line 5
    .line 6
    iput-object p2, p0, Lb8/t;->i:Lr6/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getCallerFrame()Lt6/e;
    .locals 2

    .line 1
    iget-object v0, p0, Lb8/t;->e:Lr6/d;

    .line 2
    .line 3
    instance-of v1, v0, Lt6/e;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lt6/e;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public getContext()Lr6/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/t;->i:Lr6/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/t;->e:Lr6/d;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lr6/d;->resumeWith(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
