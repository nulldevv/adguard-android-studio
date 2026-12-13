.class public final Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;
.super LN4/o;
.source "ApplySettingsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/ApplySettingsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/o<",
        "Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\t\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\'\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\u0008\u00030\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001b\u0010\u0004\u001a\u0006\u0012\u0002\u0008\u00030\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;",
        "LN4/o;",
        "Lcom/adguard/android/ui/fragment/ApplySettingsFragment;",
        "LI2/j$c;",
        "settingKey",
        "",
        "title",
        "summary",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;)V",
        "g",
        "LI2/j$c;",
        "i",
        "()LI2/j$c;",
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
.field public final g:LI2/j$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI2/j$c<",
            "*>;"
        }
    .end annotation
.end field

.field public final synthetic h:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/j$c<",
            "*>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "settingKey"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "title"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;->h:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    .line 2
    new-instance v2, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a$a;

    invoke-direct {v2, p3, p4, p1, p2}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a$a;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;)V

    .line 3
    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a$b;

    invoke-direct {v4, p2}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a$b;-><init>(LI2/j$c;)V

    const/16 v7, 0x1a

    const/4 v8, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v1, p0

    .line 4
    invoke-direct/range {v1 .. v8}, LN4/o;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 5
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;->g:LI2/j$c;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final i()LI2/j$c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/j$c<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;->g:LI2/j$c;

    .line 2
    .line 3
    return-object v0
.end method
