package io.github.xboto.termrovercfaccess;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.Socket;

public final class Names {
    public final String version;

    public final String unit;
    public final String fn0;
    public final String fn1;
    public final String modifier;
    public final String modifierCompanion;
    public final String composer;
    public final String switchColors;
    public final String shape;
    public final String continuation;

    public final String metaReader;
    public final String sessionsReader;
    public final String cctBackend;
    public final String cctUpload;
    public final String cctRequest;
    public final String cctRequestUrlField;
    public final String cctResponse;
    public final String crashWriter;
    public final String crashWriterMethod;
    public final String aboutReader;
    public final String aboutReaderMethod;
    public final String switchCallback;
    public final String rowToggle;
    public final int telemetrySwitchKind;
    public final int telemetryRowKind;
    public final String telemetryKindField;
    public final String telemetrySwitchStateField;

    public final String themes;
    public final String theme;
    public final String themeChrome;

    public final String conn;
    public final String connHost;
    public final String connPort;
    public final String connSocket;
    public final String connCancel;
    public final String connSuspend;
    public final String connSuspendFn;
    public final String suspendStateField;
    public final String suspendConnField;
    public final String transportFactory;
    public final String factoryKindField;
    public final String factoryTimeoutField;
    public final String factoryTargetField;
    public final int directKind;
    public final String socketTransport;

    public final String formFields;
    public final String formField;
    public final String fieldRestart;

    public final int formLabelArg;
    public final int formValueArg;
    public final int formOnChangeArg;
    public final int formModifierArg;
    public final int formComposerArg;
    public final int formDefaultsArg;

    public final int formModifierDefaultMask;
    public final String rows;
    public final String toggleRow;
    public final int graphicsLayerFloats;
    public final int graphicsLayerAlphaMask;
    public final String authOwner;
    public final String authRow;
    public final String authOption;
    public final String authEnum;
    public final String authKeyField;
    public final String authTailscaleField;
    public final String transportEnum;
    public final String transportSshField;
    public final String transportMoshField;
    public final String transportPickerOwner;
    public final String transportPicker;

    public final String clipOwner;
    public final String clip;
    public final String borderOwner;
    public final String border;
    public final String rectShapeOwner;
    public final String rectShape;
    public final String roundedOwner;
    public final String rounded;
    public final String spOwner;
    public final String sp;
    public final String switchColorsOwner;
    public final String switchColorsFn;
    public final String fontWeight;
    public final String fontWeightSemiBold;
    public final String modifierCompanionField;
    public final String fontFamily;
    public final String textDecoration;
    public final String textAlign;
    public final String textStyle;
    public final String text;
    public final String colors;

    public final String profile;
    public final String menu;
    public final String menuRow;
    public final String menuItems;
    public final String session;
    public final int sessionParams;
    public final String switcher;
    public final boolean switcherNoteArg;
    public final String note;
    public final String popup;
    public final String quickSettings;
    public final String quickSettingsBody;
    public final String quickSettingsHost;

