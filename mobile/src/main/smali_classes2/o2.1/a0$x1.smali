.class public final Lo2/a0$x1;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingsCatalog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/a0;->F(Landroid/content/Context;Ly/c;LY0/c;Lw3/f;Lt7/a;)Lo2/O$a;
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
        "<anonymous parameter 0>",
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
.field public final synthetic e:Ly/c;

.field public final synthetic i:Lo2/a0;

.field public final synthetic j:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ly/c;Lo2/a0;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/c;",
            "Lo2/a0;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/a0$x1;->e:Ly/c;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/a0$x1;->i:Lo2/a0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/a0$x1;->j:Lt7/a;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Ly4/b;Landroid/view/View;)Lj5/b;
    .locals 4

    .line 1
    const-string v0, "<anonymous parameter 0>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "noteView"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p1, Lj5/b;

    .line 12
    .line 13
    new-instance v0, Lo2/a0$x1$a;

    .line 14
    .line 15
    iget-object v1, p0, Lo2/a0$x1;->e:Ly/c;

    .line 16
    .line 17
    iget-object v2, p0, Lo2/a0$x1;->i:Lo2/a0;

    .line 18
    .line 19
    iget-object v3, p0, Lo2/a0$x1;->j:Lt7/a;

    .line 20
    .line 21
    invoke-direct {v0, p2, v1, v2, v3}, Lo2/a0$x1$a;-><init>(Landroid/view/View;Ly/c;Lo2/a0;Lt7/a;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "enableDns"

    .line 25
    .line 26
    invoke-static {v1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    filled-new-array {v0}, [Le7/n;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-direct {p1, p2, v0}, Lj5/b;-><init>(Landroid/view/View;[Le7/n;)V

    .line 35
    .line 36
    .line 37
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lo2/a0$x1;->a(Ly4/b;Landroid/view/View;)Lj5/b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
