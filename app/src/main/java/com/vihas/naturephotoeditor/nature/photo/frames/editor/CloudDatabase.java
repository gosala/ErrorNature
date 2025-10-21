package com.vihas.naturephotoeditor.nature.photo.frames.editor;

public class CloudDatabase {

    private static final CloudDatabase ourFirebase = new CloudDatabase();
    private int upgradeAppVersion;
    private String contactEmail;
    private String packageName;
    private String ratingDelay;
    private String ratingFrequency;
    private String showInterstitial;
    private String showNative;
    private String showBanner;
    private String ShowNativeOnMain;
    private String upgradeAppMessage;

    private String AdRotationPolicy;
    private String facebookNativeId;
    private String facebookInterstitialId;
    private String AdRotationPolicyNative;
    private String InterstitialOnlyFB;
    private String InterstitialOnlyGoogle;
    private String NativeOnlyFB;
    private String NativeOnlyGoogle;
    private boolean enableCollapsingBannerAD,enableInAppGallery;

    public boolean isEnableCollapsingBannerAD() {
        return enableCollapsingBannerAD;
    }

    public void setEnableCollapsingBannerAD(boolean enableCollapsingBannerAD) {
        this.enableCollapsingBannerAD = enableCollapsingBannerAD;
    }

    public boolean isEnableInAppGallery() {
        return enableInAppGallery;
    }

    public void setEnableInAppGallery(boolean enableInAppGallery) {
        this.enableInAppGallery = enableInAppGallery;
    }

    private String geag_showOurAppIcons;
    private String geag_showOurAppInterstitials;
    private String geag_showOurAppSlides;

    private String showInterstitialOnLaunch;
    private String showInterstitialOnLaunchFBAd;

    private String ourApp1Link;
    private String ourApp1icon;
    private String ourApp2Link;
    private String ourApp2icon;
    private String ourApp3Link;
    private String ourApp3icon;
    private String ourApp4Link;
    private String ourApp4icon;
    private String ourApp5Link;
    private String ourApp5icon;
    private String ourApp6Link;
    private String ourApp6icon;
    private String ourApp7Link;
    private String ourApp7icon;
    private String ourApp8Link;
    private String ourApp8icon;
    private String ourApp9Link;
    private String ourApp9icon;

    private String ourApp1LinkIn;
    private String ourApp1iconIn;
    private String ourApp2LinkIn;
    private String ourApp2iconIn;
    private String ourApp3LinkIn;
    private String ourApp3iconIn;
    private String ourApp4LinkIn;
    private String ourApp4iconIn;
    private String ourApp5LinkIn;
    private String ourApp5iconIn;
    private String ourApp6LinkIn;
    private String ourApp6iconIn;
    private String ourApp7LinkIn;
    private String ourApp7iconIn;
    private String ourApp8LinkIn;
    private String ourApp8iconIn;
    private String ourApp9LinkIn;
    private String ourApp9iconIn;

    private String ourApp1LinkSlide;
    private String ourApp1iconSlide;
    private String ourApp2LinkSlide;
    private String ourApp2iconSlide;
    private String ourApp3LinkSlide;
    private String ourApp3iconSlide;
    private String ourApp4LinkSlide;
    private String ourApp4iconSlide;
    private String ourApp5LinkSlide;
    private String ourApp5iconSlide;
    private String ourApp6LinkSlide;
    private String ourApp6iconSlide;
    private String ourApp7LinkSlide;
    private String ourApp7iconSlide;
    private String ourApp8LinkSlide;
    private String ourApp8iconSlide;
    private String ourApp9LinkSlide;
    private String ourApp9iconSlide;

    private String indOurApp1Link;
    private String indOurApp1icon;
    private String indOurApp2Link;
    private String indOurApp2icon;
    private String indOurApp3Link;
    private String indOurApp3icon;
    private String indOurApp4Link;
    private String indOurApp4icon;

    private String nonIndOurApp1Link;
    private String nonIndOurApp1icon;
    private String nonIndOurApp2Link;
    private String nonIndOurApp2icon;
    private String nonIndOurApp3Link;
    private String nonIndOurApp3icon;
    private String nonIndOurApp4Link;
    private String nonIndOurApp4icon;

    private boolean FbInterstitial;

    private boolean isFbNative;

    private String frameUrl;
    private String frameCount;
    private String newFrameCount;
    private String serverCoordinates;
    private String appOpenAdFrequency;

    private String enableWatermarkReward;

    private String promoImgSingle;
    private String promoUrlSingle;
    private String promoImgDouble;
    private String promoUrlDouble;
    private String promoImgBlend;
    private String promoUrlBlend;

    private String occasionFeature;
    private String occasionBanner;
    private String occasionName;
    private String occasionPath;
    private String occasionCount;
    private String occasionHeader;

    private String ourPromotion;

    private String mainFramePath;
    private String thumbFramePath;
    private String giftBox;
    private String removeAds;
    private String TrendingSingleCount;
    private String enableAppopenAd;
    private String downloadframefromeditscreen;
    private String downloadframefromeditscreenvalue;
    private String rewardAtDownload;
    private String nativeOnFeatures;


    private String showInterstitialAd;
    private String showInterstitialOnLaunchExp;
    private String interstitialAfterDownloadExp;
    private String interstitialAfterSaveExp;
    private String showBannerAd;
    private String showExpandableBannerAd;
    private String showBannerAdOnMainscreen;
    private String showNativeAd;

    private boolean enableHigheCPM;

    private boolean eanbleFrames;

    public boolean isShowNativeAdOnLanguage() {
        return ShowNativeAdOnLanguage;
    }

    public void setShowNativeAdOnLanguage(boolean showNativeAdOnLanguage) {
        ShowNativeAdOnLanguage = showNativeAdOnLanguage;
    }

    private boolean ShowNativeAdOnLanguage;
    private String showNativeAdOnMainScreen;
    private String nativeOnFeaturesExp;
    private String nativeAdOnDownloadDailog;
    private String removeWatermarkOnReward;
    private String rewardCount;
    private String rewardAtDownloadExp;
    private String ratingAfterShare;
    private String ratingAtHome;
    private String enableNewOurApps;


    private String clickCountForAd;
    private String rewardAd;
    private String rewardAdAfterCount;
    private String crtnurlfromFB;
    private String arcaneUrl;
    private String comicUrl;
    private String pixarUrl;
    private String caricatureUrl;
    private String illustrationUrl;
    private String enableToonifyFeature;
    private String showInterstitialAtCFilters;
    private String rewardToRemoveWaterMark;
    private String showRewardForFilters;
    private long splashdelay;

    private String natureToonBaseurl;

    private String cartoonurl;

    private int dailyLimitForUser;

    private String enhancerSuburl;
    private String enhancerBaseurl;
    private boolean enableIAPDailogfromGallery;
    private boolean enableInterstitialOnClosingIAPInEditScreen;