    private Names(Builder b) {
        version = b.version;
        unit = b.unit; fn0 = b.fn0; fn1 = b.fn1; modifier = b.modifier;
        modifierCompanion = b.modifierCompanion; composer = b.composer;
        switchColors = b.switchColors; shape = b.shape; continuation = b.continuation;
        metaReader = b.metaReader; sessionsReader = b.sessionsReader; cctBackend = b.cctBackend;
        cctUpload = b.cctUpload; cctRequest = b.cctRequest;
        cctRequestUrlField = b.cctRequestUrlField;
        cctResponse = b.cctResponse;
        crashWriter = b.crashWriter; crashWriterMethod = b.crashWriterMethod;
        aboutReader = b.aboutReader;

        aboutReaderMethod = b.aboutReaderMethod;
        switchCallback = b.switchCallback; rowToggle = b.rowToggle;
        telemetrySwitchKind = b.telemetrySwitchKind;
        telemetryRowKind = b.telemetryRowKind;
        telemetryKindField = b.telemetryKindField;
        telemetrySwitchStateField = b.telemetrySwitchStateField;
        themes = b.themes; theme = b.theme; themeChrome = b.themeChrome;
        conn = b.conn; connHost = b.connHost; connPort = b.connPort;
        connSocket = b.connSocket; connCancel = b.connCancel;
        connSuspend = b.connSuspend; connSuspendFn = b.connSuspendFn;
        suspendStateField = b.suspendStateField; suspendConnField = b.suspendConnField;
        transportFactory = b.transportFactory;
        factoryKindField = b.factoryKindField; factoryTimeoutField = b.factoryTimeoutField;
        factoryTargetField = b.factoryTargetField;
        directKind = b.directKind;
        socketTransport = b.socketTransport;
        formFields = b.formFields; formField = b.formField; fieldRestart = b.fieldRestart;
        formLabelArg = b.formLabelArg; formValueArg = b.formValueArg;
        formOnChangeArg = b.formOnChangeArg; formModifierArg = b.formModifierArg;
        formComposerArg = b.formComposerArg; formDefaultsArg = b.formDefaultsArg;
        formModifierDefaultMask = b.formModifierDefaultMask;
        rows = b.rows; toggleRow = b.toggleRow; graphicsLayerFloats = b.graphicsLayerFloats;
        graphicsLayerAlphaMask = b.graphicsLayerAlphaMask;
        authOwner = b.authOwner;
        authRow = b.authRow; authOption = b.authOption; authEnum = b.authEnum;
        authKeyField = b.authKeyField; authTailscaleField = b.authTailscaleField;
        transportEnum = b.transportEnum;
        transportSshField = b.transportSshField; transportMoshField = b.transportMoshField;
        transportPickerOwner = b.transportPickerOwner;
        transportPicker = b.transportPicker;
        clipOwner = b.clipOwner; clip = b.clip; borderOwner = b.borderOwner; border = b.border;
        rectShapeOwner = b.rectShapeOwner; rectShape = b.rectShape; roundedOwner = b.roundedOwner;
        rounded = b.rounded; spOwner = b.spOwner; sp = b.sp; switchColorsOwner = b.switchColorsOwner;
        switchColorsFn = b.switchColorsFn; fontWeight = b.fontWeight;
        fontWeightSemiBold = b.fontWeightSemiBold;
        modifierCompanionField = b.modifierCompanionField;
        fontFamily = b.fontFamily;
        textDecoration = b.textDecoration; textAlign = b.textAlign; textStyle = b.textStyle;
        text = b.text; colors = b.colors;
        profile = b.profile; menu = b.menu; menuRow = b.menuRow; menuItems = b.menuItems;
        session = b.session; sessionParams = b.sessionParams; switcher = b.switcher;
        switcherNoteArg = b.switcherNoteArg; note = b.note; popup = b.popup;
        quickSettings = b.quickSettings; quickSettingsBody = b.quickSettingsBody;
        quickSettingsHost = b.quickSettingsHost;
    }

    static final Names V1_3_1 = new Builder() {{
        version = "1.3.1";
        unit = "jf5"; fn0 = "sy1"; fn1 = "ty1"; modifier = "v53"; modifierCompanion = "s53";
        composer = "xr0"; switchColors = "nx4"; shape = "ik4"; continuation = "ow0";
        metaReader = "az5"; sessionsReader = "qy2"; cctBackend = "ma"; cctUpload = "e";
        cctRequest = "zg0"; cctResponse = "tj0"; crashWriter = "oz4"; crashWriterMethod = "e";
        aboutReader = "mj4"; switchCallback = "qj"; rowToggle = "zj";
        themes = "z65"; theme = "uz4"; themeChrome = "ll0";
        conn = "rs4"; connSocket = "C"; connCancel = "F"; connSuspend = "G"; connSuspendFn = "nr4";
        transportFactory = "uk"; directKind = 10; socketTransport = "ip4";
        formFields = "e06"; formField = "q"; fieldRestart = "n52"; rows = "w25"; toggleRow = "Z";
        graphicsLayerFloats = 4; graphicsLayerAlphaMask = 1 | 2 | 32 | 2048 | 4096;
        authRow = "k"; authOption = "j"; authEnum = "t10"; transportEnum = "gt0";
        transportPickerOwner = "i23"; transportPicker = "e";
        clipOwner = "dl2"; clip = "v"; borderOwner = "ug5"; border = "g"; rectShapeOwner = "ug5";
        rectShape = "i"; roundedOwner = "j64"; rounded = "b"; spOwner = "v65"; sp = "c";
        switchColorsOwner = "kg2"; switchColorsFn = "m"; fontWeight = "gv1"; fontFamily = "bu1";
        textDecoration = "q35"; textAlign = "j35"; textStyle = "q65"; text = "r55"; colors = "si3";
        profile = "l62"; menu = "wo"; menuRow = "p"; menuItems = "n";
        session = "f"; sessionParams = 34; switcher = "f0"; switcherNoteArg = false;
        note = "h0"; popup = "z15";
    }}.build();

