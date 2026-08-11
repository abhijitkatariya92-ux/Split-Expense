# Add project specific ProGuard rules here.
# Firebase / Firestore POJO mapping uses reflection — keep model classes.
-keep class com.example.splitshare.data.model.** { *; }
