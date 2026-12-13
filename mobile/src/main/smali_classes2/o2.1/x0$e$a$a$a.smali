.class public final Lo2/x0$e$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "SettingConfirmations.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/x0$e$a$a;->a(Lkotlin/jvm/functions/Function2;)V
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
.field public final synthetic e:Lo2/x0;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo2/x0;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/x0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/x0$e$a$a$a;->e:Lo2/x0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/x0$e$a$a$a;->i:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/x0$e$a$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lo2/x0$e$a$a$a;->e:Lo2/x0;

    invoke-static {v0}, Lo2/x0;->g(Lo2/x0;)LQ0/a;

    move-result-object v0

    invoke-interface {v0}, LQ0/a;->b()Z

    move-result v0

    .line 3
    iget-object v1, p0, Lo2/x0$e$a$a$a;->e:Lo2/x0;

    invoke-static {v1}, Lo2/x0;->a(Lo2/x0;)Lo/a;

    move-result-object v1

    invoke-interface {v1}, Lo/a;->a()Z

    move-result v1

    .line 4
    iget-object v2, p0, Lo2/x0$e$a$a$a;->e:Lo2/x0;

    invoke-static {v2}, Lo2/x0;->i(Lo2/x0;)Lm3/N;

    move-result-object v2

    invoke-interface {v2}, Lm3/N;->a()Lm3/L;

    move-result-object v2

    new-instance v3, Lo2/x0$e$a$a$a$a;

    iget-object v4, p0, Lo2/x0$e$a$a$a;->i:Lkotlin/jvm/functions/Function2;

    invoke-direct {v3, v4, v0, v1}, Lo2/x0$e$a$a$a$a;-><init>(Lkotlin/jvm/functions/Function2;ZZ)V

    invoke-static {v2, v3}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    return-void
.end method