    static final Names V1_4_0 = new Builder() {{
        version = "1.4.0";
        unit = "l16"; fn0 = "u22"; fn1 = "v22"; modifier = "uq3"; modifierCompanion = "rq3";
        composer = "ws0"; switchColors = "fk5"; shape = "y55"; continuation = "mx0";
        metaReader = "al6"; sessionsReader = "qj3"; cctBackend = "ib"; cctUpload = "d";
        cctRequest = "yh0"; cctResponse = "sk0"; crashWriter = "r95"; crashWriterMethod = "a";
        aboutReader = "e55"; switchCallback = "mk"; rowToggle = "vk";
        themes = "xs5"; theme = "nm5"; themeChrome = "km0";
        conn = "mf5"; connSocket = "D"; connCancel = "I"; connSuspend = "J"; connSuspendFn = "ge5";
        transportFactory = "ql"; directKind = -1; socketTransport = "pb5";
        formFields = "k17"; formField = "s"; fieldRestart = "vq2"; rows = "ia5"; toggleRow = "Z";
        graphicsLayerFloats = 5; graphicsLayerAlphaMask = 1 | 2 | 0x20 | 0x100 | 0x800 | 0x1000;
        authRow = "l"; authOption = "k"; authEnum = "r20"; transportEnum = "eu0";
        transportPickerOwner = "iz5"; transportPicker = "a";
        clipOwner = "iz5"; clip = "s"; borderOwner = "ef6"; border = "q"; rectShapeOwner = "xb6";
        rectShape = "e"; roundedOwner = "tr4"; rounded = "b"; spOwner = "f95"; sp = "m";
        switchColorsOwner = "jm6"; switchColorsFn = "b"; fontWeight = "fz1"; fontFamily = "ay1";
        textDecoration = "dq5"; textAlign = "wp5"; textStyle = "qs5"; text = "vr5"; colors = "t34";
        profile = "tr2"; menu = "qx0"; menuRow = "o"; menuItems = "m";
        session = "f"; sessionParams = 36; switcher = "f0"; switcherNoteArg = true;
        quickSettings = "y"; quickSettingsBody = "x"; quickSettingsHost = "pa";
    }}.build();

    static final Names V1_4_1 = new Builder() {{
        version = "1.4.1";
        unit = "q16"; fn0 = "z22"; fn1 = "a32"; modifier = "zq3"; modifierCompanion = "wq3";
        composer = "bt0"; switchColors = "jk5"; shape = "d65"; continuation = "sx0";
        metaReader = "fl6"; sessionsReader = "vj3"; cctBackend = "ib"; cctUpload = "d";
        cctRequest = "di0"; cctResponse = "xk0"; crashWriter = "w95"; crashWriterMethod = "a";
        aboutReader = "j55"; switchCallback = "sk"; rowToggle = "bl";
        themes = "ct5"; theme = "sm5"; themeChrome = "pm0";
        conn = "qf5"; connSocket = "D"; connCancel = "I"; connSuspend = "J"; connSuspendFn = "ke5";
        transportFactory = "wl"; directKind = -1; socketTransport = "ub5";
        formFields = "p17"; formField = "s"; fieldRestart = "ar2"; rows = "na5"; toggleRow = "Z";
        graphicsLayerFloats = 5; graphicsLayerAlphaMask = 1 | 2 | 0x20 | 0x100 | 0x800 | 0x1000;
        authRow = "l"; authOption = "k"; authEnum = "w20"; transportEnum = "ju0";
        transportPickerOwner = "nz5"; transportPicker = "a";
        clipOwner = "nz5"; clip = "s"; borderOwner = "jf6"; border = "q"; rectShapeOwner = "cc6";
        rectShape = "e"; roundedOwner = "yr4"; rounded = "b"; spOwner = "k95"; sp = "m";
        switchColorsOwner = "om6"; switchColorsFn = "b"; fontWeight = "kz1"; fontFamily = "fy1";
        textDecoration = "iq5"; textAlign = "bq5"; textStyle = "vs5"; text = "as5"; colors = "z34";
        profile = "yr2"; menu = "wx0"; menuRow = "o"; menuItems = "m";
        session = "f"; sessionParams = 36; switcher = "f0"; switcherNoteArg = true;
        quickSettings = "y"; quickSettingsBody = "x"; quickSettingsHost = "pa";
    }}.build();

