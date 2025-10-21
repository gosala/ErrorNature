package com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding.entity

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R

enum class OnBoardingPage(
    @StringRes val titleResource: Int,
    @StringRes val subTitleResource: Int,
    @StringRes val descriptionResource: Int,
    @DrawableRes val logoResource: Int
) {

    ONE(
        R.string.onboarding_slide1_title, (R.string.wellcome_to_gateway),
        R.string.faceswap_ai_ads, R.drawable.face_swap
    ),
    TWO(
        R.string.onboarding_slide2_title, R.string.unleash_your_imagination,
        R.string.frame_your_memories, R.drawable.narute_frames
    ),
    FULL_NATIVE_AD(0, 0, 0, 0), // 👈 Insert this
    THREE(
        R.string.onboarding_slide2_title,
        R.string.tailor_your_ai,
        R.string.where_your_photos, R.drawable.blend_imgs
    )
}