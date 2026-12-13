.class public final Lt5/f$a;
.super Ljava/lang/Object;
.source "View.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt5/f;->h(ZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0010\u0004\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "Le7/E;",
        "run",
        "()V",
        "androidx/core/view/ViewKt$doOnPreDraw$1",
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

.field public final synthetic i:Landroid/widget/CompoundButton;

.field public final synthetic j:Lt5/f;

.field public final synthetic k:Z

.field public final synthetic l:[I

.field public final synthetic m:[I


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/widget/CompoundButton;Lt5/f;Z[I[I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt5/f$a;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lt5/f$a;->i:Landroid/widget/CompoundButton;

    .line 4
    .line 5
    iput-object p3, p0, Lt5/f$a;->j:Lt5/f;

    .line 6
    .line 7
    iput-boolean p4, p0, Lt5/f$a;->k:Z

    .line 8
    .line 9
    iput-object p5, p0, Lt5/f$a;->l:[I

    .line 10
    .line 11
    iput-object p6, p0, Lt5/f$a;->m:[I

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lt5/f$a;->i:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lt5/f$a;->j:Lt5/f;

    .line 8
    .line 9
    invoke-static {v1}, Lt5/f;->f(Lt5/f;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "getColorStateList(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lt5/f$a;->i:Landroid/widget/CompoundButton;

    .line 23
    .line 24
    iget-boolean v2, p0, Lt5/f$a;->k:Z

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    iget-object v2, p0, Lt5/f$a;->l:[I

    .line 29
    .line 30
    iget-object v3, p0, Lt5/f$a;->m:[I

    .line 31
    .line 32
    invoke-static {v0, v2, v3}, Lcom/adguard/mobile/multikit/common/ui/extension/n;->a(Landroid/content/res/ColorStateList;[I[I)Landroid/content/res/ColorStateList;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :cond_0
    invoke-virtual {v1, v0}, Landroid/widget/CompoundButton;->setButtonTintList(Landroid/content/res/ColorStateList;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
