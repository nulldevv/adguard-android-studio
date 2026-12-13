.class public final Lf2/L$s$d;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$s;->a(LM4/e;)V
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


# direct methods
.method public constructor <init>(Landroid/view/View;LM4/e;Lf2/L;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/L$s$d;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$s$d;->i:LM4/e;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$s$d;->j:Lf2/L;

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

.method public static synthetic a(LM4/e;Lf2/L;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lf2/L$s$d;->c(LM4/e;Lf2/L;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(LM4/e;Lf2/L;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p2, "$this_popupRecycler"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "this$0"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LM4/e;->e()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lf2/l;->I()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p1}, Lf2/L;->b1()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {p1}, Lf2/L;->A0(Lf2/L;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0, p2, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->b0(Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V
    .locals 4

    .line 1
    const-string v0, "$this$constructITI"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/l;->Wz:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lf2/L$s$d;->e:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget v1, Le/e;->W0:I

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
    iget-object v0, p0, Lf2/L$s$d;->i:LM4/e;

    .line 30
    .line 31
    iget-object v1, p0, Lf2/L$s$d;->j:Lf2/L;

    .line 32
    .line 33
    new-instance v2, Lf2/V;

    .line 34
    .line 35
    invoke-direct {v2, v0, v1}, Lf2/V;-><init>(LM4/e;Lf2/L;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$s$d;->b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
