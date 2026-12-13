.class public final LG/h$i$y;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/h$i;->D(Lc4/b;Ljava/lang/String;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lc4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lc4/b;",
        "rulesView",
        "Le7/E;",
        "a",
        "(Lc4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;


# direct methods
.method public constructor <init>(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lc4/b;)V
    .locals 3

    .line 1
    const-string v0, "rulesView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LG/h;->e:LG/h$i;

    .line 7
    .line 8
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->url:Lcom/adguard/filter/NativeFilterRule;

    .line 11
    .line 12
    const-string/jumbo v2, "url"

    .line 13
    .line 14
    .line 15
    invoke-static {v0, p1, v2, v1}, LG/h$i;->i(LG/h$i;Lc4/b;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 19
    .line 20
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->referrer:Lcom/adguard/filter/NativeFilterRule;

    .line 21
    .line 22
    const-string v2, "referrer"

    .line 23
    .line 24
    invoke-static {v0, p1, v2, v1}, LG/h$i;->i(LG/h$i;Lc4/b;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 28
    .line 29
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->basicContent:Lcom/adguard/filter/NativeFilterRule;

    .line 30
    .line 31
    const-string v2, "basicContent"

    .line 32
    .line 33
    invoke-static {v0, p1, v2, v1}, LG/h$i;->i(LG/h$i;Lc4/b;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 37
    .line 38
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->replace:[Lcom/adguard/filter/NativeFilterRule;

    .line 39
    .line 40
    const-string v2, "replace"

    .line 41
    .line 42
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 46
    .line 47
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->urltransform:[Lcom/adguard/filter/NativeFilterRule;

    .line 48
    .line 49
    const-string/jumbo v2, "urltransform"

    .line 50
    .line 51
    .line 52
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 56
    .line 57
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->csp:[Lcom/adguard/filter/NativeFilterRule;

    .line 58
    .line 59
    const-string v2, "csp"

    .line 60
    .line 61
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 65
    .line 66
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->cookie:[Lcom/adguard/filter/NativeFilterRule;

    .line 67
    .line 68
    const-string v2, "cookie"

    .line 69
    .line 70
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 74
    .line 75
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->stealth:[Lcom/adguard/filter/NativeFilterRule;

    .line 76
    .line 77
    const-string v2, "stealth"

    .line 78
    .line 79
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 80
    .line 81
    .line 82
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 83
    .line 84
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->badfilter:[Lcom/adguard/filter/NativeFilterRule;

    .line 85
    .line 86
    const-string v2, "badfilter"

    .line 87
    .line 88
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 92
    .line 93
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->removeparam:[Lcom/adguard/filter/NativeFilterRule;

    .line 94
    .line 95
    const-string v2, "removeparam"

    .line 96
    .line 97
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 101
    .line 102
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->removeheader:[Lcom/adguard/filter/NativeFilterRule;

    .line 103
    .line 104
    const-string v2, "removeheader"

    .line 105
    .line 106
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 107
    .line 108
    .line 109
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 110
    .line 111
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->hls:[Lcom/adguard/filter/NativeFilterRule;

    .line 112
    .line 113
    const-string v2, "hls"

    .line 114
    .line 115
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 119
    .line 120
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->jsonprune:[Lcom/adguard/filter/NativeFilterRule;

    .line 121
    .line 122
    const-string v2, "jsonprune"

    .line 123
    .line 124
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 125
    .line 126
    .line 127
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 128
    .line 129
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->permissions:[Lcom/adguard/filter/NativeFilterRule;

    .line 130
    .line 131
    const-string v2, "permissions"

    .line 132
    .line 133
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 134
    .line 135
    .line 136
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 137
    .line 138
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->referrerpolicy:[Lcom/adguard/filter/NativeFilterRule;

    .line 139
    .line 140
    const-string v2, "referrerpolicy"

    .line 141
    .line 142
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 143
    .line 144
    .line 145
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 146
    .line 147
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->extension:[Lcom/adguard/filter/NativeFilterRule;

    .line 148
    .line 149
    const-string v2, "extension"

    .line 150
    .line 151
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 152
    .line 153
    .line 154
    iget-object v1, p0, LG/h$i$y;->e:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 155
    .line 156
    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->xmlprune:[Lcom/adguard/filter/NativeFilterRule;

    .line 157
    .line 158
    const-string/jumbo v2, "xmlprune"

    .line 159
    .line 160
    .line 161
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 162
    .line 163
    .line 164
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/h$i$y;->a(Lc4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
