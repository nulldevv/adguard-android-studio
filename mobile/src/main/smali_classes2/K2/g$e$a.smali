.class public final LK2/g$e$a;
.super Lkotlin/jvm/internal/r;
.source "TabAssistant.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/g$e;->a(Ljava/lang/String;Landroid/graphics/Bitmap;)V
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
.field public final synthetic e:LK2/g;

.field public final synthetic i:Landroid/graphics/Bitmap;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(LK2/g;Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/g$e$a;->e:LK2/g;

    .line 2
    .line 3
    iput-object p2, p0, LK2/g$e$a;->i:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    iput-object p3, p0, LK2/g$e$a;->j:Ljava/lang/String;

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
    invoke-virtual {p0}, LK2/g$e$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LK2/g$e$a;->e:LK2/g;

    invoke-static {v0}, LK2/g;->y(LK2/g;)Ls1/d;

    move-result-object v0

    iget-object v1, p0, LK2/g$e$a;->i:Landroid/graphics/Bitmap;

    if-eqz v1, :cond_0

    iget-object v2, p0, LK2/g$e$a;->e:LK2/g;

    invoke-static {v2}, LK2/g;->t(LK2/g;)Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const-string v3, "getResources(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v3, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v3, v2, v1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    .line 4
    :goto_0
    invoke-virtual {v0, v3}, Ls1/d;->m(Landroid/graphics/drawable/Drawable;)V

    .line 5
    iget-object v0, p0, LK2/g$e$a;->e:LK2/g;

    iget-object v1, p0, LK2/g$e$a;->j:Ljava/lang/String;

    invoke-static {v0, v1}, LK2/g;->z(LK2/g;Ljava/lang/String;)V

    return-void
.end method
