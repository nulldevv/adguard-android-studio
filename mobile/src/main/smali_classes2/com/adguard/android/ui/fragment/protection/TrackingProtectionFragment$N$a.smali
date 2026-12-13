.class public final Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N$a;
.super Lkotlin/jvm/internal/r;
.source "TrackingProtectionFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N;->a(LC4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/s<",
        "Ly4/b;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LD4/s;",
        "Ly4/b;",
        "Le7/E;",
        "c",
        "(LD4/s;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:I

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;


# direct methods
.method public constructor <init>(ILcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N$a;->e:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N$a;->i:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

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

.method public static synthetic a(ILcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N$a;->d(ILcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ly4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N$a;->e(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ly4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final d(ILcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;Ly4/b;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "view"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dialog"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget v0, Le/f;->d6:I

    .line 17
    .line 18
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {v0, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    :goto_0
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_1

    .line 42
    .line 43
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N$a$a;

    .line 44
    .line 45
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N$a$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    sget p0, Le/f;->C1:I

    .line 52
    .line 53
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Landroid/widget/Button;

    .line 58
    .line 59
    if-eqz p0, :cond_2

    .line 60
    .line 61
    new-instance p2, Ld2/r;

    .line 62
    .line 63
    invoke-direct {p2, v0, p1, p3}, Ld2/r;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ly4/b;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void
.end method

.method private static final e(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ly4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p3, "this$0"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "$dialog"

    .line 7
    .line 8
    invoke-static {p2, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-static {p0}, LN8/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->M(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LI2/b0;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p3, p0}, LI2/b0;->C(I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p2}, Ly4/d;->dismiss()V

    .line 37
    .line 38
    .line 39
    new-instance p0, La5/h;

    .line 40
    .line 41
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-nez p1, :cond_0

    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    invoke-direct {p0, p1}, La5/h;-><init>(Landroid/view/View;)V

    .line 49
    .line 50
    .line 51
    sget p1, Le/l;->IB:I

    .line 52
    .line 53
    invoke-virtual {p0, p1}, La5/b;->r(I)La5/b;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, La5/h;

    .line 58
    .line 59
    const/4 p1, -0x1

    .line 60
    invoke-virtual {p0, p1}, La5/b;->k(I)La5/b;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, La5/h;

    .line 65
    .line 66
    invoke-virtual {p0}, La5/b;->y()V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method


# virtual methods
.method public final c(LD4/s;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD4/s<",
            "Ly4/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$customView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N$a;->e:I

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N$a;->i:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    .line 9
    .line 10
    new-instance v2, Ld2/q;

    .line 11
    .line 12
    invoke-direct {v2, v0, v1}, Ld2/q;-><init>(ILcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v2}, LD4/s;->a(LD4/i;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N$a;->c(LD4/s;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
