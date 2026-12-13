.class public final Lf2/L$c$a$c;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$c$a;->a(LM4/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "Le7/E;",
        "b",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"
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

.field public final synthetic i:LM4/e;

.field public final synthetic j:Lf2/L;

.field public final synthetic k:Landroidx/fragment/app/FragmentActivity;

.field public final synthetic l:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/view/View;LM4/e;Lf2/L;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/L$c$a$c;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$c$a$c;->i:LM4/e;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$c$a$c;->j:Lf2/L;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$c$a$c;->k:Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    iput-object p5, p0, Lf2/L$c$a$c;->l:Ljava/lang/String;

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

.method public static synthetic a(LM4/e;Lf2/L;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lf2/L$c$a$c;->c(LM4/e;Lf2/L;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(LM4/e;Lf2/L;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p4, "$this_popupRecycler"

    .line 2
    .line 3
    invoke-static {p0, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p4, "this$0"

    .line 7
    .line 8
    invoke-static {p1, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p4, "$activity"

    .line 12
    .line 13
    invoke-static {p2, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p4, "$url"

    .line 17
    .line 18
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LM4/e;->e()V

    .line 22
    .line 23
    .line 24
    invoke-static {p1, p2, p3}, Lg2/b;->k(Lg2/a;Landroid/app/Activity;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V
    .locals 5

    .line 1
    const-string v0, "$this$constructITI"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/l;->bA:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lf2/L$c$a$c;->e:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget v1, Le/e;->H2:I

    .line 18
    .line 19
    invoke-static {v0, v1}, Landroidx/core/content/ContextCompat;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x2

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-static {p1, v0, v3, v1, v2}, Lp5/l$a;->b(Lp5/l;Landroid/graphics/drawable/Drawable;ZILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lf2/L$c$a$c;->i:LM4/e;

    .line 30
    .line 31
    iget-object v1, p0, Lf2/L$c$a$c;->j:Lf2/L;

    .line 32
    .line 33
    iget-object v2, p0, Lf2/L$c$a$c;->k:Landroidx/fragment/app/FragmentActivity;

    .line 34
    .line 35
    iget-object v3, p0, Lf2/L$c$a$c;->l:Ljava/lang/String;

    .line 36
    .line 37
    new-instance v4, Lf2/O;

    .line 38
    .line 39
    invoke-direct {v4, v0, v1, v2, v3}, Lf2/O;-><init>(LM4/e;Lf2/L;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$c$a$c;->b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
