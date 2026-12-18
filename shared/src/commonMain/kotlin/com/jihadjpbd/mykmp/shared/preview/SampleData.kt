package com.jihadjpbd.mykmp.shared.preview

data class ServiceItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val subtitleBn: String,
    val subtitleEn: String,
    val category: String
)

data class OfficeItem(
    val id: String,
    val nameBn: String,
    val nameEn: String,
    val phone: String,
    val addressBn: String,
    val addressEn: String
)

data class JourneyItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val stepTextBn: String,
    val stepTextEn: String,
    val dateText: String
)

data class NotificationItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val timeAgo: String
)

object SampleData {
    val sampleServices = listOf(
        ServiceItem(
            id = "1",
            titleBn = "জন্ম নিবন্ধন",
            titleEn = "Birth Registration",
            subtitleBn = "জন্মের পর নিবন্ধনের বিস্তারিত তথ্য...",
            subtitleEn = "Registration details after birth...",
            category = "Civil Status"
        ),
        ServiceItem(
            id = "2",
            titleBn = "জাতীয় পরিচয়পত্র",
            titleEn = "National ID Card",
            subtitleBn = "নতুন এনআইডি বা সংশোধন আবেদন...",
            subtitleEn = "New NID or correction application...",
            category = "Identity"
        ),
        ServiceItem(
            id = "3",
            titleBn = "পাসপোর্ট ও ইমিগ্রেশন",
            titleEn = "Passport & Immigration",
            subtitleBn = "ই-পাসপোর্ট আবেদন প্রক্রিয়া...",
            subtitleEn = "e-Passport application process...",
            category = "Travel"
        ),
        ServiceItem(
            id = "4",
            titleBn = "ভূমি ও সম্পত্তি",
            titleEn = "Land & Property",
            subtitleBn = "নামজারি ও খাজনা প্রদান...",
            subtitleEn = "Mutation and land tax payment...",
            category = "Property"
        )
    )

    val sampleOffices = listOf(
        OfficeItem(
            id = "101",
            nameBn = "জেলা প্রশাসকের কার্যালয়, ঢাকা",
            nameEn = "DC Office Dhaka",
            phone = "02-9661111",
            addressBn = "ঠিকানা: ঢাকা",
            addressEn = "Address: Dhaka"
        ),
        OfficeItem(
            id = "102",
            nameBn = "আঞ্চলিক পাসপোর্ট অফিস, আগারগাঁও",
            nameEn = "Regional Passport Office, Agargaon",
            phone = "02-8123456",
            addressBn = "ঠিকানা: আগারগাঁও, ঢাকা",
            addressEn = "Address: Agargaon, Dhaka"
        )
    )

    val sampleJourneys = listOf(
        JourneyItem(
            id = "j1",
            titleBn = "নতুন পাসপোর্ট",
            titleEn = "New Passport",
            stepTextBn = "ধাপ ৩ / ৭",
            stepTextEn = "Step 3 / 7",
            dateText = "১২ জানু, ২০২৬"
        ),
        JourneyItem(
            id = "j2",
            titleBn = "এনআইডি সংশোধন",
            titleEn = "NID Correction",
            stepTextBn = "ধাপ ২ / ৫",
            stepTextEn = "Step 2 / 5",
            dateText = "১৫ জানু, ২০২৬"
        )
    )

    val sampleNotifications = listOf(
        NotificationItem(
            id = "n1",
            titleBn = "পাসপোর্ট সম্পর্কিত আপডেট",
            titleEn = "Passport Related Update",
            timeAgo = "আজ, ১০:৩০ AM"
        ),
        NotificationItem(
            id = "n2",
            titleBn = "ডকুমেন্ট প্রস্তুতির মনে করিয়ে দেয়া",
            titleEn = "Document Checklist Reminder",
            timeAgo = "আজ, ৮:০০ AM"
        )
    )

    val sampleChecklist = listOf(
        "জাতীয় পরিচয়পত্রের কপি (Copy of NID)",
        " পাসপোর্ট সাইজ ছবি (Passport Size Photo)",
        "জন্ম সনদ (যদি প্রযোজ্য হয়) (Birth Certificate if applicable)",
        "আবেদন ফরম (Application Form)"
    )
}
