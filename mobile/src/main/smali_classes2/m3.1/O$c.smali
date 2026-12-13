.class public final Lm3/O$c;
.super Ljava/lang/Object;
.source "ThrottleDebouncer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm3/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u0001B1\u0012\u0010\u0008\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\n\u0010\u000c\"\u0004\u0008\r\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000f\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0010\u001a\u0004\u0008\u0013\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u0015\u001a\u0004\u0008\u0012\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Lm3/O$c;",
        "",
        "Lkotlin/Function0;",
        "Le7/E;",
        "block",
        "Lm3/O$b;",
        "input",
        "window",
        "<init>",
        "(Lt7/a;Lm3/O$b;Lm3/O$b;)V",
        "a",
        "Lt7/a;",
        "()Lt7/a;",
        "e",
        "(Lt7/a;)V",
        "b",
        "Lm3/O$b;",
        "()Lm3/O$b;",
        "c",
        "d",
        "",
        "Z",
        "()Z",
        "f",
        "(Z)V",
        "started",
        "concurrency_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public a:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lm3/O$b;

.field public final c:Lm3/O$b;

.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 6

    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v5}, Lm3/O$c;-><init>(Lt7/a;Lm3/O$b;Lm3/O$b;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Lt7/a;Lm3/O$b;Lm3/O$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lm3/O$b;",
            "Lm3/O$b;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lm3/O$c;->a:Lt7/a;

    .line 4
    iput-object p2, p0, Lm3/O$c;->b:Lm3/O$b;

    .line 5
    iput-object p3, p0, Lm3/O$c;->c:Lm3/O$b;

    return-void
.end method

.method public synthetic constructor <init>(Lt7/a;Lm3/O$b;Lm3/O$b;ILkotlin/jvm/internal/h;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move-object p3, v0

    .line 6
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lm3/O$c;-><init>(Lt7/a;Lm3/O$b;Lm3/O$b;)V

    return-void
.end method


# virtual methods
.method public final a()Lt7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lm3/O$c;->a:Lt7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lm3/O$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lm3/O$c;->b:Lm3/O$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lm3/O$c;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public final d()Lm3/O$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lm3/O$c;->c:Lm3/O$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e(Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm3/O$c;->a:Lt7/a;

    .line 2
    .line 3
    return-void
.end method

.method public final f(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lm3/O$c;->d:Z

    .line 2
    .line 3
    return-void
.end method
