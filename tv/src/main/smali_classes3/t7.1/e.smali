.class public final enum Lt7/e;
.super Ljava/lang/Enum;
.source "DescriptorRenderer.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt7/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lt7/e;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lu6/a;

.field private static final synthetic $VALUES:[Lt7/e;

.field public static final enum ACTUAL:Lt7/e;

.field public static final ALL:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lt7/e;",
            ">;"
        }
    .end annotation
.end field

.field public static final ALL_EXCEPT_ANNOTATIONS:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lt7/e;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum ANNOTATIONS:Lt7/e;

.field public static final enum CONST:Lt7/e;

.field public static final Companion:Lt7/e$a;

.field public static final enum DATA:Lt7/e;

.field public static final enum EXPECT:Lt7/e;

.field public static final enum FUN:Lt7/e;

.field public static final enum INLINE:Lt7/e;

.field public static final enum INNER:Lt7/e;

.field public static final enum LATEINIT:Lt7/e;

.field public static final enum MEMBER_KIND:Lt7/e;

.field public static final enum MODALITY:Lt7/e;

.field public static final enum OVERRIDE:Lt7/e;

.field public static final enum VALUE:Lt7/e;

.field public static final enum VISIBILITY:Lt7/e;


# instance fields
.field private final includeByDefault:Z


