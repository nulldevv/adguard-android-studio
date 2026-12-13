.class public final Lo2/c$g$a$a;
.super Lkotlin/jvm/internal/r;
.source "AdvancedSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/c$g$a;->invoke()V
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
.field public final synthetic e:Lo2/z0;

.field public final synthetic i:Lo2/c;

.field public final synthetic j:Lcom/adguard/android/storage/LogLevel;

.field public final synthetic k:Landroid/view/View;


# direct methods
.method public constructor <init>(Lo2/z0;Lo2/c;Lcom/adguard/android/storage/LogLevel;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/c$g$a$a;->e:Lo2/z0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/c$g$a$a;->i:Lo2/c;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/c$g$a$a;->j:Lcom/adguard/android/storage/LogLevel;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/c$g$a$a;->k:Landroid/view/View;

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
    invoke-virtual {p0}, Lo2/c$g$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lo2/c$g$a$a;->e:Lo2/z0;

    invoke-interface {v0}, Lo2/z0;->k()Landroid/app/Activity;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, Lo2/c$g$a$a;->i:Lo2/c;

    .line 4
    iget-object v2, p0, Lo2/c$g$a$a;->j:Lcom/adguard/android/storage/LogLevel;

    .line 5
    new-instance v3, Lo2/c$g$a$a$a;

    iget-object v4, p0, Lo2/c$g$a$a;->e:Lo2/z0;

    invoke-direct {v3, v4, v1}, Lo2/c$g$a$a$a;-><init>(Lo2/z0;Lo2/c;)V

    .line 6
    iget-object v4, p0, Lo2/c$g$a$a;->k:Landroid/view/View;

    .line 7
    invoke-static {v1, v0, v2, v3, v4}, Lb2/l0;->b(Lb2/k0;Landroid/app/Activity;Lcom/adguard/android/storage/LogLevel;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V

    return-void
.end method
