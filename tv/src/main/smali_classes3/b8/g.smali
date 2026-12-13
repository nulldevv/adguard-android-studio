.class public final Lb8/g;
.super Lb8/f;
.source "ChannelFlow.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lb8/f<",
        "TT;TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ-\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0010H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0015"
    }
    d2 = {
        "Lb8/g;",
        "T",
        "Lb8/f;",
        "La8/e;",
        "flow",
        "Lr6/g;",
        "context",
        "",
        "capacity",
        "LZ7/a;",
        "onBufferOverflow",
        "<init>",
        "(La8/e;Lr6/g;ILZ7/a;)V",
        "Lb8/d;",
        "f",
        "(Lr6/g;ILZ7/a;)Lb8/d;",
        "La8/f;",
        "collector",
        "Lm6/E;",
        "m",
        "(La8/f;Lr6/d;)Ljava/lang/Object;",
        "kotlinx-coroutines-core"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(La8/e;Lr6/g;ILZ7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La8/e<",
            "+TT;>;",
            "Lr6/g;",
            "I",
            "LZ7/a;",
            ")V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lb8/f;-><init>(La8/e;Lr6/g;ILZ7/a;)V

    return-void
.end method

.method public synthetic constructor <init>(La8/e;Lr6/g;ILZ7/a;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    .line 1
    sget-object p2, Lr6/h;->e:Lr6/h;

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    const/4 p3, -0x3

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    .line 2
    sget-object p4, LZ7/a;->SUSPEND:LZ7/a;

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lb8/g;-><init>(La8/e;Lr6/g;ILZ7/a;)V

    return-void
.end method


# virtual methods
.method public f(Lr6/g;ILZ7/a;)Lb8/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr6/g;",
            "I",
            "LZ7/a;",
            ")",
            "Lb8/d<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lb8/g;

    .line 2
    .line 3
    iget-object v1, p0, Lb8/f;->k:La8/e;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p2, p3}, Lb8/g;-><init>(La8/e;Lr6/g;ILZ7/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public m(La8/f;Lr6/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La8/f<",
            "-TT;>;",
            "Lr6/d<",
            "-",
            "Lm6/E;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb8/f;->k:La8/e;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, La8/e;->collect(La8/f;Lr6/d;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {}, Ls6/b;->d()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    if-ne p1, p2, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 15
    .line 16
    return-object p1
.end method
