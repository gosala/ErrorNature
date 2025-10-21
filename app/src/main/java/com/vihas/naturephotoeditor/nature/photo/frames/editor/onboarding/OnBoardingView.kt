package com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.util.AttributeSet
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import androidx.viewpager2.widget.ViewPager2
import com.google.firebase.analytics.FirebaseAnalytics
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R
import com.vihas.naturephotoeditor.nature.photo.frames.editor.databinding.OnboardingViewBinding
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper
import com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding.core.setParallaxTransformation
import com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding.domain.OnBoardingPrefManager
import com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding.entity.OnBoardingPage
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger

class OnBoardingView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
    defStyleRes: Int = 0
) : FrameLayout(context, attrs, defStyleAttr, defStyleRes) {

    private val numberOfPages = OnBoardingPage.entries.size
    private val prefManager: OnBoardingPrefManager = OnBoardingPrefManager(context)

    //    private val adapter: OnBoardingPagerAdapter = OnBoardingPagerAdapter()
    private val binding: OnboardingViewBinding =
        OnboardingViewBinding.inflate(LayoutInflater.from(context), this, true)

    private val adapter: OnBoardingPagerAdapter by lazy {
        val activity = context as? OnBoardingActivity
        OnBoardingPagerAdapter(
            context
        )
    }

    init {
        setupView()
    }

    private fun setupView() {
        binding.slider.adapter = adapter
        addSlideChangeListener()
        addButtonsClickListeners()
        setUpSlider()
    }

    private fun addSlideChangeListener() {
        binding.slider.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                // Detect the type of page
                Log.d("vIjAy", "onPageSelected: " + adapter.getItemViewType(position))
                val isFullNativeEnabled = CloudDatabase.getFirebase().isEnableFullNative
                val isFullNativeAd = adapter.getItemViewType(position) == OnBoardingPagerAdapter.TYPE_FULL_AD

                if (isFullNativeEnabled && isFullNativeAd) {
                    Log.d("VisibilityTest", "Setting GONE for ad page")

                    binding.nextBtn.animate()
                        .alpha(0f)
                        .setDuration(200)
                        .withEndAction {
                            binding.nextBtn.visibility = View.GONE
                        }.start()

                    binding.pageIndicator.animate()
                        .alpha(0f)
                        .setDuration(200)
                        .withEndAction {
                            binding.pageIndicator.visibility = View.GONE
                        }.start()

                } else {
                    binding.nextBtn.apply {
                        visibility = View.VISIBLE
                        animate().alpha(1f).setDuration(200).start()
                        text = if (position == adapter.itemCount - 1) {
                            "Get Started"
                        } else {
                            context.getString(R.string.next)
                        }
                        setTextColor(
                            Color.parseColor(
                                if (position == adapter.itemCount - 1) "#EB2727" else  "#B2B2B2"
                            )
                        )
                    }
                    binding.pageIndicator.apply {
                        visibility = View.VISIBLE
                        animate().alpha(1f).setDuration(200).start()
                    }
                }
//                if (!CommonMethods.getInstance()?.isPremiumUser.orTrue()) {
                binding.slider.postDelayed({
                    loadAdForPosition(position)
                }, 900)

//                }
                /*if (!isFullNativeAd) {
                    binding.nextBtn.text =
                        if (position == adapter.itemCount - 1) "Get Started"
                        else context.getString(R.string.next)

                    binding.nextBtn.setTextColor(
                        Color.parseColor(
                            if (position == adapter.itemCount - 1) "#EB2727" else "#A5A5A5"
                        )
                    )
                }else{
                    binding.nextBtn.visibility = View.GONE;
                    binding.pageIndicator.visibility = View.GONE;

                }*/
//                binding.nextBtn.text = if (position == numberOfPages - 1) "Get Started" else "Next"
            }
        })
    }

    private fun addButtonsClickListeners() {
        binding.nextBtn.setOnClickListener {
            AnalyticsLogger.logEvent(
                context,
                "OBD_nextBtn_clicked",
                null
            )
            AnalyticsHelper.trackClick("nextBtn", "OnBaordingActivity")
            navigateToNextSlide()
        }
        binding.skipBtn.setOnClickListener {
            AnalyticsLogger.logEvent(
                context,
                "OBD_skip_clicked",
                null
            )
            AnalyticsHelper.trackClick("skipBtn", "OnBaordingActivity")
            navigateToMainActivity()
        }
    }

    private fun setUpSlider() {
        binding.slider.setPageTransformer { page, position ->
            setParallaxTransformation(
                page,
                position
            )
        }
        binding.slider.currentItem = 0
        binding.pageIndicator.attachTo(binding.slider)
    }

    private fun navigateToNextSlide() {
        val nextSlidePos = binding.slider.currentItem + 1
        if (nextSlidePos==1){
            AnalyticsLogger.logEvent(
                context,
                "OBD1_next_clicked ",
                null
            )

        }
        else if (nextSlidePos==2){
            AnalyticsLogger.logEvent(
                context,
                "OBD2_next_clicked ",
                null
            )

        }
        else if (nextSlidePos==3){
            AnalyticsLogger.logEvent(
                context,
                "OBD3_next_clicked ",
                null
            )

        }

        // Log Firebase event before navigation
        val eventName = when {
            nextSlidePos < numberOfPages - 1 -> "button_click_tutorial_next_${nextSlidePos + 1}"
            nextSlidePos == numberOfPages - 1 -> "button_click_tutorial_get_started_${nextSlidePos + 1}"
            else -> null
        }

        eventName?.let {
            FirebaseAnalytics.getInstance(context).logEvent(it, null)
        }


        if (nextSlidePos < (adapter.itemCount ?: 0)) {
            binding.slider.setCurrentItem(nextSlidePos, true)
            binding.slider.postDelayed({
                loadAdForPosition(nextSlidePos)
            }, 900)
        } else {
            Log.d("ClickedToNextScreen", "Navigating to MainActivity")
            prefManager.isFirstTimeLaunch = false
            navigateToMainActivity()
        }
    }

    private fun navigateToMainActivity() {
        AnalyticsLogger.logEvent(
            context,
            "OBD_to_home",
            null
        )
        val intent = Intent(context, Home::class.java).apply {
            putExtra("fromSplash", "toHome")
        }
        context.startActivity(intent)
        /* (context as Activity).overridePendingTransition(
             android.R.anim.fade_out,
             android.R.anim.fade_in
         )*/
        (context as Activity).finish()


    }

    private fun loadAdForPosition(position: Int) {
//        if (CommonMethods.getInstance()?.isPremiumUser == true) return

        binding.slider.post {
            adapter.getViewHolder(position)?.binding?.nativeAD?.let { adView ->
                when (position) {
                    0 -> {
                        AnalyticsLogger.logEvent(
                            context,
                            "OBD1_show",
                            null
                        )
                        CachedNativeAd.showNativeAdOB1(
                            context,
                            adView,
                            context.resources.getString(R.string.native_ob1_n)
                        )
                    }

                    1 -> {
                        AnalyticsLogger.logEvent(
                            context,
                            "OBD2_show",
                            null
                        )
                        CachedNativeAd.showNativeAdOB2(
                            context,
                            adView,
                            context.resources.getString(R.string.native_ob2_n)
                        )
                    }
                    2 ->{
                        AnalyticsLogger.logEvent(
                            context,
                            "OBD3_show",
                            null
                        )
                    }

                    3 -> {
                        AnalyticsLogger.logEvent(
                            context,
                            "OBD3_show",
                            null
                        )
                        CachedNativeAd.showNativeAdOB3(
                            context,
                            adView,
                            context.resources.getString(R.string.native_ob3_n)
                        )
                    }

                    else -> Log.e("OnBoardingPager", "No ad for position: $position")
                }
            } ?: Log.e("OnBoardingPager", "ViewHolder is null for position: $position")
        }
    }

    private fun Boolean?.orTrue() = this ?: true
}