    static final Names V1_4_2 = new Builder() {{
        version = "1.4.2";
        unit = "m36"; fn0 = "i32"; fn1 = "j32"; modifier = "zs3"; modifierCompanion = "ws3";
        composer = "ht0"; switchColors = "em5"; shape = "a85"; continuation = "xx0";
        metaReader = "cn6"; sessionsReader = "sl3"; cctBackend = "mb"; cctUpload = "d";
        cctRequest = "ii0"; cctResponse = "cl0"; crashWriter = "vb5"; crashWriterMethod = "a";
        aboutReader = "i75"; switchCallback = "el"; rowToggle = "yk";
        themes = "yu5"; theme = "lo5"; themeChrome = "um0";
        conn = "lh5"; connSocket = "D"; connCancel = "I"; connSuspend = "J"; connSuspendFn = "fg5";
        transportFactory = "bm"; directKind = -1; socketTransport = "td5";
        formFields = "fq0"; formField = "s"; fieldRestart = "ps2"; rows = "mc5"; toggleRow = "Z";
        graphicsLayerFloats = 5; graphicsLayerAlphaMask = 1 | 2 | 0x20 | 0x100 | 0x800 | 0x1000;
        authRow = "l"; authOption = "k"; authEnum = "b30"; transportEnum = "pu0";
        transportPickerOwner = "x46"; transportPicker = "a";
        clipOwner = "x46"; clip = "o"; borderOwner = "ho6"; border = "j"; rectShapeOwner = "ij6";
        rectShape = "i"; roundedOwner = "rt4"; rounded = "b"; spOwner = "jb5"; sp = "m";
        switchColorsOwner = "lo6"; switchColorsFn = "b"; fontWeight = "vz1"; fontFamily = "qy1";
        textDecoration = "es5"; textAlign = "xr5"; textStyle = "ru5"; text = "wt5"; colors = "z54";
        profile = "nt2"; menu = "u31"; menuRow = "R"; menuItems = "P";
        session = "f"; sessionParams = 36; switcher = "f0"; switcherNoteArg = true;
        quickSettings = "y"; quickSettingsBody = "x"; quickSettingsHost = "ta";
    }}.build();

    static final Names V1_5_0 = new Builder() {{
        version = "1.5.0";
        unit = "fq6"; fn0 = "f72"; fn1 = "g72"; modifier = "p14"; modifierCompanion = "m14";
        composer = "nu0"; switchColors = "l86"; shape = "iu5"; continuation = "ez0";
        metaReader = "y97"; sessionsReader = "ls3"; cctBackend = "qb"; cctUpload = "c";
        cctRequest = "zi0"; cctResponse = "ul0"; crashWriter = "xw4"; crashWriterMethod = "c";
        aboutReader = "pt5"; switchCallback = "ll"; rowToggle = "fl";
        themes = "jh6"; theme = "ta6"; themeChrome = "mn0";
        conn = "i36"; connSocket = "D"; connCancel = "I"; connSuspend = "J"; connSuspendFn = "c26";
        transportFactory = "im"; directKind = -1; socketTransport = "nz5";
        formFields = "g61"; formField = "m"; fieldRestart = "dz2"; rows = "k15"; toggleRow = "a0";
        graphicsLayerFloats = 5; graphicsLayerAlphaMask = 1 | 2 | 0x20 | 0x100 | 0x800 | 0x1000;
        authRow = "c"; authOption = "b"; authEnum = "k30"; transportEnum = "xv0";
        transportPickerOwner = "gv7"; transportPicker = "b";
        clipOwner = "me0"; clip = "p"; borderOwner = "g61"; border = "S"; rectShapeOwner = "fr0";
        rectShape = "y"; roundedOwner = "sf5"; rounded = "b"; spOwner = "tw4"; sp = "r";
        switchColorsOwner = "cq4"; switchColorsFn = "c"; fontWeight = "p32"; fontFamily = "k22";
        textDecoration = "le6"; textAlign = "ee6"; textStyle = "zg6"; text = "eg6"; colors = "te4";
        profile = "yz2"; menu = "cy3"; menuRow = "t"; menuItems = "r";
        session = "f"; sessionParams = 38; switcher = "g0"; switcherNoteArg = true;

        quickSettings = "z"; quickSettingsBody = "y"; quickSettingsHost = "xa";
    }}.build();

    static final Names V1_5_1 = new Builder() {{
        version = "1.5.1";
        unit = "eq6"; fn0 = "f72"; fn1 = "g72"; modifier = "p14"; modifierCompanion = "m14";
        composer = "nu0"; switchColors = "k86"; shape = "hu5"; continuation = "ez0";
        metaReader = "x97"; sessionsReader = "ls3"; cctBackend = "qb"; cctUpload = "c";
        cctRequest = "zi0"; cctResponse = "ul0"; crashWriter = "xw4"; crashWriterMethod = "c";
        aboutReader = "ot5"; switchCallback = "ll"; rowToggle = "fl";
        themes = "ih6"; theme = "sa6"; themeChrome = "mn0";
        conn = "h36"; connSocket = "D"; connCancel = "I"; connSuspend = "J"; connSuspendFn = "b26";
        transportFactory = "im"; directKind = -1; socketTransport = "mz5";
        formFields = "g61"; formField = "m"; fieldRestart = "dz2"; rows = "k15"; toggleRow = "a0";
        graphicsLayerFloats = 5; graphicsLayerAlphaMask = 1 | 2 | 0x20 | 0x100 | 0x800 | 0x1000;
        authRow = "c"; authOption = "b"; authEnum = "k30"; transportEnum = "xv0";
        transportPickerOwner = "fv7"; transportPicker = "b";
        clipOwner = "me0"; clip = "p"; borderOwner = "g61"; border = "S"; rectShapeOwner = "fr0";
        rectShape = "y"; roundedOwner = "rf5"; rounded = "b"; spOwner = "tw4"; sp = "r";
        switchColorsOwner = "cq4"; switchColorsFn = "c"; fontWeight = "p32"; fontFamily = "k22";
        textDecoration = "ke6"; textAlign = "de6"; textStyle = "yg6"; text = "dg6"; colors = "te4";
        profile = "yz2"; menu = "cy3"; menuRow = "t"; menuItems = "r";
        session = "f"; sessionParams = 38; switcher = "g0"; switcherNoteArg = true;

        quickSettings = "z"; quickSettingsBody = "y"; quickSettingsHost = "xa";
    }}.build();

