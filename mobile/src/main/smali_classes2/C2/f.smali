.class public final LC2/f;
.super LT4/b;
.source "SymbioteCommander.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u00002\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010!\u00a8\u0006#"
    }
    d2 = {
        "LC2/f;",
        "LT4/b;",
        "LG0/c;",
        "notificationManager",
        "LH/x;",
        "firewallManager",
        "LC2/c;",
        "localeAssistant",
        "Lm3/e;",
        "bus",
        "LD2/a;",
        "themeResolver",
        "<init>",
        "(LG0/c;LH/x;LC2/c;Lm3/e;LD2/a;)V",
        "LT4/f;",
        "Lcom/adguard/android/ui/symbiote/DefaultConfiguration;",
        "configuration",
        "l",
        "(LT4/f;)LC2/f;",
        "LC2/g;",
        "Le7/E;",
        "k",
        "(LC2/g;)V",
        "LD2/j;",
        "c",
        "LD2/j;",
        "themeSymbiote",
        "LC2/d;",
        "d",
        "LC2/d;",
        "localeSymbiote",
        "LC2/e;",
        "e",
        "LC2/e;",
        "notificationSupportSymbiote",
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
.field public final c:LD2/j;

.field public final d:LC2/d;

.field public final e:LC2/e;


# direct methods
.method public constructor <init>(LG0/c;LH/x;LC2/c;Lm3/e;LD2/a;)V
    .locals 6

    .line 1
    const-string v0, "notificationManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "firewallManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "localeAssistant"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "bus"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "themeResolver"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, LT4/b;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v0, LD2/j;

    .line 30
    .line 31
    invoke-direct {v0, p4, p5}, LD2/j;-><init>(Lm3/e;LD2/a;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, LC2/f;->c:LD2/j;

    .line 35
    .line 36
    new-instance p4, LC2/d;

    .line 37
    .line 38
    invoke-direct {p4, p3}, LC2/d;-><init>(LC2/c;)V

    .line 39
    .line 40
    .line 41
    iput-object p4, p0, LC2/f;->d:LC2/d;

    .line 42
    .line 43
    new-instance p3, LC2/e;

    .line 44
    .line 45
    invoke-direct {p3, p1, p2}, LC2/e;-><init>(LG0/c;LH/x;)V

    .line 46
    .line 47
    .line 48
    iput-object p3, p0, LC2/f;->e:LC2/e;

    .line 49
    .line 50
    new-instance p1, LC2/g;

    .line 51
    .line 52
    const/4 v4, 0x7

    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v1, 0x0

    .line 55
    const/4 v2, 0x0

    .line 56
    const/4 v3, 0x0

    .line 57
    move-object v0, p1

    .line 58
    invoke-direct/range {v0 .. v5}, LC2/g;-><init>(ZZZILkotlin/jvm/internal/h;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1}, LC2/f;->k(LC2/g;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public bridge synthetic j(LT4/f;)LT4/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC2/f;->l(LT4/f;)LC2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final k(LC2/g;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, LT4/b;->h(LT4/f;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LC2/g;->c()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, LC2/f;->c:LD2/j;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p1}, LC2/g;->a()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iget-object v1, p0, LC2/f;->d:LC2/d;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {p1}, LC2/g;->b()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    iget-object p1, p0, LC2/f;->e:LC2/e;

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    :cond_2
    invoke-virtual {p0, v0}, LT4/b;->i(Ljava/util/List;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public l(LT4/f;)LC2/f;
    .locals 1

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LC2/g;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, LC2/g;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-nez v0, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-super {p0, p1}, LT4/b;->j(LT4/f;)LT4/b;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, LC2/f;->k(LC2/g;)V

    .line 22
    .line 23
    .line 24
    :goto_1
    return-object p0
.end method
