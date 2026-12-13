.class public final Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;
.super Lkotlin/jvm/internal/r;
.source "AppsManagementFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a;->a(LF4/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/view/View;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroid/view/View;",
        "it",
        "",
        "a",
        "(Landroid/view/View;)Ljava/lang/Integer;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "LI2/k$f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

.field public final synthetic j:Z

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ZII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "LI2/k$f;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;",
            "ZII)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;->j:Z

    .line 6
    .line 7
    iput p4, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;->k:I

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;->l:I

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;)Ljava/lang/Integer;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;->e:Lkotlin/jvm/internal/G;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->S(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)LI2/k;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, LI2/k;->G()LI2/k$f;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p1, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 19
    .line 20
    iget-boolean p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;->j:Z

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iget p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;->k:I

    .line 25
    .line 26
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    iget p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;->l:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :goto_1
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$a$a;->a(Landroid/view/View;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