    static final Names V1_5_2 = new Builder() {{
        version = "1.5.2";
        unit = "zq6"; fn0 = "p72"; fn1 = "q72"; modifier = "y14"; modifierCompanion = "v14";
        composer = "su0"; switchColors = "z86"; shape = "su5"; continuation = "jz0";
        metaReader = "ra7"; sessionsReader = "ts3"; cctBackend = "vb"; cctUpload = "c";
        cctRequest = "ej0"; cctResponse = "yl0"; crashWriter = "fx4"; crashWriterMethod = "c";
        aboutReader = "zt5"; switchCallback = "ql"; rowToggle = "kl";
        themes = "di6"; theme = "kb6"; themeChrome = "qn0";
        conn = "w36"; connSocket = "D"; connCancel = "I"; connSuspend = "J"; connSuspendFn = "l26";
        transportFactory = "nm"; directKind = -1; socketTransport = "xz5";
        formFields = "g51"; formField = "j"; fieldRestart = "mz2"; rows = "s15"; toggleRow = "d0";
        graphicsLayerFloats = 5; graphicsLayerAlphaMask = 1 | 2 | 0x20 | 0x100 | 0x800 | 0x1000;
        authRow = "d"; authOption = "c"; authEnum = "p30"; transportEnum = "cw0";
        transportPickerOwner = "br7"; transportPicker = "g";
        clipOwner = "re0"; clip = "o"; borderOwner = "l61"; border = "u"; rectShapeOwner = "jr0";
        rectShape = "y"; roundedOwner = "bg5"; rounded = "b"; spOwner = "bx4"; sp = "r";
        switchColorsOwner = "jq4"; switchColorsFn = "c"; fontWeight = "z32"; fontFamily = "u22";
        textDecoration = "ff6"; textAlign = "ye6"; textStyle = "th6"; text = "yg6"; colors = "cf4";
        profile = "h03"; menu = "bf3"; menuRow = "s"; menuItems = "q";
        session = "f"; sessionParams = 38; switcher = "j0"; switcherNoteArg = true;
        quickSettings = "z"; quickSettingsBody = "y"; quickSettingsHost = "cb";
    }}.build();

    static final Names V1_5_3 = new Builder() {{
        version = "1.5.3";
        unit = "lu6"; fn0 = "v82"; fn1 = "w82"; modifier = "n44"; modifierCompanion = "k44";
        composer = "bv0"; switchColors = "ic6"; shape = "yx5"; continuation = "sz0";
        metaReader = "ie7"; sessionsReader = "iv3"; cctBackend = "x4"; cctUpload = "c";
        cctRequest = "nj0"; cctResponse = "hm0"; crashWriter = "n05"; crashWriterMethod = "c";
        aboutReader = "gx5"; switchCallback = "yl"; rowToggle = "sl";
        themes = "ll6"; theme = "ue6"; themeChrome = "zn0";
        conn = "g76"; connSocket = "D"; connCancel = "I"; connSuspend = "J"; connSuspendFn = "r56";
        transportFactory = "vm"; directKind = -1; socketTransport = "d36";
        formFields = "ya3"; formField = "m"; fieldRestart = "b23"; rows = "a55"; toggleRow = "d0";
        graphicsLayerFloats = 5; graphicsLayerAlphaMask = 1 | 2 | 0x20 | 0x100 | 0x800 | 0x1000;
        authRow = "c"; authOption = "b"; authEnum = "y30"; transportEnum = "lw0";
        transportPickerOwner = "sr0"; transportPicker = "b";
        clipOwner = "wz0"; clip = "H"; borderOwner = "ya3"; border = "Y"; rectShapeOwner = "wq";
        rectShape = "B"; roundedOwner = "fj5"; rounded = "b"; spOwner = "j05"; sp = "v";
        switchColorsOwner = "rt4"; switchColorsFn = "c"; fontWeight = "f52"; fontFamily = "a42";
        textDecoration = "mi6"; textAlign = "fi6"; textStyle = "bl6"; text = "gk6"; colors = "th4";
        profile = "w23"; menu = "ud4"; menuRow = "r"; menuItems = "p";
        session = "f"; sessionParams = 38; switcher = "j0"; switcherNoteArg = true;
        quickSettings = "z"; quickSettingsBody = "y"; quickSettingsHost = "pb";
    }}.build();

