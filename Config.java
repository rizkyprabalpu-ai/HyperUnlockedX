package com.hyperunlocked.xposed;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** Data diturunkan dari HyperUnlocked v2.3.2 (all.prop + xml.sh). */
final class Config {
    static final Set<String> FEATURE_TRUE = new HashSet<>(Arrays.asList(
        "aod_support_keycode_goto_dismiss",
        "btdebug_enabled",
        "camera_adjust_picture_size_enabled",
        "camera_is_support_portrait_front",
        "camera_is_support_portrait_switch",
        "camera_support_ai_lens",
        "camera_supported_scene",
        "config_camera_refresh_rate_policy",
        "config_sunlight_mode_available",
        "enable_flash_global",
        "enable_miui_lite",
        "enhance_beauty_with_hht",
        "gallery_support_analytic_face_and_scene",
        "gallery_support_dolby",
        "gallery_support_media_feature",
        "gallery_support_print",
        "gallery_support_time_burst_video",
        "gallery_support_video_compress",
        "is_camera_app_water_mark",
        "is_camera_lower_qrscan_frequency",
        "is_compatible_paper_and_screen_effect",
        "is_default_temporary_style",
        "is_full_size_effect",
        "is_support_partial_screenshot",
        "is_support_portrait",
        "is_support_video_tool_box",
        "is_video_screen",
        "is_xiaomi",
        "is_xiaomi_device",
        "support_24bit_record",
        "support_3d_face_beauty",
        "support_AI_display",
        "support_android_flashlight",
        "support_aod",
        "support_aod_aon",
        "support_app_hiding",
        "support_ar_core",
        "support_audio_loopback",
        "support_audio_share",
        "support_auto_mirror",
        "support_autobrightness_by_application_category",
        "support_autobrightness_optimize",
        "support_bluetooth_cloud_data",
        "support_camera_4k_quality",
        "support_camera_age_detection",
        "support_camera_aohdr",
        "support_camera_audio_focus",
        "support_camera_boost_brightness",
        "support_camera_burst_shoot",
        "support_camera_burst_shoot_denoise",
        "support_camera_dynamic_light_spot",
        "support_camera_face_info_water_mark",
        "support_camera_gradienter",
        "support_camera_groupshot",
        "support_camera_hfr",
        "support_camera_magic_mirror",
        "support_camera_manual_function",
        "support_camera_manual_function_et",
        "support_camera_manual_function_focus",
        "support_camera_movie_solid",
        "support_camera_new_style_time_water_mark",
        "support_camera_peaking_mf",
        "support_camera_press_down_capture",
        "support_camera_quick_snap",
        "support_camera_record_location",
        "support_camera_satellite",
        "support_camera_shader_effect",
        "support_camera_skin_beauty",
        "support_camera_square_mode",
        "support_camera_tilt_shift",
        "support_camera_torch_capture",
        "support_camera_video_face_detection",
        "support_camera_video_pause",
        "support_camera_water_mark",
        "support_chroma_flash",
        "support_cit",
        "support_cloud_dim",
        "support_conversation_toolbox_voiprecord",
        "support_credentials",
        "support_dark_mode_notify",
        "support_decrease_brightness_spec_app",
        "support_display_expert_mode",
        "support_displayfeature_gamemode",
        "support_displayfeature_gamemode_HDR",
        "support_dolby",
        "support_dolby_version_brighten",
        "support_erase_external_storage",
        "support_feedback_level",
        "support_fm",
        "support_front_beauty_mfnr",
        "support_front_bokeh",
        "support_front_flash",
        "support_front_hdr",
        "support_front_hht",
        "support_front_hht_enhance",
        "support_full_size_panorama",
        "support_gallery_hdr",
        "support_game_dim",
        "support_game_gunsight",
        "support_game_mi_time",
        "support_gesture_wakeup",
        "support_hangup_while_screen_off",
        "support_hd_record_param",
        "support_hdr_enhance",
        "support_hdr_hbm_brighten",
        "support_headset",
        "support_hfr_video_pause",
        "support_hide_discoverable",
        "support_hifi",
        "support_high_resolution",
        "support_idle_dim",
        "support_interview_record_param",
        "support_lhdc_offload",
        "support_local_ocr",
        "support_low_power_mode_decrease_brightness",
        "support_main_xiaoai",
        "support_manual_brightness_boost",
        "support_manual_dimming",
        "support_media_feedback",
        "support_mi_game_macro",
        "support_miplay_cast_privacy",
        "support_my_device",
        "support_nature_mode",
        "support_new_silentmode",
        "support_nfc",
        "support_object_track",
        "support_oldman_mode",
        "support_page_layout",
        "support_paper_eyecare",
        "support_papermode_animation",
        "support_parental_control",
        "support_phone_call_noise_suppression",
        "support_picture_watermark",
        "support_power_mode",
        "support_power_save_new",
        "support_provision_app_permission",
        "support_realtime_manual_exposure_time",
        "support_record_param",
        "support_screen_color_persist",
        "support_screen_effect",
        "support_screen_enhance_engine",
        "support_screen_light",
        "support_screen_on_delayed",
        "support_screen_optimize",
        "support_screen_paper_mode",
        "support_se_route",
        "support_show_basic_items",
        "support_smart_fps",
        "support_sound_assist",
        "support_steps_provider",
        "support_stereo_record",
        "support_super_resolution",
        "support_tap_fingerprint_sensor_to_home",
        "support_torch",
        "support_touch_sensitive",
        "support_touchfeature_gamemode",
        "support_true_color",
        "support_truetone",
        "support_ui_orientation_v2",
        "support_video_hfr_mode",
        "support_videobox_cinema_adapt_ce",
        "support_videobox_display_effect",
        "support_voip_record",
        "support_wild_boost",
        "support_wild_boost_bat_perf"));

