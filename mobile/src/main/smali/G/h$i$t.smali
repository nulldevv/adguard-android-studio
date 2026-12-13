.class public final LG/h$i$t;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/h$i;->v(Lc4/a;Ljava/lang/String;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lc4/a;",
        "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lc4/a;",
        "rulesView",
        "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;",
        "a",
        "(Lc4/a;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LG/h$i$t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG/h$i$t;

    .line 2
    .line 3
    invoke-direct {v0}, LG/h$i$t;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG/h$i$t;->e:LG/h$i$t;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Lc4/a;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;
    .locals 3

    .line 1
    const-string v0, "rulesView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v1, LG/h;->e:LG/h$i;

    .line 12
    .line 13
    const-string/jumbo v2, "url"

    .line 14
    .line 15
    .line 16
    invoke-static {v1, p1, v2}, LG/h$i;->d(LG/h$i;Lc4/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->url:Lcom/adguard/filter/NativeFilterRule;

    .line 21
    .line 22
    const-string v2, "referrer"

    .line 23
    .line 24
    invoke-static {v1, p1, v2}, LG/h$i;->d(LG/h$i;Lc4/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->referrer:Lcom/adguard/filter/NativeFilterRule;

    .line 29
    .line 30
    const-string v2, "basicContent"

    .line 31
    .line 32
    invoke-static {v1, p1, v2}, LG/h$i;->d(LG/h$i;Lc4/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->basicContent:Lcom/adguard/filter/NativeFilterRule;

    .line 37
    .line 38
    const-string v2, "replace"

    .line 39
    .line 40
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->replace:[Lcom/adguard/filter/NativeFilterRule;

    .line 45
    .line 46
    const-string/jumbo v2, "urltransform"

    .line 47
    .line 48
    .line 49
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->urltransform:[Lcom/adguard/filter/NativeFilterRule;

    .line 54
    .line 55
    const-string v2, "csp"

    .line 56
    .line 57
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->csp:[Lcom/adguard/filter/NativeFilterRule;

    .line 62
    .line 63
    const-string v2, "cookie"

    .line 64
    .line 65
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->cookie:[Lcom/adguard/filter/NativeFilterRule;

    .line 70
    .line 71
    const-string v2, "stealth"

    .line 72
    .line 73
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->stealth:[Lcom/adguard/filter/NativeFilterRule;

    .line 78
    .line 79
    const-string v2, "badfilter"

    .line 80
    .line 81
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->badfilter:[Lcom/adguard/filter/NativeFilterRule;

    .line 86
    .line 87
    const-string v2, "removeparam"

    .line 88
    .line 89
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->removeparam:[Lcom/adguard/filter/NativeFilterRule;

    .line 94
    .line 95
    const-string v2, "removeheader"

    .line 96
    .line 97
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->removeheader:[Lcom/adguard/filter/NativeFilterRule;

    .line 102
    .line 103
    const-string v2, "hls"

    .line 104
    .line 105
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->hls:[Lcom/adguard/filter/NativeFilterRule;

    .line 110
    .line 111
    const-string v2, "jsonprune"

    .line 112
    .line 113
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->jsonprune:[Lcom/adguard/filter/NativeFilterRule;

    .line 118
    .line 119
    const-string v2, "permissions"

    .line 120
    .line 121
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->permissions:[Lcom/adguard/filter/NativeFilterRule;

    .line 126
    .line 127
    const-string v2, "referrerpolicy"

    .line 128
    .line 129
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->referrerpolicy:[Lcom/adguard/filter/NativeFilterRule;

    .line 134
    .line 135
    const-string v2, "extension"

    .line 136
    .line 137
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->extension:[Lcom/adguard/filter/NativeFilterRule;

    .line 142
    .line 143
    const-string/jumbo v2, "xmlprune"

    .line 144
    .line 145
    .line 146
    invoke-static {v1, p1, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    iput-object p1, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->xmlprune:[Lcom/adguard/filter/NativeFilterRule;

    .line 151
    .line 152
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc4/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/h$i$t;->a(Lc4/a;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
