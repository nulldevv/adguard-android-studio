.class public final Lo2/a0$x0;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingsCatalog.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/a0;->E()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "Lo2/z0;",
        "Landroid/content/Context;",
        "Lt7/a<",
        "+",
        "Le7/E;",
        ">;",
        "Lo2/O$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "Lo2/z0;",
        "<anonymous parameter 0>",
        "Landroid/content/Context;",
        "context",
        "Lkotlin/Function0;",
        "Le7/E;",
        "onValueWritten",
        "Lo2/O$a;",
        "a",
        "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/a0;


# direct methods
.method public constructor <init>(Lo2/a0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/a0$x0;->e:Lo2/a0;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/z0;",
            "Landroid/content/Context;",
            "Lt7/a<",
            "Le7/E;",
            ">;)",
            "Lo2/O$a;"
        }
    .end annotation

    .line 1
    const-string v0, "<anonymous parameter 0>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "context"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lo2/a0$x0;->e:Lo2/a0;

    .line 12
    .line 13
    invoke-static {v0}, Lo2/a0;->i(Lo2/a0;)Ly/c;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object p1, p0, Lo2/a0$x0;->e:Lo2/a0;

    .line 18
    .line 19
    invoke-static {p1}, Lo2/a0;->n(Lo2/a0;)LY0/c;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iget-object p1, p0, Lo2/a0$x0;->e:Lo2/a0;

    .line 24
    .line 25
    invoke-static {p1}, Lo2/a0;->m(Lo2/a0;)Lw3/f;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    move-object v1, p2

    .line 30
    move-object v5, p3

    .line 31
    invoke-static/range {v0 .. v5}, Lo2/a0;->e(Lo2/a0;Landroid/content/Context;Ly/c;LY0/c;Lw3/f;Lt7/a;)Lo2/O$a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo2/z0;

    .line 2
    .line 3
    check-cast p2, Landroid/content/Context;

    .line 4
    .line 5
    check-cast p3, Lt7/a;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lo2/a0$x0;->a(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