    static final Names V1_6_0 = new Builder() {{
        version = "1.6.0";
        unit = "yz6"; fn0 = "gd2"; fn1 = "hd2"; modifier = "x84"; modifierCompanion = "u84";
        composer = "fz0"; switchColors = "oh6"; shape = "i36"; continuation = "x31";
        metaReader = "dl7"; sessionsReader = "oz3"; cctBackend = "x4"; cctUpload = "c";
        cctRequest = "ky5"; cctRequestUrlField = "q"; cctResponse = "hq0";
        crashWriter = "g35"; crashWriterMethod = "d";
        aboutReader = "l26"; aboutReaderMethod = "e"; switchCallback = "tp"; rowToggle = "np";
        telemetrySwitchKind = 2; telemetryRowKind = 8;
        themes = "tq6"; theme = "ak6"; themeChrome = "as0";
        conn = "lc6"; connSocket = "D"; connCancel = "I"; connSuspend = "J"; connSuspendFn = "wa6";
        transportFactory = "qq"; directKind = -1; socketTransport = "m86";
        formFields = "x68"; formField = "u"; fieldRestart = "l63"; rows = "s45"; toggleRow = "h0";
        graphicsLayerFloats = 5; graphicsLayerAlphaMask = 1 | 2 | 0x20 | 0x100 | 0x800 | 0x1000;
        authRow = "k"; authOption = "j"; authEnum = "t70"; transportEnum = "q01";
        transportPickerOwner = "l17"; transportPicker = "f";
        clipOwner = "zi0"; clip = "y"; borderOwner = "gf3"; border = "i"; rectShapeOwner = "x68";
        rectShape = "f"; roundedOwner = "ho5"; rounded = "b"; spOwner = "xg5"; sp = "g";
        switchColorsOwner = "ba5"; switchColorsFn = "d"; fontWeight = "q92"; fontFamily = "l82";
        textDecoration = "un6"; textAlign = "nn6"; textStyle = "jq6"; text = "op6"; colors = "fm4";
        profile = "j73"; menu = "k61"; menuRow = "o"; menuItems = "m";
        session = "f"; sessionParams = 38; switcher = "n0"; switcherNoteArg = true;
        quickSettings = "A"; quickSettingsBody = "z"; quickSettingsHost = "qb";
    }}.build();

    static final Names V1_6_1 = new Builder() {{
        version = "1.6.1";
        unit = "yz6"; fn0 = "nd2"; fn1 = "od2"; modifier = "z84"; modifierCompanion = "w84";
        composer = "uy0"; switchColors = "kh6"; shape = "d36"; continuation = "m31";
        metaReader = "dl7"; sessionsReader = "oz3"; cctBackend = "x4"; cctUpload = "c";
        cctRequest = "ky5"; cctRequestUrlField = "q"; cctResponse = "cq0";
        crashWriter = "tg5"; crashWriterMethod = "a";
        aboutReader = "i26"; aboutReaderMethod = "e"; switchCallback = "np"; rowToggle = "hp";
        telemetrySwitchKind = 2; telemetryRowKind = 8;
        themes = "mq6"; theme = "wj6"; themeChrome = "vr0";
        conn = "gc6"; connSocket = "D"; connCancel = "I"; connSuspend = "J"; connSuspendFn = "ra6";
        transportFactory = "kq"; directKind = -1; socketTransport = "h86";
        formFields = "gf1"; formField = "n"; fieldRestart = "ve1";
        formLabelArg = 3; formValueArg = 0; formOnChangeArg = 1; formModifierArg = 2;
        formComposerArg = 13; formDefaultsArg = 16; formModifierDefaultMask = 0x4;
        rows = "bi5"; toggleRow = "b0";
        graphicsLayerFloats = 5; graphicsLayerAlphaMask = 1 | 2 | 0x20 | 0x100 | 0x800 | 0x1000;
        authOwner = "j17"; authRow = "j"; authOption = "i"; authEnum = "n70"; transportEnum = "f01";
        transportPickerOwner = "qa1"; transportPicker = "f";
        clipOwner = "ua7"; clip = "w"; borderOwner = "t18"; border = "k"; rectShapeOwner = "j17";
        rectShape = "g"; roundedOwner = "ho5"; rounded = "b"; spOwner = "eg5"; sp = "f";

        switchColorsOwner = ""; switchColorsFn = "";
        fontWeight = "y92"; fontFamily = "t82";
        textDecoration = "nn6"; textAlign = "gn6"; textStyle = "cq6"; text = "hp6"; colors = "hm4";
        profile = "l73"; menu = "kh7"; menuRow = "q"; menuItems = "o";
        session = "f"; sessionParams = 38; switcher = "h0"; switcherNoteArg = true;
        quickSettings = "z"; quickSettingsBody = "y"; quickSettingsHost = "qb";
    }}.build();

