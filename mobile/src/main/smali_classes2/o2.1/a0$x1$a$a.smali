.class public final Lo2/a0$x1$a$a;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/a0$x1$a;->invoke()V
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
    iput-object p1, p0, Lo2/a0$x1$a$a;->e:Ly/c;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/a0$x1$a$a;->i:Lo2/a0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/a0$x1$a$a;->j:Lt7/a;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/a0$x1$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lo2/a0$x1$a$a;->e:Ly/c;

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Ly/c;->L6(Z)V

    .line 3
    iget-object v0, p0, Lo2/a0$x1$a$a;->i:Lo2/a0;

    invoke-static {v0}, Lo2/a0;->o(Lo2/a0;)Lm3/N;

    move-result-object v0

    invoke-interface {v0}, Lm3/N;->a()Lm3/L;

    move-result-object v0

    new-instance v1, Lo2/a0$x1$a$a$a;

    iget-object v2, p0, Lo2/a0$x1$a$a;->j:Lt7/a;

    invoke-direct {v1, v2}, Lo2/a0$x1$a$a$a;-><init>(Lt7/a;)V

    invoke-static {v0, v1}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    return-void
.end method
