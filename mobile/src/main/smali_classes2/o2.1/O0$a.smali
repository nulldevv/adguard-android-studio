.class public final Lo2/O0$a;
.super Lkotlin/jvm/internal/r;
.source "UpdatesSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O0;->f(Lo2/z0;La1/a;Landroid/view/View;)V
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
.field public final synthetic e:La1/a;

.field public final synthetic i:Lo2/O0;

.field public final synthetic j:Landroid/app/Activity;

.field public final synthetic k:Landroid/view/View;


# direct methods
.method public constructor <init>(La1/a;Lo2/O0;Landroid/app/Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/O0$a;->e:La1/a;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/O0$a;->i:Lo2/O0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/O0$a;->j:Landroid/app/Activity;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/O0$a;->k:Landroid/view/View;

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
    invoke-virtual {p0}, Lo2/O0$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lo2/O0$a;->e:La1/a;

    invoke-interface {v0}, La1/a;->q2()Lcom/adguard/android/storage/AutoUpdatePeriod;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lo2/O0$a;->i:Lo2/O0;

    invoke-static {v1}, Lo2/O0;->d(Lo2/O0;)Lm3/N;

    move-result-object v1

    invoke-interface {v1}, Lm3/N;->a()Lm3/L;

    move-result-object v1

    new-instance v2, Lo2/O0$a$a;

    iget-object v3, p0, Lo2/O0$a;->j:Landroid/app/Activity;

    iget-object v4, p0, Lo2/O0$a;->k:Landroid/view/View;

    iget-object v5, p0, Lo2/O0$a;->e:La1/a;

    invoke-direct {v2, v3, v4, v0, v5}, Lo2/O0$a$a;-><init>(Landroid/app/Activity;Landroid/view/View;Lcom/adguard/android/storage/AutoUpdatePeriod;La1/a;)V

    invoke-static {v1, v2}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    return-void
.end method