# direct methods
.method private static final synthetic $values()[Lt7/e;
    .locals 14

    .line 1
    sget-object v0, Lt7/e;->VISIBILITY:Lt7/e;

    .line 2
    .line 3
    sget-object v1, Lt7/e;->MODALITY:Lt7/e;

    .line 4
    .line 5
    sget-object v2, Lt7/e;->OVERRIDE:Lt7/e;

    .line 6
    .line 7
    sget-object v3, Lt7/e;->ANNOTATIONS:Lt7/e;

    .line 8
    .line 9
    sget-object v4, Lt7/e;->INNER:Lt7/e;

    .line 10
    .line 11
    sget-object v5, Lt7/e;->MEMBER_KIND:Lt7/e;

    .line 12
    .line 13
    sget-object v6, Lt7/e;->DATA:Lt7/e;

    .line 14
    .line 15
    sget-object v7, Lt7/e;->INLINE:Lt7/e;

    .line 16
    .line 17
    sget-object v8, Lt7/e;->EXPECT:Lt7/e;

    .line 18
    .line 19
    sget-object v9, Lt7/e;->ACTUAL:Lt7/e;

    .line 20
    .line 21
    sget-object v10, Lt7/e;->CONST:Lt7/e;

    .line 22
    .line 23
    sget-object v11, Lt7/e;->LATEINIT:Lt7/e;

    .line 24
    .line 25
    sget-object v12, Lt7/e;->FUN:Lt7/e;

    .line 26
    .line 27
    sget-object v13, Lt7/e;->VALUE:Lt7/e;

    .line 28
    .line 29
    filled-new-array/range {v0 .. v13}, [Lt7/e;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lt7/e;

    .line 2
    .line 3
    const-string v1, "VISIBILITY"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lt7/e;->VISIBILITY:Lt7/e;

    .line 11
    .line 12
    new-instance v0, Lt7/e;

    .line 13
    .line 14
    const-string v1, "MODALITY"

    .line 15
    .line 16
    invoke-direct {v0, v1, v3, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lt7/e;->MODALITY:Lt7/e;

    .line 20
    .line 21
    new-instance v0, Lt7/e;

    .line 22
    .line 23
    const-string v1, "OVERRIDE"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v0, v1, v4, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lt7/e;->OVERRIDE:Lt7/e;

    .line 30
    .line 31
    new-instance v0, Lt7/e;

    .line 32
    .line 33
    const-string v1, "ANNOTATIONS"

    .line 34
    .line 35
    const/4 v4, 0x3

    .line 36
    invoke-direct {v0, v1, v4, v2}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lt7/e;->ANNOTATIONS:Lt7/e;

    .line 40
    .line 41
    new-instance v0, Lt7/e;

    .line 42
    .line 43
    const-string v1, "INNER"

    .line 44
    .line 45
    const/4 v4, 0x4

    .line 46
    invoke-direct {v0, v1, v4, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lt7/e;->INNER:Lt7/e;

    .line 50
    .line 51
    new-instance v0, Lt7/e;

    .line 52
    .line 53
    const-string v1, "MEMBER_KIND"

    .line 54
    .line 55
    const/4 v4, 0x5

    .line 56
    invoke-direct {v0, v1, v4, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lt7/e;->MEMBER_KIND:Lt7/e;

    .line 60
    .line 61
    new-instance v0, Lt7/e;

    .line 62
    .line 63
    const-string v1, "DATA"

    .line 64
    .line 65
    const/4 v4, 0x6

    .line 66
    invoke-direct {v0, v1, v4, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lt7/e;->DATA:Lt7/e;

    .line 70
    .line 71
    new-instance v0, Lt7/e;

    .line 72
    .line 73
    const-string v1, "INLINE"

    .line 74
    .line 75
    const/4 v4, 0x7

    .line 76
    invoke-direct {v0, v1, v4, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lt7/e;->INLINE:Lt7/e;

    .line 80
    .line 81
    new-instance v0, Lt7/e;

    .line 82
    .line 83
    const-string v1, "EXPECT"

    .line 84
    .line 85
    const/16 v4, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v4, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lt7/e;->EXPECT:Lt7/e;

    .line 91
    .line 92
    new-instance v0, Lt7/e;

    .line 93
    .line 94
    const-string v1, "ACTUAL"

    .line 95
    .line 96
    const/16 v4, 0x9

    .line 97
    .line 98
    invoke-direct {v0, v1, v4, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 99
    .line 100
    .line 101
    sput-object v0, Lt7/e;->ACTUAL:Lt7/e;

    .line 102
    .line 103
    new-instance v0, Lt7/e;

    .line 104
    .line 105
    const-string v1, "CONST"

    .line 106
    .line 107
    const/16 v4, 0xa

    .line 108
    .line 109
    invoke-direct {v0, v1, v4, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 110
    .line 111
    .line 112
    sput-object v0, Lt7/e;->CONST:Lt7/e;

    .line 113
    .line 114
    new-instance v0, Lt7/e;

    .line 115
    .line 116
    const-string v1, "LATEINIT"

    .line 117
    .line 118
    const/16 v4, 0xb

    .line 119
    .line 120
    invoke-direct {v0, v1, v4, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 121
    .line 122
    .line 123
    sput-object v0, Lt7/e;->LATEINIT:Lt7/e;

    .line 124
    .line 125
    new-instance v0, Lt7/e;

    .line 126
    .line 127
    const-string v1, "FUN"

    .line 128
    .line 129
    const/16 v4, 0xc

    .line 130
    .line 131
    invoke-direct {v0, v1, v4, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lt7/e;->FUN:Lt7/e;

    .line 135
    .line 136
    new-instance v0, Lt7/e;

    .line 137
    .line 138
    const-string v1, "VALUE"

    .line 139
    .line 140
    const/16 v4, 0xd

    .line 141
    .line 142
    invoke-direct {v0, v1, v4, v3}, Lt7/e;-><init>(Ljava/lang/String;IZ)V

    .line 143
    .line 144
    .line 145
    sput-object v0, Lt7/e;->VALUE:Lt7/e;

    .line 146
    .line 147
    invoke-static {}, Lt7/e;->$values()[Lt7/e;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    sput-object v0, Lt7/e;->$VALUES:[Lt7/e;

    .line 152
    .line 153
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    sput-object v0, Lt7/e;->$ENTRIES:Lu6/a;

    .line 158
    .line 159
    new-instance v0, Lt7/e$a;

    .line 160
    .line 161
    const/4 v1, 0x0

    .line 162
    invoke-direct {v0, v1}, Lt7/e$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 163
    .line 164
    .line 165
    sput-object v0, Lt7/e;->Companion:Lt7/e$a;

    .line 166
    .line 167
    invoke-static {}, Lt7/e;->values()[Lt7/e;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    new-instance v1, Ljava/util/ArrayList;

    .line 172
    .line 173
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 174
    .line 175
    .line 176
    array-length v3, v0

    .line 177
    :goto_0
    if-ge v2, v3, :cond_1

    .line 178
    .line 179
    aget-object v4, v0, v2

    .line 180
    .line 181
    iget-boolean v5, v4, Lt7/e;->includeByDefault:Z

    .line 182
    .line 183
    if-eqz v5, :cond_0

    .line 184
    .line 185
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 189
    .line 190
    goto :goto_0

    .line 191
    :cond_1
    invoke-static {v1}, Ln6/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    sput-object v0, Lt7/e;->ALL_EXCEPT_ANNOTATIONS:Ljava/util/Set;

    .line 196
    .line 197
    invoke-static {}, Lt7/e;->values()[Lt7/e;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-static {v0}, Ln6/i;->G0([Ljava/lang/Object;)Ljava/util/Set;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    sput-object v0, Lt7/e;->ALL:Ljava/util/Set;

    .line 206
    .line 207
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lt7/e;->includeByDefault:Z

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lt7/e;
    .locals 1

    .line 1
    const-class v0, Lt7/e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lt7/e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lt7/e;
    .locals 1

    .line 1
    sget-object v0, Lt7/e;->$VALUES:[Lt7/e;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lt7/e;

    .line 8
    .line 9
    return-object v0
.end method
