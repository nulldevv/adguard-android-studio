.class public final enum Ll7/b$b$c$c;
.super Ljava/lang/Enum;
.source "ProtoBuf.java"

# interfaces
.implements Ls7/j$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll7/b$b$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ll7/b$b$c$c;",
        ">;",
        "Ls7/j$a;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ll7/b$b$c$c;

.field public static final enum ANNOTATION:Ll7/b$b$c$c;

.field public static final enum ARRAY:Ll7/b$b$c$c;

.field public static final enum BOOLEAN:Ll7/b$b$c$c;

.field public static final enum BYTE:Ll7/b$b$c$c;

.field public static final enum CHAR:Ll7/b$b$c$c;

.field public static final enum CLASS:Ll7/b$b$c$c;

.field public static final enum DOUBLE:Ll7/b$b$c$c;

.field public static final enum ENUM:Ll7/b$b$c$c;

.field public static final enum FLOAT:Ll7/b$b$c$c;

.field public static final enum INT:Ll7/b$b$c$c;

.field public static final enum LONG:Ll7/b$b$c$c;

.field public static final enum SHORT:Ll7/b$b$c$c;

.field public static final enum STRING:Ll7/b$b$c$c;

.field private static internalValueMap:Ls7/j$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls7/j$b<",
            "Ll7/b$b$c$c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    new-instance v0, Ll7/b$b$c$c;

    .line 2
    .line 3
    const-string v1, "BYTE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2, v2}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ll7/b$b$c$c;->BYTE:Ll7/b$b$c$c;

    .line 10
    .line 11
    new-instance v1, Ll7/b$b$c$c;

    .line 12
    .line 13
    const-string v2, "CHAR"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3, v3}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Ll7/b$b$c$c;->CHAR:Ll7/b$b$c$c;

    .line 20
    .line 21
    new-instance v2, Ll7/b$b$c$c;

    .line 22
    .line 23
    const-string v3, "SHORT"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4, v4}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Ll7/b$b$c$c;->SHORT:Ll7/b$b$c$c;

    .line 30
    .line 31
    new-instance v3, Ll7/b$b$c$c;

    .line 32
    .line 33
    const-string v4, "INT"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5, v5}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Ll7/b$b$c$c;->INT:Ll7/b$b$c$c;

    .line 40
    .line 41
    new-instance v4, Ll7/b$b$c$c;

    .line 42
    .line 43
    const-string v5, "LONG"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6, v6}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Ll7/b$b$c$c;->LONG:Ll7/b$b$c$c;

    .line 50
    .line 51
    new-instance v5, Ll7/b$b$c$c;

    .line 52
    .line 53
    const-string v6, "FLOAT"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7, v7}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Ll7/b$b$c$c;->FLOAT:Ll7/b$b$c$c;

    .line 60
    .line 61
    new-instance v6, Ll7/b$b$c$c;

    .line 62
    .line 63
    const-string v7, "DOUBLE"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8, v8, v8}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 67
    .line 68
    .line 69
    sput-object v6, Ll7/b$b$c$c;->DOUBLE:Ll7/b$b$c$c;

    .line 70
    .line 71
    new-instance v7, Ll7/b$b$c$c;

    .line 72
    .line 73
    const-string v8, "BOOLEAN"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9, v9, v9}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 77
    .line 78
    .line 79
    sput-object v7, Ll7/b$b$c$c;->BOOLEAN:Ll7/b$b$c$c;

    .line 80
    .line 81
    new-instance v8, Ll7/b$b$c$c;

    .line 82
    .line 83
    const-string v9, "STRING"

    .line 84
    .line 85
    const/16 v10, 0x8

    .line 86
    .line 87
    invoke-direct {v8, v9, v10, v10, v10}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 88
    .line 89
    .line 90
    sput-object v8, Ll7/b$b$c$c;->STRING:Ll7/b$b$c$c;

    .line 91
    .line 92
    new-instance v9, Ll7/b$b$c$c;

    .line 93
    .line 94
    const-string v10, "CLASS"

    .line 95
    .line 96
    const/16 v11, 0x9

    .line 97
    .line 98
    invoke-direct {v9, v10, v11, v11, v11}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 99
    .line 100
    .line 101
    sput-object v9, Ll7/b$b$c$c;->CLASS:Ll7/b$b$c$c;

    .line 102
    .line 103
    new-instance v10, Ll7/b$b$c$c;

    .line 104
    .line 105
    const-string v11, "ENUM"

    .line 106
    .line 107
    const/16 v12, 0xa

    .line 108
    .line 109
    invoke-direct {v10, v11, v12, v12, v12}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 110
    .line 111
    .line 112
    sput-object v10, Ll7/b$b$c$c;->ENUM:Ll7/b$b$c$c;

    .line 113
    .line 114
    new-instance v11, Ll7/b$b$c$c;

    .line 115
    .line 116
    const-string v12, "ANNOTATION"

    .line 117
    .line 118
    const/16 v13, 0xb

    .line 119
    .line 120
    invoke-direct {v11, v12, v13, v13, v13}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 121
    .line 122
    .line 123
    sput-object v11, Ll7/b$b$c$c;->ANNOTATION:Ll7/b$b$c$c;

    .line 124
    .line 125
    new-instance v12, Ll7/b$b$c$c;

    .line 126
    .line 127
    const-string v13, "ARRAY"

    .line 128
    .line 129
    const/16 v14, 0xc

    .line 130
    .line 131
    invoke-direct {v12, v13, v14, v14, v14}, Ll7/b$b$c$c;-><init>(Ljava/lang/String;III)V

    .line 132
    .line 133
    .line 134
    sput-object v12, Ll7/b$b$c$c;->ARRAY:Ll7/b$b$c$c;

    .line 135
    .line 136
    filled-new-array/range {v0 .. v12}, [Ll7/b$b$c$c;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    sput-object v0, Ll7/b$b$c$c;->$VALUES:[Ll7/b$b$c$c;

    .line 141
    .line 142
    new-instance v0, Ll7/b$b$c$c$a;

    .line 143
    .line 144
    invoke-direct {v0}, Ll7/b$b$c$c$a;-><init>()V

    .line 145
    .line 146
    .line 147
    sput-object v0, Ll7/b$b$c$c;->internalValueMap:Ls7/j$b;

    .line 148
    .line 149
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;III)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p4, p0, Ll7/b$b$c$c;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(I)Ll7/b$b$c$c;
    .locals 0

    packed-switch p0, :pswitch_data_0

    const/4 p0, 0x0

    return-object p0

    .line 2
    :pswitch_0
    sget-object p0, Ll7/b$b$c$c;->ARRAY:Ll7/b$b$c$c;

    return-object p0

    .line 3
    :pswitch_1
    sget-object p0, Ll7/b$b$c$c;->ANNOTATION:Ll7/b$b$c$c;

    return-object p0

    .line 4
    :pswitch_2
    sget-object p0, Ll7/b$b$c$c;->ENUM:Ll7/b$b$c$c;

    return-object p0

    .line 5
    :pswitch_3
    sget-object p0, Ll7/b$b$c$c;->CLASS:Ll7/b$b$c$c;

    return-object p0

    .line 6
    :pswitch_4
    sget-object p0, Ll7/b$b$c$c;->STRING:Ll7/b$b$c$c;

    return-object p0

    .line 7
    :pswitch_5
    sget-object p0, Ll7/b$b$c$c;->BOOLEAN:Ll7/b$b$c$c;

    return-object p0

    .line 8
    :pswitch_6
    sget-object p0, Ll7/b$b$c$c;->DOUBLE:Ll7/b$b$c$c;

    return-object p0

    .line 9
    :pswitch_7
    sget-object p0, Ll7/b$b$c$c;->FLOAT:Ll7/b$b$c$c;

    return-object p0

    .line 10
    :pswitch_8
    sget-object p0, Ll7/b$b$c$c;->LONG:Ll7/b$b$c$c;

    return-object p0

    .line 11
    :pswitch_9
    sget-object p0, Ll7/b$b$c$c;->INT:Ll7/b$b$c$c;

    return-object p0

    .line 12
    :pswitch_a
    sget-object p0, Ll7/b$b$c$c;->SHORT:Ll7/b$b$c$c;

    return-object p0

    .line 13
    :pswitch_b
    sget-object p0, Ll7/b$b$c$c;->CHAR:Ll7/b$b$c$c;

    return-object p0

    .line 14
    :pswitch_c
    sget-object p0, Ll7/b$b$c$c;->BYTE:Ll7/b$b$c$c;

    return-object p0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static valueOf(Ljava/lang/String;)Ll7/b$b$c$c;
    .locals 1

    .line 1
    const-class v0, Ll7/b$b$c$c;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ll7/b$b$c$c;

    return-object p0
.end method

.method public static values()[Ll7/b$b$c$c;
    .locals 1

    .line 1
    sget-object v0, Ll7/b$b$c$c;->$VALUES:[Ll7/b$b$c$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ll7/b$b$c$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ll7/b$b$c$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 1

    .line 1
    iget v0, p0, Ll7/b$b$c$c;->value:I

    .line 2
    .line 3
    return v0
.end method
