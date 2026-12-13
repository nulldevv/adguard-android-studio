.class public final LT2/f;
.super Ljava/lang/Object;
.source "NativeTemplate.kt"

# interfaces
.implements LT2/j;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0010\u001a\u00020\t8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000e\u001a\u0004\u0008\u000c\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "LT2/f;",
        "LT2/j;",
        "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;",
        "template",
        "<init>",
        "(Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;)V",
        "",
        "LT2/i;",
        "options",
        "",
        "b",
        "(Ljava/util/Collection;)Ljava/lang/String;",
        "a",
        "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;",
        "Ljava/lang/String;",
        "()Ljava/lang/String;",
        "templateString",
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
.field public final a:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;)V
    .locals 1

    .line 1
    const-string v0, "template"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LT2/f;->a:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "toString(...)"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LT2/f;->b:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT2/f;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ljava/util/Collection;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "LT2/i;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    const-string v0, "options"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    move-object v2, v1

    .line 26
    check-cast v2, LT2/i;

    .line 27
    .line 28
    invoke-virtual {v2}, LT2/i;->a()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 39
    .line 40
    const/16 v1, 0xa

    .line 41
    .line 42
    invoke-static {v0, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_7

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, LT2/i;

    .line 64
    .line 65
    instance-of v2, v1, LT2/i$a;

    .line 66
    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    sget-object v1, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->ALL_DOMAINS:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    instance-of v2, v1, LT2/i$b;

    .line 73
    .line 74
    if-eqz v2, :cond_3

    .line 75
    .line 76
    sget-object v1, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->APPNAME:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    instance-of v2, v1, LT2/i$c;

    .line 80
    .line 81
    if-eqz v2, :cond_4

    .line 82
    .line 83
    sget-object v1, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->IMPORTANT:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_4
    instance-of v2, v1, LT2/i$d;

    .line 87
    .line 88
    if-eqz v2, :cond_5

    .line 89
    .line 90
    sget-object v1, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->REMOVEPARAM:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_5
    instance-of v1, v1, LT2/i$e;

    .line 94
    .line 95
    if-eqz v1, :cond_6

    .line 96
    .line 97
    sget-object v1, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->THIRDPARTY:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 98
    .line 99
    :goto_2
    invoke-interface {p1, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_6
    new-instance p1, Le7/l;

    .line 104
    .line 105
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 106
    .line 107
    .line 108
    throw p1

    .line 109
    :cond_7
    const-class v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 110
    .line 111
    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, LT2/f;->a:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;

    .line 119
    .line 120
    invoke-virtual {p1, v0}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;->generateRuleWithOptions(Ljava/util/EnumSet;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    const-string v0, "generateRuleWithOptions(...)"

    .line 125
    .line 126
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    return-object p1
.end method
