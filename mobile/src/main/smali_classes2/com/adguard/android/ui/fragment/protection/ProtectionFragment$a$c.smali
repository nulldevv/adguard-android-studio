.class public final Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$c;
.super Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;
.source "ProtectionFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001a\u0010\u0008\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$c;",
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;",
        "Lz/e;",
        "currentPage",
        "Lkotlin/Function2;",
        "",
        "Landroid/os/Bundle;",
        "Le7/E;",
        "navigate",
        "<init>",
        "(Lz/e;Lkotlin/jvm/functions/Function2;)V",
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
.method public constructor <init>(Lz/e;Lkotlin/jvm/functions/Function2;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz/e;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroid/os/Bundle;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "currentPage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "navigate"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget v2, Le/e;->O:I

    .line 12
    .line 13
    sget v3, Le/b;->t:I

    .line 14
    .line 15
    sget v4, Le/l;->tv:I

    .line 16
    .line 17
    sget v5, Le/e;->j0:I

    .line 18
    .line 19
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$c$a;

    .line 20
    .line 21
    invoke-direct {v6, p2, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$c$a;-><init>(Lkotlin/jvm/functions/Function2;Lz/e;)V

    .line 22
    .line 23
    .line 24
    const/4 v7, 0x0

    .line 25
    move-object v1, p0

    .line 26
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;-><init>(IIIILt7/a;Lkotlin/jvm/internal/h;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
