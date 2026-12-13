.class public final Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment$a;
.super Lkotlin/jvm/internal/r;
.source "LowLevelPreferencesFilterSecureDnsDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;->G(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC5/b<",
        "LP2/d$b;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LC5/b;",
        "LP2/d$b;",
        "holder",
        "Le7/E;",
        "a",
        "(LC5/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;

.field public final synthetic i:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment$a;->e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment$a;->i:Landroid/view/View;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LC5/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LP2/d$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment$a;->e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment$a;->i:Landroid/view/View;

    .line 9
    .line 10
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;->E(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;Landroid/view/View;LC5/b;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment$a;->e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment$a;->i:Landroid/view/View;

    .line 16
    .line 17
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;->D(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;Landroid/view/View;LC5/b;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment$a;->e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;->B(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;)LA2/b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1}, LA2/b;->c()Z

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment$a;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
