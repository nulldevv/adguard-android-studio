.class public final LT3/b;
.super Ljava/lang/Object;
.source "ConstructLEITExtensions.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "Lkotlin/Function0;",
        "Lm6/E;",
        "block",
        "a",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LB6/a;)V",
        "common_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LB6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LT3/b$a;

    .line 12
    .line 13
    invoke-direct {v0, p1}, LT3/b$a;-><init>(LB6/a;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->n(Lkotlin/jvm/functions/Function2;)Landroid/widget/TextView$OnEditorActionListener;

    .line 17
    .line 18
    .line 19
    return-void
.end method
