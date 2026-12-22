<div align="center">

<a href="https://androai.io/webinar/register">
  <img src="https://img.shields.io/badge/🚀%20FREE%20WEBINAR-Build%20Your%20Own%20Android%20Apps%20Like%20This-FF4E7A?style=for-the-badge&labelColor=5B21B6" alt="Register for the AndroAI Webinar" />
</a>

### 🎓 Want to build Android apps like this one?

**Join the free live webinar by [AndroAI](https://androai.io) and learn how to build, design and publish your own Android apps, step by step.**

<a href="https://androai.io/webinar/register"><b>👉 Register for the Webinar Now: androai.io/webinar/register 👈</b></a>

[🌐 Website](https://androai.io) &nbsp;•&nbsp; [📚 Courses](https://androai.io/courses) &nbsp;•&nbsp; [🛒 Source Code Market](https://androai.io/market)

---

# 🧾 Fair Share

**Split a bill in rupees, add a tip and share exactly what each person owes.**

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF) ![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4) ![Android](https://img.shields.io/badge/Android-7.0%2B-188460)

</div>

## 📸 Screenshots

| Enter a bill | Add a tip | Split every paisa |
|:---:|:---:|:---:|
| <img src="screenshots/home.png" width="210" alt="Empty bill" /> | <img src="screenshots/tip.png" width="210" alt="10% tip for two" /> | <img src="screenshots/split.png" width="210" alt="Exact split for three" /> |

## 🍽️ Try it

Enter ₹1,850, choose 10% and tap **+** to split between three people. The total is ₹2,035. One person pays ₹678.34 and the other two pay ₹678.33 each.

- Choose a tip of 0%, 5%, 10%, 15% or 20% and a group of 1 to 99.
- Tap **Share split** to send a text summary through an app of your choice.
- Rotate the phone without losing your inputs. **Reset** starts a fresh bill.
- Calculations work offline. No account, ads or network permission required.

## 📥 Get the code

[Download ZIP](https://github.com/vvsdevs/fair_share_android/archive/refs/heads/main.zip) and unzip it, or clone the project.

```bash
git clone https://github.com/vvsdevs/fair_share_android.git
cd fair_share_android
```

Open the folder in Android Studio, sync Gradle and press **Run** with an Android 7.0+ device or emulator selected. The project uses SDK 37.

```bash
./gradlew :app:testDebugUnitTest :app:assembleDebug
```

On Windows use gradlew.bat. The debug APK is in app/build/outputs/apk/debug/.

## 🛠️ How it works

[MainActivity.kt](app/src/main/java/io/androai/fairshare/MainActivity.kt) uses Jetpack Compose, Material 3 and rememberSaveable for the screen and Android Sharesheet for sharing.

[Split.kt](app/src/main/java/io/androai/fairshare/Split.kt) rounds the tip half up to the nearest paisa before dividing the total. Each leftover paisa goes to a different person. [SplitTest.kt](app/src/test/java/io/androai/fairshare/SplitTest.kt) checks decimal inputs, rounding, exact and uneven splits, and the totals across group sizes.

---
<div align="center">

## 🚀 Learn to Build Apps Like This!

Want to build your **own Android apps and games** from scratch, even as a beginner?

<a href="https://androai.io/webinar/register">
  <img src="https://img.shields.io/badge/👉%20Register%20for%20the%20Free%20Webinar-androai.io-7C3AED?style=for-the-badge" alt="Register for the Webinar" />
</a>

⭐ **If you liked this project, please give it a star!** ⭐

Made with ❤️ by **[AndroAI](https://androai.io)**

</div>
