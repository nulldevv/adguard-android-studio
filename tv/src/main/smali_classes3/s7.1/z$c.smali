.class public final enum Ls7/z$c;
.super Ljava/lang/Enum;
.source "WireFormat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls7/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ls7/z$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ls7/z$c;

.field public static final enum BOOLEAN:Ls7/z$c;

.field public static final enum BYTE_STRING:Ls7/z$c;

.field public static final enum DOUBLE:Ls7/z$c;

.field public static final enum ENUM:Ls7/z$c;

.field public static final enum FLOAT:Ls7/z$c;

.field public static final enum INT:Ls7/z$c;

.field public static final enum LONG:Ls7/z$c;

.field public static final enum MESSAGE:Ls7/z$c;

.field public static final enum STRING:Ls7/z$c;


# instance fields
.field private final defaultDefault:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, Ls7/z$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    const-string v3, "INT"

    .line 9
    .line 10
    invoke-direct {v0, v3, v1, v2}, Ls7/z$c;-><init>(Ljava/lang/String;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Ls7/z$c;->INT:Ls7/z$c;

    .line 14
    .line 15
    new-instance v1, Ls7/z$c;

    .line 16
    .line 17
    const-wide/16 v2, 0x0

    .line 18
    .line 19
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "LONG"

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    invoke-direct {v1, v3, v4, v2}, Ls7/z$c;-><init>(Ljava/lang/String;ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sput-object v1, Ls7/z$c;->LONG:Ls7/z$c;

    .line 30
    .line 31
    new-instance v2, Ls7/z$c;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const-string v4, "FLOAT"

    .line 39
    .line 40
    const/4 v5, 0x2

    .line 41
    invoke-direct {v2, v4, v5, v3}, Ls7/z$c;-><init>(Ljava/lang/String;ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    sput-object v2, Ls7/z$c;->FLOAT:Ls7/z$c;

    .line 45
    .line 46
    new-instance v3, Ls7/z$c;

    .line 47
    .line 48
    const-wide/16 v4, 0x0

    .line 49
    .line 50
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    const-string v5, "DOUBLE"

    .line 55
    .line 56
    const/4 v6, 0x3

    .line 57
    invoke-direct {v3, v5, v6, v4}, Ls7/z$c;-><init>(Ljava/lang/String;ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sput-object v3, Ls7/z$c;->DOUBLE:Ls7/z$c;

    .line 61
    .line 62
    new-instance v4, Ls7/z$c;

    .line 63
    .line 64
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 65
    .line 66
    const-string v6, "BOOLEAN"

    .line 67
    .line 68
    const/4 v7, 0x4

    .line 69
    invoke-direct {v4, v6, v7, v5}, Ls7/z$c;-><init>(Ljava/lang/String;ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    sput-object v4, Ls7/z$c;->BOOLEAN:Ls7/z$c;

    .line 73
    .line 74
    new-instance v5, Ls7/z$c;

    .line 75
    .line 76
    const/4 v6, 0x5

    .line 77
    const-string v7, ""

    .line 78
    .line 79
    const-string v8, "STRING"

    .line 80
    .line 81
    invoke-direct {v5, v8, v6, v7}, Ls7/z$c;-><init>(Ljava/lang/String;ILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    sput-object v5, Ls7/z$c;->STRING:Ls7/z$c;

    .line 85
    .line 86
    new-instance v6, Ls7/z$c;

    .line 87
    .line 88
    const/4 v7, 0x6

    .line 89
    sget-object v8, Ls7/d;->e:Ls7/d;

    .line 90
    .line 91
    const-string v9, "BYTE_STRING"

    .line 92
    .line 93
    invoke-direct {v6, v9, v7, v8}, Ls7/z$c;-><init>(Ljava/lang/String;ILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    sput-object v6, Ls7/z$c;->BYTE_STRING:Ls7/z$c;

    .line 97
    .line 98
    new-instance v7, Ls7/z$c;

    .line 99
    .line 100
    const-string v8, "ENUM"

    .line 101
    .line 102
    const/4 v9, 0x7

    .line 103
    const/4 v10, 0x0

    .line 104
    invoke-direct {v7, v8, v9, v10}, Ls7/z$c;-><init>(Ljava/lang/String;ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    sput-object v7, Ls7/z$c;->ENUM:Ls7/z$c;

    .line 108
    .line 109
    new-instance v8, Ls7/z$c;

    .line 110
    .line 111
    const-string v9, "MESSAGE"

    .line 112
    .line 113
    const/16 v11, 0x8

    .line 114
    .line 115
    invoke-direct {v8, v9, v11, v10}, Ls7/z$c;-><init>(Ljava/lang/String;ILjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    sput-object v8, Ls7/z$c;->MESSAGE:Ls7/z$c;

    .line 119
    .line 120
    filled-new-array/range {v0 .. v8}, [Ls7/z$c;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    sput-object v0, Ls7/z$c;->$VALUES:[Ls7/z$c;

    .line 125
    .line 126
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Ls7/z$c;->defaultDefault:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ls7/z$c;
    .locals 1

    .line 1
    const-class v0, Ls7/z$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ls7/z$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ls7/z$c;
    .locals 1

    .line 1
    sget-object v0, Ls7/z$c;->$VALUES:[Ls7/z$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ls7/z$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ls7/z$c;

    .line 8
    .line 9
    return-object v0
.end method
