.class public final Lo2/a0$G1;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingsCatalog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/a0;->a0(Lo2/z0;Landroid/content/Context;LY0/c;)Lo2/O$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Ly4/b;",
        "Landroid/view/View;",
        "Lj5/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Ly4/b;",
        "dialog",
        "Landroid/view/View;",
        "noteView",
        "Lj5/b;",
        "a",
        "(Ly4/b;Landroid/view/View;)Lj5/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/z0;


# direct methods
.method public constructor <init>(Lo2/z0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/a0$G1;->e:Lo2/z0;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Ly4/b;Landroid/view/View;)Lj5/b;
    .locals 3

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "noteView"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lj5/b;

    .line 12
    .line 13
    new-instance v1, Lo2/a0$G1$a;

    .line 14
    .line 15
    iget-object v2, p0, Lo2/a0$G1;->e:Lo2/z0;

    .line 16
    .line 17
    invoke-direct {v1, p1, v2}, Lo2/a0$G1$a;-><init>(Ly4/b;Lo2/z0;)V

    .line 18
    .line 19
    .line 20
    const-string p1, "configureRouting"

    .line 21
    .line 22
    invoke-static {p1, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    filled-new-array {p1}, [Le7/n;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-direct {v0, p2, p1}, Lj5/b;-><init>(Landroid/view/View;[Le7/n;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly4/b;

    .line 2
    .line 3
    check-cast p2, Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lo2/a0$G1;->a(Ly4/b;Landroid/view/View;)Lj5/b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
