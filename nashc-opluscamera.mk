#
# Standalone OplusCamera port for Realme 8 (nashc / RMX3085)
# NOTE: On the standalone mainline kernel, vendor MTK 4.19 ISP HAL
# (isphal@1.0-service / /dev/camera-isp / /dev/ion) is absent, so
# stock APS multi-frame algorithms cannot execute.
#

OPLUS_CAM_DIR := vendor/realme/nashc-opluscamera

PRODUCT_PACKAGES += \
    OplusCamera \
    libAPSClient-cmd-jni \
    libAPSClient-jni \
    libAncFilter_jni \
    libAncHumBokeh-jni \
    libAncHumanDoubleExposure-jni \
    libAncHumanRetain-jni_v2 \
    libAncHumanSegFigureFusion-jni \
    libAncHumanVideo-jni \
    libApsFaceBeautyPreviewProductJni \
    libFileExtender-jni \
    libOplusBlurPreviewJNI \
    libSuperTextWrapper \
    libXDocProcessSDK-jni \
    libXDocProcessSDK \
    libYTCommon \
    libextendfile \
    libjnisingleblur_api \
    libjnistblur_api \
    libmpbase.opluscam \
    libsingle_camera_bokeh_native \
    libAlgoProcess \
    libapsexif \
    libapsjpeg

# CameraUnit SDK (with merged oplus-support-wrapper.jar + compat stubs)
PRODUCT_COPY_FILES += \
    $(OPLUS_CAM_DIR)/framework/com.oplus.camera.unit.sdk.jar:$(TARGET_COPY_OUT_PRODUCT)/framework/com.oplus.camera.unit.sdk.jar \
    $(OPLUS_CAM_DIR)/framework/com.oplus.camera.unit.sdk.adapter.jar:$(TARGET_COPY_OUT_PRODUCT)/framework/com.oplus.camera.unit.sdk.adapter.jar \
    $(OPLUS_CAM_DIR)/etc/permissions/com.oplus.camera.unit.sdk_product.xml:$(TARGET_COPY_OUT_PRODUCT)/etc/permissions/com.oplus.camera.unit.sdk_product.xml \
    $(OPLUS_CAM_DIR)/etc/permissions/oplus_camera_default_grant_permissions_list.xml:$(TARGET_COPY_OUT_PRODUCT)/etc/default-permissions/oplus_camera_default_grant_permissions_list.xml

# ODM camera configs, filter LUTs, and singleblur assets
PRODUCT_COPY_FILES += \
    $(call find-copy-subdir-files,*,$(OPLUS_CAM_DIR)/odm/etc/camera,$(TARGET_COPY_OUT_ODM)/etc/camera)
