.class public Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b;
.super LN4/S;
.source "AdBlockingFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u0092\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;",
        "",
        "enabled",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Z)V",
        "g",
        "Z",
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
.field public final g:Z

.field public final synthetic h:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Z)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b;->h:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;

    .line 2
    .line 3
    sget v1, Le/g;->w2:I

    .line 4
    .line 5
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b$a;

    .line 6
    .line 7
    invoke-direct {v2, p2, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b$a;-><init>(ZLcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;)V

    .line 8
    .line 9
    .line 10
    sget-object v4, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b$b;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b$b;

    .line 11
    .line 12
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b$c;

    .line 13
    .line 14
    invoke-direct {v5, p2}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b$c;-><init>(Z)V

    .line 15
    .line 16
    .line 17
    const/16 v7, 0x24

    .line 18
    .line 19
    const/4 v8, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    move-object v0, p0

    .line 23
    invoke-direct/range {v0 .. v8}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 24
    .line 25
    .line 26
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b;->g:Z

    .line 27
    .line 28
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b;->g:Z

    .line 2
    .line 3
    return p0
.end method
