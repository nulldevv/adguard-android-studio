.class public final Lo2/a0$x1$a;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/a0$x1;->a(Ly4/b;Landroid/view/View;)Lj5/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:Ly/c;

.field public final synthetic j:Lo2/a0;

.field public final synthetic k:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/View;Ly/c;Lo2/a0;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ly/c;",
            "Lo2/a0;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/a0$x1$a;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/a0$x1$a;->i:Ly/c;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/a0$x1$a;->j:Lo2/a0;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/a0$x1$a;->k:Lt7/a;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/a0$x1$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lo2/a0$x1$a;->e:Landroid/view/View;

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static {v0, v3, v1, v2}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 3
    sget-object v0, Lo2/o;->a:Lo2/o;

    invoke-virtual {v0}, Lo2/o;->b()Lm3/L;

    move-result-object v0

    new-instance v1, Lo2/a0$x1$a$a;

    iget-object v2, p0, Lo2/a0$x1$a;->i:Ly/c;

    iget-object v3, p0, Lo2/a0$x1$a;->j:Lo2/a0;

    iget-object v4, p0, Lo2/a0$x1$a;->k:Lt7/a;

    invoke-direct {v1, v2, v3, v4}, Lo2/a0$x1$a$a;-><init>(Ly/c;Lo2/a0;Lt7/a;)V

    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    return-void
.end method
