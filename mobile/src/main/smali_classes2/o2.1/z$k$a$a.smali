.class public final Lo2/z$k$a$a;
.super Lkotlin/jvm/internal/r;
.source "GeneralSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/z$k$a;->invoke()V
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

.field public final synthetic i:Lcom/adguard/android/storage/Theme;

.field public final synthetic j:Z

.field public final synthetic k:Lo2/z;

.field public final synthetic l:Landroid/view/View;


# direct methods
.method public constructor <init>(Lo2/z0;Lcom/adguard/android/storage/Theme;ZLo2/z;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/z$k$a$a;->e:Lo2/z0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/z$k$a$a;->i:Lcom/adguard/android/storage/Theme;

    .line 4
    .line 5
    iput-boolean p3, p0, Lo2/z$k$a$a;->j:Z

    .line 6
    .line 7
    iput-object p4, p0, Lo2/z$k$a$a;->k:Lo2/z;

    .line 8
    .line 9
    iput-object p5, p0, Lo2/z$k$a$a;->l:Landroid/view/View;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/z$k$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    sget-object v0, Lo2/v;->a:Lo2/v;

    iget-object v1, p0, Lo2/z$k$a$a;->e:Lo2/z0;

    iget-object v2, p0, Lo2/z$k$a$a;->i:Lcom/adguard/android/storage/Theme;

    iget-boolean v3, p0, Lo2/z$k$a$a;->j:Z

    iget-object v4, p0, Lo2/z$k$a$a;->k:Lo2/z;

    invoke-static {v4}, Lo2/z;->c(Lo2/z;)Lm3/e;

    move-result-object v4

    iget-object v5, p0, Lo2/z$k$a$a;->l:Landroid/view/View;

    new-instance v6, Lo2/z$k$a$a$a;

    iget-object v7, p0, Lo2/z$k$a$a;->k:Lo2/z;

    invoke-direct {v6, v7}, Lo2/z$k$a$a$a;-><init>(Lo2/z;)V

    invoke-virtual/range {v0 .. v6}, Lo2/v;->h(Lo2/z0;Lcom/adguard/android/storage/Theme;ZLm3/e;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
