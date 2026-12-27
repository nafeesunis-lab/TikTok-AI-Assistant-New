# TikTok AI Assistant

TikTok creators ke liye ek simple Android assistant app.

## Features
- Caption Generator (Funny, Motivational, Attitude, Romantic, Islamic, Business tones)
- Hashtag Suggestions (category wise)
- Video Description Generator
- Content Idea Generator
- Dark / Light / System theme
- Settings aur About screens
- Copy aur Share buttons

## Zaroori note (AI ke baare mein)
Is version ke generators **offline templates** par chalte hain. Ye real AI nahi hai.
Real AI ke liye ek backend server aur API key chahiye hoti hai.
API key kabhi bhi Android app ke andar hardcode nahi karni chahiye,
kyunki koi bhi APK se key nikaal sakta hai. Sahi tareeqa ye hai ke
app aap ke apne server se baat kare aur server AI API ko call kare.

Ye app TikTok ko automatically control nahi karti aur koi personal
data collect nahi karti. Is mein internet permission bhi nahi hai.

## Tech
- Kotlin
- Material Design 3
- Android Gradle Plugin 8.5.2
- Gradle 8.7
- compileSdk 34, minSdk 24, targetSdk 34
- Java 17

## APK build (GitHub Actions)
1. Repository ke **Actions** tab mein jayein.
2. **Build Debug APK** workflow select karein.
3. **Run workflow** button dabayein.
4. Build complete honay par **TikTok-AI-Assistant-Debug-APK** artifact download karein.
