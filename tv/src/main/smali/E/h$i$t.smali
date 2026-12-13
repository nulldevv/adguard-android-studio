.class public final LE/h$i$t;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/h$i;->v(Lf3/a;Ljava/lang/String;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lf3/a;",
        "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lf3/a;",
        "rulesView",
        "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;",
        "a",
        "(Lf3/a;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LE/h$i$t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/h$i$t;

    .line 2
    .line 3
    invoke-direct {v0}, LE/h$i$t;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/h$i$t;->e:LE/h$i$t;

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
.method public final a(Lf3/a;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;
    .locals 3

    .line 1
    const-string v0, "rulesView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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
    sget-object v1, LE/h;->e:LE/h$i;

    .line 12
    .line 13
    const-string/jumbo v2, "url"

    .line 14
    .line 15
    .line 16
    invoke-static {v1, p1, v2}, LE/h$i;->d(LE/h$i;Lf3/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;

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
    invoke-static {v1, p1, v2}, LE/h$i;->d(LE/h$i;Lf3/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;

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
    invoke-static {v1, p1, v2}, LE/h$i;->d(LE/h$i;Lf3/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;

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
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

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
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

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
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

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
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->cookie:[Lcom/adguard/filter/NativeFilterRule;

    .line 70
    .line 71
    const-string/jumbo v2, "stealth"

    .line 72
    .line 73
    .line 74
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->stealth:[Lcom/adguard/filter/NativeFilterRule;

    .line 79
    .line 80
    const-string v2, "badfilter"

    .line 81
    .line 82
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->badfilter:[Lcom/adguard/filter/NativeFilterRule;

    .line 87
    .line 88
    const-string v2, "removeparam"

    .line 89
    .line 90
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->removeparam:[Lcom/adguard/filter/NativeFilterRule;

    .line 95
    .line 96
    const-string v2, "removeheader"

    .line 97
    .line 98
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->removeheader:[Lcom/adguard/filter/NativeFilterRule;

    .line 103
    .line 104
    const-string v2, "hls"

    .line 105
    .line 106
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->hls:[Lcom/adguard/filter/NativeFilterRule;

    .line 111
    .line 112
    const-string v2, "jsonprune"

    .line 113
    .line 114
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->jsonprune:[Lcom/adguard/filter/NativeFilterRule;

    .line 119
    .line 120
    const-string v2, "permissions"

    .line 121
    .line 122
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->permissions:[Lcom/adguard/filter/NativeFilterRule;

    .line 127
    .line 128
    const-string v2, "referrerpolicy"

    .line 129
    .line 130
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->referrerpolicy:[Lcom/adguard/filter/NativeFilterRule;

    .line 135
    .line 136
    const-string v2, "extension"

    .line 137
    .line 138
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    iput-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->extension:[Lcom/adguard/filter/NativeFilterRule;

    .line 143
    .line 144
    const-string/jumbo v2, "xmlprune"

    .line 145
    .line 146
    .line 147
    invoke-static {v1, p1, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    iput-object p1, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->xmlprune:[Lcom/adguard/filter/NativeFilterRule;

    .line 152
    .line 153
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lf3/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/h$i$t;->a(Lf3/a;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
