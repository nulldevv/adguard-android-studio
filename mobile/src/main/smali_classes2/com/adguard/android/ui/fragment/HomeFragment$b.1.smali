.class public final Lcom/adguard/android/ui/fragment/HomeFragment$b;
.super LN4/S;
.source "HomeFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/HomeFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/HomeFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR \u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/HomeFragment$b;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/HomeFragment;",
        "",
        "size",
        "Lkotlin/Function1;",
        "Lcom/adguard/android/model/Card;",
        "Le7/E;",
        "openStories",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/HomeFragment;ILkotlin/jvm/functions/Function1;)V",
        "g",
        "I",
        "h",
        "Lkotlin/jvm/functions/Function1;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:I

.field public final h:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/adguard/android/model/Card;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/HomeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;ILkotlin/jvm/functions/Function1;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/adguard/android/model/Card;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "openStories"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$b;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 7
    .line 8
    sget v2, Le/g;->T2:I

    .line 9
    .line 10
    new-instance v3, Lcom/adguard/android/ui/fragment/HomeFragment$b$a;

    .line 11
    .line 12
    invoke-direct {v3, p1, p2, p3}, Lcom/adguard/android/ui/fragment/HomeFragment$b$a;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;ILkotlin/jvm/functions/Function1;)V

    .line 13
    .line 14
    .line 15
    sget-object v5, Lcom/adguard/android/ui/fragment/HomeFragment$b$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment$b$b;

    .line 16
    .line 17
    sget-object v6, Lcom/adguard/android/ui/fragment/HomeFragment$b$c;->e:Lcom/adguard/android/ui/fragment/HomeFragment$b$c;

    .line 18
    .line 19
    const/16 v8, 0x24

    .line 20
    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v7, 0x0

    .line 24
    move-object v1, p0

    .line 25
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 26
    .line 27
    .line 28
    iput p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$b;->g:I

    .line 29
    .line 30
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$b;->h:Lkotlin/jvm/functions/Function1;

    .line 31
    .line 32
    return-void
.end method
