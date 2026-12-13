.class public final Lo2/O$s;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingActions.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O;->l(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/c;Ly4/b;Lt7/a;Landroid/content/Context;)V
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
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "T",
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
.field public final synthetic e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "TT;",
            "Lo2/O$e;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final synthetic j:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Ly4/b;

.field public final synthetic l:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic m:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lt7/a;Ly4/b;LC5/c;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Lo2/O$e;",
            ">;TT;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Ly4/b;",
            "LC5/c<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/O$s;->e:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/O$s;->i:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/O$s;->j:Lt7/a;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/O$s;->k:Ly4/b;

    .line 8
    .line 9
    iput-object p5, p0, Lo2/O$s;->l:LC5/c;

    .line 10
    .line 11
    iput-object p6, p0, Lo2/O$s;->m:Landroid/content/Context;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/O$s;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    iget-object v0, p0, Lo2/O$s;->e:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lo2/O$s;->i:Ljava/lang/Object;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lo2/O$e;

    .line 3
    sget-object v0, Lo2/O;->a:Lo2/O;

    invoke-static {v0}, Lo2/O;->b(Lo2/O;)Lm3/N;

    move-result-object v0

    invoke-interface {v0}, Lm3/N;->a()Lm3/L;

    move-result-object v0

    new-instance v7, Lo2/O$s$a;

    iget-object v3, p0, Lo2/O$s;->j:Lt7/a;

    iget-object v4, p0, Lo2/O$s;->k:Ly4/b;

    iget-object v5, p0, Lo2/O$s;->l:LC5/c;

    iget-object v6, p0, Lo2/O$s;->m:Landroid/content/Context;

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, Lo2/O$s$a;-><init>(Lo2/O$e;Lt7/a;Ly4/b;LC5/c;Landroid/content/Context;)V

    invoke-static {v0, v7}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    return-void
.end method
