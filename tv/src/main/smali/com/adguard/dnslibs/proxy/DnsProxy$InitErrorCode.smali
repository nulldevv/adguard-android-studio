.class public final enum Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;
.super Ljava/lang/Enum;
.source "DnsProxy.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/dnslibs/proxy/DnsProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "InitErrorCode"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum EMPTY_PROXY:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum EVENT_LOOP_NOT_SET:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum FALLBACK_FILTER_INIT_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum FILTER_LOAD_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum INVALID_ADDRESS:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum INVALID_IPV4:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum INVALID_IPV6:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum LISTENER_INIT_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum MEM_LIMIT_REACHED:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum NON_UNIQUE_FILTER_ID:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum OK:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum PROTOCOL_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum PROXY_NOT_SET:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

.field public static final enum UPSTREAM_INIT_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;


# direct methods
.method private static synthetic $values()[Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;
    .locals 14

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->PROXY_NOT_SET:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->EVENT_LOOP_NOT_SET:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->INVALID_ADDRESS:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->EMPTY_PROXY:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->PROTOCOL_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 10
    .line 11
    sget-object v5, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->LISTENER_INIT_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 12
    .line 13
    sget-object v6, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->INVALID_IPV4:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 14
    .line 15
    sget-object v7, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->INVALID_IPV6:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 16
    .line 17
    sget-object v8, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->UPSTREAM_INIT_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 18
    .line 19
    sget-object v9, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->FALLBACK_FILTER_INIT_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 20
    .line 21
    sget-object v10, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->FILTER_LOAD_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 22
    .line 23
    sget-object v11, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->MEM_LIMIT_REACHED:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 24
    .line 25
    sget-object v12, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->NON_UNIQUE_FILTER_ID:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 26
    .line 27
    sget-object v13, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->OK:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 28
    .line 29
    filled-new-array/range {v0 .. v13}, [Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 2
    .line 3
    const-string v1, "PROXY_NOT_SET"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->PROXY_NOT_SET:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 12
    .line 13
    const-string v1, "EVENT_LOOP_NOT_SET"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->EVENT_LOOP_NOT_SET:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 22
    .line 23
    const-string v1, "INVALID_ADDRESS"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->INVALID_ADDRESS:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 32
    .line 33
    const-string v1, "EMPTY_PROXY"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->EMPTY_PROXY:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 42
    .line 43
    const-string v1, "PROTOCOL_ERROR"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->PROTOCOL_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 50
    .line 51
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 52
    .line 53
    const-string v1, "LISTENER_INIT_ERROR"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->LISTENER_INIT_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 60
    .line 61
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 62
    .line 63
    const-string v1, "INVALID_IPV4"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->INVALID_IPV4:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 70
    .line 71
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 72
    .line 73
    const-string v1, "INVALID_IPV6"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->INVALID_IPV6:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 80
    .line 81
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 82
    .line 83
    const-string v1, "UPSTREAM_INIT_ERROR"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->UPSTREAM_INIT_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 91
    .line 92
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 93
    .line 94
    const-string v1, "FALLBACK_FILTER_INIT_ERROR"

    .line 95
    .line 96
    const/16 v2, 0x9

    .line 97
    .line 98
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->FALLBACK_FILTER_INIT_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 102
    .line 103
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 104
    .line 105
    const-string v1, "FILTER_LOAD_ERROR"

    .line 106
    .line 107
    const/16 v2, 0xa

    .line 108
    .line 109
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->FILTER_LOAD_ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 113
    .line 114
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 115
    .line 116
    const-string v1, "MEM_LIMIT_REACHED"

    .line 117
    .line 118
    const/16 v2, 0xb

    .line 119
    .line 120
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->MEM_LIMIT_REACHED:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 124
    .line 125
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 126
    .line 127
    const-string v1, "NON_UNIQUE_FILTER_ID"

    .line 128
    .line 129
    const/16 v2, 0xc

    .line 130
    .line 131
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->NON_UNIQUE_FILTER_ID:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 135
    .line 136
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 137
    .line 138
    const-string v1, "OK"

    .line 139
    .line 140
    const/16 v2, 0xd

    .line 141
    .line 142
    invoke-direct {v0, v1, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;-><init>(Ljava/lang/String;I)V

    .line 143
    .line 144
    .line 145
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->OK:Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 146
    .line 147
    invoke-static {}, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->$values()[Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    sput-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->$VALUES:[Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 152
    .line 153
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

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->$VALUES:[Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/dnslibs/proxy/DnsProxy$InitErrorCode;

    .line 8
    .line 9
    return-object v0
.end method
