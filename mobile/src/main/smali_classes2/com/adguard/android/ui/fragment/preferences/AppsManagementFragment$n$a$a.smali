.class public final Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$n$a$a;
.super Lkotlin/jvm/internal/r;
.source "AppsManagementFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$n$a;->a(LF4/d;)V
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
            "LI2/k$g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

.field public final synthetic j:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "LI2/k$g;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;",
            "I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$n$a$a;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$n$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 4
    .line 5
    iput p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$n$a$a;->j:I

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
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
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$n$a$a;->e:Lkotlin/jvm/internal/G;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$n$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->S(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)LI2/k;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, LI2/k;->H()LI2/k$g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p1, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 19
    .line 20
    iget p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$n$a$a;->j:I

    .line 21
    .line 22
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$n$a$a;->a(Landroid/view/View;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