    private boolean enableIAPDailogAfterSplash;


    private String toonifyCartoon;
    private String toonifyCaricature;
    private String toonifyPixar;

    private int loadNativeSplsTime;


    private boolean enableFaceSwap;
    // private  String mainFramePathFaceswap;
    // private  String thumbFramePathFaceswap;
    private String faceSwapUrl;
    // private String mountainFaceCount;
    //  private String bikeFaceCount;
    // private String villageFaceCount;
    // private String beachFaceCount;
    // private String waterfallFaceCount;
    // private String gardenFaceCount;
    private String faceSwapCategoriesJson;
    private String faceSwapCategoriesThumbsJson;

    private String appendImagePath;
    private String rewardAtenhancer;
    private String faceSwapTookenUrl;
    private String enhanceUrlNew;
    private boolean enableFaceSwapWithEnhancer;

    private long apiProcessingTime;
    private String enableScreenInterstitials;
    private String frameSelectionInterstitial;
    private String adBanner;

    private String adExpandableBanner;
    private String adInterstitial;
    private String adNative;
    private String adReward;
    private long showRatingDialogCount;
    private boolean appCheckEnable;
    private boolean enableFramesCategories;
    private boolean enableCoupleFaceSwap;
    private String faceSwapCoupleJson;

    private String NewSinglefaceSwapCategoriesJson;
    private boolean enableTutorial;
    private boolean enableFullNative;
    private boolean enableHand;

    private boolean showNativeIfInterstitialNotLoaded;

    public boolean isShowNativeIfInterstitialNotLoaded() {
        return showNativeIfInterstitialNotLoaded;
    }

    public void setShowNativeIfInterstitialNotLoaded(boolean showNativeIfInterstitialNotLoaded) {
        this.showNativeIfInterstitialNotLoaded = showNativeIfInterstitialNotLoaded;
    }

    public boolean isEnableFullNative() {
        return enableFullNative;
    }

    public void setEnableFullNative(boolean enableFullNative) {
        this.enableFullNative = enableFullNative;
    }

    public boolean isEnableHand() {
        return enableHand;
    }

    public void setEnableHand(boolean enableHand) {
        this.enableHand = enableHand;
    }

    public String getFrameSelectionInterstitial() {
        return frameSelectionInterstitial;
    }

    public void setFrameSelectionInterstitial(String frameSelectionInterstitial) {
        this.frameSelectionInterstitial = frameSelectionInterstitial;
    }

    public boolean isEnableInterstitialOnClosingIAPInEditScreen() {
        return enableInterstitialOnClosingIAPInEditScreen;
    }

    public void setEnableInterstitialOnClosingIAPInEditScreen(boolean enableInterstitialOnClosingIAPInEditScreen) {
        this.enableInterstitialOnClosingIAPInEditScreen = enableInterstitialOnClosingIAPInEditScreen;
    }


    public boolean isEnableIAPDailogfromGallery() {
        return enableIAPDailogfromGallery;
    }

    public void setEnableIAPDailogfromGallery(boolean enableIAPDailogfromGallery) {
        this.enableIAPDailogfromGallery = enableIAPDailogfromGallery;
    }


    public String getFrameUrl() {
        return frameUrl;
    }

    public void setFrameUrl(String frameUrl) {
        this.frameUrl = frameUrl;
    }

    public String getFrameCount() {
        return frameCount;
    }

    public void setFrameCount(String frameCount) {
        this.frameCount = frameCount;
    }

    public boolean isFbNative() {
        return isFbNative;
    }

    public void setFbNative(boolean fbNative) {
        isFbNative = fbNative;
    }

    public String getShowInterstitialOnLaunch() {
        return showInterstitialOnLaunch;
    }

    public void setShowInterstitialOnLaunch(String showInterstitialOnLaunch) {
        this.showInterstitialOnLaunch = showInterstitialOnLaunch;
    }

    public String getShowInterstitialOnLaunchFBAd() {
        return showInterstitialOnLaunchFBAd;
    }

    public void setShowInterstitialOnLaunchFBAd(String showInterstitialOnLaunchFBAd) {
        this.showInterstitialOnLaunchFBAd = showInterstitialOnLaunchFBAd;
    }

    public int getUpgradeAppVersion() {
        return upgradeAppVersion;
    }

    public void setUpgradeAppVersion(int upgradeAppVersion) {
        this.upgradeAppVersion = upgradeAppVersion;
    }

    public static CloudDatabase getFirebase() {
        return ourFirebase;
    }