    static final Set<String> FEATURE_FALSE = new HashSet<>(Arrays.asList(
        "is_camera_face_detection_need_orientation",
        "is_camera_freeze_after_hdr_capture",
        "is_camera_hold_blur_background",
        "is_camera_isp_rotated",
        "is_camera_replace_higher_cost_effect",
        "is_hongmi",
        "is_lower_size_effect",
        "is_lower_size_panorama",
        "is_only_support_keycode_goto"));

    static final Map<String, Integer> FEATURE_INT = new HashMap<>();
    static final Map<String, String> PROPS = new HashMap<>();

    static {
        FEATURE_INT.put("burst_shoot_count", 100);
        FEATURE_INT.put("support_inner_record", 1);
        FEATURE_INT.put("support_widevine_l1", 1);
        PROPS.put("enable_blurs_on_windows", "1");
        PROPS.put("is.hyper.unlck", "1");
        PROPS.put("persist.hyper.barfollow_anim", "true");
        PROPS.put("persist.sys.add_blurnoise_supported", "true");
        PROPS.put("persist.sys.advanced_visual_release", "4");
        PROPS.put("persist.sys.background_blur_setting", "1");
        PROPS.put("persist.sys.background_blur_status_default", "true");
        PROPS.put("persist.sys.background_blur_supported", "true");
        PROPS.put("persist.sys.computility.cpulevel", "6");
        PROPS.put("persist.sys.computility.gpulevel", "6");
        PROPS.put("persist.sys.computility.version", "2025");
        PROPS.put("persist.sys.computilityV2.cpulevel", "4");
        PROPS.put("persist.sys.computilityV2.devicelevel", "4");
        PROPS.put("persist.sys.computilityV2.gpulevel", "4");
        PROPS.put("persist.sys.computilityV2.version", "2026");
        PROPS.put("persist.sys.element_transition_supported", "true");
        PROPS.put("persist.sys.enable_parallel_sweep", "true");
        PROPS.put("persist.sys.hyper_transition", "true");
        PROPS.put("persist.sys.hyper_transition_v", "3");
        PROPS.put("persist.sys.launcher_blur_supported", "true");
        PROPS.put("persist.sys.mi_shadow_supported", "true");
        PROPS.put("persist.sys.multi_task.mask_blur_enable", "true");
        PROPS.put("persist.sys.partial.screenshot.support", "true");
        PROPS.put("persist.sys.sf.disable_blurs", "false");
        PROPS.put("persist.sys.support_view_mishadow", "true");
        PROPS.put("persist.sys.support_view_smoothcorner", "true");
        PROPS.put("persist.sys.support_window_mishadow", "true");
        PROPS.put("persist.sys.support_window_smoothcorner", "true");
        PROPS.put("persist.sys.translate.state.supportAiSubtitles", "true");
        PROPS.put("persist.sys.translate.state.supportVoiceTrans", "true");
        PROPS.put("ro.camera.sound.forced", "0");
        PROPS.put("ro.config.low_ram.middle.threshold_gb", "0");
        PROPS.put("ro.config.low_ram.threshold_gb", "0");
        PROPS.put("ro.launcher.blur.appLaunch", "1");
        PROPS.put("ro.miui.backdrop_sampling_enabled", "true");
        PROPS.put("ro.miui.has_blur", "1");
        PROPS.put("ro.miui.has_handy_mode_sf", "1");
        PROPS.put("ro.miui.has_real_blur", "1");
        PROPS.put("ro.miui.shell_anim_enable_fcb", "true");
        PROPS.put("ro.multiwin.fulldecor_support", "true");
        PROPS.put("ro.product.camera.livephoto.support", "3");
        PROPS.put("ro.sf.blurs_are_caro", "0");
        PROPS.put("ro.sf.blurs_are_expensive", "0");
        PROPS.put("ro.support_one_handed_mode", "true");
        PROPS.put("ro.surface_flinger.supports_background_blur", "1");
        PROPS.put("sf.blurs_are_expensive", "0");
    }

    private Config() {}
}
