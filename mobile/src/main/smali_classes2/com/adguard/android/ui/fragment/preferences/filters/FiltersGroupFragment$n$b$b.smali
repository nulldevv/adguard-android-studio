.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b$b;
.super Lkotlin/jvm/internal/r;
.source "FiltersGroupFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b;->a(LF4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE4/e;",
        "Le7/E;",
        "b",
        "(LE4/e;)V"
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
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/net/Uri;",
            "Le7/E;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Lkotlin/jvm/internal/G<",
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/net/Uri;",
            "Le7/E;",
            ">;>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b$b;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b$b;->i:Lkotlin/jvm/internal/G;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b$b;->j:Ljava/lang/String;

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

.method public static synthetic a(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;Landroid/view/View;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b$b;->c(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;Landroid/view/View;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;Landroid/view/View;Ly4/p;)V
    .locals 1

    .line 1
    const-string v0, "$input"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$textSetter"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "view"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "<anonymous parameter 1>"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    instance-of p4, p3, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    if-eqz p4, :cond_0

    .line 25
    .line 26
    check-cast p3, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object p3, v0

    .line 30
    :goto_0
    if-eqz p3, :cond_2

    .line 31
    .line 32
    sget p4, Le/l;->b8:I

    .line 33
    .line 34
    invoke-virtual {p3, p4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setHint(I)V

    .line 35
    .line 36
    .line 37
    sget p4, Le/l;->e8:I

    .line 38
    .line 39
    invoke-virtual {p3, p4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setLabelText(I)V

    .line 40
    .line 41
    .line 42
    new-instance p4, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b$b$a;

    .line 43
    .line 44
    invoke-direct {p4, p3}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b$b$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 45
    .line 46
    .line 47
    iput-object p4, p1, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 48
    .line 49
    if-eqz p2, :cond_1

    .line 50
    .line 51
    invoke-virtual {p3, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    move-object v0, p3

    .line 55
    :cond_2
    iput-object v0, p0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final b(LE4/e;)V
    .locals 4

    .line 1
    const-string v0, "$this$customView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b$b;->e:Lkotlin/jvm/internal/G;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b$b;->i:Lkotlin/jvm/internal/G;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b$b;->j:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v3, LX1/n;

    .line 13
    .line 14
    invoke-direct {v3, v0, v1, v2}, LX1/n;-><init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v3}, LE4/e;->a(LE4/f;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n$b$b;->b(LE4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
