.class public final Lo2/z$k$a;
.super Lkotlin/jvm/internal/r;
.source "GeneralSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/z$k;->a(Lo2/z0;Landroid/view/View;)V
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
.field public final synthetic e:Lo2/z;

.field public final synthetic i:Lo2/z0;

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public constructor <init>(Lo2/z;Lo2/z0;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/z$k$a;->e:Lo2/z;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/z$k$a;->i:Lo2/z0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/z$k$a;->j:Landroid/view/View;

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
    invoke-virtual {p0}, Lo2/z$k$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    iget-object v0, p0, Lo2/z$k$a;->e:Lo2/z;

    invoke-static {v0}, Lo2/z;->g(Lo2/z;)La1/a;

    move-result-object v0

    invoke-interface {v0}, La1/a;->e()Lcom/adguard/android/storage/Theme;

    move-result-object v3

    .line 3
    iget-object v0, p0, Lo2/z$k$a;->e:Lo2/z;

    invoke-static {v0}, Lo2/z;->g(Lo2/z;)La1/a;

    move-result-object v0

    invoke-interface {v0}, La1/a;->J3()Z

    move-result v4

    .line 4
    iget-object v0, p0, Lo2/z$k$a;->e:Lo2/z;

    invoke-static {v0}, Lo2/z;->h(Lo2/z;)Lm3/N;

    move-result-object v0

    invoke-interface {v0}, Lm3/N;->a()Lm3/L;

    move-result-object v0

    new-instance v7, Lo2/z$k$a$a;

    iget-object v2, p0, Lo2/z$k$a;->i:Lo2/z0;

    iget-object v5, p0, Lo2/z$k$a;->e:Lo2/z;

    iget-object v6, p0, Lo2/z$k$a;->j:Landroid/view/View;

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, Lo2/z$k$a$a;-><init>(Lo2/z0;Lcom/adguard/android/storage/Theme;ZLo2/z;Landroid/view/View;)V

    invoke-static {v0, v7}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    return-void
.end method
