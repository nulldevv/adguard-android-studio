.class public final Lo2/H;
.super LN4/q;
.source "GenericRows.kt"

# interfaces
.implements Lo2/D0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/q<",
        "Lo2/H;",
        ">;",
        "Lo2/D0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0012\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0008\u0002\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\u001a\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "Lo2/H;",
        "LN4/q;",
        "Lo2/D0;",
        "Lo2/y0;",
        "descriptor",
        "Lo2/z0;",
        "host",
        "Lo2/t0$e;",
        "behavior",
        "Lo2/s0;",
        "snapshot",
        "LC5/a;",
        "",
        "stateHolder",
        "<init>",
        "(Lo2/y0;Lo2/z0;Lo2/t0$e;Lo2/s0;LC5/a;)V",
        "g",
        "Lo2/y0;",
        "b",
        "()Lo2/y0;",
        "h",
        "Lo2/z0;",
        "i",
        "Lo2/t0$e;",
        "j",
        "Lo2/s0;",
        "a",
        "()Lo2/s0;",
        "k",
        "LC5/a;",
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

.field public final i:Lo2/t0$e;

.field public final j:Lo2/s0;

.field public final k:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo2/y0;Lo2/z0;Lo2/t0$e;Lo2/s0;LC5/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/y0;",
            "Lo2/z0;",
            "Lo2/t0$e;",
            "Lo2/s0;",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "host"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "behavior"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "snapshot"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "stateHolder"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lo2/H$a;

    move-object v1, v0

    move-object v2, p2

    move-object v3, p1

    move-object v4, p4

    move-object v5, p3

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Lo2/H$a;-><init>(Lo2/z0;Lo2/y0;Lo2/s0;Lo2/t0$e;LC5/a;)V

    .line 4
    invoke-virtual {p1}, Lo2/y0;->e()Lo2/A0;

    move-result-object v1

    invoke-static {v1}, Lo2/I;->f(Lo2/A0;)Lkotlin/jvm/functions/Function1;

    move-result-object v4

    .line 5
    new-instance v5, Lo2/H$b;

    invoke-direct {v5, p2, p1, p5}, Lo2/H$b;-><init>(Lo2/z0;Lo2/y0;LC5/a;)V

    const/16 v7, 0x12

    const/4 v8, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, v0

    .line 6
    invoke-direct/range {v1 .. v8}, LN4/q;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 7
    iput-object p1, p0, Lo2/H;->g:Lo2/y0;

    .line 8
    iput-object p2, p0, Lo2/H;->h:Lo2/z0;

    .line 9
    iput-object p3, p0, Lo2/H;->i:Lo2/t0$e;

    .line 10
    iput-object p4, p0, Lo2/H;->j:Lo2/s0;

    .line 11
    iput-object p5, p0, Lo2/H;->k:LC5/a;

    return-void
.end method

.method public synthetic constructor <init>(Lo2/y0;Lo2/z0;Lo2/t0$e;Lo2/s0;LC5/a;ILkotlin/jvm/internal/h;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    .line 1
    new-instance p5, LC5/a;

    invoke-virtual {p4}, Lo2/s0;->e()Ljava/lang/Boolean;

    move-result-object p6

    sget-object p7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p6, p7}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p6

    invoke-static {p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p6

    invoke-direct {p5, p6}, LC5/a;-><init>(Ljava/lang/Object;)V

    :cond_0
    move-object v5, p5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-direct/range {v0 .. v5}, Lo2/H;-><init>(Lo2/y0;Lo2/z0;Lo2/t0$e;Lo2/s0;LC5/a;)V

    return-void
.end method

.method public static final synthetic i(Lo2/H;)LC5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/H;->k:LC5/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Lo2/s0;
    .locals 1

    .line 1
    iget-object v0, p0, Lo2/H;->j:Lo2/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Lo2/y0;
    .locals 1

    .line 1
    iget-object v0, p0, Lo2/H;->g:Lo2/y0;

    .line 2
    .line 3
    return-object v0
.end method
