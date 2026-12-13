.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;
.super Lkotlin/jvm/internal/r;
.source "FilterDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l;->a(LL4/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LL4/c;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LL4/c;",
        "Le7/E;",
        "a",
        "(LL4/c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/widget/ImageView;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

.field public final synthetic j:Lp1/d;

.field public final synthetic k:LI2/x$a;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lp1/d;LI2/x$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;->j:Lp1/d;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;->k:LI2/x$a;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LL4/c;)V
    .locals 5

    .line 1
    const-string v0, "$this$item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;->e:Landroid/widget/ImageView;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "getContext(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget v1, Le/b;->G:I

    .line 18
    .line 19
    invoke-static {v0, v1}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, LL4/c;->g(Ljava/lang/Integer;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a$a;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 33
    .line 34
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;->j:Lp1/d;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;->k:LI2/x$a;

    .line 37
    .line 38
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;->e:Landroid/widget/ImageView;

    .line 39
    .line 40
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lp1/d;LI2/x$a;Landroid/widget/ImageView;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, LL4/c;->f(Lt7/a;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;->a(LL4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
