.class public final Lm4/f$b;
.super Ljava/lang/Object;
.source "View.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm4/f;->e(ZZ)V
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
        "Lm6/E;",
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

.field public final synthetic i:Z

.field public final synthetic j:Lcom/google/android/material/materialswitch/MaterialSwitch;

.field public final synthetic k:[I

.field public final synthetic l:[I

.field public final synthetic m:Lm4/f;


# direct methods
.method public constructor <init>(Landroid/view/View;ZLcom/google/android/material/materialswitch/MaterialSwitch;[I[ILm4/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm4/f$b;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-boolean p2, p0, Lm4/f$b;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lm4/f$b;->j:Lcom/google/android/material/materialswitch/MaterialSwitch;

    .line 6
    .line 7
    iput-object p4, p0, Lm4/f$b;->k:[I

    .line 8
    .line 9
    iput-object p5, p0, Lm4/f$b;->l:[I

    .line 10
    .line 11
    iput-object p6, p0, Lm4/f$b;->m:Lm4/f;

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
    .locals 5

    .line 1
    iget-boolean v0, p0, Lm4/f$b;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lm4/f$b;->j:Lcom/google/android/material/materialswitch/MaterialSwitch;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/materialswitch/MaterialSwitch;->getThumbTintList()Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-static {v1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v3, p0, Lm4/f$b;->k:[I

    .line 18
    .line 19
    iget-object v4, p0, Lm4/f$b;->l:[I

    .line 20
    .line 21
    invoke-static {v1, v3, v4}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->a(Landroid/content/res/ColorStateList;[I[I)Landroid/content/res/ColorStateList;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v1, v2

    .line 27
    :goto_0
    invoke-virtual {v0, v1}, Lcom/google/android/material/materialswitch/MaterialSwitch;->setThumbTintList(Landroid/content/res/ColorStateList;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lm4/f$b;->j:Lcom/google/android/material/materialswitch/MaterialSwitch;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/google/android/material/materialswitch/MaterialSwitch;->getTrackTintList()Landroid/content/res/ColorStateList;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-static {v1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, Lm4/f$b;->k:[I

    .line 42
    .line 43
    iget-object v3, p0, Lm4/f$b;->l:[I

    .line 44
    .line 45
    invoke-static {v1, v2, v3}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->a(Landroid/content/res/ColorStateList;[I[I)Landroid/content/res/ColorStateList;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    :cond_1
    invoke-virtual {v0, v2}, Lcom/google/android/material/materialswitch/MaterialSwitch;->setTrackTintList(Landroid/content/res/ColorStateList;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    iget-object v0, p0, Lm4/f$b;->m:Lm4/f;

    .line 54
    .line 55
    invoke-static {v0}, Lm4/f;->c(Lm4/f;)I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-virtual {v0, v1}, Lm4/f;->q(I)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lm4/f$b;->m:Lm4/f;

    .line 63
    .line 64
    invoke-static {v0}, Lm4/f;->b(Lm4/f;)I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {v0, v1}, Lm4/f;->p(I)V

    .line 69
    .line 70
    .line 71
    :goto_1
    return-void
.end method
