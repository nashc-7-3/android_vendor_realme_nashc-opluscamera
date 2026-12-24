package com.oplus.camera.facebeauty;

public class OplusFaceBeautyPreview {
    static {
        try {
            System.loadLibrary("ApsFaceBeautyPreviewProductJni");
        } catch (Throwable ignored) {
        }
    }

    public OplusFaceBeautyPreview() {}

    public int destroy() { return 0; }
    public long getTimeStamp() { return 0L; }
    public float getZoomScale() { return 1.0f; }
    public int init(int a, int b, int c, int d, String e, String f, String g,
                    boolean h, boolean i, byte[] j, int k) { return -1; }
    public int process(int a, int[] b, int[] c, int[] d) { return -1; }
    public int reset() { return 0; }
    public int setPreviewParams(String a, String b) { return 0; }
    public int updataFfd(byte[] a) { return 0; }
    public int updataMetaParams(byte[] a) { return 0; }
    public int updataPreviewParams(long a) { return 0; }
}