    static final Names V1_7_0 = new Builder() {{
        version = "1.7.0";
        unit = "a8a"; fn0 = "hx2"; fn1 = "ix2"; modifier = "lx6"; modifierCompanion = "ix6";
        composer = "w81"; switchColors = "um9"; shape = "n39"; continuation = "zd1";
        metaReader = "iva"; sessionsReader = "jm6"; cctBackend = "s5"; cctUpload = "d";
        cctRequest = "xy8"; cctRequestUrlField = "v"; cctResponse = "oz0";
        crashWriter = "z97"; crashWriterMethod = "b";
        aboutReader = "t29"; aboutReaderMethod = "e"; switchCallback = "wq"; rowToggle = "qq";
        telemetrySwitchKind = 2; telemetryRowKind = 9;
        themes = "xw9"; theme = "yp9"; themeChrome = "l11";
        conn = "ge9"; connHost = "t"; connPort = "u";
        connSocket = "J"; connCancel = "O"; connSuspend = "P"; connSuspendFn = "qc9";
        suspendStateField = "A"; suspendConnField = "B";
        transportFactory = "tr"; factoryKindField = "t"; factoryTimeoutField = "u";
        factoryTargetField = "v"; directKind = -1; socketTransport = "z99";
        formFields = "xs1"; formField = "C"; fieldRestart = "cs1";
        formLabelArg = 3; formValueArg = 0; formOnChangeArg = 1; formModifierArg = 2;
        formComposerArg = 13; formDefaultsArg = 16; formModifierDefaultMask = 0x4;
        rows = "sb7"; toggleRow = "i0";
        graphicsLayerFloats = 5; graphicsLayerAlphaMask = 1 | 2 | 0x20 | 0x100 | 0x800 | 0x1000;
        authOwner = "pg1"; authRow = "b"; authOption = "a"; authEnum = "na0"; transportEnum = "oa1";
        authKeyField = "u"; authTailscaleField = "v";
        transportSshField = "u"; transportMoshField = "v";
        transportPickerOwner = "p5a"; transportPicker = "d";
        clipOwner = "ila"; clip = "m"; borderOwner = "zk1"; border = "f"; rectShapeOwner = "xg7";
        rectShape = "C"; roundedOwner = "km8"; rounded = "b"; spOwner = "u97"; sp = "n";
        switchColorsOwner = ""; switchColorsFn = "";
        fontWeight = "it2"; fontWeightSemiBold = "w"; modifierCompanionField = "t";
        fontFamily = "ds2";
        textDecoration = "yt9"; textAlign = "rt9"; textStyle = "nw9"; text = "sv9"; colors = "ef7";
        profile = "ks3"; menu = "lt5"; menuRow = "D"; menuItems = "B";
        session = "j"; sessionParams = 38; switcher = "o0"; switcherNoteArg = true;
        quickSettings = "E"; quickSettingsBody = "D"; quickSettingsHost = "mc";
        telemetryKindField = "t"; telemetrySwitchStateField = "v";
    }}.build();

    static final Names V1_7_1 = new Builder() {{
        version = "1.7.1";
        unit = "g8a"; fn0 = "ex2"; fn1 = "fx2"; modifier = "ox6"; modifierCompanion = "lx6";
        composer = "u81"; switchColors = "ym9"; shape = "r39"; continuation = "xd1";
        metaReader = "mva"; sessionsReader = "hm6"; cctBackend = "r5"; cctUpload = "c";
        cctRequest = "cz8"; cctRequestUrlField = "v"; cctResponse = "mz0";
        crashWriter = "z97"; crashWriterMethod = "b";
        aboutReader = "x29"; aboutReaderMethod = "e"; switchCallback = "wq"; rowToggle = "qq";
        telemetrySwitchKind = 2; telemetryRowKind = 9;
        themes = "cx9"; theme = "cq9"; themeChrome = "j11";
        conn = "ke9"; connHost = "t"; connPort = "u";
        connSocket = "J"; connCancel = "O"; connSuspend = "P"; connSuspendFn = "uc9";
        suspendStateField = "A"; suspendConnField = "B";
        transportFactory = "tr"; factoryKindField = "t"; factoryTimeoutField = "u";
        factoryTargetField = "v"; directKind = -1; socketTransport = "ca9";
        formFields = "vs1"; formField = "C"; fieldRestart = "as1";
        formLabelArg = 3; formValueArg = 0; formOnChangeArg = 1; formModifierArg = 2;
        formComposerArg = 13; formDefaultsArg = 16; formModifierDefaultMask = 0x4;
        rows = "tb7"; toggleRow = "h0";
        graphicsLayerFloats = 5; graphicsLayerAlphaMask = 1 | 2 | 0x20 | 0x100 | 0x800 | 0x1000;
        authOwner = "xk1"; authRow = "c"; authOption = "b"; authEnum = "la0"; transportEnum = "ma1";
        authKeyField = "u"; authTailscaleField = "v";
        transportSshField = "u"; transportMoshField = "v";
        transportPickerOwner = "kaa"; transportPicker = "d";
        clipOwner = "ppa"; clip = "m"; borderOwner = "bm1"; border = "e"; rectShapeOwner = "nt8";
        rectShape = "B"; roundedOwner = "nm8"; rounded = "b"; spOwner = "w97"; sp = "r";
        switchColorsOwner = ""; switchColorsFn = "";
        fontWeight = "ft2"; fontWeightSemiBold = "w"; modifierCompanionField = "t";
        fontFamily = "as2";
        textDecoration = "cu9"; textAlign = "vt9"; textStyle = "rw9"; text = "vv9"; colors = "if7";
        profile = "gs3"; menu = "lt5"; menuRow = "D"; menuItems = "B";
        session = "j"; sessionParams = 38; switcher = "n0"; switcherNoteArg = true;
        quickSettings = "D"; quickSettingsBody = "C"; quickSettingsHost = "lc";
        telemetryKindField = "t"; telemetrySwitchStateField = "v";
    }}.build();

