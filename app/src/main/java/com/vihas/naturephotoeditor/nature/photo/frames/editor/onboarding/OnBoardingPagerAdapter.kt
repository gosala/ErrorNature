package com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding

import android.content.Context
import android.util.Log
import android.util.SparseArray
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.VideoController
import com.google.android.gms.ads.nativead.MediaView
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R
import com.vihas.naturephotoeditor.nature.photo.frames.editor.databinding.OnboardingPageItemBinding
import com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding.entity.OnBoardingPage
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger

class OnBoardingPagerAdapter(
    private val context: Context
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

//    private val onBoardingPageList = OnBoardingPage.entries.toTypedArray()
    private val onBoardingPageList = buildOnBoardingPages()
    private val viewHolderMap = SparseArray<PagerViewHolder>()
    private var recyclerView: RecyclerView? = null

    companion object {
        const val TYPE_REGULAR = 0
        const val TYPE_FULL_AD = 1
    }

    private fun buildOnBoardingPages(): List<OnBoardingPage> {
        val pages = mutableListOf(
            OnBoardingPage.ONE,
            OnBoardingPage.TWO,
            OnBoardingPage.THREE
        )

        // Insert FULL_NATIVE_AD between TWO and THREE if enabled from Remote Config
        if (CloudDatabase.getFirebase().isEnableFullNative) {
            pages.add(2, OnBoardingPage.FULL_NATIVE_AD)
        }

        return pages
    }

    override fun getItemViewType(position: Int): Int {
        return if (onBoardingPageList[position] == OnBoardingPage.FULL_NATIVE_AD) TYPE_FULL_AD else TYPE_REGULAR
    }

    override fun onAttachedToRecyclerView(recyclerView: RecyclerView) {
        super.onAttachedToRecyclerView(recyclerView)
        this.recyclerView = recyclerView
    }

    override fun onDetachedFromRecyclerView(recyclerView: RecyclerView) {
        super.onDetachedFromRecyclerView(recyclerView)
        this.recyclerView = null
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_FULL_AD -> {
                val view = inflater.inflate(R.layout.layout_native_full_container, parent, false)
                FullAdViewHolder(view)
            }
            else -> {
                val binding = OnboardingPageItemBinding.inflate(inflater, parent, false)
                PagerViewHolder(binding)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val page = onBoardingPageList[position]

        when (holder) {
            is PagerViewHolder -> {
                holder.bind(page)
                val context = holder.binding.nativeAD.context

                holder.binding.nativeAD.visibility = View.VISIBLE

                // Show small native ad
                holder.binding.nativeAD.postDelayed({
                    when (page) {

                        OnBoardingPage.ONE -> {
                           /* AnalyticsLogger.logEvent(
                                context,
                                "OBD1_show",
                                null
                            )*/
                            CachedNativeAd.showNativeAdOB1(
                            context,
                            holder.binding.nativeAD,
                            context.resources.getString(R.string.native_ob1_n)
                        )}

                        OnBoardingPage.TWO -> {
                           /* AnalyticsLogger.logEvent(
                                context,
                                "OBD2_show",
                                null
                            )*/
                            CachedNativeAd.showNativeAdOB2(
                            context,
                            holder.binding.nativeAD,
                            context.resources.getString(R.string.native_ob2_n)
                        )}

                        OnBoardingPage.THREE -> {
                            /*AnalyticsLogger.logEvent(
                                context,
                                "OBD3_show",
                                null
                            )*/
                            CachedNativeAd.showNativeAdOB3(
                            context,
                            holder.binding.nativeAD,
                            context.resources.getString(R.string.native_ob3_n)
                        )}

                        else -> holder.binding.nativeAD.visibility = View.GONE
                    }
                }, 500)

                viewHolderMap.put(position, holder)
            }

            is FullAdViewHolder -> {
                Log.d("AdDebug", "Binding Full Native Ad at position $position")
                AnalyticsLogger.logEvent(
                    context,
                    "OBD_full_native_show",
                    null
                )
                holder.itemView.postDelayed({
                    CachedNativeAd.showNativeAdFull(
                        context,
                        holder.adViewContainer
                    )
                }, 500)

                Log.d("AdDebug", "Attempting to bind FullAdViewHolder at position $position")
                /*if (isAdLoaded && nativeAd != null) {
                    holder.adView.viewTreeObserver.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
                        override fun onGlobalLayout() {
                            holder.adView.viewTreeObserver.removeOnGlobalLayoutListener(this)
                            populateNativeAdView(nativeAd, holder.adView)
                        }
                    })
                }*/
            }
        }
    }

    private fun populateNativeAdView(nativeAd: NativeAd, adView: NativeAdView) {
        Log.d("AdDebug", "Starting populateNativeAdView()")

        try {
            val mediaView = adView.findViewById<MediaView>(R.id.ad_media)
            val headlineView = adView.findViewById<TextView>(R.id.ad_headline)
            val bodyView = adView.findViewById<TextView>(R.id.ad_body)
            val ctaView = adView.findViewById<Button>(R.id.ad_call_to_action)

            if (mediaView == null || headlineView == null || bodyView == null || ctaView == null) {
                Log.w("AdDebug", "One or more ad views are null — check layout IDs")
            }

            Log.d("AdDebug", "Assigning views to NativeAdView")
            adView.mediaView = mediaView
            adView.headlineView = headlineView
            adView.bodyView = bodyView
            adView.callToActionView = ctaView

            Log.d("AdDebug", "Setting ad data to views")
            headlineView.text = nativeAd.headline ?: "No headline"
            bodyView.text = nativeAd.body ?: "No body"
            ctaView.text = nativeAd.callToAction ?: "No CTA"

            nativeAd.mediaContent?.let {
                Log.d("AdDebug", "Media content found, assigning to mediaView")
                mediaView.setMediaContent(it)
            } ?: run {
                Log.w("AdDebug", "Media content is null")
            }

            Log.d("AdDebug", "Setting native ad on adView")
            adView.setNativeAd(nativeAd)

            nativeAd.mediaContent?.videoController?.let { controller ->
                if (controller.hasVideoContent()) {
                    Log.d("AdDebug", "Video content present in native ad")
                    controller.setVideoLifecycleCallbacks(object : VideoController.VideoLifecycleCallbacks() {
                        override fun onVideoEnd() {
                            Log.d("AdDebug", "Video has ended")
                        }
                    })
                }
            }

            Log.d("AdDebug", "populateNativeAdView() completed successfully")

        } catch (e: Exception) {
            Log.e("AdDebug", "Error while populating native ad view", e)
        }
    }



    override fun getItemCount(): Int = onBoardingPageList.size

    fun getViewHolder(position: Int): PagerViewHolder? {
        return viewHolderMap[position]
            ?: recyclerView?.findViewHolderForAdapterPosition(position) as? PagerViewHolder
    }

    class PagerViewHolder(val binding: OnboardingPageItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(onBoardingPage: OnBoardingPage) {
            if (onBoardingPage == OnBoardingPage.FULL_NATIVE_AD) {
                binding.titleTv.visibility = View.GONE
                binding.subTitleTv.visibility = View.GONE
                binding.descTV.visibility = View.GONE
                binding.img.visibility = View.GONE
            } else {
                binding.titleTv.text = binding.root.context.getString(onBoardingPage.titleResource)
                binding.subTitleTv.text =
                    binding.root.context.getString(onBoardingPage.subTitleResource)
                binding.descTV.text = binding.root.context.getString(onBoardingPage.descriptionResource)
                binding.img.setImageResource(onBoardingPage.logoResource)

                // ✅ Show swipe hint only on OnboardingPage.TWO
                if (onBoardingPage == OnBoardingPage.TWO) {

                    if (CloudDatabase.getFirebase().isEnableHand) {
                        binding.swipeHint.visibility = View.VISIBLE
                        // ✅ Optional: auto-hide after 3 seconds
                        /*binding.swipeHint.postDelayed({
                            binding.swipeHint.visibility = View.GONE
                        }, 4000)*/
                    }else{
                        binding.swipeHint.visibility = View.GONE
                    }
                } else {
                    binding.swipeHint.visibility = View.GONE
                }
            }
        }
    }

    class FullAdViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val adViewContainer: FrameLayout = itemView.findViewById(R.id.nativeAD)
    }

}
