.class public final Lm3/O$a;
.super Ljava/lang/Object;
.source "ThrottleDebouncer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm3/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0002\u0018\u00002\u00020\u0001B5\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000c\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u000f\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0016\u001a\u0004\u0008\u0013\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lm3/O$a;",
        "",
        "Lm3/H;",
        "cancelled",
        "Lm3/O$b;",
        "timer",
        "",
        "debounce",
        "Lm3/O$c;",
        "launch",
        "<init>",
        "(Lm3/H;Lm3/O$b;ZLm3/O$c;)V",
        "a",
        "Lm3/H;",
        "()Lm3/H;",
        "b",
        "Lm3/O$b;",
        "d",
        "()Lm3/O$b;",
        "c",
        "Z",
        "()Z",
        "Lm3/O$c;",
        "()Lm3/O$c;",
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
.field public final a:Lm3/H;

.field public final b:Lm3/O$b;

.field public final c:Z

.field public final d:Lm3/O$c;


# direct methods
.method public constructor <init>()V
    .locals 7

    const/16 v5, 0xf

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v6}, Lm3/O$a;-><init>(Lm3/H;Lm3/O$b;ZLm3/O$c;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Lm3/H;Lm3/O$b;ZLm3/O$c;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lm3/O$a;->a:Lm3/H;

    .line 4
    iput-object p2, p0, Lm3/O$a;->b:Lm3/O$b;

    .line 5
    iput-boolean p3, p0, Lm3/O$a;->c:Z

    .line 6
    iput-object p4, p0, Lm3/O$a;->d:Lm3/O$c;

    return-void
.end method

.method public synthetic constructor <init>(Lm3/H;Lm3/O$b;ZLm3/O$c;ILkotlin/jvm/internal/h;)V
    .locals 1

    and-int/lit8 p6, p5, 0x1

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    const/4 p3, 0x0

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    move-object p4, v0

    .line 7
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Lm3/O$a;-><init>(Lm3/H;Lm3/O$b;ZLm3/O$c;)V

    return-void
.end method


# virtual methods
.method public final a()Lm3/H;
    .locals 1

    .line 1
    iget-object v0, p0, Lm3/O$a;->a:Lm3/H;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lm3/O$a;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public final c()Lm3/O$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lm3/O$a;->d:Lm3/O$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Lm3/O$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lm3/O$a;->b:Lm3/O$b;

    .line 2
    .line 3
    return-object v0
.end method