    private static final Names[] ALL = {
            V1_7_1, V1_7_0, V1_6_1, V1_6_0, V1_5_3, V1_5_2, V1_5_1, V1_5_0, V1_4_2, V1_4_1, V1_4_0, V1_3_1
    };

    public static Names detect(ClassLoader cl) {
        for (Names n : ALL) {
            if (matches(n, cl)) return n;
        }
        return null;
    }

    private static boolean matches(Names n, ClassLoader cl) {
        try {
            Class<?> unit = Class.forName(n.unit, false, cl);
            Field a = unit.getField("a");
            if (!Modifier.isStatic(a.getModifiers()) || a.getType() != unit) return false;
            Class<?> conn = Class.forName(n.conn, false, cl);
            if (conn.getField(n.connHost).getType() != String.class) return false;
            if (conn.getField(n.connPort).getType() != int.class) return false;
            if (conn.getField(n.connSocket).getType() != Socket.class) return false;
            if (conn.getField(n.connCancel).getType() != boolean.class) return false;
            Class.forName(n.socketTransport, false, cl).getConstructor(Socket.class);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    private static class Builder {
        String version, unit, fn0, fn1, modifier, modifierCompanion, composer, switchColors, shape,
                continuation, metaReader, sessionsReader, cctBackend, cctUpload, cctRequest,
                cctResponse,
                crashWriter, crashWriterMethod, aboutReader, switchCallback, rowToggle,
                themes, theme, themeChrome, conn, connSocket, connCancel, connSuspend, connSuspendFn,
                transportFactory, socketTransport, formFields, formField, fieldRestart, rows, toggleRow,
                authOwner, authRow, authOption, authEnum, transportEnum, transportPickerOwner, transportPicker,
                clipOwner, clip, borderOwner, border, rectShapeOwner, rectShape, roundedOwner, rounded,
                spOwner, sp, switchColorsOwner, switchColorsFn, fontWeight, fontFamily, textDecoration,
                textAlign, textStyle, text, colors, profile, menu, menuRow, menuItems, session, switcher,
                note, popup, quickSettings, quickSettingsBody, quickSettingsHost;

        String aboutReaderMethod = "d";
        String cctRequestUrlField = "p";

        String connHost = "o";
        String connPort = "p";
        String suspendStateField = "v";
        String suspendConnField = "w";
        String factoryKindField = "o";
        String factoryTimeoutField = "p";
        String factoryTargetField = "q";

        String transportSshField = "p";
        String transportMoshField = "q";
        String authKeyField = "p";
        String authTailscaleField = "q";
        String modifierCompanionField = "a";
        String fontWeightSemiBold = "x";
        String telemetryKindField = "o";
        String telemetrySwitchStateField = "q";
        int telemetrySwitchKind = 1;
        int telemetryRowKind = 7;

        int formLabelArg = 0, formValueArg = 1, formOnChangeArg = 2, formModifierArg = 5,
                formComposerArg = 6, formDefaultsArg = 8, formModifierDefaultMask = 0x40;
        int directKind, graphicsLayerFloats, graphicsLayerAlphaMask, sessionParams;
        boolean switcherNoteArg;

        Names build() {
            if (aboutReaderMethod == null || aboutReaderMethod.isEmpty()) {
                throw new IllegalStateException("aboutReaderMethod required for " + version);
            }
            if (authOwner == null || authOwner.isEmpty()) authOwner = formFields;
            return new Names(this);
        }
    }
}
