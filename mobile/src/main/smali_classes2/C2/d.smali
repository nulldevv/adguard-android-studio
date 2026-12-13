.class public final LC2/d;
.super LT4/a;
.source "LocaleSymbiote.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "LC2/d;",
        "LT4/a;",
        "LC2/c;",
        "localeSwitchAssistant",
        "<init>",
        "(LC2/c;)V",
        "LT4/d;",
        "activity",
        "Landroid/content/Context;",
        "baseContext",
        "a",
        "(LT4/d;Landroid/content/Context;)Landroid/content/Context;",
        "Le7/E;",
        "g",
        "(LT4/d;)V",
        "LC2/c;",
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
.field public final a:LC2/c;


# direct methods
.method public constructor <init>(LC2/c;)V
    .locals 1

    .line 1
    const-string v0, "localeSwitchAssistant"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LT4/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LC2/d;->a:LC2/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(LT4/d;Landroid/content/Context;)Landroid/content/Context;
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "baseContext"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LC2/d;->a:LC2/c;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LC2/c;->i(Landroid/content/Context;)Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public g(LT4/d;)V
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LT4/a;->g(LT4/d;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LC2/d;->a:LC2/c;

    .line 10
    .line 11
    invoke-virtual {p1}, LC2/c;->q()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
