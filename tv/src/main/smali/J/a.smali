.class public final enum LJ/a;
.super Ljava/lang/Enum;
.source "Category.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LJ/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0012\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "LJ/a;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "Filters",
        "AdBlocking",
        "Annoyances",
        "TrafficFiltering",
        "Dns",
        "Tracking",
        "Firewall",
        "BrowsingSecurity",
        "VpnIntegration",
        "GeneralSettings",
        "AdvancedSettings",
        "NetworkSettings",
        "PrivateBrowser",
        "Extensions",
        "LicenseInfo",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lu6/a;

.field private static final synthetic $VALUES:[LJ/a;

.field public static final enum AdBlocking:LJ/a;

.field public static final enum AdvancedSettings:LJ/a;

.field public static final enum Annoyances:LJ/a;

.field public static final enum BrowsingSecurity:LJ/a;

.field public static final enum Dns:LJ/a;

.field public static final enum Extensions:LJ/a;

.field public static final enum Filters:LJ/a;

.field public static final enum Firewall:LJ/a;

.field public static final enum GeneralSettings:LJ/a;

.field public static final enum LicenseInfo:LJ/a;

.field public static final enum NetworkSettings:LJ/a;

.field public static final enum PrivateBrowser:LJ/a;

.field public static final enum Tracking:LJ/a;

.field public static final enum TrafficFiltering:LJ/a;

.field public static final enum VpnIntegration:LJ/a;


# direct methods
.method private static final synthetic $values()[LJ/a;
    .locals 15

    .line 1
    sget-object v0, LJ/a;->Filters:LJ/a;

    .line 2
    .line 3
    sget-object v1, LJ/a;->AdBlocking:LJ/a;

    .line 4
    .line 5
    sget-object v2, LJ/a;->Annoyances:LJ/a;

    .line 6
    .line 7
    sget-object v3, LJ/a;->TrafficFiltering:LJ/a;

    .line 8
    .line 9
    sget-object v4, LJ/a;->Dns:LJ/a;

    .line 10
    .line 11
    sget-object v5, LJ/a;->Tracking:LJ/a;

    .line 12
    .line 13
    sget-object v6, LJ/a;->Firewall:LJ/a;

    .line 14
    .line 15
    sget-object v7, LJ/a;->BrowsingSecurity:LJ/a;

    .line 16
    .line 17
    sget-object v8, LJ/a;->VpnIntegration:LJ/a;

    .line 18
    .line 19
    sget-object v9, LJ/a;->GeneralSettings:LJ/a;

    .line 20
    .line 21
    sget-object v10, LJ/a;->AdvancedSettings:LJ/a;

    .line 22
    .line 23
    sget-object v11, LJ/a;->NetworkSettings:LJ/a;

    .line 24
    .line 25
    sget-object v12, LJ/a;->PrivateBrowser:LJ/a;

    .line 26
    .line 27
    sget-object v13, LJ/a;->Extensions:LJ/a;

    .line 28
    .line 29
    sget-object v14, LJ/a;->LicenseInfo:LJ/a;

    .line 30
    .line 31
    filled-new-array/range {v0 .. v14}, [LJ/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LJ/a;

    .line 2
    .line 3
    const-string v1, "Filters"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LJ/a;->Filters:LJ/a;

    .line 10
    .line 11
    new-instance v0, LJ/a;

    .line 12
    .line 13
    const-string v1, "AdBlocking"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LJ/a;->AdBlocking:LJ/a;

    .line 20
    .line 21
    new-instance v0, LJ/a;

    .line 22
    .line 23
    const-string v1, "Annoyances"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LJ/a;->Annoyances:LJ/a;

    .line 30
    .line 31
    new-instance v0, LJ/a;

    .line 32
    .line 33
    const-string v1, "TrafficFiltering"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LJ/a;->TrafficFiltering:LJ/a;

    .line 40
    .line 41
    new-instance v0, LJ/a;

    .line 42
    .line 43
    const-string v1, "Dns"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, LJ/a;->Dns:LJ/a;

    .line 50
    .line 51
    new-instance v0, LJ/a;

    .line 52
    .line 53
    const-string v1, "Tracking"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LJ/a;->Tracking:LJ/a;

    .line 60
    .line 61
    new-instance v0, LJ/a;

    .line 62
    .line 63
    const-string v1, "Firewall"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, LJ/a;->Firewall:LJ/a;

    .line 70
    .line 71
    new-instance v0, LJ/a;

    .line 72
    .line 73
    const-string v1, "BrowsingSecurity"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v0, LJ/a;->BrowsingSecurity:LJ/a;

    .line 80
    .line 81
    new-instance v0, LJ/a;

    .line 82
    .line 83
    const-string v1, "VpnIntegration"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v0, LJ/a;->VpnIntegration:LJ/a;

    .line 91
    .line 92
    new-instance v0, LJ/a;

    .line 93
    .line 94
    const-string v1, "GeneralSettings"

    .line 95
    .line 96
    const/16 v2, 0x9

    .line 97
    .line 98
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    sput-object v0, LJ/a;->GeneralSettings:LJ/a;

    .line 102
    .line 103
    new-instance v0, LJ/a;

    .line 104
    .line 105
    const-string v1, "AdvancedSettings"

    .line 106
    .line 107
    const/16 v2, 0xa

    .line 108
    .line 109
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    sput-object v0, LJ/a;->AdvancedSettings:LJ/a;

    .line 113
    .line 114
    new-instance v0, LJ/a;

    .line 115
    .line 116
    const-string v1, "NetworkSettings"

    .line 117
    .line 118
    const/16 v2, 0xb

    .line 119
    .line 120
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    sput-object v0, LJ/a;->NetworkSettings:LJ/a;

    .line 124
    .line 125
    new-instance v0, LJ/a;

    .line 126
    .line 127
    const-string v1, "PrivateBrowser"

    .line 128
    .line 129
    const/16 v2, 0xc

    .line 130
    .line 131
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 132
    .line 133
    .line 134
    sput-object v0, LJ/a;->PrivateBrowser:LJ/a;

    .line 135
    .line 136
    new-instance v0, LJ/a;

    .line 137
    .line 138
    const-string v1, "Extensions"

    .line 139
    .line 140
    const/16 v2, 0xd

    .line 141
    .line 142
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 143
    .line 144
    .line 145
    sput-object v0, LJ/a;->Extensions:LJ/a;

    .line 146
    .line 147
    new-instance v0, LJ/a;

    .line 148
    .line 149
    const-string v1, "LicenseInfo"

    .line 150
    .line 151
    const/16 v2, 0xe

    .line 152
    .line 153
    invoke-direct {v0, v1, v2}, LJ/a;-><init>(Ljava/lang/String;I)V

    .line 154
    .line 155
    .line 156
    sput-object v0, LJ/a;->LicenseInfo:LJ/a;

    .line 157
    .line 158
    invoke-static {}, LJ/a;->$values()[LJ/a;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    sput-object v0, LJ/a;->$VALUES:[LJ/a;

    .line 163
    .line 164
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    sput-object v0, LJ/a;->$ENTRIES:Lu6/a;

    .line 169
    .line 170
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getEntries()Lu6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu6/a<",
            "LJ/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LJ/a;->$ENTRIES:Lu6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LJ/a;
    .locals 1

    .line 1
    const-class v0, LJ/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LJ/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LJ/a;
    .locals 1

    .line 1
    sget-object v0, LJ/a;->$VALUES:[LJ/a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LJ/a;

    .line 8
    .line 9
    return-object v0
.end method