    public static CloudDatabase getOurFirebase() {
        return ourFirebase;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getRatingDelay() {
        return ratingDelay;
    }

    public void setRatingDelay(String ratingDelay) {
        this.ratingDelay = ratingDelay;
    }

    public String getRatingFrequency() {
        return ratingFrequency;
    }

    public void setRatingFrequency(String ratingFrequency) {
        this.ratingFrequency = ratingFrequency;
    }

    public String getShowInterstitial() {
        return showInterstitial;
    }

    public void setShowInterstitial(String showInterstitial) {
        this.showInterstitial = showInterstitial;
    }

    public String getShowNative() {
        return showNative;
    }

    public void setShowNative(String showNative) {
        this.showNative = showNative;
    }

    public String getShowNativeOnMain() {
        return ShowNativeOnMain;
    }

    public void setShowNativeOnMain(String showNativeOnMain) {
        ShowNativeOnMain = showNativeOnMain;
    }

    public String getUpgradeAppMessage() {
        return upgradeAppMessage;
    }

    public void setUpgradeAppMessage(String upgradeAppMessage) {
        this.upgradeAppMessage = upgradeAppMessage;
    }

    public String getOurApp1Link() {
        return ourApp1Link;
    }

    public void setOurApp1Link(String ourApp1Link) {
        this.ourApp1Link = ourApp1Link;
    }

    public String getOurApp1icon() {
        return ourApp1icon;
    }

    public void setOurApp1icon(String ourApp1icon) {
        this.ourApp1icon = ourApp1icon;
    }

    public String getOurApp2Link() {
        return ourApp2Link;
    }

    public void setOurApp2Link(String ourApp2Link) {
        this.ourApp2Link = ourApp2Link;
    }

    public String getOurApp2icon() {
        return ourApp2icon;
    }

    public void setOurApp2icon(String ourApp2icon) {
        this.ourApp2icon = ourApp2icon;
    }

    public String getOurApp3Link() {
        return ourApp3Link;
    }

    public void setOurApp3Link(String ourApp3Link) {
        this.ourApp3Link = ourApp3Link;
    }

    public String getOurApp3icon() {
        return ourApp3icon;
    }

    public void setOurApp3icon(String ourApp3icon) {
        this.ourApp3icon = ourApp3icon;
    }

    public String getOurApp4Link() {
        return ourApp4Link;
    }

    public void setOurApp4Link(String ourApp4Link) {
        this.ourApp4Link = ourApp4Link;
    }

    public String getOurApp4icon() {
        return ourApp4icon;
    }

    public void setOurApp4icon(String ourApp4icon) {
        this.ourApp4icon = ourApp4icon;
    }

    public String getOurApp5Link() {
        return ourApp5Link;
    }

    public void setOurApp5Link(String ourApp5Link) {
        this.ourApp5Link = ourApp5Link;
    }

    public String getOurApp5icon() {
        return ourApp5icon;
    }

    public void setOurApp5icon(String ourApp5icon) {
        this.ourApp5icon = ourApp5icon;
    }

    public String getOurApp6Link() {
        return ourApp6Link;
    }

    public void setOurApp6Link(String ourApp6Link) {
        this.ourApp6Link = ourApp6Link;
    }

    public String getOurApp6icon() {
        return ourApp6icon;
    }

    public void setOurApp6icon(String ourApp6icon) {
        this.ourApp6icon = ourApp6icon;
    }

    public String getOurApp7Link() {
        return ourApp7Link;
    }

    public void setOurApp7Link(String ourApp7Link) {
        this.ourApp7Link = ourApp7Link;
    }

    public String getOurApp7icon() {
        return ourApp7icon;
    }

    public void setOurApp7icon(String ourApp7icon) {
        this.ourApp7icon = ourApp7icon;
    }

    public String getOurApp8Link() {
        return ourApp8Link;
    }

    public void setOurApp8Link(String ourApp8Link) {
        this.ourApp8Link = ourApp8Link;
    }

    public String getOurApp8icon() {
        return ourApp8icon;
    }

    public void setOurApp8icon(String ourApp8icon) {
        this.ourApp8icon = ourApp8icon;
    }

    public String getOurApp9Link() {
        return ourApp9Link;
    }

    public void setOurApp9Link(String ourApp9Link) {
        this.ourApp9Link = ourApp9Link;
    }

    public String getOurApp9icon() {
        return ourApp9icon;
    }

    public void setOurApp9icon(String ourApp9icon) {
        this.ourApp9icon = ourApp9icon;
    }

    public String getOurApp1LinkIn() {
        return ourApp1LinkIn;
    }

    public void setOurApp1LinkIn(String ourApp1LinkIn) {
        this.ourApp1LinkIn = ourApp1LinkIn;
    }

    public String getOurApp1iconIn() {
        return ourApp1iconIn;
    }

    public void setOurApp1iconIn(String ourApp1iconIn) {
        this.ourApp1iconIn = ourApp1iconIn;
    }

    public String getOurApp2LinkIn() {
        return ourApp2LinkIn;
    }

    public void setOurApp2LinkIn(String ourApp2LinkIn) {
        this.ourApp2LinkIn = ourApp2LinkIn;
    }

    public String getOurApp2iconIn() {
        return ourApp2iconIn;
    }

    public void setOurApp2iconIn(String ourApp2iconIn) {
        this.ourApp2iconIn = ourApp2iconIn;
    }

    public String getOurApp3LinkIn() {
        return ourApp3LinkIn;
    }

    public void setOurApp3LinkIn(String ourApp3LinkIn) {
        this.ourApp3LinkIn = ourApp3LinkIn;
    }

    public String getOurApp3iconIn() {
        return ourApp3iconIn;
    }

    public void setOurApp3iconIn(String ourApp3iconIn) {
        this.ourApp3iconIn = ourApp3iconIn;
    }

    public String getOurApp4LinkIn() {
        return ourApp4LinkIn;
    }

    public void setOurApp4LinkIn(String ourApp4LinkIn) {
        this.ourApp4LinkIn = ourApp4LinkIn;
    }

    public String getOurApp4iconIn() {
        return ourApp4iconIn;
    }

    public void setOurApp4iconIn(String ourApp4iconIn) {
        this.ourApp4iconIn = ourApp4iconIn;
    }

    public String getOurApp5LinkIn() {
        return ourApp5LinkIn;
    }

    public void setOurApp5LinkIn(String ourApp5LinkIn) {
        this.ourApp5LinkIn = ourApp5LinkIn;
    }

    public String getOurApp5iconIn() {
        return ourApp5iconIn;
    }

    public void setOurApp5iconIn(String ourApp5iconIn) {
        this.ourApp5iconIn = ourApp5iconIn;
    }

    public String getOurApp6LinkIn() {
        return ourApp6LinkIn;
    }

    public void setOurApp6LinkIn(String ourApp6LinkIn) {
        this.ourApp6LinkIn = ourApp6LinkIn;
    }

    public String getOurApp6iconIn() {
        return ourApp6iconIn;
    }

    public void setOurApp6iconIn(String ourApp6iconIn) {
        this.ourApp6iconIn = ourApp6iconIn;
    }

    public String getOurApp7LinkIn() {
        return ourApp7LinkIn;
    }

    public void setOurApp7LinkIn(String ourApp7LinkIn) {
        this.ourApp7LinkIn = ourApp7LinkIn;
    }

    public String getOurApp7iconIn() {
        return ourApp7iconIn;
    }

    public void setOurApp7iconIn(String ourApp7iconIn) {
        this.ourApp7iconIn = ourApp7iconIn;
    }

    public String getOurApp8LinkIn() {
        return ourApp8LinkIn;
    }

    public void setOurApp8LinkIn(String ourApp8LinkIn) {
        this.ourApp8LinkIn = ourApp8LinkIn;
    }

    public String getOurApp8iconIn() {
        return ourApp8iconIn;
    }

    public void setOurApp8iconIn(String ourApp8iconIn) {
        this.ourApp8iconIn = ourApp8iconIn;
    }

    public String getOurApp9LinkIn() {
        return ourApp9LinkIn;
    }

    public void setOurApp9LinkIn(String ourApp9LinkIn) {
        this.ourApp9LinkIn = ourApp9LinkIn;
    }

    public String getOurApp9iconIn() {
        return ourApp9iconIn;
    }

    public void setOurApp9iconIn(String ourApp9iconIn) {
        this.ourApp9iconIn = ourApp9iconIn;
    }

    public String getOurApp1LinkSlide() {
        return ourApp1LinkSlide;
    }

    public void setOurApp1LinkSlide(String ourApp1LinkSlide) {
        this.ourApp1LinkSlide = ourApp1LinkSlide;
    }

    public String getOurApp1iconSlide() {
        return ourApp1iconSlide;
    }

    public void setOurApp1iconSlide(String ourApp1iconSlide) {
        this.ourApp1iconSlide = ourApp1iconSlide;
    }

    public String getOurApp2LinkSlide() {
        return ourApp2LinkSlide;
    }

    public void setOurApp2LinkSlide(String ourApp2LinkSlide) {
        this.ourApp2LinkSlide = ourApp2LinkSlide;
    }

    public String getOurApp2iconSlide() {
        return ourApp2iconSlide;
    }

    public void setOurApp2iconSlide(String ourApp2iconSlide) {
        this.ourApp2iconSlide = ourApp2iconSlide;
    }

    public String getOurApp3LinkSlide() {
        return ourApp3LinkSlide;
    }

    public void setOurApp3LinkSlide(String ourApp3LinkSlide) {
        this.ourApp3LinkSlide = ourApp3LinkSlide;
    }

    public String getOurApp3iconSlide() {
        return ourApp3iconSlide;
    }

    public void setOurApp3iconSlide(String ourApp3iconSlide) {
        this.ourApp3iconSlide = ourApp3iconSlide;
    }

    public String getOurApp4LinkSlide() {
        return ourApp4LinkSlide;
    }

    public void setOurApp4LinkSlide(String ourApp4LinkSlide) {
        this.ourApp4LinkSlide = ourApp4LinkSlide;
    }

    public String getOurApp4iconSlide() {
        return ourApp4iconSlide;
    }

    public void setOurApp4iconSlide(String ourApp4iconSlide) {
        this.ourApp4iconSlide = ourApp4iconSlide;
    }

    public String getOurApp5LinkSlide() {
        return ourApp5LinkSlide;
    }

    public void setOurApp5LinkSlide(String ourApp5LinkSlide) {
        this.ourApp5LinkSlide = ourApp5LinkSlide;
    }

    public String getOurApp5iconSlide() {
        return ourApp5iconSlide;
    }

    public void setOurApp5iconSlide(String ourApp5iconSlide) {
        this.ourApp5iconSlide = ourApp5iconSlide;
    }

    public String getOurApp6LinkSlide() {
        return ourApp6LinkSlide;
    }

    public void setOurApp6LinkSlide(String ourApp6LinkSlide) {
        this.ourApp6LinkSlide = ourApp6LinkSlide;
    }

    public String getOurApp6iconSlide() {
        return ourApp6iconSlide;
    }

    public void setOurApp6iconSlide(String ourApp6iconSlide) {
        this.ourApp6iconSlide = ourApp6iconSlide;
    }

    public String getOurApp7LinkSlide() {
        return ourApp7LinkSlide;
    }

    public void setOurApp7LinkSlide(String ourApp7LinkSlide) {
        this.ourApp7LinkSlide = ourApp7LinkSlide;
    }

    public String getOurApp7iconSlide() {
        return ourApp7iconSlide;
    }

    public void setOurApp7iconSlide(String ourApp7iconSlide) {
        this.ourApp7iconSlide = ourApp7iconSlide;
    }

    public String getOurApp8LinkSlide() {
        return ourApp8LinkSlide;
    }

    public void setOurApp8LinkSlide(String ourApp8LinkSlide) {
        this.ourApp8LinkSlide = ourApp8LinkSlide;
    }

    public String getOurApp8iconSlide() {
        return ourApp8iconSlide;
    }

    public void setOurApp8iconSlide(String ourApp8iconSlide) {
        this.ourApp8iconSlide = ourApp8iconSlide;
    }

    public String getOurApp9LinkSlide() {
        return ourApp9LinkSlide;
    }

    public void setOurApp9LinkSlide(String ourApp9LinkSlide) {
        this.ourApp9LinkSlide = ourApp9LinkSlide;
    }

    public String getOurApp9iconSlide() {
        return ourApp9iconSlide;
    }

    public void setOurApp9iconSlide(String ourApp9iconSlide) {
        this.ourApp9iconSlide = ourApp9iconSlide;
    }

    public String getGeag_showOurAppIcons() {
        return geag_showOurAppIcons;
    }

    public void setGeag_showOurAppIcons(String geag_showOurAppIcons) {
        this.geag_showOurAppIcons = geag_showOurAppIcons;
    }

    public String getGeag_showOurAppInterstitials() {
        return geag_showOurAppInterstitials;
    }

    public void setGeag_showOurAppInterstitials(String geag_showOurAppInterstitials) {
        this.geag_showOurAppInterstitials = geag_showOurAppInterstitials;
    }

    public String getGeag_showOurAppSlides() {
        return geag_showOurAppSlides;
    }

    public void setGeag_showOurAppSlides(String geag_showOurAppSlides) {
        this.geag_showOurAppSlides = geag_showOurAppSlides;
    }

    public String getAdRotationPolicy() {
        return AdRotationPolicy;
    }

    public void setAdRotationPolicy(String adRotationPolicy) {
        AdRotationPolicy = adRotationPolicy;
    }

    public String getFacebookNativeId() {
        return facebookNativeId;
    }

    public void setFacebookNativeId(String facebookNativeId) {
        this.facebookNativeId = facebookNativeId;
    }

    public String getFacebookInterstitialId() {
        return facebookInterstitialId;
    }

    public void setFacebookInterstitialId(String facebookInterstitialId) {
        this.facebookInterstitialId = facebookInterstitialId;
    }

    public String getAdRotationPolicyNative() {
        return AdRotationPolicyNative;
    }

    public void setAdRotationPolicyNative(String adRotationPolicyNative) {
        AdRotationPolicyNative = adRotationPolicyNative;
    }

    public String getInterstitialOnlyFB() {
        return InterstitialOnlyFB;
    }

    public void setInterstitialOnlyFB(String interstitialOnlyFB) {
        InterstitialOnlyFB = interstitialOnlyFB;
    }

    public String getInterstitialOnlyGoogle() {
        return InterstitialOnlyGoogle;
    }

    public void setInterstitialOnlyGoogle(String interstitialOnlyGoogle) {
        InterstitialOnlyGoogle = interstitialOnlyGoogle;
    }

    public String getNativeOnlyFB() {
        return NativeOnlyFB;
    }

    public void setNativeOnlyFB(String nativeOnlyFB) {
        NativeOnlyFB = nativeOnlyFB;
    }

    public String getNativeOnlyGoogle() {
        return NativeOnlyGoogle;
    }

    public void setNativeOnlyGoogle(String nativeOnlyGoogle) {
        NativeOnlyGoogle = nativeOnlyGoogle;
    }

    public boolean isFbInterstitial() {
        return FbInterstitial;
    }

    public void setFbInterstitial(boolean fbInterstitial) {
        FbInterstitial = fbInterstitial;
    }

    public String getShowBanner() {
        return showBanner;
    }

    public void setShowBanner(String showBanner) {
        this.showBanner = showBanner;
    }

    public String getNewFrameCount() {
        return newFrameCount;
    }

    public void setNewFrameCount(String newFrameCount) {
        this.newFrameCount = newFrameCount;
    }

    public String getServerCoordinates() {
        return serverCoordinates;
    }

    public void setServerCoordinates(String serverCoordinates) {
        this.serverCoordinates = serverCoordinates;
    }

    public String getAppOpenAdFrequency() {
        return appOpenAdFrequency;
    }

    public void setAppOpenAdFrequency(String appOpenAdFrequency) {
        this.appOpenAdFrequency = appOpenAdFrequency;
    }


    public String getEnableWatermarkReward() {
        return enableWatermarkReward;
    }

    public void setEnableWatermarkReward(String enableWatermarkReward) {
        this.enableWatermarkReward = enableWatermarkReward;
    }

    private String interstitialAfterDownload;
    private String interstitialAfterSave;
    private String downloadDialogDelay;

    public String getInterstitialAfterDownload() {
        return interstitialAfterDownload;
    }

    public void setInterstitialAfterDownload(String interstitialAfterDownload) {
        this.interstitialAfterDownload = interstitialAfterDownload;
    }

    public String getInterstitialAfterSave() {
        return interstitialAfterSave;
    }

    public void setInterstitialAfterSave(String interstitialAfterSave) {
        this.interstitialAfterSave = interstitialAfterSave;
    }

    public String getDownloadDialogDelay() {
        return downloadDialogDelay;
    }

    public void setDownloadDialogDelay(String downloadDialogDelay) {
        this.downloadDialogDelay = downloadDialogDelay;
    }

    public String getPromoImgSingle() {
        return promoImgSingle;
    }

    public void setPromoImgSingle(String promoImgSingle) {
        this.promoImgSingle = promoImgSingle;
    }

    public String getPromoUrlSingle() {
        return promoUrlSingle;
    }

    public void setPromoUrlSingle(String promoUrlSingle) {
        this.promoUrlSingle = promoUrlSingle;
    }

    public String getPromoImgDouble() {
        return promoImgDouble;
    }

    public void setPromoImgDouble(String promoImgDouble) {
        this.promoImgDouble = promoImgDouble;
    }

    public String getPromoUrlDouble() {
        return promoUrlDouble;
    }

    public void setPromoUrlDouble(String promoUrlDouble) {
        this.promoUrlDouble = promoUrlDouble;
    }

    public String getPromoImgBlend() {
        return promoImgBlend;
    }

    public void setPromoImgBlend(String promoImgBlend) {
        this.promoImgBlend = promoImgBlend;
    }

    public String getPromoUrlBlend() {
        return promoUrlBlend;
    }

    public void setPromoUrlBlend(String promoUrlBlend) {
        this.promoUrlBlend = promoUrlBlend;
    }

    //occasion
    public String getOccasionFeature() {
        return occasionFeature;
    }

    public void setOccasionFeature(String occasionFeature) {
        this.occasionFeature = occasionFeature;
    }

    public String getOccasionBanner() {
        return occasionBanner;
    }

    public void setOccasionBanner(String occasionBanner) {
        this.occasionBanner = occasionBanner;
    }

    public String getOccasionName() {
        return occasionName;
    }

    public void setOccasionName(String occasionName) {
        this.occasionName = occasionName;
    }

    public String getOccasionPath() {
        return occasionPath;
    }

    public void setOccasionPath(String occasionPath) {
        this.occasionPath = occasionPath;
    }

    public String getOccasionCount() {
        return occasionCount;
    }

    public void setOccasionCount(String occasionCount) {
        this.occasionCount = occasionCount;
    }

    public String getOccasionHeader() {
        return occasionHeader;
    }

    public void setOccasionHeader(String occasionHeader) {
        this.occasionHeader = occasionHeader;
    }

    public String getIndOurApp1Link() {
        return indOurApp1Link;
    }

    public void setIndOurApp1Link(String indOurApp1Link) {
        this.indOurApp1Link = indOurApp1Link;
    }

    public String getIndOurApp1icon() {
        return indOurApp1icon;
    }

    public void setIndOurApp1icon(String indOurApp1icon) {
        this.indOurApp1icon = indOurApp1icon;
    }

    public String getIndOurApp2Link() {
        return indOurApp2Link;
    }

    public void setIndOurApp2Link(String indOurApp2Link) {
        this.indOurApp2Link = indOurApp2Link;
    }

    public String getIndOurApp2icon() {
        return indOurApp2icon;
    }

    public void setIndOurApp2icon(String indOurApp2icon) {
        this.indOurApp2icon = indOurApp2icon;
    }

    public String getIndOurApp3Link() {
        return indOurApp3Link;
    }

    public void setIndOurApp3Link(String indOurApp3Link) {
        this.indOurApp3Link = indOurApp3Link;
    }

    public String getIndOurApp3icon() {
        return indOurApp3icon;
    }

    public void setIndOurApp3icon(String indOurApp3icon) {
        this.indOurApp3icon = indOurApp3icon;
    }

    public String getIndOurApp4Link() {
        return indOurApp4Link;
    }

    public void setIndOurApp4Link(String indOurApp4Link) {
        this.indOurApp4Link = indOurApp4Link;
    }

    public String getIndOurApp4icon() {
        return indOurApp4icon;
    }

    public void setIndOurApp4icon(String indOurApp4icon) {
        this.indOurApp4icon = indOurApp4icon;
    }

    public String getNonIndOurApp1Link() {
        return nonIndOurApp1Link;
    }

    public void setNonIndOurApp1Link(String nonIndOurApp1Link) {
        this.nonIndOurApp1Link = nonIndOurApp1Link;
    }

    public String getNonIndOurApp1icon() {
        return nonIndOurApp1icon;
    }

    public void setNonIndOurApp1icon(String nonIndOurApp1icon) {
        this.nonIndOurApp1icon = nonIndOurApp1icon;
    }

    public String getNonIndOurApp2Link() {
        return nonIndOurApp2Link;
    }

    public void setNonIndOurApp2Link(String nonIndOurApp2Link) {
        this.nonIndOurApp2Link = nonIndOurApp2Link;
    }

    public String getNonIndOurApp2icon() {
        return nonIndOurApp2icon;
    }

    public void setNonIndOurApp2icon(String nonIndOurApp2icon) {
        this.nonIndOurApp2icon = nonIndOurApp2icon;
    }

    public String getNonIndOurApp3Link() {
        return nonIndOurApp3Link;
    }

    public void setNonIndOurApp3Link(String nonIndOurApp3Link) {
        this.nonIndOurApp3Link = nonIndOurApp3Link;
    }

    public String getNonIndOurApp3icon() {
        return nonIndOurApp3icon;
    }

    public void setNonIndOurApp3icon(String nonIndOurApp3icon) {
        this.nonIndOurApp3icon = nonIndOurApp3icon;
    }

    public String getNonIndOurApp4Link() {
        return nonIndOurApp4Link;
    }

    public void setNonIndOurApp4Link(String nonIndOurApp4Link) {
        this.nonIndOurApp4Link = nonIndOurApp4Link;
    }

    public String getNonIndOurApp4icon() {
        return nonIndOurApp4icon;
    }

    public void setNonIndOurApp4icon(String nonIndOurApp4icon) {
        this.nonIndOurApp4icon = nonIndOurApp4icon;
    }

    public String getOurPromotion() {
        return ourPromotion;
    }

    public void setOurPromotion(String ourPromotion) {
        this.ourPromotion = ourPromotion;
    }

    public String getMainFramePath() {
        return mainFramePath;
    }

    public void setMainFramePath(String mainFramePath) {
        this.mainFramePath = mainFramePath;
    }

    public String getThumbFramePath() {
        return thumbFramePath;
    }

    public void setThumbFramePath(String thumbFramePath) {
        this.thumbFramePath = thumbFramePath;
    }

    public String getGiftBox() {
        return giftBox;
    }

    public void setGiftBox(String giftBox) {
        this.giftBox = giftBox;
    }

    public String getRemoveAds() {
        return removeAds;
    }

    public void setRemoveAds(String removeAds) {
        this.removeAds = removeAds;
    }

    public String getTrendingSingleCount() {
        return TrendingSingleCount;
    }

    public void setTrendingSingleCount(String trendingSingleCount) {
        TrendingSingleCount = trendingSingleCount;
    }

    public String getEnableAppopenAd() {
        return enableAppopenAd;
    }

    public void setEnableAppopenAd(String enableAppopenAd) {
        this.enableAppopenAd = enableAppopenAd;
    }

    public String getDownloadframefromeditscreen() {
        return downloadframefromeditscreen;
    }

    public void setDownloadframefromeditscreen(String downloadframefromeditscreen) {
        this.downloadframefromeditscreen = downloadframefromeditscreen;
    }

    public String getDownloadframefromeditscreenvalue() {
        return downloadframefromeditscreenvalue;
    }

    public void setDownloadframefromeditscreenvalue(String downloadframefromeditscreenvalue) {
        this.downloadframefromeditscreenvalue = downloadframefromeditscreenvalue;
    }

    public String getRewardAtDownload() {
        return rewardAtDownload;
    }

    public void setRewardAtDownload(String rewardAtDownload) {
        this.rewardAtDownload = rewardAtDownload;
    }

    public String getNativeOnFeatures() {
        return nativeOnFeatures;
    }

    public void setNativeOnFeatures(String nativeOnFeatures) {
        this.nativeOnFeatures = nativeOnFeatures;
    }


    public String getShowInterstitialAd() {
        return showInterstitialAd;
    }

    public void setShowInterstitialAd(String showInterstitialAd) {
        this.showInterstitialAd = showInterstitialAd;
    }

    public String getShowInterstitialOnLaunchExp() {
        return showInterstitialOnLaunchExp;
    }

    public void setShowInterstitialOnLaunchExp(String showInterstitialOnLaunchExp) {
        this.showInterstitialOnLaunchExp = showInterstitialOnLaunchExp;
    }

    public String getInterstitialAfterDownloadExp() {
        return interstitialAfterDownloadExp;
    }

    public void setInterstitialAfterDownloadExp(String interstitialAfterDownloadExp) {
        this.interstitialAfterDownloadExp = interstitialAfterDownloadExp;
    }

    public String getInterstitialAfterSaveExp() {
        return interstitialAfterSaveExp;
    }

    public void setInterstitialAfterSaveExp(String interstitialAfterSaveExp) {
        this.interstitialAfterSaveExp = interstitialAfterSaveExp;
    }

    int FcmInternalDelayToNavigateResultScreen;

    public int getFcmInternalDelayToNavigateResultScreen() {
        return FcmInternalDelayToNavigateResultScreen;
    }

    public void setFcmInternalDelayToNavigateResultScreen(int fcmInternalDelayToNavigateResultScreen) {
        FcmInternalDelayToNavigateResultScreen = fcmInternalDelayToNavigateResultScreen;
    }

    int rewardAdCount;

    public int getRewardAdCount() {
        return rewardAdCount;
    }

    public void setRewardAdCount(int rewardAdCount) {
        this.rewardAdCount = rewardAdCount;
    }

    int successfullCounts = 0;

    public int getSuccessfullCounts() {
        return successfullCounts;
    }

    public void setSuccessfullCounts(int successfullCounts) {
        this.successfullCounts = successfullCounts;
    }

    public String getShowBannerAd() {
        return showBannerAd;
    }

    public void setShowBannerAd(String showBannerAd) {
        this.showBannerAd = showBannerAd;
    }

    public String getShowBannerAdOnMainscreen() {
        return showBannerAdOnMainscreen;
    }

    public void setShowBannerAdOnMainscreen(String showBannerAdOnMainscreen) {
        this.showBannerAdOnMainscreen = showBannerAdOnMainscreen;
    }

    public String getShowNativeAd() {
        return showNativeAd;
    }

    public void setShowNativeAd(String showNativeAd) {
        this.showNativeAd = showNativeAd;
    }

    public String getShowNativeAdOnMainScreen() {
        return showNativeAdOnMainScreen;
    }

    public void setShowNativeAdOnMainScreen(String showNativeAdOnMainScreen) {
        this.showNativeAdOnMainScreen = showNativeAdOnMainScreen;
    }

    public String getNativeOnFeaturesExp() {
        return nativeOnFeaturesExp;
    }

    public void setNativeOnFeaturesExp(String nativeOnFeaturesExp) {
        this.nativeOnFeaturesExp = nativeOnFeaturesExp;
    }

    public String getNativeAdOnDownloadDailog() {
        return nativeAdOnDownloadDailog;
    }

    public void setNativeAdOnDownloadDailog(String nativeAdOnDownloadDailog) {
        this.nativeAdOnDownloadDailog = nativeAdOnDownloadDailog;
    }

    public String getRemoveWatermarkOnReward() {
        return removeWatermarkOnReward;
    }

    public void setRemoveWatermarkOnReward(String removeWatermarkOnReward) {
        this.removeWatermarkOnReward = removeWatermarkOnReward;
    }

    public String getRewardCount() {
        return rewardCount;
    }

    public void setRewardCount(String rewardCount) {
        this.rewardCount = rewardCount;
    }

    public String getRewardAtDownloadExp() {
        return rewardAtDownloadExp;
    }

    public void setRewardAtDownloadExp(String rewardAtDownloadExp) {
        this.rewardAtDownloadExp = rewardAtDownloadExp;
    }

    public String getRatingAfterShare() {
        return ratingAfterShare;
    }

    public void setRatingAfterShare(String ratingAfterShare) {
        this.ratingAfterShare = ratingAfterShare;
    }

    public String getRatingAtHome() {
        return ratingAtHome;
    }

    public void setRatingAtHome(String ratingAtHome) {
        this.ratingAtHome = ratingAtHome;
    }

    public String getEnableNewOurApps() {
        return enableNewOurApps;
    }

    public void setEnableNewOurApps(String enableNewOurApps) {
        this.enableNewOurApps = enableNewOurApps;
    }

    public String getClickCountForAd() {
        return clickCountForAd;
    }

    public void setClickCountForAd(String clickCountForAd) {
        this.clickCountForAd = clickCountForAd;
    }

    public String getRewardAd() {
        return rewardAd;
    }

    public void setRewardAd(String rewardAd) {
        this.rewardAd = rewardAd;
    }

    public String getRewardAdAfterCount() {
        return rewardAdAfterCount;
    }

    public void setRewardAdAfterCount(String rewardAdAfterCount) {
        this.rewardAdAfterCount = rewardAdAfterCount;
    }

    public String getCrtnurlfromFB() {
        return crtnurlfromFB;
    }

    public void setCrtnurlfromFB(String crtnurlfromFB) {
        this.crtnurlfromFB = crtnurlfromFB;
    }

    public String getArcaneUrl() {
        return arcaneUrl;
    }

    public void setArcaneUrl(String arcaneUrl) {
        this.arcaneUrl = arcaneUrl;
    }

    public String getComicUrl() {
        return comicUrl;
    }

    public void setComicUrl(String comicUrl) {
        this.comicUrl = comicUrl;
    }

    public String getPixarUrl() {
        return pixarUrl;
    }

    public void setPixarUrl(String pixarUrl) {
        this.pixarUrl = pixarUrl;
    }

    public String getCaricatureUrl() {
        return caricatureUrl;
    }

    public void setCaricatureUrl(String caricatureUrl) {
        this.caricatureUrl = caricatureUrl;
    }

    public String getIllustrationUrl() {
        return illustrationUrl;
    }

    public void setIllustrationUrl(String illustrationUrl) {
        this.illustrationUrl = illustrationUrl;
    }

    public String getEnableToonifyFeature() {
        return enableToonifyFeature;
    }

    public void setEnableToonifyFeature(String enableToonifyFeature) {
        this.enableToonifyFeature = enableToonifyFeature;
    }

    public String getShowInterstitialAtCFilters() {
        return showInterstitialAtCFilters;
    }

    public void setShowInterstitialAtCFilters(String showInterstitialAtCFilters) {
        this.showInterstitialAtCFilters = showInterstitialAtCFilters;
    }

    public String getRewardToRemoveWaterMark() {
        return rewardToRemoveWaterMark;
    }

    public void setRewardToRemoveWaterMark(String rewardToRemoveWaterMark) {
        this.rewardToRemoveWaterMark = rewardToRemoveWaterMark;
    }

    public String getShowRewardForFilters() {
        return showRewardForFilters;
    }

    public void setShowRewardForFilters(String showRewardForFilters) {
        this.showRewardForFilters = showRewardForFilters;
    }


    public String getNatureToonBaseurl() {
        return natureToonBaseurl;
    }

    public void setNatureToonBaseurl(String natureToonBaseurl) {
        this.natureToonBaseurl = natureToonBaseurl;
    }

    public String getCartoonurl() {
        return cartoonurl;
    }

    public void setCartoonurl(String cartoonurl) {
        this.cartoonurl = cartoonurl;
    }

    public long getSplashdelay() {
        return splashdelay;
    }

    public void setSplashdelay(long splashdelay) {
        this.splashdelay = splashdelay;
    }

    public int getDailyLimitForUser() {
        return dailyLimitForUser;
    }

    public void setDailyLimitForUser(int dailyLimitForUser) {
        this.dailyLimitForUser = dailyLimitForUser;
    }

    public String getEnhancerSuburl() {
        return enhancerSuburl;
    }

    public void setEnhancerSuburl(String enhancerSuburl) {
        this.enhancerSuburl = enhancerSuburl;
    }

    public String getEnhancerBaseurl() {
        return enhancerBaseurl;
    }

    public void setEnhancerBaseurl(String enhancerBaseurl) {
        this.enhancerBaseurl = enhancerBaseurl;
    }

    public String getToonifyCartoon() {
        return toonifyCartoon;
    }

    public void setToonifyCartoon(String toonifyCartoon) {
        this.toonifyCartoon = toonifyCartoon;
    }

    public String getToonifyCaricature() {
        return toonifyCaricature;
    }

    public void setToonifyCaricature(String toonifyCaricature) {
        this.toonifyCaricature = toonifyCaricature;
    }

    public String getToonifyPixar() {
        return toonifyPixar;
    }

    public void setToonifyPixar(String toonifyPixar) {
        this.toonifyPixar = toonifyPixar;
    }

    public boolean isEnableIAPDailogAfterSplash() {
        return enableIAPDailogAfterSplash;
    }

    public void setEnableIAPDailogAfterSplash(boolean enableIAPDailogAfterSplash) {
        this.enableIAPDailogAfterSplash = enableIAPDailogAfterSplash;
    }

    public boolean isEnableFaceSwap() {
        return enableFaceSwap;
    }

    public void setEnableFaceSwap(boolean enableFaceSwap) {
        this.enableFaceSwap = enableFaceSwap;
    }

   /* public String getMainFramePathFaceswap() {
        return mainFramePathFaceswap;
    }

    public void setMainFramePathFaceswap(String mainFramePathFaceswap) {
        this.mainFramePathFaceswap = mainFramePathFaceswap;
    }

    public String getThumbFramePathFaceswap() {
        return thumbFramePathFaceswap;
    }

    public void setThumbFramePathFaceswap(String thumbFramePathFaceswap) {
        this.thumbFramePathFaceswap = thumbFramePathFaceswap;
    }*/

    public String getFaceSwapUrl() {
        return faceSwapUrl;
    }

    public void setFaceSwapUrl(String faceSwapUrl) {
        this.faceSwapUrl = faceSwapUrl;
    }

   /* public String getMountainFaceCount() {
        return mountainFaceCount;
    }

    public void setMountainFaceCount(String mountainFaceCount) {
        this.mountainFaceCount = mountainFaceCount;
    }

    public String getBikeFaceCount() {
        return bikeFaceCount;
    }

    public void setBikeFaceCount(String bikeFaceCount) {
        this.bikeFaceCount = bikeFaceCount;
    }

    public String getVillageFaceCount() {
        return villageFaceCount;
    }

    public void setVillageFaceCount(String villageFaceCount) {
        this.villageFaceCount = villageFaceCount;
    }

    public String getBeachFaceCount() {
        return beachFaceCount;
    }

    public void setBeachFaceCount(String beachFaceCount) {
        this.beachFaceCount = beachFaceCount;
    }

    public String getWaterfallFaceCount() {
        return waterfallFaceCount;
    }

    public void setWaterfallFaceCount(String waterfallFaceCount) {
        this.waterfallFaceCount = waterfallFaceCount;
    }

    public String getGardenFaceCount() {
        return gardenFaceCount;
    }

    public void setGardenFaceCount(String gardenFaceCount) {
        this.gardenFaceCount = gardenFaceCount;
    }*/

    public String getFaceSwapCategoriesJson() {
        return faceSwapCategoriesJson;
    }

    public void setFaceSwapCategoriesJson(String faceSwapCategoriesJson) {
        this.faceSwapCategoriesJson = faceSwapCategoriesJson;
    }

    public String getFaceSwapCategoriesThumbsJson() {
        return faceSwapCategoriesThumbsJson;
    }

    public void setFaceSwapCategoriesThumbsJson(String faceSwapCategoriesThumbsJson) {
        this.faceSwapCategoriesThumbsJson = faceSwapCategoriesThumbsJson;
    }


    public String getRewardAtenhancer() {
        return rewardAtenhancer;
    }

    public void setRewardAtenhancer(String rewardAtenhancer) {
        this.rewardAtenhancer = rewardAtenhancer;
    }

    public String getFaceSwapTookenUrl() {
        return faceSwapTookenUrl;
    }

    public void setFaceSwapTookenUrl(String faceSwapTookenUrl) {
        this.faceSwapTookenUrl = faceSwapTookenUrl;
    }

    public String getEnhanceUrlNew() {
        return enhanceUrlNew;
    }

    public void setEnhanceUrlNew(String enhanceUrlNew) {
        this.enhanceUrlNew = enhanceUrlNew;
    }

    public boolean isEnableFaceSwapWithEnhancer() {
        return enableFaceSwapWithEnhancer;
    }

    public void setEnableFaceSwapWithEnhancer(boolean enableFaceSwapWithEnhancer) {
        this.enableFaceSwapWithEnhancer = enableFaceSwapWithEnhancer;
    }

    public long getApiProcessingTime() {
        return apiProcessingTime;
    }

    public void setApiProcessingTime(long apiProcessingTime) {
        this.apiProcessingTime = apiProcessingTime;
    }


    public String getEnableScreenInterstitials() {
        return enableScreenInterstitials;
    }

    public void setEnableScreenInterstitials(String enableScreenInterstitials) {
        this.enableScreenInterstitials = enableScreenInterstitials;
    }

    public String getAdBanner() {
        return adBanner;
    }

    public void setAdBanner(String adBanner) {
        this.adBanner = adBanner;
    }

    public String getAdExpandableBanner() {
        return adExpandableBanner;
    }

    public void setAdExpandableBanner(String adExpandableBanner) {
        this.adExpandableBanner = adExpandableBanner;
    }

    public String getAdInterstitial() {
        return adInterstitial;
    }

    public void setAdInterstitial(String adInterstitial) {
        this.adInterstitial = adInterstitial;
    }

    public String getAdNative() {
        return adNative;
    }

    public void setAdNative(String adNative) {
        this.adNative = adNative;
    }

    public String getAdReward() {
        return adReward;
    }

    public void setAdReward(String adReward) {
        this.adReward = adReward;
    }

    public long getShowRatingDialogCount() {
        return showRatingDialogCount;
    }

    public void setShowRatingDialogCount(long showRatingDialogCount) {
        this.showRatingDialogCount = showRatingDialogCount;
    }

    public boolean isAppCheckEnable() {
        return appCheckEnable;
    }

    public void setAppCheckEnable(boolean appCheckEnable) {
        this.appCheckEnable = appCheckEnable;
    }

    public boolean isEnableFramesCategories() {
        return enableFramesCategories;
    }

    public void setEnableFramesCategories(boolean enableFramesCategories) {
        this.enableFramesCategories = enableFramesCategories;
    }

    public boolean isEnableCoupleFaceSwap() {
        return enableCoupleFaceSwap;
    }

    public void setEnableCoupleFaceSwap(boolean enableCoupleFaceSwap) {
        this.enableCoupleFaceSwap = enableCoupleFaceSwap;
    }

    public String getFaceSwapCoupleJson() {
        return faceSwapCoupleJson;
    }

    public void setFaceSwapCoupleJson(String faceSwapCoupleJson) {
        this.faceSwapCoupleJson = faceSwapCoupleJson;
    }

    public String getNewSinglefaceSwapCategoriesJson() {
        return NewSinglefaceSwapCategoriesJson;
    }

    public void setNewSinglefaceSwapCategoriesJson(String newSinglefaceSwapCategoriesJson) {
        NewSinglefaceSwapCategoriesJson = newSinglefaceSwapCategoriesJson;
    }

    public boolean isEnableTutorial() {
        return enableTutorial;
    }

    public void setEnableTutorial(boolean enableTutorial) {
        this.enableTutorial = enableTutorial;
    }

    boolean nativeSave;
    boolean interstitialAfterTut;
    boolean onLaunchInterstitialLanguage;

    public boolean isNativeSave() {
        return nativeSave;
    }

    public void setNativeSave(boolean nativeSave) {
        this.nativeSave = nativeSave;
    }

    public boolean isInterstitialAfterTut() {
        return interstitialAfterTut;
    }

    public void setInterstitialAfterTut(boolean interstitialAfterTut) {
        this.interstitialAfterTut = interstitialAfterTut;
    }

    public boolean isOnLaunchInterstitialLanguage() {
        return onLaunchInterstitialLanguage;
    }

    public void setOnLaunchInterstitialLanguage(boolean onLaunchInterstitialLanguage) {
        this.onLaunchInterstitialLanguage = onLaunchInterstitialLanguage;
    }

    boolean homeNative;
    boolean commonScreenInterstitial;

    public boolean isHomeNative() {
        return homeNative;
    }

    public void setHomeNative(boolean homeNative) {
        this.homeNative = homeNative;
    }

    public boolean isCommonScreenInterstitial() {
        return commonScreenInterstitial;
    }

    public void setCommonScreenInterstitial(boolean commonScreenInterstitial) {
        this.commonScreenInterstitial = commonScreenInterstitial;
    }

    boolean onLaunchInterstitial;

    public boolean isOnLaunchInterstitial() {
        return onLaunchInterstitial;
    }

    public void setOnLaunchInterstitial(boolean onLaunchInterstitial) {
        this.onLaunchInterstitial = onLaunchInterstitial;
    }

    public int getLoadNativeSplsTime() {
        return loadNativeSplsTime;
    }

    public void setLoadNativeSplsTime(int loadNativeSplsTime) {
        this.loadNativeSplsTime = loadNativeSplsTime;
    }

    public boolean isEnableHigheCPM() {
        return enableHigheCPM;
    }

    public void setEnableHigheCPM(boolean enableHigheCPM) {
        this.enableHigheCPM = enableHigheCPM;
    }

    public boolean isEanbleFrames() {
        return eanbleFrames;
    }

    public void setEanbleFrames(boolean eanbleFrames) {
        this.eanbleFrames = eanbleFrames;
    }
}
