.class public final Lo2/B;
.super LN4/v;
.source "GenericRows.kt"

# interfaces
.implements Lo2/D0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lo2/B;",
        ">;",
        "Lo2/D0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lo2/B;",
        "LN4/v;",
        "Lo2/D0;",
        "Lo2/y0;",
        "descriptor",
        "Lo2/z0;",
        "host",
        "Lo2/t0$c;",
        "bodyAction",
        "Lo2/s0;",
        "snapshot",
        "<init>",
        "(Lo2/y0;Lo2/z0;Lo2/t0$c;Lo2/s0;)V",
        "g",
        "Lo2/y0;",
        "b",
        "()Lo2/y0;",
        "h",
        "Lo2/z0;",
        "i",
        "Lo2/t0$c;",
        "j",
        "Lo2/s0;",
        "a",
        "()Lo2/s0;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:Lo2/y0;

.field public final h:Lo2/z0;

.field public final i:Lo2/t0$c;

.field public final j:Lo2/s0;


# direct methods
.method public constructor <init>(Lo2/y0;Lo2/z0;Lo2/t0$c;Lo2/s0;)V
    .locals 9

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "host"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "bodyAction"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "snapshot"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v2, Lo2/B$a;

    .line 22
    .line 23
    invoke-direct {v2, p2, p1, p4, p3}, Lo2/B$a;-><init>(Lo2/z0;Lo2/y0;Lo2/s0;Lo2/t0$c;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lo2/y0;->e()Lo2/A0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lo2/I;->f(Lo2/A0;)Lkotlin/jvm/functions/Function1;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-static {p4}, Lo2/I;->e(Lo2/s0;)Lkotlin/jvm/functions/Function1;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    const/16 v7, 0x12

    .line 39
    .line 40
    const/4 v8, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v6, 0x0

    .line 43
    move-object v1, p0

    .line 44
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lo2/B;->g:Lo2/y0;

    .line 48
    .line 49
    iput-object p2, p0, Lo2/B;->h:Lo2/z0;

    .line 50
    .line 51
    iput-object p3, p0, Lo2/B;->i:Lo2/t0$c;

    .line 52
    .line 53
    iput-object p4, p0, Lo2/B;->j:Lo2/s0;

    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public a()Lo2/s0;
    .locals 1

    .line 1
    iget-object v0, p0, Lo2/B;->j:Lo2/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Lo2/y0;
    .locals 1

    .line 1
    iget-object v0, p0, Lo2/B;->g:Lo2/y0;

    .line 2
    .line 3
    return-object v0
.end method
