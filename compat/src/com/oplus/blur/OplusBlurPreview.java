package com.oplus.blur;

public class OplusBlurPreview {
    private static final OplusBlurPreview sInstance = new OplusBlurPreview();
    private static final boolean sLoaded;

    static {
        boolean loaded = false;
        try {
            System.loadLibrary("OplusBlurPreviewJNI");
            loaded = true;
        } catch (Throwable ignored) {
        }
        sLoaded = loaded;
    }

    public static OplusBlurPreview getInstance() {
        return sInstance;
    }

    public int bokehPreviewDestory() {
        return sLoaded ? nativeBokehPreviewDestroy() : 0;
    }

    public int bokehPreviewGetMaskTexture(byte[] data, int[] out, boolean flag) {
        return sLoaded ? nativeBokehPreviewGetMaskTexture(data, out, flag) : -1;
    }

    public String bokehPreviewGetVersion() {
        return sLoaded ? nativeBokehPreviewGetVersion() : "";
    }

    public long bokehPreviewInit(int width, int height) {
        return sLoaded ? nativeBokehPreviewInit(width, height) : 0L;
    }

    public int bokehPreviewProcess(int texId, int w, int h, int rot, int[] out) {
        return sLoaded ? nativeBokehPreviewProcess(texId, w, h, rot, out) : -1;
    }

    public int bokehPreviewSetDebug(boolean debug) {
        return sLoaded ? nativeBokehPreviewSetDebugMask(debug) : 0;
    }

    public int bokehPreviewSetParam(int param, float value) {
        return sLoaded ? nativeBokehPreviewSetParam(param, value) : 0;
    }

    public int bokehPreviewTextureCopy(int srcTex, int[] dstTex, boolean flip) {
        return sLoaded ? nativeBokehPreviewTextureCopy(srcTex, dstTex, flip) : -1;
    }

    public int bokehPreviewTextureResize(int srcTex, int w, int h, int rot, boolean flip) {
        return sLoaded ? nativeBokehPreviewTextureResize(srcTex, w, h, rot, flip) : -1;
    }

    public int segExecute(byte[] in, byte[] out, int a, int b, int c, int d, int e,
                          int[] f, int[] g, int[] h, int[] i, int[] j) {
        return sLoaded ? nativeSegExecute(in, out, a, b, c, d, e, f, g, h, i, j) : -1;
    }

    public String segGetVersion() {
        return sLoaded ? nativeSegGetVersion() : "";
    }

    public int[] segInit(String a, String b, String c, String d, int e, int f) {
        return sLoaded ? nativeSegInit(a, b, c, d, e, f) : new int[0];
    }

    public int segLogLevel(int level) {
        return sLoaded ? nativeSetLogLevel(level) : 0;
    }

    public int segUnInit() {
        return sLoaded ? nativeSegUnInit() : 0;
    }

    private native int nativeBokehPreviewDestroy();
    private native int nativeBokehPreviewGetMaskTexture(byte[] data, int[] out, boolean flag);
    private native String nativeBokehPreviewGetVersion();
    private native long nativeBokehPreviewInit(int width, int height);
    private native int nativeBokehPreviewProcess(int texId, int w, int h, int rot, int[] out);
    private native int nativeBokehPreviewSetDebugMask(boolean debug);
    private native int nativeBokehPreviewSetParam(int param, float value);
    private native int nativeBokehPreviewTextureCopy(int srcTex, int[] dstTex, boolean flip);
    private native int nativeBokehPreviewTextureResize(int srcTex, int w, int h, int rot, boolean flip);
    private native int nativeSegExecute(byte[] in, byte[] out, int a, int b, int c, int d, int e,
                                        int[] f, int[] g, int[] h, int[] i, int[] j);
    private native String nativeSegGetVersion();
    private native int[] nativeSegInit(String a, String b, String c, String d, int e, int f);
    private native int nativeSetLogLevel(int level);
    private native int nativeSegUnInit();
}
