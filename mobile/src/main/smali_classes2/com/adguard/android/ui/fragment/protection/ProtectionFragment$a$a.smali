.class public final Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$a;
.super Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;
.source "ProtectionFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$a;",
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;",
        "Lkotlin/Function0;",
        "Le7/E;",
        "showPromoDialog",
        "<init>",
        "(Lt7/a;)V",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(Lt7/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "showPromoDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v2, Le/e;->N:I

    .line 7
    .line 8
    sget v3, Le/b;->E:I

    .line 9
    .line 10
    sget v4, Le/l;->rv:I

    .line 11
    .line 12
    sget v5, Le/e;->b1:I

    .line 13
    .line 14
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$a$a;

    .line 15
    .line 16
    invoke-direct {v6, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$a$a;-><init>(Lt7/a;)V

    .line 17
    .line 18
    .line 19
    const/4 v7, 0x0

    .line 20
    move-object v1, p0

    .line 21
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;-><init>(IIIILt7/a;Lkotlin/jvm/internal/h;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
