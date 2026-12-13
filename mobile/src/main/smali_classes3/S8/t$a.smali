.class public final LS8/t$a;
.super Ljava/lang/Object;
.source "SharedFlow.kt"

# interfaces
.implements LP8/U;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS8/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\u0008\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\u0008\u00030\u00028\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00088\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "LS8/t$a;",
        "LP8/U;",
        "LS8/t;",
        "flow",
        "",
        "index",
        "",
        "value",
        "Lj7/d;",
        "Le7/E;",
        "cont",
        "<init>",
        "(LS8/t;JLjava/lang/Object;Lj7/d;)V",
        "dispose",
        "()V",
        "e",
        "LS8/t;",
        "i",
        "J",
        "j",
        "Ljava/lang/Object;",
        "k",
        "Lj7/d;",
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
.field public final e:LS8/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS8/t<",
            "*>;"
        }
    .end annotation
.end field

.field public i:J

.field public final j:Ljava/lang/Object;

.field public final k:Lj7/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj7/d<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS8/t;JLjava/lang/Object;Lj7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS8/t<",
            "*>;J",
            "Ljava/lang/Object;",
            "Lj7/d<",
            "-",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS8/t$a;->e:LS8/t;

    .line 5
    .line 6
    iput-wide p2, p0, LS8/t$a;->i:J

    .line 7
    .line 8
    iput-object p4, p0, LS8/t$a;->j:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p5, p0, LS8/t$a;->k:Lj7/d;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LS8/t$a;->e:LS8/t;

    .line 2
    .line 3
    invoke-static {v0, p0}, LS8/t;->k(LS8/t;LS8/t$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
