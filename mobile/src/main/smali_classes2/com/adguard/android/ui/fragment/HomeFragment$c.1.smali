.class public final Lcom/adguard/android/ui/fragment/HomeFragment$c;
.super LN4/S;
.source "HomeFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/HomeFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/HomeFragment$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/HomeFragment$c;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/HomeFragment;",
        "LJ/l;",
        "state",
        "",
        "size",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/HomeFragment;LJ/l;I)V",
        "g",
        "LJ/l;",
        "h",
        "I",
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
.field public final g:LJ/l;

.field public final h:I

.field public final synthetic i:Lcom/adguard/android/ui/fragment/HomeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;LJ/l;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ/l;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$c;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 7
    .line 8
    sget v2, Le/g;->S2:I

    .line 9
    .line 10
    new-instance v3, Lcom/adguard/android/ui/fragment/HomeFragment$c$a;

    .line 11
    .line 12
    invoke-direct {v3, p1, p3, p2}, Lcom/adguard/android/ui/fragment/HomeFragment$c$a;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;ILJ/l;)V

    .line 13
    .line 14
    .line 15
    sget-object v5, Lcom/adguard/android/ui/fragment/HomeFragment$c$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment$c$b;

    .line 16
    .line 17
    new-instance v6, Lcom/adguard/android/ui/fragment/HomeFragment$c$c;

    .line 18
    .line 19
    invoke-direct {v6, p2}, Lcom/adguard/android/ui/fragment/HomeFragment$c$c;-><init>(LJ/l;)V

    .line 20
    .line 21
    .line 22
    const/16 v8, 0x24

    .line 23
    .line 24
    const/4 v9, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v7, 0x0

    .line 27
    move-object v1, p0

    .line 28
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$c;->g:LJ/l;

    .line 32
    .line 33
    iput p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$c;->h:I

    .line 34
    .line 35
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/HomeFragment$c;)LJ/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$c;->g:LJ/l;

    .line 2
    .line 3
    return-object p0
.end method
